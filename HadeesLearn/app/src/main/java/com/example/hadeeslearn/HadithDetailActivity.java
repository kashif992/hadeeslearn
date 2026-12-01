package com.example.hadeeslearn;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

/** Reader for one bundled hadith with Arabic, Urdu meaning, tashree and source. */
public class HadithDetailActivity extends AppCompatActivity {
    private Typeface arabicTypeface;
    private Typeface urduTypeface;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_hadith_detail);
        arabicTypeface = Typeface.createFromAsset(getAssets(), "fonts/NotoNaskhArabic.ttf");
        urduTypeface = Typeface.createFromAsset(getAssets(), "fonts/NotoNastaliqUrdu.ttf");

        int number = getIntent().getIntExtra("id", 1);
        HadithData hadith = HadithData.get(this, number);
        if (hadith == null) {
            finish();
            return;
        }
        Prefs.setLastRead(this, number);

        ((TextView) findViewById(R.id.tvHadithMeta)).setText(getString(R.string.hadith_meta, hadith.number, HadithData.count(this)));
        TextView topic = findViewById(R.id.tvHadithTopic);
        topic.setText(hadith.topic);
        styleUrdu(topic, 22);

        TextView arabic = findViewById(R.id.tvArabic);
        arabic.setText(hadith.arabic);
        arabic.setTypeface(arabicTypeface);
        arabic.setTextDirection(View.TEXT_DIRECTION_RTL);
        arabic.setGravity(Gravity.END);
        arabic.setLineSpacing(getResources().getDimensionPixelSize(R.dimen.arabic_line_extra), 1.15f);

        TextView translation = findViewById(R.id.tvTranslation);
        translation.setText(hadith.translation);
        styleUrdu(translation, 22);
        styleUrdu((TextView) findViewById(R.id.tvTranslationLabel), 18);

        TextView explanation = findViewById(R.id.tvExplanation);
        explanation.setText(hadith.explanation);
        styleUrdu(explanation, 19);
        styleUrdu((TextView) findViewById(R.id.tvExplanationLabel), 18);

        TextView source = findViewById(R.id.tvSource);
        source.setText(hadith.sourceTitle + " ↗");
        source.setOnClickListener(v -> {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(hadith.sourceUrl)));
            } catch (ActivityNotFoundException ignored) { }
        });
        TextView sourceNote = findViewById(R.id.tvSourceNote);
        sourceNote.setText(hadith.sourceNote);
        styleUrdu(sourceNote, 14);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        MaterialButton previous = findViewById(R.id.btnPrevious);
        MaterialButton next = findViewById(R.id.btnNext);
        previous.setEnabled(number > 1);
        next.setEnabled(number < HadithData.count(this));
        previous.setOnClickListener(v -> showHadith(number - 1));
        next.setOnClickListener(v -> showHadith(number + 1));
    }

    private void styleUrdu(TextView view, float sizeSp) {
        view.setTypeface(urduTypeface);
        view.setTextDirection(View.TEXT_DIRECTION_RTL);
        view.setGravity(Gravity.END);
        view.setTextSize(sizeSp);
        view.setLineSpacing(getResources().getDimensionPixelSize(R.dimen.urdu_line_extra), 1.04f);
    }

    private void showHadith(int number) {
        Intent intent = new Intent(this, HadithDetailActivity.class);
        intent.putExtra("id", number);
        startActivity(intent);
        finish();
    }
}
