/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.view.View
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.EditText
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.Toast;
import com.Admin.corsewasky.h;
import java.util.ArrayList;

class g
implements AdapterView.OnItemClickListener {
    final /* synthetic */ h a;
    private final /* synthetic */ ArrayList b;
    private final /* synthetic */ EditText c;
    private final /* synthetic */ Dialog d;
    private final /* synthetic */ Activity e;

    g(h h2, ArrayList arrayList, EditText editText, Dialog dialog, Activity activity) {
        this.a = h2;
        this.b = arrayList;
        this.c = editText;
        this.d = dialog;
        this.e = activity;
    }

    public void onItemClick(AdapterView adapterView, View view, int n2, long l2) {
        if (n2 >= 0 && n2 < this.b.size()) {
            this.c.setText((CharSequence)this.b.get(n2));
            this.d.dismiss();
            Activity activity = this.e;
            StringBuilder stringBuilder = new StringBuilder(g.a("jf6fqBiN856D4P+NzPWfjeV8DQ=="));
            stringBuilder.append((String)this.b.get(n2));
            Toast.makeText((Context)activity, (CharSequence)stringBuilder.toString(), (int)0).show();
        }
    }
}

