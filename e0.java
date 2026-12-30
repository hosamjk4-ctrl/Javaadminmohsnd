package com.Admin.corsewasky;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

class e0 extends Drawable {
    final /* synthetic */ f0 a;
    private final /* synthetic */ float b;

    e0(f0 f0Var, float f) {
        this.a = f0Var;
        this.b = f;
    }

    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float height = (float) bounds.height();
        float f = 0.5f * height;
        Path path = new Path();
        float f2 = height / 2.0f;
        path.moveTo(2.0f, f2);
        path.lineTo(f, 2.0f);
        path.lineTo(((float) bounds.width()) - f, 2.0f);
        path.lineTo((float) (bounds.width() - 2), f2);
        height -= 2.0f;
        path.lineTo(((float) bounds.width()) - f, height);
        path.lineTo(f, height);
        path.close();
        Paint paint = new Paint(1);
        paint.setColor(-15398357);
        canvas.drawPath(path, paint);
        paint.setStyle(Style.STROKE);
        paint.setColor(1351237628);
        paint.setStrokeWidth(this.b * 8.0f);
        canvas.drawPath(path, paint);
        paint.setColor(-6595329);
        paint.setStrokeWidth(this.b * 2.5f);
        canvas.drawPath(path, paint);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}
