/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.widget.TextView;
import com.Admin.corsewasky.s;

class q
implements Runnable {
    final /* synthetic */ s a;
    private final /* synthetic */ TextView b;

    q(s s2, TextView textView) {
        this.a = s2;
        this.b = textView;
    }

    public void run() {
        this.b.setText((CharSequence)g.a("t8PJDeD/jP/1iI3lZvWfjNCeiuD/jPP1n4zQZvWQjfOfqeDmjcz1iYzVnpw="));
        this.b.setVisibility(0);
    }
}

