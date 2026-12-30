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

class f1 implements Runnable {
    final /* synthetic */ g1 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ LinearLayout d;
    private final /* synthetic */ f0 e;

    f1(g1 g1Var, String str, Activity activity, LinearLayout linearLayout, f0 f0Var) {
        this.a = g1Var;
        this.b = str;
        this.c = activity;
        this.d = linearLayout;
        this.e = f0Var;
    }

    public void run() {
        JSONArray optJSONArray;
        String str = "UTF-8";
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
            if (httpURLConnection.getResponseCode() == 200) {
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
                optJSONArray = new JSONObject(stringBuilder2.toString()).optJSONArray("items");
                this.c.runOnUiThread(new e1(this, this.d, optJSONArray, this.e));
            }
        } catch (Exception unused) {
        }
        optJSONArray = null;
        this.c.runOnUiThread(new e1(this, this.d, optJSONArray, this.e));
    }
}
