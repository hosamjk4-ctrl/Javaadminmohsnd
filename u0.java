/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.o0;
import java.util.ArrayList;
import java.util.HashMap;

class u0
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ ArrayList b;
    private final /* synthetic */ HashMap c;
    private final /* synthetic */ Activity d;
    private final /* synthetic */ o0 e;

    u0(AdminqActivity adminqActivity, ArrayList arrayList, HashMap hashMap, Activity activity, o0 o02) {
        this.a = adminqActivity;
        this.b = arrayList;
        this.c = hashMap;
        this.d = activity;
        this.e = o02;
    }

    public void onClick(View view) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        int n3 = 0;
        do {
            if (n2 >= this.b.size()) {
                if (n3 == 0) {
                    Toast.makeText((Context)this.d, (CharSequence)g.a("jNGfrOHfjPIN4PiM6Q3h1I3MDeDyjcL1n4zSnofg7Yzh9Yk="), (int)0).show();
                    return;
                }
                o0 o02 = this.e;
                String string = stringBuilder.toString();
                StringBuilder stringBuilder2 = new StringBuilder(g.a("jNGenuD4dJ+u4dF0norh0Y3D9L6N/p6V4OSNzPS+dXw="));
                stringBuilder2.append(n3);
                stringBuilder2.append(g.a("fIzZDeHSjOz0vI3zn6/h343B9L11jcf0snWM4fS8jNGegODljc70uY3znocWX16fqeHQjPX1lXWNzvWfjfmeghiN/J6eAnWM6fSwjedm9YGM0J+n4dJ0npvg74zx9ZF1jPH0sIzen6ng/Ho="));
                o02.a(string, stringBuilder2.toString());
                return;
            }
            Integer n4 = (Integer)this.c.get(this.b.get(n2));
            if (n4 != null && (1 & n4) != 0) {
                int n5 = n3 + 1;
                if (n3 > 0) {
                    stringBuilder.append(g.a("eQ=="));
                }
                stringBuilder.append((String)this.b.get(n2));
                n3 = n5;
            }
            ++n2;
        } while (true);
    }
}

