package com.Admin.corsewasky;

import android.app.Activity;
import android.content.SharedPreferences;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import defpackage.g;

class b0 {
    String a = "";
    final /* synthetic */ AdminqActivity b;
    private final /* synthetic */ TextView c;
    private final /* synthetic */ Button d;
    private final /* synthetic */ EditText e;
    private final /* synthetic */ Activity f;
    private final /* synthetic */ SharedPreferences g;
    private final /* synthetic */ String h;

    b0(AdminqActivity adminqActivity, TextView textView, Button button, EditText editText, Activity activity, SharedPreferences sharedPreferences, String str) {
        this.b = adminqActivity;
        this.c = textView;
        this.d = button;
        this.e = editText;
        this.f = activity;
        this.g = sharedPreferences;
        this.h = str;
    }

    /* Access modifiers changed, original: 0000 */
    public void a(String str) {
        this.c.setText("🔐 جاري التحقق...");
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        new Thread(new a0(this, str, this.h, this.g, this.f)).start();
    }

    /* Access modifiers changed, original: 0000 */
    public void b(String str, String str2) {
        this.a = str;
        if ("ok".equals(str)) {
            System.setProperty("adm.key", str2);
            this.f.recreate();
            return;
        }
        this.d.setVisibility(0);
        TextView textView;
        if ("device".equals(str)) {
            this.g.edit().clear().apply();
            this.c.setText("⛔ التطبيق ده خاص\nمش مسموحلك تدخل\nكلم المطور وسكي الأصلي");
            this.d.setText("كلم المطور على واتساب");
        } else if ("wrong".equals(str)) {
            Object obj;
            if (this.e.getText().length() > 0) {
                obj = 1;
            } else {
                obj = null;
            }
            this.g.edit().clear().apply();
            this.e.setText("");
            this.e.setVisibility(0);
            textView = this.c;
            if (obj != null) {
                str = "t8nKDeHWjcL0vY39ZvWfjNCenuDkdJ6X4dGM8Q==";
            } else {
                str = "pcvSvRiM0J+l4PiM7w3g/4zr9LuM0Wb1n4zQnojg+ozh9YmN/Uz1n437noPh0XSfruHRjcP1kXWM4fS8jeeenBiM0Z6c4Px0n6Xg8ozr9ZeN/Q==";
            }
            textView.setText(str);
            this.d.setText("دخول");
        } else if ("blocked".equals(str)) {
            this.c.setText("⛔ محاولات كتير\nاتقفل ساعة");
            this.d.setText("خروج");
        } else {
            textView = this.c;
            if ("setup".equals(str)) {
                str = "jNefqeHQjO8N4PKNwvWLjeVm9LmM3mZMTSE8aF1QJXSfqeDmjcEN4dCM7PWCjN6enOD/jPI=";
            } else {
                str = "jf6elODljPcN4PKNwvWfjf6emODyjcIN4P2M4fS8jeefp+Dkjcf1iQ==";
            }
            textView.setText(str);
            this.d.setText("إعادة المحاولة");
        }
    }
}
