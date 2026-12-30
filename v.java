package com.Admin.corsewasky;

import android.app.Activity;
import android.net.Uri;
import defpackage.g;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

class v implements Runnable {
    final /* synthetic */ w a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Activity d;
    private final /* synthetic */ Runnable e;

    v(w wVar, String str, String str2, Activity activity, Runnable runnable) {
        this.a = wVar;
        this.b = str;
        this.c = str2;
        this.d = activity;
        this.e = runnable;
    }

    public void run() {
        String str;
        Activity activity;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://mohand2026.atwebpages.com/app.php").openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            StringBuilder stringBuilder = new StringBuilder(String.valueOf(this.b));
            stringBuilder.append("&key=");
            stringBuilder.append(Uri.encode(this.c));
            outputStream.write(stringBuilder.toString().getBytes("UTF-8"));
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                str = "jf6fqBiN/J+r4PmM4fWV";
            } else if (responseCode == 403) {
                str = "jNGfrOD/jOH1lXWM4fS8jfeeguHQjcAN4O+NwvWP";
            } else {
                StringBuilder stringBuilder2 = new StringBuilder("فشل: ");
                stringBuilder2.append(responseCode);
                str = stringBuilder2.toString();
                activity = this.d;
                activity.runOnUiThread(new u(this, activity, str, this.e));
            }
            str = str;
        } catch (Exception unused) {
            str = "تعذر الاتصال بالسيرفر";
        }
        activity = this.d;
        activity.runOnUiThread(new u(this, activity, str, this.e));
    }
}
