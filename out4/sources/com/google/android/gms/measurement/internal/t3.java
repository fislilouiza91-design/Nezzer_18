package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@WorkerThread
public final class t3 implements Runnable {
    public final URL a;
    public final byte[] b;
    public final r3 c;
    public final String d;
    public final Map e;
    public final /* synthetic */ u3 f;

    public t3(u3 u3Var, String str, URL url, byte[] bArr, Map map, r3 r3Var) {
        this.f = u3Var;
        com.google.android.gms.common.internal.g.e(str);
        this.a = url;
        this.b = bArr;
        this.c = r3Var;
        this.d = str;
        this.e = map;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:88:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0101: MOVE (r11 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:258), block:B:53:0x00ff */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0104: MOVE (r12 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:261), block:B:54:0x0103 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Map map;
        IOException iOException;
        Map map2;
        int i;
        int responseCode;
        Map map3;
        Map map4;
        InputStream inputStream;
        String str = this.d;
        u3 u3Var = this.f;
        x4 x4Var = u3Var.a;
        x4 x4Var2 = u3Var.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.k();
        OutputStream outputStream = null;
        try {
            URLConnection uRLConnectionOpenConnection = this.a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            x4Var2.getClass();
            httpURLConnection.setConnectTimeout(DefaultWebSocketClient.DEFAULT_CONNECTION_TIMEOUT);
            x4Var2.getClass();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map map5 = this.e;
                if (map5 != null) {
                    for (Map.Entry entry : map5.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                byte[] bArr = this.b;
                if (bArr != null) {
                    o9 o9Var = u3Var.b.g;
                    m9.I(o9Var);
                    byte[] bArrL = o9Var.L(bArr);
                    p3 p3Var = x4Var2.i;
                    x4.k(p3Var);
                    n3 n3Var = p3Var.n;
                    int length = bArrL.length;
                    n3Var.b(Integer.valueOf(length), "Uploading data. size");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    httpURLConnection.connect();
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    try {
                        outputStream2.write(bArrL);
                        outputStream2.close();
                    } catch (IOException e) {
                        iOException = e;
                        map2 = null;
                        outputStream = outputStream2;
                        responseCode = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e2) {
                                p3 p3Var2 = x4Var2.i;
                                x4.k(p3Var2);
                                p3Var2.f.c(p3.n(str), e2, "Error closing HTTP compressed POST connection output stream. appId");
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        v4 v4Var2 = x4Var2.j;
                        x4.k(v4Var2);
                        v4Var2.o(new s3(this.d, this.c, responseCode, iOException, null, map2));
                    } catch (Throwable th2) {
                        th = th2;
                        map = null;
                        outputStream = outputStream2;
                        i = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e3) {
                                p3 p3Var3 = x4Var2.i;
                                x4.k(p3Var3);
                                p3Var3.f.c(p3.n(str), e3, "Error closing HTTP compressed POST connection output stream. appId");
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        v4 v4Var3 = x4Var2.j;
                        x4.k(v4Var3);
                        v4Var3.o(new s3(this.d, this.c, i, null, null, map));
                        throw th;
                    }
                }
                responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr2 = new byte[1024];
                                while (true) {
                                    int i2 = inputStream.read(bArr2);
                                    if (i2 <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        v4 v4Var4 = x4Var2.j;
                                        x4.k(v4Var4);
                                        v4Var4.o(new s3(this.d, this.c, responseCode, null, byteArray, headerFields));
                                        return;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i2);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        map2 = map4;
                        iOException = e;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        v4 v4Var5 = x4Var2.j;
                        x4.k(v4Var5);
                        v4Var5.o(new s3(this.d, this.c, responseCode, iOException, null, map2));
                    } catch (Throwable th5) {
                        th = th5;
                        i = responseCode;
                        map = map3;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        v4 v4Var6 = x4Var2.j;
                        x4.k(v4Var6);
                        v4Var6.o(new s3(this.d, this.c, i, null, null, map));
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    map2 = null;
                    iOException = e;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    v4 v4Var7 = x4Var2.j;
                    x4.k(v4Var7);
                    v4Var7.o(new s3(this.d, this.c, responseCode, iOException, null, map2));
                } catch (Throwable th6) {
                    th = th6;
                    map = null;
                    i = responseCode;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    v4 v4Var8 = x4Var2.j;
                    x4.k(v4Var8);
                    v4Var8.o(new s3(this.d, this.c, i, null, null, map));
                    throw th;
                }
            } catch (IOException e6) {
                iOException = e6;
                map2 = null;
            } catch (Throwable th7) {
                th = th7;
                map = null;
            }
        } catch (IOException e7) {
            iOException = e7;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            map = null;
        }
    }
}
