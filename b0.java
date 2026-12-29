/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.text.Editable
 *  android.widget.Button
 *  android.widget.EditText
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.Editable;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.a0;

class b0 {
    String a = "";
    final /* synthetic */ AdminqActivity b;
    private final /* synthetic */ TextView c;
    private final /* synthetic */ Button d;
    private final /* synthetic */ EditText e;
    private final /* synthetic */ Activity f;
    private final /* synthetic */ SharedPreferences g;
    private final /* synthetic */ String h;

    b0(AdminqActivity adminqActivity, TextView textView, Button button, EditText editText, Activity activity, SharedPreferences sharedPreferences, String string) {
        this.b = adminqActivity;
        this.c = textView;
        this.d = button;
        this.e = editText;
        this.f = activity;
        this.g = sharedPreferences;
        this.h = string;
    }

    void a(String string) {
        this.c.setText((CharSequence)g.a("pcvSvRiN+J6K4OSNzA3g8o3C9ZKN+Z+v4dd6aAM="));
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        new Thread((Runnable)new a0(this, string, this.h, this.g, this.f)).start();
    }

    /*
     * Enabled aggressive block sorting
     */
    void b(String string, String string2) {
        this.a = string;
        if (g.a("Oj8=").equals((Object)string)) {
            System.setProperty((String)g.a("NDArA1MwLQ=="), (String)string2);
            this.f.recreate();
            return;
        }
        this.d.setVisibility(0);
        if (g.a("MTEwRFsw").equals((Object)string)) {
            this.g.edit().clear().apply();
            this.c.setText((CharSequence)g.a("t8/SDeDyjcL1ko3jnoXh343EDeD6jcEN4PuM4fWNX43D9Yx1jcP1i4zRn6Xg+I3C9Lt1jOz1l436n6kyjNefqeHQdJ6K4dGNw/WPjNyenBiM3J6e4daNzA3g8o3C9ZuN4Z+p4d8="));
            this.d.setText((CharSequence)g.a("jNefqeHQdJ6K4dGNw/WPjNyenBiN7Z+p4dx0n6Xg8ozs9YuN856F"));
            return;
        }
        if (g.a("IiYpQ18=").equals((Object)string)) {
            boolean bl = this.e.getText().length() > 0;
            this.g.edit().clear().apply();
            this.e.setText((CharSequence)"");
            this.e.setVisibility(0);
            TextView textView = this.c;
            String string3 = bl ? "t8nKDeHWjcL0vY39ZvWfjNCenuDkdJ6X4dGM8Q==" : "pcvSvRiM0J+l4PiM7w3g/4zr9LuM0Wb1n4zQnojg+ozh9YmN/Uz1n437noPh0XSfruHRjcP1kXWM4fS8jeeenBiM0Z6c4Px0n6Xg8ozr9ZeN/Q==";
            String string4 = g.a(string3);
            textView.setText((CharSequence)string4);
            this.d.setText((CharSequence)g.a("jfueg+HdjcI="));
            return;
        }
        if (g.a("NzgpTlMwMA==").equals((Object)string)) {
            this.c.setText((CharSequence)g.a("t8/SDeHQjOv1n4zcn6ng8ozsDeHWjOz0so3lTPWfjf6fr+HUjcIN4OaM4fWBjf0="));
            this.d.setText((CharSequence)g.a("jfqenOHdjOo="));
            return;
        }
        TextView textView = this.c;
        String string5 = g.a("JjEyWEg=").equals((Object)string) ? "jNefqeHQjO8N4PKNwvWLjeVm9LmM3mZMTSE8aF1QJXSfqeDmjcEN4dCM7PWCjN6enOD/jPI=" : "jf6elODljPcN4PKNwvWfjf6emODyjcIN4P2M4fS8jeefp+Dkjcf1iQ==";
        String string6 = g.a(string5);
        textView.setText((CharSequence)string6);
        this.d.setText((CharSequence)g.a("jfGelODyjOn1kXWM4fS8jNGegODyjc70vI39"));
    }
}

