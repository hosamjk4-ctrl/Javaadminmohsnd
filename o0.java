/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.net.Uri
 *  android.webkit.ValueCallback
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.webkit.ValueCallback;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.h0;
import com.Admin.corsewasky.k0;
import com.Admin.corsewasky.l0;
import com.Admin.corsewasky.n0;

class o0 {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ Runnable[] c;
    private final /* synthetic */ Runnable d;
    private final /* synthetic */ String e;

    o0(AdminqActivity adminqActivity, Activity activity, Runnable[] arrrunnable, Runnable runnable, String string) {
        this.a = adminqActivity;
        this.b = activity;
        this.c = arrrunnable;
        this.d = runnable;
        this.e = string;
    }

    void a(String string, String string2) {
        new AlertDialog.Builder((Context)this.b).setMessage((CharSequence)string2).setPositiveButton((CharSequence)g.a("jNGenuD4"), (DialogInterface.OnClickListener)new n0(this, string, this.b, this.c)).setNegativeButton((CharSequence)g.a("jfGfqeDvjOH1mQ=="), null).show();
    }

    /*
     * Enabled aggressive block sorting
     */
    void b(String string, String string2) {
        String string3 = string.equals((Object)g.a("ICcjX0s=")) ? "ICcjXw==" : "NDcyRE48ID8=";
        String string4 = g.a(string3);
        StringBuilder stringBuilder = new StringBuilder(g.a("NDcyRFc7aTRISyE7NEhn"));
        stringBuilder.append(string4);
        stringBuilder.append(g.a("cz0iEA=="));
        stringBuilder.append(Uri.encode((String)string2));
        this.c(stringBuilder.toString(), new l0(this, this.b, this.c, this.d));
    }

    void c(String string, ValueCallback valueCallback) {
        new Thread((Runnable)new h0(this, string, this.e, this.b, valueCallback)).start();
    }

    void d(String string) {
        StringBuilder stringBuilder = new StringBuilder(g.a("NDcyRFc7aSpESyEL"));
        stringBuilder.append(string);
        this.c(stringBuilder.toString(), new k0(this, this.b, string));
    }
}

