package com.Admin.corsewasky;

import android.app.Activity;
import android.net.Uri;
import android.webkit.ValueCallback;
import defpackage.g;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

class h0 implements Runnable {
    final /* synthetic */ o0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Activity d;
    private final /* synthetic */ ValueCallback e;

    h0(o0 o0Var, String str, String str2, Activity activity, ValueCallback valueCallback) {
        this.a = o0Var;
        this.b = str;
        this.c = str2;
        this.d = activity;
        this.e = valueCallback;
    }

    public void run() {
        String str;
        JSONObject jSONObject;
        Activity activity;
        String str2 = "UTF-8";
        String a = "تعذر الاتصال بالسيرفر";
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://mohand2026.atwebpages.com/trash.php").openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            StringBuilder stringBuilder = new StringBuilder(String.valueOf(this.b));
            stringBuilder.append("&key=");
            stringBuilder.append(Uri.encode(this.c));
            outputStream.write(stringBuilder.toString().getBytes(str2));
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), str2));
                StringBuilder stringBuilder2 = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    stringBuilder2.append(readLine);
                }
                bufferedReader.close();
                JSONObject jSONObject2 = new JSONObject(stringBuilder2.toString());
                if ("success".equals(jSONObject2.optString("status"))) {
                    str = a;
                    jSONObject = jSONObject2;
                    activity = this.d;
                    activity.runOnUiThread(new g0(this, jSONObject, activity, str, this.e));
                }
            } else if (responseCode == 404) {
                a = "ملف trash.php مش مرفوع على الاستضافة";
            } else if (responseCode == 403) {
                a = "كلمة السر غلط";
            }
        } catch (Exception unused) {
        }
        str = a;
        jSONObject = null;
        activity = this.d;
        activity.runOnUiThread(new g0(this, jSONObject, activity, str, this.e));
    }
}
