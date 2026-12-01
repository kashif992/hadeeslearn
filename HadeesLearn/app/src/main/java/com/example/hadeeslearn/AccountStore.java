package com.example.hadeeslearn;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.Map;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Local-only demo authentication. Replace with a secure backend for production. */
public final class AccountStore {
    private static final String PREFS = "hadees_demo_accounts";
    private static final String SESSION_EMAIL = "session_email";
    private static final String PENDING_RESET = "pending_reset_email";
    private static final String EMAIL_PREFIX = "account_email_";
    private static final String NAME_PREFIX = "account_name_";
    private static final String PASSWORD_PREFIX = "account_password_";
    private static final int HASH_ITERATIONS = 120000;
    private static final int HASH_BITS = 256;
    private static final SecureRandom RANDOM = new SecureRandom();

    private AccountStore() { }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    private static String normalizeEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.US);
    }

    private static String accountKey(String email) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(normalizeEmail(email).getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(digest.length * 2);
            for (byte value : digest) hex.append(String.format(Locale.ROOT, "%02x", value & 0xff));
            return hex.toString();
        } catch (GeneralSecurityException error) {
            throw new IllegalStateException("SHA-256 is unavailable", error);
        }
    }

    public static boolean emailExists(Context context, String email) {
        return prefs(context).contains(EMAIL_PREFIX + accountKey(email));
    }

    public static boolean register(Context context, String name, String email, String password) {
        String cleanEmail = normalizeEmail(email);
        String key = accountKey(cleanEmail);
        SharedPreferences store = prefs(context);
        if (store.contains(EMAIL_PREFIX + key)) return false;
        store.edit()
                .putString(EMAIL_PREFIX + key, cleanEmail)
                .putString(NAME_PREFIX + key, name.trim())
                .putString(PASSWORD_PREFIX + key, createPasswordRecord(password))
                .putString(SESSION_EMAIL, cleanEmail)
                .remove(PENDING_RESET)
                .apply();
        return true;
    }

    public static boolean login(Context context, String identifier, String password) {
        SharedPreferences store = prefs(context);
        String query = identifier == null ? "" : identifier.trim().toLowerCase(Locale.US);
        for (Map.Entry<String, ?> entry : store.getAll().entrySet()) {
            String emailKey = entry.getKey();
            if (!emailKey.startsWith(EMAIL_PREFIX) || !(entry.getValue() instanceof String)) continue;
            String email = (String) entry.getValue();
            String key = emailKey.substring(EMAIL_PREFIX.length());
            String name = store.getString(NAME_PREFIX + key, "");
            boolean matchesIdentifier = email.equalsIgnoreCase(query) || name.trim().equalsIgnoreCase(query);
            if (matchesIdentifier && verifyPassword(password, store.getString(PASSWORD_PREFIX + key, ""))) {
                store.edit().putString(SESSION_EMAIL, email).apply();
                return true;
            }
        }
        return false;
    }

    public static boolean startRecovery(Context context, String email) {
        String cleanEmail = normalizeEmail(email);
        if (!emailExists(context, cleanEmail)) return false;
        prefs(context).edit().putString(PENDING_RESET, cleanEmail).apply();
        return true;
    }

    public static String pendingRecoveryEmail(Context context) {
        return prefs(context).getString(PENDING_RESET, null);
    }

    public static boolean finishRecovery(Context context, String newPassword) {
        SharedPreferences store = prefs(context);
        String email = store.getString(PENDING_RESET, null);
        if (email == null) return false;
        String key = accountKey(email);
        if (!store.contains(EMAIL_PREFIX + key)) return false;
        store.edit().putString(PASSWORD_PREFIX + key, createPasswordRecord(newPassword)).remove(PENDING_RESET).apply();
        return true;
    }

    public static boolean hasSession(Context context) {
        String email = prefs(context).getString(SESSION_EMAIL, null);
        return email != null && emailExists(context, email);
    }

    public static String currentEmail(Context context) {
        return prefs(context).getString(SESSION_EMAIL, "");
    }

    public static String currentName(Context context) {
        String email = currentEmail(context);
        if (email.isEmpty()) return "";
        return prefs(context).getString(NAME_PREFIX + accountKey(email), "");
    }

    public static void logout(Context context) {
        prefs(context).edit().remove(SESSION_EMAIL).remove(PENDING_RESET).apply();
    }

    private static String createPasswordRecord(String password) {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        byte[] hash = derivePassword(password, salt);
        return Base64.encodeToString(salt, Base64.NO_WRAP) + ":" + Base64.encodeToString(hash, Base64.NO_WRAP);
    }

    private static boolean verifyPassword(String password, String record) {
        if (password == null || record == null) return false;
        String[] parts = record.split(":", 2);
        if (parts.length != 2) return false;
        try {
            byte[] salt = Base64.decode(parts[0], Base64.NO_WRAP);
            byte[] expected = Base64.decode(parts[1], Base64.NO_WRAP);
            byte[] actual = derivePassword(password, salt);
            return MessageDigest.isEqual(expected, actual);
        } catch (IllegalArgumentException error) {
            return false;
        }
    }

    private static byte[] derivePassword(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, HASH_ITERATIONS, HASH_BITS);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException error) {
            throw new IllegalStateException("Password hashing is unavailable", error);
        } finally {
            spec.clearPassword();
        }
    }
}
