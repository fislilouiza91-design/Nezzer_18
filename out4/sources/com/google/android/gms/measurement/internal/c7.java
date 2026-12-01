package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;
import com.google.firebase.messaging.Constants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.accs.ErrorCode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@WorkerThread
public final class c7 implements Runnable {
    public final URL a;
    public final /* synthetic */ d7 b;
    public final zq1.b c;

    public c7(d7 d7Var, String str, URL url, zq1.b bVar) {
        this.b = d7Var;
        com.google.android.gms.common.internal.g.e(str);
        this.a = url;
        this.c = bVar;
    }

    public final void a(final int i, final IOException iOException, final byte[] bArr, final Map map) {
        v4 v4Var = this.b.a.j;
        x4.k(v4Var);
        v4Var.o(new Runnable() { // from class: com.google.android.gms.measurement.internal.b7
            /* JADX WARN: Code duplicated, block: B:10:0x0029  */
            @Override // java.lang.Runnable
            public final void run() {
                byte[] bArr2;
                x4 x4Var = (x4) this.a.c.a;
                s9 s9Var = x4Var.l;
                int i2 = i;
                IOException iOException2 = iOException;
                p3 p3Var = x4Var.i;
                if (i2 == 200 || i2 == 204) {
                    if (iOException2 == null) {
                        d4 d4Var = x4Var.h;
                        x4.i(d4Var);
                        d4Var.r.a(true);
                        bArr2 = bArr;
                        if (bArr2 != null || bArr2.length == 0) {
                            x4.k(p3Var);
                            p3Var.m.a("Deferred Deep Link response empty.");
                            return;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(new String(bArr2));
                            String strOptString = jSONObject.optString("deeplink", "");
                            String strOptString2 = jSONObject.optString("gclid", "");
                            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                            if (TextUtils.isEmpty(strOptString)) {
                                x4.k(p3Var);
                                p3Var.m.a("Deferred Deep Link is empty.");
                                return;
                            }
                            x4.i(s9Var);
                            x4 x4Var2 = s9Var.a;
                            if (!TextUtils.isEmpty(strOptString)) {
                                Context context = x4Var2.a;
                                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(strOptString)), 0);
                                if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("gclid", strOptString2);
                                    bundle.putString("_cis", "ddp");
                                    x4Var.p.n(bundle, "auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN);
                                    if (TextUtils.isEmpty(strOptString)) {
                                        return;
                                    }
                                    try {
                                        SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                        editorEdit.putString("deeplink", strOptString);
                                        editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                                        if (editorEdit.commit()) {
                                            context.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                            return;
                                        }
                                        return;
                                    } catch (RuntimeException e) {
                                        p3 p3Var2 = x4Var2.i;
                                        x4.k(p3Var2);
                                        p3Var2.f.b(e, "Failed to persist Deferred Deep Link. exception");
                                        return;
                                    }
                                }
                            }
                            x4.k(p3Var);
                            p3Var.i.c(strOptString2, strOptString, "Deferred Deep Link validation failed. gclid, deep link");
                            return;
                        } catch (JSONException e2) {
                            x4.k(p3Var);
                            p3Var.f.b(e2, "Failed to parse the Deferred Deep Link response. exception");
                            return;
                        }
                    }
                } else if (i2 == 304) {
                    i2 = ErrorCode.DM_PACKAGENAME_INVALID;
                    if (iOException2 == null) {
                        d4 d4Var2 = x4Var.h;
                        x4.i(d4Var2);
                        d4Var2.r.a(true);
                        bArr2 = bArr;
                        if (bArr2 != null) {
                        }
                        x4.k(p3Var);
                        p3Var.m.a("Deferred Deep Link response empty.");
                        return;
                    }
                }
                x4.k(p3Var);
                p3Var.i.c(Integer.valueOf(i2), iOException2, "Network Request for Deferred Deep Link failed. response, exception");
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.measurement.internal.c7] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        ?? r4;
        IOException e;
        ?? r5;
        int responseCode;
        InputStream inputStream;
        d7 d7Var = this.b;
        x4 x4Var = d7Var.a;
        x4 x4Var2 = d7Var.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.k();
        try {
            URLConnection uRLConnectionOpenConnection = this.a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            x4Var2.getClass();
            r4 = 60000;
            r5 = 60000;
            httpURLConnection.setConnectTimeout(DefaultWebSocketClient.DEFAULT_CONNECTION_TIMEOUT);
            x4Var2.getClass();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        a(responseCode, null, byteArray, headerFields);
                                        return;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        a(responseCode, e, null, r5);
                    } catch (Throwable th4) {
                        th = th4;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        a(responseCode, null, null, r4);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    r5 = 0;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    a(responseCode, e, null, r5);
                } catch (Throwable th5) {
                    th = th5;
                    r4 = 0;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    a(responseCode, null, null, r4);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                r5 = 0;
                responseCode = 0;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                a(responseCode, e, null, r5);
            } catch (Throwable th6) {
                th = th6;
                r4 = 0;
                responseCode = 0;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                a(responseCode, null, null, r4);
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            httpURLConnection = null;
            r5 = 0;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            r4 = 0;
        }
    }
}
