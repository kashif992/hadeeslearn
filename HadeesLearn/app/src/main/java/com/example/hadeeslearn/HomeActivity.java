package com.example.hadeeslearn;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Offline-first home screen for the bundled hadith library. */
public class HomeActivity extends AppCompatActivity {
    private Typeface urduTypeface;
    private final ExecutorService loader = Executors.newSingleThreadExecutor();

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_home);
        urduTypeface = Typeface.createFromAsset(getAssets(), "fonts/NotoNastaliqUrdu.ttf");

        TextView count = findViewById(R.id.tvCollectionCount);
        LinearLayout list = findViewById(R.id.hadithList);
        findViewById(R.id.cardContinue).setOnClickListener(v -> openHadith(Prefs.lastRead(this)));

        // Parsing the bundled JSON is deliberately kept off the main thread.
        loader.execute(() -> {
            List<HadithData> hadiths = HadithData.all(getApplicationContext());
            HadithData current = HadithData.get(getApplicationContext(), Prefs.lastRead(this));
            if (current == null) current = HadithData.get(getApplicationContext(), 1);
            HadithData finalCurrent = current;
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed()) return;
                TextView continueTopic = findViewById(R.id.tvContinueTopic);
                TextView continueMeta = findViewById(R.id.tvContinueMeta);
                continueTopic.setText(finalCurrent.topic);
                styleUrdu(continueTopic, 21);
                continueMeta.setText(getString(R.string.continue_meta, finalCurrent.number, hadiths.size()));
                count.setText(getString(R.string.collection_count, hadiths.size()));
                renderBatch(list, hadiths, 0);
            });
        });
    }

    private void renderBatch(LinearLayout list, List<HadithData> hadiths, int start) {
        if (isFinishing() || isDestroyed()) return;
        int end = Math.min(start + 10, hadiths.size());
        for (int i = start; i < end; i++) {
            HadithData hadith = hadiths.get(i);
            View row = getLayoutInflater().inflate(R.layout.item_hadith, list, false);
            ((TextView) row.findViewById(R.id.tvNumber)).setText(String.format(Locale.ROOT, "%02d", hadith.number));
            TextView topic = row.findViewById(R.id.tvTopic);
            topic.setText(hadith.topic);
            styleUrdu(topic, 17);
            ((TextView) row.findViewById(R.id.tvRef)).setText(getString(R.string.hadith_reference, hadith.sourceTitle));
            row.setOnClickListener(v -> openHadith(hadith.number));
            list.addView(row);
        }
        if (end < hadiths.size()) list.post(() -> renderBatch(list, hadiths, end));
    }

    private void styleUrdu(TextView view, float sizeSp) {
        view.setTypeface(urduTypeface);
        view.setTextDirection(View.TEXT_DIRECTION_RTL);
        view.setGravity(android.view.Gravity.END);
        view.setTextSize(sizeSp);
        view.setLineSpacing(getResources().getDimensionPixelSize(R.dimen.urdu_line_extra), 1.04f);
    }

    private void openHadith(int number) {
        Intent intent = new Intent(this, HadithDetailActivity.class);
        intent.putExtra("id", number);
        startActivity(intent);
    }

    @Override protected void onDestroy() {
        loader.shutdownNow();
        super.onDestroy();
    }
}
