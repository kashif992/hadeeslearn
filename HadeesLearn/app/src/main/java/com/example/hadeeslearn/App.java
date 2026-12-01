package com.example.hadeeslearn;

import android.app.Application;

public class App extends Application {
    @Override public void onCreate() {
        super.onCreate();
        Prefs.applyTheme(this); // restore saved dark/light mode at start-up
    }
}
