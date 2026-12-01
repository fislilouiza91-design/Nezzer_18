package dx1;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f51781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Uri f51782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f51783c;

    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:? A[SYNTHETIC] */
    @Override // dx1.a
    public final int a(byte[] bArr) throws Throwable {
        BufferedInputStream bufferedInputStream;
        HttpsURLConnection httpsURLConnection;
        Throwable th2;
        HttpsURLConnection httpsURLConnection2 = null;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(this.f51782b.toString()).openConnection();
            try {
                httpsURLConnection.setReadTimeout(lib.android.paypal.com.magnessdk.c.h.a.HTTP_READ_TIMEOUT.a());
                httpsURLConnection.setConnectTimeout(lib.android.paypal.com.magnessdk.c.h.a.HTTP_CONNECT_TIMEOUT.a());
                httpsURLConnection.setRequestMethod(lib.android.paypal.com.magnessdk.c.h.b.GET.toString());
                for (Map.Entry entry : this.f51783c.entrySet()) {
                    httpsURLConnection.setRequestProperty(entry.getKey().toString(), entry.getValue().toString());
                }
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
                        this.f51781a = byteArrayOutputStream.toByteArray();
                        bufferedInputStream2 = bufferedInputStream;
                    } catch (Exception e12) {
                        e = e12;
                        httpsURLConnection2 = httpsURLConnection;
                        try {
                            lib.android.paypal.com.magnessdk.log.a.a(c.class, e);
                            int iA = lib.android.paypal.com.magnessdk.c.h.EnumC0744c.HTTP_STATUS_FAILED.a();
                            lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            return iA;
                        } catch (Throwable th3) {
                            th = th3;
                            httpsURLConnection = httpsURLConnection2;
                            th2 = th;
                            lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                            if (httpsURLConnection == null) {
                                throw th2;
                            }
                            httpsURLConnection.disconnect();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                        if (httpsURLConnection == null) {
                            throw th2;
                        }
                        httpsURLConnection.disconnect();
                        throw th2;
                    }
                } else {
                    this.f51781a = new byte[0];
                }
                lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream2);
                httpsURLConnection.disconnect();
                return responseCode;
            } catch (Exception e13) {
                e = e13;
                bufferedInputStream = null;
                httpsURLConnection2 = httpsURLConnection;
                lib.android.paypal.com.magnessdk.log.a.a(c.class, e);
                int iA2 = lib.android.paypal.com.magnessdk.c.h.EnumC0744c.HTTP_STATUS_FAILED.a();
                lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                return iA2;
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                httpsURLConnection2 = httpsURLConnection;
                httpsURLConnection = httpsURLConnection2;
                th2 = th;
                lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                if (httpsURLConnection == null) {
                    throw th2;
                }
                httpsURLConnection.disconnect();
                throw th2;
            }
        } catch (Exception e14) {
            e = e14;
            httpsURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            bufferedInputStream = null;
        }
    }

    @Override // dx1.a
    public final void b(HashMap map) {
        this.f51783c = map;
    }

    @Override // dx1.a
    public final void c(Uri uri) {
        this.f51782b = uri;
    }

    @Override // dx1.a
    public final byte[] d() {
        return this.f51781a;
    }
}
