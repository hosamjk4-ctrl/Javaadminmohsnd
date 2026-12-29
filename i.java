/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import com.Admin.corsewasky.k;

class i
implements Runnable {
    final /* synthetic */ k a;
    private final /* synthetic */ Runnable[] b;

    i(k k2, Runnable[] arrrunnable) {
        this.a = k2;
        this.b = arrrunnable;
    }

    public void run() {
        Runnable runnable = this.b[0];
        if (runnable != null) {
            runnable.run();
        }
    }
}

