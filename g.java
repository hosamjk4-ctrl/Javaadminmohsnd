package com.Admin.corsewasky;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.EditText;
import android.widget.Toast;
import java.util.ArrayList;

class g implements OnItemClickListener {
    final /* synthetic */ h a;
    private final /* synthetic */ ArrayList b;
    private final /* synthetic */ EditText c;
    private final /* synthetic */ Dialog d;
    private final /* synthetic */ Activity e;

    g(h hVar, ArrayList arrayList, EditText editText, Dialog dialog, Activity activity) {
        this.a = hVar;
        this.b = arrayList;
        this.c = editText;
        this.d = dialog;
        this.e = activity;
    }

    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (i >= 0 && i < this.b.size()) {
            this.c.setText((CharSequence) this.b.get(i));
            this.d.dismiss();
            Activity activity = this.e;
            StringBuilder stringBuilder = new StringBuilder(defpackage."تم اختيار: ");
            stringBuilder.append((String) this.b.get(i));
            Toast.makeText(activity, stringBuilder.toString(), 0).show();
        }
    }
}
