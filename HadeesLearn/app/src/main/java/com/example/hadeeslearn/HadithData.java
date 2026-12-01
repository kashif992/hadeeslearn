package com.example.hadeeslearn;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Offline hadith catalogue with Arabic, Urdu translation, tashree and source links. */
public final class HadithData {
    private static volatile List<HadithData> cache;

    public final int number;
    public final String book;
    public final String topic;
    public final String arabic;
    public final String translation;
    public final String explanation;
    public final String sourceTitle;
    public final String sourceUrl;
    public final String sourceNote;

    private HadithData(JSONObject item) throws JSONException {
        number = item.getInt("number");
        book = item.getString("book");
        topic = item.getString("topic");
        arabic = item.getString("arabic");
        translation = item.getString("urdu_translation");
        explanation = item.getString("urdu_explanation");
        sourceTitle = item.getString("source_title");
        sourceUrl = item.getString("source_url");
        sourceNote = item.getString("source_note");
    }

    public static List<HadithData> all(Context context) {
        List<HadithData> current = cache;
        if (current != null) return current;
        synchronized (HadithData.class) {
            if (cache != null) return cache;
            List<HadithData> loaded = new ArrayList<>();
            try (InputStream input = context.getAssets().open("hadith.json");
                 ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[4096];
                int read;
                while ((read = input.read(buffer)) != -1) output.write(buffer, 0, read);
                JSONObject root = new JSONObject(new String(output.toByteArray(), StandardCharsets.UTF_8));
                JSONArray items = root.getJSONArray("hadiths");
                for (int i = 0; i < items.length(); i++) loaded.add(new HadithData(items.getJSONObject(i)));
            } catch (IOException | JSONException error) {
                throw new IllegalStateException("Unable to load the bundled hadith catalogue", error);
            }
            cache = Collections.unmodifiableList(loaded);
            return cache;
        }
    }

    public static HadithData get(Context context, int number) {
        for (HadithData hadith : all(context)) if (hadith.number == number) return hadith;
        return null;
    }

    public static int count(Context context) { return all(context).size(); }
}
