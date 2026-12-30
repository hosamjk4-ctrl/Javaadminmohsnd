package com.Admin.corsewasky;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.ValueCallback;
import android.widget.EditText;
import android.widget.Toast;
import defpackage.g;

class x implements OnClickListener {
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
        String trim = this.b.getText().toString().trim();
        String trim2 = this.c.getText().toString().trim();
        String trim3 = this.d.getText().toString().trim();
        if (trim.isEmpty() || trim2.isEmpty()) {
            Toast.makeText(this.e, "اكتب يوم البداية ويوم النهاية", 0).show();
        } else if (trim3.startsWith("https://")) {
            ValueCallback valueCallback = this.f;
            StringBuilder stringBuilder = new StringBuilder("action=set_update&start_date=");
            stringBuilder.append(Uri.encode(trim));
            stringBuilder.append("&end_date=");
            stringBuilder.append(Uri.encode(trim2));
            stringBuilder.append("&link=");
            stringBuilder.append(Uri.encode(trim3));
            valueCallback.onReceiveValue(stringBuilder.toString());
        } else {
            Toast.makeText(this.e, "الرابط لازم يبدأ بـ https://", 0).show();
        }
    }
}
