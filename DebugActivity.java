/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.text.SpannableStringBuilder
 *  android.view.View
 *  android.widget.HorizontalScrollView
 *  android.widget.ScrollView
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.Admin.corsewasky.q1;
import java.util.Map;

public class DebugActivity
extends Activity {
    private static final Map a = new q1();

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Intent intent = this.getIntent();
        String string = "";
        String string2 = intent != null ? intent.getStringExtra(g.a("MCY0Qko=")) : string;
        if (!string2.isEmpty()) {
            Map map = a;
            String[] arrstring = string2.split("\n");
            String string3 = arrstring[0];
            if (map.containsKey((Object)string3)) {
                string = (String)map.get((Object)string3);
            }
            if (!string.isEmpty()) {
                spannableStringBuilder.append((CharSequence)string);
            }
            for (int i2 = 1; i2 < arrstring.length; ++i2) {
                spannableStringBuilder.append((CharSequence)arrstring[i2]);
                spannableStringBuilder.append((CharSequence)"\n");
            }
        } else {
            spannableStringBuilder.append((CharSequence)g.a("GztmSEonOzQNVTAnNUxfMHQnW1k8OCdPVDB6"));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)this.getTitle());
        stringBuilder.append(g.a("dRc0TEs9MSI="));
        this.setTitle((CharSequence)stringBuilder.toString());
        TextView textView = new TextView((Context)this);
        textView.setText((CharSequence)spannableStringBuilder);
        textView.setTextIsSelectable(true);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView((Context)this);
        ScrollView scrollView = new ScrollView((Context)this);
        horizontalScrollView.addView((View)scrollView);
        scrollView.addView((View)textView);
        this.setContentView((View)horizontalScrollView);
    }
}

