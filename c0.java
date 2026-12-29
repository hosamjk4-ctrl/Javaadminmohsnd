/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Canvas
 *  android.graphics.ColorFilter
 *  android.graphics.Paint
 *  android.graphics.Paint$Cap
 *  android.graphics.Paint$Join
 *  android.graphics.Paint$Style
 *  android.graphics.Path
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.drawable.Drawable
 */
package com.Admin.corsewasky;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.Admin.corsewasky.AdminqActivity;

class c0
extends Drawable {
    final int a;
    final int b;
    final /* synthetic */ AdminqActivity c;

    c0(AdminqActivity adminqActivity, int n2, int n3) {
        this.c = adminqActivity;
        this.a = n2;
        this.b = n3;
    }

    public void draw(Canvas canvas) {
        Canvas canvas2;
        block34 : {
            canvas2 = canvas;
            Rect rect = this.getBounds();
            canvas2.save();
            canvas2.translate((float)rect.left, (float)rect.top);
            canvas2.scale((float)rect.width() / 100.0f, (float)rect.height() / 100.0f);
            Paint paint = new Paint(1);
            paint.setColor(this.b);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(10.0f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            Paint paint2 = new Paint(1);
            paint2.setColor(this.b);
            Paint paint3 = new Paint(paint);
            paint3.setColor(-1);
            Path path = new Path();
            int n2 = this.a;
            if (n2 == 0) {
                canvas2.drawCircle(50.0f, 30.0f, 17.0f, paint2);
                canvas2.drawCircle(18.0f, 40.0f, 11.0f, paint2);
                canvas2.drawCircle(82.0f, 40.0f, 11.0f, paint2);
                canvas2.drawRoundRect(new RectF(26.0f, 52.0f, 74.0f, 88.0f), 22.0f, 22.0f, paint2);
                canvas2.drawRoundRect(new RectF(2.0f, 56.0f, 24.0f, 82.0f), 10.0f, 10.0f, paint2);
                canvas2.drawRoundRect(new RectF(76.0f, 56.0f, 98.0f, 82.0f), 10.0f, 10.0f, paint2);
            } else if (n2 == 1) {
                paint.setStrokeWidth(17.0f);
                path.moveTo(12.0f, 52.0f);
                path.lineTo(40.0f, 80.0f);
                path.lineTo(90.0f, 20.0f);
                canvas2.drawPath(path, paint);
            } else if (n2 == 2) {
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
            } else if (n2 == 3) {
                canvas2.drawArc(new RectF(10.0f, 10.0f, 90.0f, 90.0f), 200.0f, 320.0f, false, paint);
                path.moveTo(50.0f, 28.0f);
                path.lineTo(50.0f, 52.0f);
                path.lineTo(68.0f, 62.0f);
                canvas2.drawPath(path, paint);
            } else if (n2 == 4) {
                paint.setStrokeWidth(12.0f);
                canvas2.drawCircle(50.0f, 50.0f, 40.0f, paint);
                canvas2.drawLine(22.0f, 22.0f, 78.0f, 78.0f, paint);
            } else if (n2 == 5) {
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
            } else if (n2 == 6) {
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
            } else if (n2 == 7) {
                canvas2.drawCircle(50.0f, 50.0f, 46.0f, paint2);
                paint3.setStrokeWidth(13.0f);
                canvas2.drawLine(26.0f, 50.0f, 74.0f, 50.0f, paint3);
            } else if (n2 == 8) {
                path.moveTo(50.0f, 4.0f);
                path.lineTo(90.0f, 20.0f);
                path.cubicTo(90.0f, 62.0f, 74.0f, 84.0f, 50.0f, 96.0f);
                path.cubicTo(26.0f, 84.0f, 10.0f, 62.0f, 10.0f, 20.0f);
                path.close();
                canvas2.drawPath(path, paint2);
                Path path3 = new Path();
                path3.moveTo(29.0f, 48.0f);
                path3.lineTo(45.0f, 64.0f);
                path3.lineTo(72.0f, 34.0f);
                canvas2.drawPath(path3, paint3);
            } else if (n2 == 9) {
                paint.setStrokeWidth(18.0f);
                canvas2.drawLine(18.0f, 18.0f, 82.0f, 82.0f, paint);
                canvas2 = canvas;
                canvas2.drawLine(82.0f, 18.0f, 18.0f, 82.0f, paint);
            } else if (n2 == 10) {
                canvas2.drawCircle(42.0f, 42.0f, 28.0f, paint);
                paint.setStrokeWidth(14.0f);
                canvas2.drawLine(63.0f, 63.0f, 88.0f, 88.0f, paint);
            } else if (n2 == 11) {
                path.moveTo(6.0f, 30.0f);
                path.lineTo(30.0f, 52.0f);
                path.lineTo(50.0f, 14.0f);
                path.lineTo(70.0f, 52.0f);
                path.lineTo(94.0f, 30.0f);
                path.lineTo(82.0f, 74.0f);
                path.lineTo(18.0f, 74.0f);
                path.close();
                canvas2.drawPath(path, paint2);
                canvas2.drawRect(18.0f, 80.0f, 82.0f, 90.0f, paint2);
                canvas2.drawCircle(6.0f, 26.0f, 6.0f, paint2);
                canvas2.drawCircle(50.0f, 10.0f, 6.0f, paint2);
                canvas2.drawCircle(94.0f, 26.0f, 6.0f, paint2);
            } else if (n2 == 12) {
                path.moveTo(20.0f, 6.0f);
                path.lineTo(62.0f, 6.0f);
                path.lineTo(84.0f, 28.0f);
                path.lineTo(84.0f, 94.0f);
                path.lineTo(20.0f, 94.0f);
                path.close();
                canvas2.drawPath(path, paint2);
                paint3.setStrokeWidth(7.0f);
                canvas2.drawLine(34.0f, 42.0f, 68.0f, 42.0f, paint3);
                canvas2 = canvas;
                canvas2.drawLine(34.0f, 58.0f, 68.0f, 58.0f, paint3);
                canvas2.drawLine(34.0f, 74.0f, 58.0f, 74.0f, paint3);
            } else if (n2 == 13) {
                canvas2.drawCircle(50.0f, 50.0f, 46.0f, paint2);
                paint3.setStrokeWidth(12.0f);
                canvas2.drawLine(50.0f, 46.0f, 50.0f, 74.0f, paint3);
                canvas2.drawPoint(50.0f, 26.0f, paint3);
            } else {
                if (n2 == 14) {
                    paint.setStrokeWidth(8.0f);
                    canvas2.drawRoundRect(new RectF(10.0f, 18.0f, 90.0f, 90.0f), 10.0f, 10.0f, paint);
                    canvas2.drawRect(10.0f, 18.0f, 90.0f, 36.0f, paint2);
                    canvas.drawLine(30.0f, 8.0f, 30.0f, 24.0f, paint);
                    canvas.drawLine(70.0f, 8.0f, 70.0f, 24.0f, paint);
                    int n3 = 52;
                    block0 : do {
                        if (n3 > 74) {
                            canvas2 = canvas;
                            break block34;
                        }
                        int n4 = 28;
                        do {
                            if (n4 > 72) {
                                n3 += 22;
                                continue block0;
                            }
                            canvas.drawRect((float)(n4 - 6), (float)(n3 - 6), (float)(n4 + 6), (float)(n3 + 6), paint2);
                            n4 += 22;
                        } while (true);
                        break;
                    } while (true);
                }
                if (n2 == 15) {
                    canvas2.rotate(-45.0f, 50.0f, 50.0f);
                    canvas2.drawRoundRect(new RectF(4.0f, 36.0f, 56.0f, 64.0f), 14.0f, 14.0f, paint);
                    canvas2.drawRoundRect(new RectF(44.0f, 36.0f, 96.0f, 64.0f), 14.0f, 14.0f, paint);
                }
            }
        }
        canvas2.restore();
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int n2) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}

