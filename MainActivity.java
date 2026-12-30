package com.Admin.corsewasky;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import defpackage.b;
import defpackage.c;
import defpackage.d;
import java.util.Timer;

public class MainActivity extends AppCompatActivity {
    private Timer a = new Timer();
    private b b;
    private Intent c = new Intent();
    private d d;
    private c e;
    private Intent f = new Intent();
    private d g;
    private c h;

    private void a(Bundle bundle) {
        this.d = new d(this);
        this.g = new d(this);
        this.e = new r1(this);
        this.h = new s1(this);
    }

    private void b() {
        new Handler().postDelayed(new t1(this, this), 1500);
    }

    /* Access modifiers changed, original: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b d = b.d(getLayoutInflater());
        this.b = d;
        setContentView(d.c());
        a(bundle);
        b();
    }
}
