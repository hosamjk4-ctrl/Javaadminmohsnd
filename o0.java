package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.net.Uri;
import android.webkit.ValueCallback;
import defpackage.g;

class o0 {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ Runnable[] c;
    private final /* synthetic */ Runnable d;
    private final /* synthetic */ String e;

    o0(AdminqActivity adminqActivity, Activity activity, Runnable[] runnableArr, Runnable runnable, String str) {
        this.a = adminqActivity;
        this.b = activity;
        this.c = runnableArr;
        this.d = runnable;
        this.e = str;
    }

    /* Access modifiers changed, original: 0000 */
    public void a(String str, String str2) {
        new Builder(this.b).setMessage(str2).setPositiveButton("مسح", new n0(this, str, this.b, this.c)).setNegativeButton("إلغاء", null).show();
    }

    /* Access modifiers changed, original: 0000 */
    public void b(String str, String str2) {
        if (str.equals("users")) {
            str = "ICcjXw==";
        } else {
            str = "NDcyRE48ID8=";
        }
        str = str;
        StringBuilder stringBuilder = new StringBuilder("action=restore_");
        stringBuilder.append(str);
        stringBuilder.append("&id=");
        stringBuilder.append(Uri.encode(str2));
        c(stringBuilder.toString(), new l0(this, this.b, this.c, this.d));
    }

    /* Access modifiers changed, original: 0000 */
    public void c(String str, ValueCallback valueCallback) {
        new Thread(new h0(this, str, this.e, this.b, valueCallback)).start();
    }

    /* Access modifiers changed, original: 0000 */
    public void d(String str) {
        StringBuilder stringBuilder = new StringBuilder("action=list_");
        stringBuilder.append(str);
        c(stringBuilder.toString(), new k0(this, this.b, str));
    }
}
