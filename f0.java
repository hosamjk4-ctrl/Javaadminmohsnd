/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.graphics.drawable.LayerDrawable
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.EditText
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.c0;
import com.Admin.corsewasky.d0;
import com.Admin.corsewasky.e0;

class f0 {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ float b;
    private final /* synthetic */ Activity c;

    f0(AdminqActivity adminqActivity, float f2, Activity activity) {
        this.a = adminqActivity;
        this.b = f2;
        this.c = activity;
    }

    LinearLayout a(int n2, String string, int n3, int n4, int n5, int n6, int n7, float f2) {
        LinearLayout linearLayout = this.j();
        linearLayout.setId(n2);
        linearLayout.setBackground(this.f(n5, n6, n7, 18.0f));
        linearLayout.addView(this.d(n3, n4), (ViewGroup.LayoutParams)this.e(40.0f, 40.0f, 0.0f, 0.0f, 16.0f, 0.0f));
        linearLayout.addView((View)this.k(string, f2, -1, true));
        this.i((View)linearLayout);
        return linearLayout;
    }

    LinearLayout b() {
        LinearLayout linearLayout = new LinearLayout((Context)this.c);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    EditText c(String string) {
        EditText editText = new EditText((Context)this.c);
        editText.setHint((CharSequence)string);
        editText.setHintTextColor(-6515787);
        editText.setTextColor(-1);
        editText.setTextSize(0, 22.0f * this.b);
        editText.setSingleLine(true);
        editText.setBackground(null);
        editText.setPadding(this.g(14.0f), 0, this.g(14.0f), 0);
        editText.setGravity(21);
        editText.setImeOptions(268435456);
        return editText;
    }

    View d(int n2, int n3) {
        View view = new View((Context)this.c);
        view.setBackground((Drawable)new c0(this.a, n2, n3));
        return view;
    }

    LinearLayout.LayoutParams e(float f2, float f3, float f4, float f5, float f6, float f7) {
        int n2 = f2 < 0.0f ? (int)f2 : this.g(f2);
        int n3 = f3 < 0.0f ? (int)f3 : this.g(f3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n2, n3);
        layoutParams.setMargins(this.g(f4), this.g(f5), this.g(f6), this.g(f7));
        return layoutParams;
    }

    Drawable f(int n2, int n3, int n4, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius((f2 + 3.0f) * this.b);
        gradientDrawable.setStroke(this.g(5.0f), 1157627904 | 16777215 & n4);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{n2, n3});
        gradientDrawable2.setCornerRadius(f2 * this.b);
        gradientDrawable2.setStroke(Math.max((int)2, (int)this.g(2.5f)), n4);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, this.g(3.0f), this.g(3.0f), this.g(3.0f), this.g(3.0f));
        return layerDrawable;
    }

    int g(float f2) {
        return Math.round((float)(f2 * this.b));
    }

    View h(String string, int n2, String string2) {
        int n3 = this.c.getResources().getIdentifier(string, g.a("MSYnWlk3OCM="), this.c.getPackageName());
        if (n3 == 0) {
            return this.k(string2, 40.0f, -2504449, true);
        }
        ImageView imageView = new ImageView((Context)this.c);
        imageView.setImageResource(n3);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return imageView;
    }

    void i(View view) {
        view.setClickable(true);
        view.setOnTouchListener((View.OnTouchListener)new d0(this));
    }

    LinearLayout j() {
        LinearLayout linearLayout = new LinearLayout((Context)this.c);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(0);
        linearLayout.setGravity(17);
        return linearLayout;
    }

    TextView k(String string, float f2, int n2, boolean bl) {
        TextView textView = new TextView((Context)this.c);
        textView.setText((CharSequence)string);
        textView.setTextSize(0, f2 * this.b);
        textView.setTextColor(n2);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        if (bl) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    LinearLayout l(String string, int n2, boolean bl) {
        LinearLayout linearLayout = this.j();
        if (bl) {
            linearLayout.addView(this.d(11, -2504449), (ViewGroup.LayoutParams)this.e(38.0f, 34.0f, 0.0f, 0.0f, 34.0f, 0.0f));
        }
        int n3 = bl ? 30 : 27;
        linearLayout.addView((View)this.k(string, n3, -1, true));
        if (bl) {
            linearLayout.addView(this.d(11, -2504449), (ViewGroup.LayoutParams)this.e(38.0f, 34.0f, 34.0f, 0.0f, 0.0f, 0.0f));
        } else {
            linearLayout.addView(this.d(n2, -5215233), (ViewGroup.LayoutParams)this.e(32.0f, 32.0f, 16.0f, 0.0f, 0.0f, 0.0f));
        }
        linearLayout.setPadding(this.g(46.0f), this.g(10.0f), this.g(46.0f), this.g(10.0f));
        linearLayout.setBackground((Drawable)new e0(this, this.b));
        return linearLayout;
    }
}

