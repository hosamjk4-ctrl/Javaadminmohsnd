/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.Admin.corsewasky.k;

class j
implements Runnable {
    final /* synthetic */ k a;
    private final /* synthetic */ Activity b;

    j(k k2, Activity activity) {
        this.a = k2;
        this.b = activity;
    }

    public void run() {
        Toast.makeText((Context)this.b, (CharSequence)g.a("jf6elODljPcN4P+M6/WXjN6ehhiN85+p4OaNzPWJjNWenA=="), (int)0).show();
    }
}

