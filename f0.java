package com.Admin.corsewasky;

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import defpackage.g;

class f0 {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ float b;
    private final /* synthetic */ Activity c;

    f0(AdminqActivity adminqActivity, float f, Activity activity) {
        this.a = adminqActivity;
        this.b = f;
        this.c = activity;
    }

    /* Access modifiers changed, original: 0000 */
    public LinearLayout a(int i, String str, int i2, int i3, int i4, int i5, int i6, float f) {
        LinearLayout j = j();
        j.setId(i);
        j.setBackground(f(i4, i5, i6, 18.0f));
        j.addView(d(i2, i3), e(40.0f, 40.0f, 0.0f, 0.0f, 16.0f, 0.0f));
        j.addView(k(str, f, -1, true));
        i(j);
        return j;
    }

    /* Access modifiers changed, original: 0000 */
    public LinearLayout b() {
        LinearLayout linearLayout = new LinearLayout(this.c);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    /* Access modifiers changed, original: 0000 */
    public EditText c(String str) {
        EditText editText = new EditText(this.c);
        editText.setHint(str);
        editText.setHintTextColor(-6515787);
        editText.setTextColor(-1);
        editText.setTextSize(0, this.b * 22.0f);
        editText.setSingleLine(true);
        editText.setBackground(null);
        editText.setPadding(g(14.0f), 0, g(14.0f), 0);
        editText.setGravity(21);
        editText.setImeOptions(268435456);
        return editText;
    }

    /* Access modifiers changed, original: 0000 */
    public View d(int i, int i2) {
        View view = new View(this.c);
        view.setBackground(new c0(this.a, i, i2));
        return view;
    }

    /* Access modifiers changed, original: 0000 */
    public LayoutParams e(float f, float f2, float f3, float f4, float f5, float f6) {
        int i;
        int i2;
        if (f < 0.0f) {
            i = (int) f;
        } else {
            i = g(f);
        }
        if (f2 < 0.0f) {
            i2 = (int) f2;
        } else {
            i2 = g(f2);
        }
        LayoutParams layoutParams = new LayoutParams(i, i2);
        layoutParams.setMargins(g(f3), g(f4), g(f5), g(f6));
        return layoutParams;
    }

    /* Access modifiers changed, original: 0000 */
    public Drawable f(int i, int i2, int i3, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius((f + 3.0f) * this.b);
        gradientDrawable.setStroke(g(5.0f), (16777215 & i3) | 1157627904);
        GradientDrawable gradientDrawable2 = new GradientDrawable(Orientation.TOP_BOTTOM, new int[]{i, i2});
        gradientDrawable2.setCornerRadius(f * this.b);
        gradientDrawable2.setStroke(Math.max(2, g(2.5f)), i3);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, g(3.0f), g(3.0f), g(3.0f), g(3.0f));
        return layerDrawable;
    }

    /* Access modifiers changed, original: 0000 */
    public int g(float f) {
        return Math.round(f * this.b);
    }

    /* Access modifiers changed, original: 0000 */
    public View h(String str, int i, String str2) {
        int identifier = this.c.getResources().getIdentifier(str, "drawable", this.c.getPackageName());
        if (identifier == 0) {
            return k(str2, 40.0f, -2504449, true);
        }
        ImageView imageView = new ImageView(this.c);
        imageView.setImageResource(identifier);
        imageView.setScaleType(ScaleType.FIT_XY);
        return imageView;
    }

    /* Access modifiers changed, original: 0000 */
    public void i(View view) {
        view.setClickable(true);
        view.setOnTouchListener(new d0(this));
    }

    /* Access modifiers changed, original: 0000 */
    public LinearLayout j() {
        LinearLayout linearLayout = new LinearLayout(this.c);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(0);
        linearLayout.setGravity(17);
        return linearLayout;
    }

    /* Access modifiers changed, original: 0000 */
    public TextView k(String str, float f, int i, boolean z) {
        TextView textView = new TextView(this.c);
        textView.setText(str);
        textView.setTextSize(0, f * this.b);
        textView.setTextColor(i);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    /* Access modifiers changed, original: 0000 */
    public LinearLayout l(String str, int i, boolean z) {
        int i2;
        LinearLayout j = j();
        if (z) {
            j.addView(d(11, -2504449), e(38.0f, 34.0f, 0.0f, 0.0f, 34.0f, 0.0f));
        }
        if (z) {
            i2 = 30;
        } else {
            i2 = 27;
        }
        j.addView(k(str, (float) i2, -1, true));
        if (z) {
            j.addView(d(11, -2504449), e(38.0f, 34.0f, 34.0f, 0.0f, 0.0f, 0.0f));
        } else {
            j.addView(d(i, -5215233), e(32.0f, 32.0f, 16.0f, 0.0f, 0.0f, 0.0f));
        }
        j.setPadding(g(46.0f), g(10.0f), g(46.0f), g(10.0f));
        j.setBackground(new e0(this, this.b));
        return j;
    }
}
