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
    public byte[] a;
    public Uri b;
    public HashMap c;

    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:? A[SYNTHETIC] */
    @Override // dx1.a
    public final int a(byte[] bArr) throws Throwable {
        BufferedInputStream bufferedInputStream;
        HttpsURLConnection httpsURLConnection;
        Throwable th;
        HttpsURLConnection httpsURLConnection2 = null;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(this.b.toString()).openConnection();
            try {
                httpsURLConnection.setReadTimeout(lib.android.paypal.com.magnessdk.c.h.a.HTTP_READ_TIMEOUT.a());
                httpsURLConnection.setConnectTimeout(lib.android.paypal.com.magnessdk.c.h.a.HTTP_CONNECT_TIMEOUT.a());
                httpsURLConnection.setRequestMethod(lib.android.paypal.com.magnessdk.c.h.b.GET.toString());
                for (Map.Entry entry : this.c.entrySet()) {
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
                            int i = bufferedInputStream.read(bArr2);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i);
                        }
                        this.a = byteArrayOutputStream.toByteArray();
                        bufferedInputStream2 = bufferedInputStream;
                    } catch (Exception e) {
                        e = e;
                        httpsURLConnection2 = httpsURLConnection;
                        try {
                            lib.android.paypal.com.magnessdk.log.a.a(c.class, e);
                            int iA = lib.android.paypal.com.magnessdk.c.h.EnumC0121c.HTTP_STATUS_FAILED.a();
                            lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            return iA;
                        } catch (Throwable th2) {
                            th = th2;
                            httpsURLConnection = httpsURLConnection2;
                            th = th;
                            lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                            if (httpsURLConnection == null) {
                                throw th;
                            }
                            httpsURLConnection.disconnect();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                        if (httpsURLConnection == null) {
                            throw th;
                        }
                        httpsURLConnection.disconnect();
                        throw th;
                    }
                } else {
                    this.a = new byte[0];
                }
                lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream2);
                httpsURLConnection.disconnect();
                return responseCode;
            } catch (Exception e2) {
                e = e2;
                bufferedInputStream = null;
                httpsURLConnection2 = httpsURLConnection;
                lib.android.paypal.com.magnessdk.log.a.a(c.class, e);
                int iA2 = lib.android.paypal.com.magnessdk.c.h.EnumC0121c.HTTP_STATUS_FAILED.a();
                lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                return iA2;
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
                httpsURLConnection2 = httpsURLConnection;
                httpsURLConnection = httpsURLConnection2;
                th = th;
                lib.android.paypal.com.magnessdk.h.f(c.class, bufferedInputStream);
                if (httpsURLConnection == null) {
                    throw th;
                }
                httpsURLConnection.disconnect();
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            httpsURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
        }
    }

    @Override // dx1.a
    public final void b(HashMap map) {
        this.c = map;
    }

    @Override // dx1.a
    public final void c(Uri uri) {
        this.b = uri;
    }

    @Override // dx1.a
    public final byte[] d() {
        return this.a;
    }
}
