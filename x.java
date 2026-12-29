/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.net.Uri
 *  android.text.Editable
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.webkit.ValueCallback
 *  android.widget.EditText
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import android.webkit.ValueCallback;
import android.widget.EditText;
import android.widget.Toast;
import com.Admin.corsewasky.AdminqActivity;

class x
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ EditText b;
    private final /* synthetic */ EditText c;
    private final /* synthetic */ EditText d;
    private final /* synthetic */ Activity e;
    private final /* synthetic */ ValueCallback f;

    x(AdminqActivity adminqActivity, EditText editText, EditText editText2, EditText editText3, Activity activity, ValueCallback valueCallback) {
        this.a = adminqActivity;
        this.b = editText;
        this.c = editText2;
        this.d = editText3;
        this.e = activity;
        this.f = valueCallback;
    }

    public void onClick(View view) {
        String string = this.b.getText().toString().trim();
        String string2 = this.c.getText().toString().trim();
        String string3 = this.d.getText().toString().trim();
        if (!string.isEmpty() && !string2.isEmpty()) {
            if (!string3.startsWith(g.a("PSAyXUtve2k="))) {
                Toast.makeText((Context)this.e, (CharSequence)g.a("jfOfqeDkjOH1kI3jZvS8jfOen+HQdJ+n4P2M6fWbdYzu9Lh1PDJZSCZuaQI="), (int)0).show();
                return;
            }
            ValueCallback valueCallback = this.f;
            StringBuilder stringBuilder = new StringBuilder(g.a("NDcyRFc7aTVITAohNklZITFgXkw0JjJyXDQgIxA="));
            stringBuilder.append(Uri.encode((String)string));
            stringBuilder.append(g.a("czEoSWcxNTJIBQ=="));
            stringBuilder.append(Uri.encode((String)string2));
            stringBuilder.append(g.a("czgvQ1No"));
            stringBuilder.append(Uri.encode((String)string3));
            valueCallback.onReceiveValue((Object)stringBuilder.toString());
            return;
        }
        Toast.makeText((Context)this.e, (CharSequence)g.a("jfOfruD/jO4N4d+NzvS9dYzh9LyN/J6C4PKNzPWRdY3O9LKM3J+oGI3zn6nh043B9Z+M3p6E"), (int)0).show();
    }
}

