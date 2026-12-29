/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemLongClickListener
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Toast;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.o0;
import java.util.HashMap;

class w0
implements AdapterView.OnItemLongClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ HashMap b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ HashMap d;
    private final /* synthetic */ o0 e;

    w0(AdminqActivity adminqActivity, HashMap hashMap, Activity activity, HashMap hashMap2, o0 o02) {
        this.a = adminqActivity;
        this.b = hashMap;
        this.c = activity;
        this.d = hashMap2;
        this.e = o02;
    }

    public boolean onItemLongClick(AdapterView adapterView, View view, int n2, long l2) {
        String string = String.valueOf((Object)adapterView.getItemAtPosition(n2));
        Integer n3 = (Integer)this.b.get((Object)string);
        if (n3 != null && (1 & n3) != 0) {
            String string2 = (String)this.d.get((Object)string);
            o0 o02 = this.e;
            StringBuilder stringBuilder = new StringBuilder(g.a("jNGenuD4dA=="));
            if (string2 == null || string2.isEmpty()) {
                string2 = string;
            }
            stringBuilder.append(string2);
            stringBuilder.append(g.a("dY3D9L51jOH0vI3zn6vg/4z+9Z+N5Z6yGIzTnofh0Yzh9LqM3p+qGIzVn6cYjfOfqeHQjOv1iIzcn6zg8ozsAw=="));
            o02.a(string, stringBuilder.toString());
            return true;
        }
        Toast.makeText((Context)this.c, (CharSequence)g.a("jfOfqeHQjPX1lXWNwvS8jNGfq+D/jP71iYzen6sYjfyeng=="), (int)0).show();
        return true;
    }
}

