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
 *  android.view.View
 *  android.view.View$OnClickListener
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.o0;
import com.Admin.corsewasky.r0;

class s0
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ o0 c;
    private final /* synthetic */ Runnable d;

    s0(AdminqActivity adminqActivity, Activity activity, o0 o02, Runnable runnable) {
        this.a = adminqActivity;
        this.b = activity;
        this.c = o02;
        this.d = runnable;
    }

    public void onClick(View view) {
        new AlertDialog.Builder((Context)this.b).setMessage((CharSequence)g.a("jNGenuD4dJ+u4dF0norh0Yzl9L6N4J6a4PyM2Q3h0ozs9LyN85+v4d+NwfWfdY3H9LJ1jOH0vIzRnoDg5Y3O9LmN856HFg==")).setPositiveButton((CharSequence)g.a("jNGenuD4"), (DialogInterface.OnClickListener)new r0(this, this.c, this.d)).setNegativeButton((CharSequence)g.a("jfGfqeDvjOH1mQ=="), null).show();
    }
}

