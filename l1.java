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
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.k1;

class l1
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Activity b;

    l1(AdminqActivity adminqActivity, Activity activity) {
        this.a = adminqActivity;
        this.b = activity;
    }

    public void onClick(View view) {
        new AlertDialog.Builder((Context)this.b).setMessage((CharSequence)g.a("jf6enuD5jcz0vHWM4fS8jfqenOHdjOoN4dCNwA3h0Y3O9ZWN/Wb1n4zQnofg+I3F9L2Nyw==")).setPositiveButton((CharSequence)g.a("jfqenOHdjOo="), (DialogInterface.OnClickListener)new k1(this, this.b)).setNegativeButton((CharSequence)g.a("jfGfqeDvjOH1mQ=="), null).show();
    }
}

