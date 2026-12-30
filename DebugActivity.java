package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;
import defpackage.g;
import java.util.Map;

public class DebugActivity extends Activity {
    private static final Map a = new q1();

    /* Access modifiers changed, original: protected */
    public void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Intent intent = getIntent();
        String str = "";
        if (intent != null) {
            stringExtra = intent.getStringExtra("error");
        } else {
            stringExtra = str;
        }
        if (stringExtra.isEmpty()) {
            spannableStringBuilder.append("No error message available.");
        } else {
            String str2 = "\n";
            String[] split = stringExtra.split(str2);
            Object obj = split[0];
            Map map = a;
            if (map.containsKey(obj)) {
                str = (String) map.get(obj);
            }
            if (!str.isEmpty()) {
                spannableStringBuilder.append(str);
            }
            for (int i = 1; i < split.length; i++) {
                spannableStringBuilder.append(split[i]);
                spannableStringBuilder.append(str2);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getTitle());
        stringBuilder.append(" Crashed");
        setTitle(stringBuilder.toString());
        TextView textView = new TextView(this);
        textView.setText(spannableStringBuilder);
        textView.setTextIsSelectable(true);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        ScrollView scrollView = new ScrollView(this);
        horizontalScrollView.addView(scrollView);
        scrollView.addView(textView);
        setContentView(horizontalScrollView);
    }
}
