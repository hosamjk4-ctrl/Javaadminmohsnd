package com.Admin.corsewasky;

import android.app.Activity;
import android.net.Uri;
import android.widget.LinearLayout;
import defpackage.g;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;

class d implements Runnable {
    final /* synthetic */ e a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ LinearLayout d;
    private final /* synthetic */ f0 e;

    d(e eVar, String str, Activity activity, LinearLayout linearLayout, f0 f0Var) {
        this.a = eVar;
        this.b = str;
        this.c = activity;
        this.d = linearLayout;
        this.e = f0Var;
    }

    public void run() {
        String str = "UTF-8";
        String a = "تعذر تحميل الأنشطة";
        JSONArray jSONArray = null;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://mohand2026.atwebpages.com/app.php").openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            StringBuilder stringBuilder = new StringBuilder("action=activity&key=");
            stringBuilder.append(Uri.encode(this.b));
            outputStream.write(stringBuilder.toString().getBytes(str));
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), str));
                StringBuilder stringBuilder2 = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    stringBuilder2.append(readLine);
                }
                bufferedReader.close();
                jSONArray = new JSONObject(stringBuilder2.toString()).optJSONArray("items");
            } else if (responseCode == 403) {
                a = "مفتاح الأدمن غلط";
            } else if (responseCode == 429) {
                a = "المفتاح اتقفل ساعة بسبب محاولات غلط";
            }
        } catch (Exception unused) {
        }
        this.c.runOnUiThread(new c(this, this.d, jSONArray, this.e, a));
    }
}
