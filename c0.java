package com.Admin.corsewasky;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

class c0 extends Drawable {
    final int a;
    final int b;
    final /* synthetic */ AdminqActivity c;

    c0(AdminqActivity adminqActivity, int i, int i2) {
        this.c = adminqActivity;
        this.a = i;
        this.b = i2;
    }

    public void draw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        canvas2.save();
        canvas2.translate((float) bounds.left, (float) bounds.top);
        canvas2.scale(((float) bounds.width()) / 100.0f, ((float) bounds.height()) / 100.0f);
        Paint paint = new Paint(1);
        paint.setColor(this.b);
        paint.setStyle(Style.STROKE);
        paint.setStrokeWidth(10.0f);
        paint.setStrokeCap(Cap.ROUND);
        paint.setStrokeJoin(Join.ROUND);
        Paint paint2 = new Paint(1);
        paint2.setColor(this.b);
        Paint paint3 = new Paint(paint);
        paint3.setColor(-1);
        Path path = new Path();
        int i = this.a;
        Paint paint4 = paint3;
        Paint paint5;
        if (i == 0) {
            canvas2.drawCircle(50.0f, 30.0f, 17.0f, paint2);
            canvas2.drawCircle(18.0f, 40.0f, 11.0f, paint2);
            canvas2.drawCircle(82.0f, 40.0f, 11.0f, paint2);
            canvas2.drawRoundRect(new RectF(26.0f, 52.0f, 74.0f, 88.0f), 22.0f, 22.0f, paint2);
            canvas2.drawRoundRect(new RectF(2.0f, 56.0f, 24.0f, 82.0f), 10.0f, 10.0f, paint2);
            canvas2.drawRoundRect(new RectF(76.0f, 56.0f, 98.0f, 82.0f), 10.0f, 10.0f, paint2);
        } else if (i == 1) {
            paint.setStrokeWidth(17.0f);
            path.moveTo(12.0f, 52.0f);
            path.lineTo(40.0f, 80.0f);
            path.lineTo(90.0f, 20.0f);
            canvas2.drawPath(path, paint);
        } else if (i == 2) {
            path.moveTo(22.0f, 10.0f);
            path.lineTo(78.0f, 10.0f);
            path.moveTo(22.0f, 90.0f);
            path.lineTo(78.0f, 90.0f);
            path.moveTo(29.0f, 14.0f);
            path.cubicTo(29.0f, 40.0f, 71.0f, 60.0f, 71.0f, 86.0f);
            path.moveTo(71.0f, 14.0f);
            path.cubicTo(71.0f, 40.0f, 29.0f, 60.0f, 29.0f, 86.0f);
            canvas2.drawPath(path, paint);
            Path path2 = new Path();
            path2.moveTo(36.0f, 82.0f);
            path2.lineTo(50.0f, 62.0f);
            path2.lineTo(64.0f, 82.0f);
            path2.close();
            canvas2.drawPath(path2, paint2);
        } else if (i == 3) {
            canvas2.drawArc(new RectF(10.0f, 10.0f, 90.0f, 90.0f), 200.0f, 320.0f, false, paint);
            path.moveTo(50.0f, 28.0f);
            path.lineTo(50.0f, 52.0f);
            path.lineTo(68.0f, 62.0f);
            canvas2.drawPath(path, paint);
        } else if (i == 4) {
            paint.setStrokeWidth(12.0f);
            canvas2.drawCircle(50.0f, 50.0f, 40.0f, paint);
            canvas2.drawLine(22.0f, 22.0f, 78.0f, 78.0f, paint);
        } else if (i == 5) {
            path.moveTo(16.0f, 24.0f);
            path.lineTo(84.0f, 24.0f);
            path.moveTo(38.0f, 22.0f);
            path.lineTo(40.0f, 10.0f);
            path.lineTo(60.0f, 10.0f);
            path.lineTo(62.0f, 22.0f);
            path.moveTo(25.0f, 28.0f);
            path.lineTo(30.0f, 90.0f);
            path.lineTo(70.0f, 90.0f);
            path.lineTo(75.0f, 28.0f);
            path.moveTo(42.0f, 40.0f);
            path.lineTo(43.0f, 76.0f);
            path.moveTo(58.0f, 40.0f);
            path.lineTo(57.0f, 76.0f);
            canvas2.drawPath(path, paint);
        } else if (i == 6) {
            RectF rectF = new RectF(16.0f, 16.0f, 84.0f, 84.0f);
            canvas2.drawArc(rectF, 200.0f, 140.0f, false, paint);
            canvas2 = canvas;
            canvas2.drawArc(rectF, 20.0f, 140.0f, false, paint);
            path.moveTo(82.0f, 12.0f);
            path.lineTo(82.0f, 36.0f);
            path.lineTo(60.0f, 36.0f);
            path.moveTo(18.0f, 88.0f);
            path.lineTo(18.0f, 64.0f);
            path.lineTo(40.0f, 64.0f);
            canvas2.drawPath(path, paint);
        } else if (i == 7) {
            canvas2.drawCircle(50.0f, 50.0f, 46.0f, paint2);
            paint = paint4;
            paint.setStrokeWidth(13.0f);
            canvas2.drawLine(26.0f, 50.0f, 74.0f, 50.0f, paint);
        } else if (i == 8) {
            path.moveTo(50.0f, 4.0f);
            path.lineTo(90.0f, 20.0f);
            paint5 = paint4;
            path.cubicTo(90.0f, 62.0f, 74.0f, 84.0f, 50.0f, 96.0f);
            path.cubicTo(26.0f, 84.0f, 10.0f, 62.0f, 10.0f, 20.0f);
            path.close();
            canvas2.drawPath(path, paint2);
            Path path3 = new Path();
            path3.moveTo(29.0f, 48.0f);
            path3.lineTo(45.0f, 64.0f);
            path3.lineTo(72.0f, 34.0f);
            canvas2.drawPath(path3, paint5);
        } else {
            Paint paint6 = paint4;
            if (i == 9) {
                paint.setStrokeWidth(18.0f);
                canvas2.drawLine(18.0f, 18.0f, 82.0f, 82.0f, paint);
                canvas2 = canvas;
                canvas2.drawLine(82.0f, 18.0f, 18.0f, 82.0f, paint);
            } else if (i == 10) {
                canvas2.drawCircle(42.0f, 42.0f, 28.0f, paint);
                paint.setStrokeWidth(14.0f);
                canvas2.drawLine(63.0f, 63.0f, 88.0f, 88.0f, paint);
            } else {
                paint3 = paint;
                if (i == 11) {
                    path.moveTo(6.0f, 30.0f);
                    path.lineTo(30.0f, 52.0f);
                    path.lineTo(50.0f, 14.0f);
                    path.lineTo(70.0f, 52.0f);
                    path.lineTo(94.0f, 30.0f);
                    path.lineTo(82.0f, 74.0f);
                    path.lineTo(18.0f, 74.0f);
                    path.close();
                    canvas2.drawPath(path, paint2);
                    paint = paint2;
                    canvas2.drawRect(18.0f, 80.0f, 82.0f, 90.0f, paint);
                    canvas2.drawCircle(6.0f, 26.0f, 6.0f, paint);
                    canvas2.drawCircle(50.0f, 10.0f, 6.0f, paint);
                    canvas2.drawCircle(94.0f, 26.0f, 6.0f, paint);
                } else {
                    paint = paint2;
                    if (i == 12) {
                        path.moveTo(20.0f, 6.0f);
                        path.lineTo(62.0f, 6.0f);
                        path.lineTo(84.0f, 28.0f);
                        path.lineTo(84.0f, 94.0f);
                        path.lineTo(20.0f, 94.0f);
                        path.close();
                        canvas2.drawPath(path, paint);
                        paint6.setStrokeWidth(7.0f);
                        paint = paint6;
                        canvas2.drawLine(34.0f, 42.0f, 68.0f, 42.0f, paint);
                        canvas2 = canvas;
                        canvas2.drawLine(34.0f, 58.0f, 68.0f, 58.0f, paint);
                        canvas2.drawLine(34.0f, 74.0f, 58.0f, 74.0f, paint);
                    } else if (i == 13) {
                        canvas2.drawCircle(50.0f, 50.0f, 46.0f, paint);
                        paint6.setStrokeWidth(12.0f);
                        paint = paint6;
                        canvas2.drawLine(50.0f, 46.0f, 50.0f, 74.0f, paint);
                        canvas2.drawPoint(50.0f, 26.0f, paint);
                    } else if (i == 14) {
                        paint3.setStrokeWidth(8.0f);
                        canvas2.drawRoundRect(new RectF(10.0f, 18.0f, 90.0f, 90.0f), 10.0f, 10.0f, paint3);
                        Paint paint7 = paint3;
                        canvas2.drawRect(10.0f, 18.0f, 90.0f, 36.0f, paint);
                        Paint paint8 = paint;
                        canvas2 = canvas;
                        paint = paint7;
                        canvas2.drawLine(30.0f, 8.0f, 30.0f, 24.0f, paint);
                        canvas2.drawLine(70.0f, 8.0f, 70.0f, 24.0f, paint);
                        for (int i2 = 52; i2 <= 74; i2 += 22) {
                            for (int i3 = 28; i3 <= 72; i3 += 22) {
                                canvas.drawRect((float) (i3 - 6), (float) (i2 - 6), (float) (i3 + 6), (float) (i2 + 6), paint8);
                            }
                        }
                        canvas2 = canvas;
                    } else {
                        paint5 = paint3;
                        if (i == 15) {
                            canvas2.rotate(-45.0f, 50.0f, 50.0f);
                            canvas2.drawRoundRect(new RectF(4.0f, 36.0f, 56.0f, 64.0f), 14.0f, 14.0f, paint5);
                            canvas2.drawRoundRect(new RectF(44.0f, 36.0f, 96.0f, 64.0f), 14.0f, 14.0f, paint5);
                        }
                    }
                }
            }
        }
        canvas2.restore();
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}
