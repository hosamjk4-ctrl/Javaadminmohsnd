package com.Admin.corsewasky;

import android.app.Activity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Toast;
import defpackage.g;
import java.util.ArrayList;
import java.util.HashMap;

class u0 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ ArrayList b;
    private final /* synthetic */ HashMap c;
    private final /* synthetic */ Activity d;
    private final /* synthetic */ o0 e;

    u0(AdminqActivity adminqActivity, ArrayList arrayList, HashMap hashMap, Activity activity, o0 o0Var) {
        this.a = adminqActivity;
        this.b = arrayList;
        this.c = hashMap;
        this.d = activity;
        this.e = o0Var;
    }

    public void onClick(View view) {
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            Integer num = (Integer) this.c.get(this.b.get(i2));
            if (!(num == null || (num.intValue() & 1) == 0)) {
                int i3 = i + 1;
                if (i > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append((String) this.b.get(i2));
                i = i3;
            }
        }
        if (i == 0) {
            Toast.makeText(this.d, "مفيش حد في الانتظار", 0).show();
            return;
        }
        o0 o0Var = this.e;
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder("مسح كل المنتظرين (");
        stringBuilder3.append(i);
        stringBuilder3.append(")؟ هتلاقيهم في المحذوفات.\n\nلمسح واحد بس: دوس عليه ضغطة طويلة.");
        o0Var.a(stringBuilder2, stringBuilder3.toString());
    }
}
