package dx1;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f51785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f51786c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f51784a = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f51787d = new HashMap();

    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    @Override // dx1.a
    public final int a(byte[] bArr) throws Throwable {
        OutputStream outputStream;
        BufferedInputStream bufferedInputStream;
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2 = null;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(this.f51786c.toString()).openConnection();
            try {
                httpsURLConnection.setReadTimeout(lib.android.paypal.com.magnessdk.c.h.a.HTTP_READ_TIMEOUT.a());
                httpsURLConnection.setConnectTimeout(lib.android.paypal.com.magnessdk.c.h.a.HTTP_CONNECT_TIMEOUT.a());
                httpsURLConnection.setRequestMethod(lib.android.paypal.com.magnessdk.c.h.b.POST.toString());
                httpsURLConnection.setSSLSocketFactory(this.f51784a);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
                for (Map.Entry entry : this.f51787d.entrySet()) {
                    httpsURLConnection.setRequestProperty(entry.getKey().toString(), entry.getValue().toString());
                }
                outputStream = httpsURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    outputStream.flush();
                    int responseCode = httpsURLConnection.getResponseCode();
                    httpsURLConnection.getHeaderField("correlation-id");
                    if (responseCode == 200) {
                        bufferedInputStream = new BufferedInputStream(httpsURLConnection.getInputStream());
                        try {
                            byte[] bArr2 = new byte[lib.android.paypal.com.magnessdk.c.h.a.READ_BYTE.a()];
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            while (true) {
                                int i12 = bufferedInputStream.read(bArr2);
                                if (i12 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i12);
                            }
                            this.f51785b = byteArrayOutputStream.toByteArray();
                            bufferedInputStream2 = bufferedInputStream;
                        } catch (Exception e12) {
                            e = e12;
                            httpsURLConnection2 = httpsURLConnection;
                            try {
                                lib.android.paypal.com.magnessdk.log.a.a(d.class, e);
                                int iA = lib.android.paypal.com.magnessdk.c.h.EnumC0744c.HTTP_STATUS_FAILED.a();
                                lib.android.paypal.com.magnessdk.h.f(d.class, bufferedInputStream);
                                lib.android.paypal.com.magnessdk.h.f(d.class, outputStream);
                                if (httpsURLConnection2 != null) {
                                    httpsURLConnection2.disconnect();
                                }
                                return iA;
                            } catch (Throwable th2) {
                                th = th2;
                                httpsURLConnection = httpsURLConnection2;
                                lib.android.paypal.com.magnessdk.h.f(d.class, bufferedInputStream);
                                lib.android.paypal.com.magnessdk.h.f(d.class, outputStream);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            lib.android.paypal.com.magnessdk.h.f(d.class, bufferedInputStream);
                            lib.android.paypal.com.magnessdk.h.f(d.class, outputStream);
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } else {
                        this.f51785b = new byte[0];
                    }
                    lib.android.paypal.com.magnessdk.h.f(d.class, bufferedInputStream2);
                    lib.android.paypal.com.magnessdk.h.f(d.class, outputStream);
                    httpsURLConnection.disconnect();
                    return responseCode;
                } catch (Exception e13) {
                    e = e13;
                    bufferedInputStream = null;
                    httpsURLConnection2 = httpsURLConnection;
                    lib.android.paypal.com.magnessdk.log.a.a(d.class, e);
                    int iA2 = lib.android.paypal.com.magnessdk.c.h.EnumC0744c.HTTP_STATUS_FAILED.a();
                    lib.android.paypal.com.magnessdk.h.f(d.class, bufferedInputStream);
                    lib.android.paypal.com.magnessdk.h.f(d.class, outputStream);
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    return iA2;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                    httpsURLConnection2 = httpsURLConnection;
                    httpsURLConnection = httpsURLConnection2;
                    lib.android.paypal.com.magnessdk.h.f(d.class, bufferedInputStream);
                    lib.android.paypal.com.magnessdk.h.f(d.class, outputStream);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                outputStream = null;
            } catch (Throwable th5) {
                th = th5;
                outputStream = null;
                bufferedInputStream = null;
            }
        } catch (Exception e15) {
            e = e15;
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable th6) {
            th = th6;
            outputStream = null;
            bufferedInputStream = null;
        }
    }

    @Override // dx1.a
    public final void b(HashMap map) {
        this.f51787d = map;
    }

    @Override // dx1.a
    public final void c(Uri uri) {
        this.f51786c = uri;
    }

    @Override // dx1.a
    public final byte[] d() {
        return this.f51785b;
    }
}
