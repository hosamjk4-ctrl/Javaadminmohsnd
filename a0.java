package com.Admin.corsewasky;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import defpackage.g;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

class a0 implements Runnable {
    final /* synthetic */ b0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String c;
    private final /* synthetic */ SharedPreferences d;
    private final /* synthetic */ Activity e;

    a0(b0 b0Var, String str, String str2, SharedPreferences sharedPreferences, Activity activity) {
        this.a = b0Var;
        this.b = str;
        this.c = str2;
        this.d = sharedPreferences;
        this.e = activity;
    }

    public void run() {
        Object a;
        String str = "token";
        String str2 = "ok";
        String str3 = "UTF-8";
        String str4 = "net";
        str4;
        String str5 = this.b;
        try {
            InputStream inputStream;
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://mohand2026.atwebpages.com/app.php").openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setReadTimeout(20000);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            StringBuilder stringBuilder = new StringBuilder("action=admin_login&key=");
            stringBuilder.append(Uri.encode(this.b));
            outputStream.write(stringBuilder.toString().getBytes(str3));
            outputStream.close();
            if (httpURLConnection.getResponseCode() < 400) {
                inputStream = httpURLConnection.getInputStream();
            } else {
                inputStream = httpURLConnection.getErrorStream();
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, str3));
            StringBuilder stringBuilder2 = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuilder2.append(readLine);
            }
            bufferedReader.close();
            JSONObject jSONObject = new JSONObject(stringBuilder2.toString());
            if ("success".equals(jSONObject.optString("status"))) {
                a = str2;
            } else {
                a = jSONObject.optString("msg", str4);
            }
            if (jSONObject.optString(str).length() > 0) {
                StringBuilder stringBuilder3 = new StringBuilder(String.valueOf(jSONObject.optString(str)));
                stringBuilder3.append("|");
                stringBuilder3.append(this.c);
                str5 = stringBuilder3.toString();
            }
        } catch (Exception unused) {
            a = str4;
        }
        if (str2.equals(a)) {
            this.d.edit().putString("key", str5).commit();
        }
        Activity activity = this.e;
        activity.runOnUiThread(new z(this, activity, a, str5));
    }
}
