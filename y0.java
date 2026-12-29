/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.net.Uri
 *  java.io.BufferedReader
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  org.json.JSONObject
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.net.Uri;
import com.Admin.corsewasky.x0;
import com.Admin.corsewasky.z0;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import org.json.JSONObject;

class y0
implements Runnable {
    final /* synthetic */ z0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Activity d;

    y0(z0 z02, String string, String string2, Activity activity) {
        this.a = z02;
        this.b = string;
        this.c = string2;
        this.d = activity;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        String string;
        block6 : {
            g.a("jf6elODljPcN4PKNwvWfjf6emODyjcIN4P2M4fS8jeefp+Dkjcf1iQ==");
            try {
                StringBuilder stringBuilder = new StringBuilder(g.a("NDcyRFc7aTVITHM/I1QF"));
                stringBuilder.append(Uri.encode((String)this.b));
                stringBuilder.append(g.a("cycyTEwwaQ=="));
                stringBuilder.append(this.c);
                String string2 = stringBuilder.toString();
                HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(g.a("PSAyXQJ6eytCUDQ6Ih8IZ2JoTEwiMSRdWTIxNQNbOjlpXE0nNShyWyEmKgNIPSQ=")).openConnection();
                httpURLConnection.setRequestMethod(g.a("BRsVeQ=="));
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(string2.getBytes(g.a("AAAAAAA=")));
                outputStream.flush();
                outputStream.close();
                int n2 = httpURLConnection.getResponseCode();
                InputStream inputStream = n2 < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(inputStream, g.a("AAAAAAA=")));
                StringBuilder stringBuilder2 = new StringBuilder();
                do {
                    String string3;
                    if ((string3 = bufferedReader.readLine()) == null) {
                        bufferedReader.close();
                        JSONObject jSONObject = new JSONObject(stringBuilder2.toString());
                        if (g.a("JiElTl0mJw==").equals((Object)jSONObject.optString(g.a("JiAnWU0m"))) && this.c.equals((Object)jSONObject.optString(g.a("JiAnWV0=")))) {
                            String string4 = this.c.equals((Object)g.a("ZQ==")) ? "t8jDDeDyjcL0uo3lno/h03SeiuD/jc70uozV" : "t8jDDeDyjcL0uo3lno/h03SeiuDhjOz1gozQ";
                            string = g.a(string4);
                        } else {
                            StringBuilder stringBuilder3 = new StringBuilder(g.a("t8nKDeDyjcL1i4zenpzh1Iz3DeDkjcf1jm90"));
                            stringBuilder3.append(jSONObject.optString(g.a("OCch"), String.valueOf((int)n2)));
                            string = stringBuilder3.toString();
                        }
                        break block6;
                    }
                    stringBuilder2.append(string3);
                } while (true);
            }
            catch (Exception exception) {}
            StringBuilder stringBuilder = new StringBuilder(g.a("t8nKDeD7jPH1m290"));
            stringBuilder.append(exception.getClass().getSimpleName());
            string = stringBuilder.toString();
        }
        Activity activity = this.d;
        activity.runOnUiThread((Runnable)new x0(this, activity, string));
    }
}

