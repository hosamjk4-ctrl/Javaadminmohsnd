package com.Admin.corsewasky;

import android.app.Activity;
import android.net.Uri;
import defpackage.g;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

class y0 implements Runnable {
    final /* synthetic */ z0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Activity d;

    y0(z0 z0Var, String str, String str2, Activity activity) {
        this.a = z0Var;
        this.b = str;
        this.c = str2;
        this.d = activity;
    }

    public void run() {
        String str = "UTF-8";
        "تعذر الاتصال بالسيرفر";
        StringBuilder stringBuilder;
        try {
            InputStream inputStream;
            stringBuilder = new StringBuilder("action=set&key=");
            stringBuilder.append(Uri.encode(this.b));
            stringBuilder.append("&state=");
            stringBuilder.append(this.c);
            String stringBuilder2 = stringBuilder.toString();
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://mohand2026.atwebpages.com/quran_ctrl.php").openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(stringBuilder2.getBytes(str));
            outputStream.flush();
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 400) {
                inputStream = httpURLConnection.getInputStream();
            } else {
                inputStream = httpURLConnection.getErrorStream();
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, str));
            StringBuilder stringBuilder3 = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuilder3.append(readLine);
            }
            bufferedReader.close();
            JSONObject jSONObject = new JSONObject(stringBuilder3.toString());
            Activity activity;
            if ("success".equals(jSONObject.optString("status")) && this.c.equals(jSONObject.optString("state"))) {
                if (this.c.equals("0")) {
                    str = "t8jDDeDyjcL0uo3lno/h03SeiuD/jc70uozV";
                } else {
                    str = "t8jDDeDyjcL0uo3lno/h03SeiuDhjOz1gozQ";
                }
                str = str;
                activity = this.d;
                activity.runOnUiThread(new x0(this, activity, str));
            }
            stringBuilder3 = new StringBuilder("❌ السيرفر رفض: ");
            stringBuilder3.append(jSONObject.optString("msg", String.valueOf(responseCode)));
            str = stringBuilder3.toString();
            activity = this.d;
            activity.runOnUiThread(new x0(this, activity, str));
        } catch (Exception e) {
            stringBuilder = new StringBuilder("❌ خطأ: ");
            stringBuilder.append(e.getClass().getSimpleName());
            str = stringBuilder.toString();
        }
    }
}
