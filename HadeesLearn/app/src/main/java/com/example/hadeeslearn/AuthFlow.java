package com.example.hadeeslearn;

import android.app.Activity;
import android.content.Intent;

final class AuthFlow {
    private AuthFlow() { }

    static void openDashboard(Activity activity) {
        openRoot(activity, DashboardActivity.class);
    }

    static void openLogin(Activity activity) {
        openRoot(activity, LoginActivity.class);
    }

    private static void openRoot(Activity activity, Class<?> target) {
        Intent intent = new Intent(activity, target);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        activity.startActivity(intent);
        activity.finish();
    }
}
