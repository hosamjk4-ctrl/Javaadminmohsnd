/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Canvas
 *  android.graphics.ColorFilter
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.Path
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 */
package com.Admin.corsewasky;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.Admin.corsewasky.f0;

class e0
extends Drawable {
    final /* synthetic */ f0 a;
    private final /* synthetic */ float b;

    e0(f0 f02, float f2) {
        this.a = f02;
        this.b = f2;
    }

    public void draw(Canvas canvas) {
        Rect rect = this.getBounds();
        float f2 = rect.height();
        float f3 = 0.5f * f2;
        Path path = new Path();
        float f4 = f2 / 2.0f;
        path.moveTo(2.0f, f4);
        path.lineTo(f3, 2.0f);
        path.lineTo((float)rect.width() - f3, 2.0f);
        path.lineTo((float)(-2 + rect.width()), f4);
        float f5 = (float)rect.width() - f3;
        float f6 = f2 - 2.0f;
        path.lineTo(f5, f6);
        path.lineTo(f3, f6);
        path.close();
        Paint paint = new Paint(1);
        paint.setColor(-15398357);
        canvas.drawPath(path, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(1351237628);
        paint.setStrokeWidth(8.0f * this.b);
        canvas.drawPath(path, paint);
        paint.setColor(-6595329);
        paint.setStrokeWidth(2.5f * this.b);
        canvas.drawPath(path, paint);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int n2) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}

