package com.alibaba.analytics.core.logbuilder;

import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import org.json.JSONObject;
import ph.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        g gVar = g.f8974c;
        String strA = l.a(fh.c.E.f13359b, "time_adjust_host");
        if (TextUtils.isEmpty(strA)) {
            strA = "acs.m.taobao.com";
        }
        String strB = i.b("https://", strA, "/gw/mtop.common.getTimestamp/*");
        int i10 = ph.d.f15320a;
        ph.d.a aVar = new ph.d.a();
        DataInputStream dataInputStream = null;
        aVar.f15321a = null;
        if (!TextUtils.isEmpty(strB)) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strB).openConnection();
                if (httpURLConnection != null) {
                    httpURLConnection.setDoInput(true);
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(60000);
                        httpURLConnection.setRequestProperty("Connection", "close");
                        httpURLConnection.setInstanceFollowRedirects(true);
                        System.currentTimeMillis();
                        try {
                            httpURLConnection.connect();
                            try {
                                httpURLConnection.getResponseCode();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                            System.currentTimeMillis();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                try {
                                    DataInputStream dataInputStream2 = new DataInputStream(httpURLConnection.getInputStream());
                                    int i11 = 2048;
                                    try {
                                        byte[] bArr = new byte[2048];
                                        while (true) {
                                            int i12 = dataInputStream2.read(bArr, 0, i11);
                                            if (i12 != -1) {
                                                byteArrayOutputStream.write(bArr, 0, i12);
                                                i11 = 2048;
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e11) {
                                                    e11.printStackTrace();
                                                }
                                            }
                                        }
                                        dataInputStream2.close();
                                        if (byteArrayOutputStream.size() > 0) {
                                            aVar.f15321a = byteArrayOutputStream.toByteArray();
                                        }
                                    } catch (IOException e12) {
                                        e = e12;
                                        dataInputStream = dataInputStream2;
                                        e.printStackTrace();
                                        if (dataInputStream != null) {
                                            try {
                                                dataInputStream.close();
                                            } catch (Exception e13) {
                                                e13.printStackTrace();
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        dataInputStream = dataInputStream2;
                                        if (dataInputStream == null) {
                                            throw th2;
                                        }
                                        try {
                                            dataInputStream.close();
                                            throw th2;
                                        } catch (Exception e14) {
                                            e14.printStackTrace();
                                            throw th2;
                                        }
                                    }
                                } catch (IOException e15) {
                                    e = e15;
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                        } catch (Exception e16) {
                            e16.printStackTrace();
                            System.currentTimeMillis();
                        }
                    } catch (ProtocolException e17) {
                        e17.printStackTrace();
                    }
                }
            } catch (MalformedURLException e18) {
                e18.printStackTrace();
            } catch (IOException e19) {
                e19.printStackTrace();
            }
        }
        ph.e.f("TimeStampAdjustMgr", "url", strB, "response", aVar);
        if (aVar.f15321a != null) {
            try {
                byte[] bArr2 = aVar.f15321a;
                JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr2, 0, bArr2.length)).optJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("t");
                    if (TextUtils.isEmpty(strOptString)) {
                        return;
                    }
                    try {
                        long j10 = Long.parseLong(strOptString);
                        long j11 = j10 - jCurrentTimeMillis;
                        if (j11 > 180000 || jCurrentTimeMillis - j10 > 180000) {
                            gVar.f8975a = j11;
                            gVar.f8976b = true;
                        }
                        ph.e.f("TimeStampAdjustMgr", "t", strOptString, "now", Long.valueOf(jCurrentTimeMillis), "diff", Long.valueOf(gVar.f8975a), "flag", Boolean.valueOf(gVar.f8976b));
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
    }
}
