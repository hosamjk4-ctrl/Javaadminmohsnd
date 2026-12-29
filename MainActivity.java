/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Intent
 *  android.os.Bundle
 *  android.os.Handler
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.widget.LinearLayout
 *  androidx.appcompat.app.AppCompatActivity
 *  java.lang.Runnable
 *  java.util.Timer
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.Admin.corsewasky.r1;
import com.Admin.corsewasky.s1;
import com.Admin.corsewasky.t1;
import java.util.Timer;

public class MainActivity
extends AppCompatActivity {
    private Timer a = new Timer();
    private b b;
    private Intent c = new Intent();
    private d d;
    private c e;
    private Intent f = new Intent();
    private d g;
    private c h;

    private void a(Bundle bundle) {
        this.d = new d((Activity)this);
        this.g = new d((Activity)this);
        this.e = new r1(this);
        this.h = new s1(this);
    }

    private void b() {
        new Handler().postDelayed((Runnable)new t1(this, (Activity)this), 1500L);
    }

    protected void onCreate(Bundle bundle) {
        b b2;
        super.onCreate(bundle);
        this.b = b2 = b.d(this.getLayoutInflater());
        this.setContentView((View)b2.c());
        this.a(bundle);
        this.b();
    }
}

