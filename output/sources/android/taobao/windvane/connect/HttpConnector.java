package android.taobao.windvane.connect;

import android.net.Uri;
import android.taobao.windvane.config.EnvEnum;
import android.text.TextUtils;
import android.webkit.CookieManager;
import c1.k;
import c1.n;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.orange.OConstant;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.HttpHost;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class HttpConnector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f765a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<e> f766b = null;

    public class HttpOverFlowException extends Exception {
        public HttpOverFlowException(String str) {
            super(str);
        }
    }

    public class HttpsErrorException extends Exception {
        public HttpsErrorException(String str) {
            super(str);
        }
    }

    public class NetWorkErrorException extends Exception {
        public NetWorkErrorException(String str) {
            super(str);
        }
    }

    public class RedirectException extends Exception {
        public RedirectException(String str) {
            super(str);
        }
    }

    static {
        System.setProperty("http.keepAlive", "false");
    }

    public static void b(HttpURLConnection httpURLConnection, d dVar) {
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("Host", dVar.f793a.getHost());
        httpURLConnection.setRequestProperty("Connection", DataflowMonitorModel.METHOD_NAME_CLOSE);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String string = httpURLConnection.getURL().toString();
        String cookie = TextUtils.isEmpty(string) ? null : CookieManager.getInstance().getCookie(string);
        if (cookie != null) {
            httpURLConnection.setRequestProperty("Cookie", cookie);
        }
        httpURLConnection.setUseCaches(false);
    }

    /* JADX WARN: Code duplicated, block: B:200:0x02ce A[Catch: all -> 0x02e5, TryCatch #26 {all -> 0x02e5, blocks: (B:198:0x02c6, B:200:0x02ce, B:203:0x02ed, B:204:0x02f8, B:267:0x0396, B:269:0x039a, B:270:0x03a0, B:271:0x03a1, B:273:0x03a5, B:274:0x03a8), top: B:317:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x02fd A[Catch: all -> 0x0305, TryCatch #37 {all -> 0x0305, blocks: (B:205:0x02f9, B:207:0x02fd, B:210:0x030c, B:232:0x033e, B:234:0x0342, B:235:0x0349, B:265:0x038c, B:266:0x0395, B:263:0x038a), top: B:326:0x0030, inners: #39 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x033a A[PHI: r8
      0x033a: PHI (r8v8 ??) = (r8v7 ??), (r8v9 ??) binds: [B:256:0x0375, B:230:0x0338] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:234:0x0342 A[Catch: all -> 0x0305, TryCatch #37 {all -> 0x0305, blocks: (B:205:0x02f9, B:207:0x02fd, B:210:0x030c, B:232:0x033e, B:234:0x0342, B:235:0x0349, B:265:0x038c, B:266:0x0395, B:263:0x038a), top: B:326:0x0030, inners: #39 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x034f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x037c  */
    /* JADX WARN: Code duplicated, block: B:269:0x039a A[Catch: all -> 0x02e5, TryCatch #26 {all -> 0x02e5, blocks: (B:198:0x02c6, B:200:0x02ce, B:203:0x02ed, B:204:0x02f8, B:267:0x0396, B:269:0x039a, B:270:0x03a0, B:271:0x03a1, B:273:0x03a5, B:274:0x03a8), top: B:317:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x03a5 A[Catch: all -> 0x02e5, TryCatch #26 {all -> 0x02e5, blocks: (B:198:0x02c6, B:200:0x02ce, B:203:0x02ed, B:204:0x02f8, B:267:0x0396, B:269:0x039a, B:270:0x03a0, B:271:0x03a1, B:273:0x03a5, B:274:0x03a8), top: B:317:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:297:0x0365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x035b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0314 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x03ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0328 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x031e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x038a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0351 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x03b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x03bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:? A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x02ce, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x02e6: MOVE (r4 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]) (LINE:743), block:B:202:0x02e6 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final e a(d dVar) throws Throwable {
        ?? r6;
        ?? r12;
        Throwable th2;
        ?? r13;
        ?? r16;
        Object obj;
        DataInputStream dataInputStream;
        InputStream inputStream;
        String message;
        c<e> cVar;
        c<e> cVar2;
        Throwable cause;
        c<e> cVar3;
        c<e> cVar4;
        c<e> cVar5;
        c<e> cVar6;
        DataInputStream dataInputStream2;
        GZIPInputStream gZIPInputStream;
        y0.a aVar;
        ?? r14 = 1;
        String str = OConstant.HTTP;
        Uri uriB = dVar.b();
        c<e> cVar7 = this.f766b;
        if (cVar7 != null) {
            cVar7.onStart();
        }
        e eVar = new e();
        ?? EqualsIgnoreCase = OConstant.HTTPS.equalsIgnoreCase(uriB.getScheme());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        try {
            try {
                try {
                    URL url = new URL(uriB.toString());
                    String host = url.getHost();
                    if (EqualsIgnoreCase != 0) {
                        n.f();
                        EnvEnum envEnum = y.a.f73551l;
                        HttpHost httpHostA = k.a();
                        if (httpHostA != null) {
                            aVar = new y0.a(httpHostA.getHostName(), httpHostA.getPort());
                        } else {
                            n.a();
                            aVar = null;
                        }
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                        if (aVar != null) {
                            httpsURLConnection.setSSLSocketFactory(aVar);
                        }
                        httpsURLConnection.setHostnameVerifier(new StrictHostnameVerifier());
                        try {
                            httpsURLConnection.setRequestProperty("Connection", "Keep-Alive");
                            EqualsIgnoreCase = httpsURLConnection;
                        } catch (HttpOverFlowException e12) {
                            e = e12;
                            cVar6 = this.f766b;
                            if (cVar6 != null) {
                                cVar6.onError(-2, "connect file is too large");
                            }
                            throw e;
                        } catch (RedirectException e13) {
                            e = e13;
                            cVar5 = this.f766b;
                            if (cVar5 != null) {
                                cVar5.onError(-1, "too many redirect");
                            }
                            throw e;
                        } catch (OutOfMemoryError e14) {
                            e = e14;
                            r14 = 0;
                            EqualsIgnoreCase = httpsURLConnection;
                            dataInputStream = null;
                            inputStream = null;
                            cVar4 = this.f766b;
                            if (cVar4 != null) {
                                cVar4.onError(-5, "out of memory error");
                            }
                            e.printStackTrace();
                            byteArrayOutputStream.reset();
                            if (dataInputStream != null) {
                                try {
                                    dataInputStream.close();
                                } catch (Exception e15) {
                                    e15.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (r14 != 0) {
                                try {
                                    r14.close();
                                } catch (Exception e17) {
                                    e17.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e18) {
                                e18.printStackTrace();
                            }
                            if (EqualsIgnoreCase != 0) {
                                EqualsIgnoreCase.disconnect();
                            }
                            cVar3 = this.f766b;
                            if (cVar3 != null) {
                                cVar3.onFinish(new e(), 0);
                            }
                            return new e();
                        } catch (SSLHandshakeException e19) {
                            e = e19;
                            r14 = 0;
                            EqualsIgnoreCase = httpsURLConnection;
                            dataInputStream = null;
                            inputStream = null;
                            cVar2 = this.f766b;
                            if (cVar2 != null) {
                                cVar2.onError(-3, "ssl handshake exception");
                            }
                            cause = e.getCause();
                            if (cause == null) {
                                try {
                                    throw cause;
                                } catch (Throwable th3) {
                                    throw new HttpsErrorException(th3.getMessage());
                                }
                            }
                            if (dataInputStream != null) {
                                try {
                                    dataInputStream.close();
                                } catch (Exception e22) {
                                    e22.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e23) {
                                    e23.printStackTrace();
                                }
                            }
                            if (r14 != 0) {
                                try {
                                    r14.close();
                                } catch (Exception e24) {
                                    e24.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e25) {
                                e25.printStackTrace();
                            }
                            if (EqualsIgnoreCase != 0) {
                                EqualsIgnoreCase.disconnect();
                            }
                            cVar3 = this.f766b;
                            if (cVar3 != null) {
                                cVar3.onFinish(new e(), 0);
                            }
                            return new e();
                            if (r12 != 0) {
                                try {
                                    r12.close();
                                } catch (Exception e26) {
                                    e26.printStackTrace();
                                }
                            }
                            if (r16 != 0) {
                                try {
                                    r16.close();
                                } catch (Exception e27) {
                                    e27.printStackTrace();
                                }
                            }
                            if (r6 != 0) {
                                try {
                                    r6.close();
                                } catch (Exception e28) {
                                    e28.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e29) {
                                e29.printStackTrace();
                            }
                            if (r13 == 0) {
                                throw th2;
                            }
                            r13.disconnect();
                            throw th2;
                        } catch (Throwable th4) {
                            th = th4;
                            message = th.getMessage();
                            cVar = this.f766b;
                            if (cVar != null) {
                                cVar.onError(-4, "network exception: " + message);
                            }
                            th.printStackTrace();
                            byteArrayOutputStream.reset();
                            throw new NetWorkErrorException(message);
                        }
                    } else {
                        EqualsIgnoreCase = (HttpURLConnection) url.openConnection();
                    }
                    b(EqualsIgnoreCase, dVar);
                    c<e> cVar8 = this.f766b;
                    if (cVar8 != null) {
                        cVar8.onProcess(0);
                    }
                    if ("post".equalsIgnoreCase(dVar.a())) {
                        "post data: ".concat(new String(dVar.f794b));
                        n.a();
                        EqualsIgnoreCase.setDoOutput(true);
                        EqualsIgnoreCase.setDoInput(true);
                        EqualsIgnoreCase.setRequestMethod("POST");
                        EqualsIgnoreCase.connect();
                        OutputStream outputStream = EqualsIgnoreCase.getOutputStream();
                        outputStream.write(dVar.f794b);
                        outputStream.flush();
                        outputStream.close();
                    } else {
                        try {
                            EqualsIgnoreCase.connect();
                        } catch (AssertionError e32) {
                            throw new NetWorkErrorException(e32.getMessage());
                        }
                    }
                    int responseCode = EqualsIgnoreCase.getResponseCode();
                    n.a();
                    if (responseCode >= 300 && responseCode < 400 && responseCode != 304 && dVar.c()) {
                        int i12 = this.f765a;
                        if (i12 > 5) {
                            throw new RedirectException("too many redirect");
                        }
                        this.f765a = i12 + 1;
                        String headerField = EqualsIgnoreCase.getHeaderField(FirebaseAnalytics.Param.LOCATION);
                        if (headerField != null) {
                            if (!headerField.toLowerCase().startsWith(OConstant.HTTP)) {
                                headerField = new URL(OConstant.HTTP, host, headerField).toString();
                            }
                            if (responseCode == 305) {
                                e eVarA = a(new d(headerField));
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception e33) {
                                    e33.printStackTrace();
                                }
                                EqualsIgnoreCase.disconnect();
                                return eVarA;
                            }
                            dVar.d(Uri.parse(headerField));
                            e eVarA2 = a(dVar);
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e34) {
                                e34.printStackTrace();
                            }
                            EqualsIgnoreCase.disconnect();
                            return eVarA2;
                        }
                    }
                    eVar.c(responseCode);
                    int i13 = 1;
                    while (true) {
                        String headerFieldKey = EqualsIgnoreCase.getHeaderFieldKey(i13);
                        if (headerFieldKey == null) {
                            break;
                        }
                        i13++;
                        String headerField2 = EqualsIgnoreCase.getHeaderField(headerFieldKey);
                        eVar.a(headerFieldKey, headerField2);
                        if ("Set-Cookie".equals(headerFieldKey)) {
                            iu1.b.e(uriB.toString(), headerField2);
                        }
                    }
                    if (responseCode < 200 || responseCode >= 300) {
                        r14 = 0;
                        dataInputStream = null;
                        inputStream = null;
                    } else {
                        int contentLength = EqualsIgnoreCase.getContentLength();
                        if (contentLength > 5242880) {
                            throw new HttpOverFlowException("The Content-Length is too large:" + contentLength);
                        }
                        inputStream = EqualsIgnoreCase.getInputStream();
                        try {
                            String contentEncoding = EqualsIgnoreCase.getContentEncoding();
                            if (contentEncoding == null || !"gzip".equals(contentEncoding)) {
                                dataInputStream2 = new DataInputStream(inputStream);
                                gZIPInputStream = null;
                            } else {
                                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
                                try {
                                    gZIPInputStream = gZIPInputStream2;
                                    dataInputStream2 = new DataInputStream(gZIPInputStream2);
                                } catch (HttpOverFlowException e35) {
                                    e = e35;
                                } catch (RedirectException e36) {
                                    e = e36;
                                    cVar5 = this.f766b;
                                    if (cVar5 != null) {
                                        cVar5.onError(-1, "too many redirect");
                                    }
                                    throw e;
                                } catch (OutOfMemoryError e37) {
                                    e = e37;
                                    r14 = gZIPInputStream2;
                                    dataInputStream = null;
                                    cVar4 = this.f766b;
                                    if (cVar4 != null) {
                                        cVar4.onError(-5, "out of memory error");
                                    }
                                    e.printStackTrace();
                                    byteArrayOutputStream.reset();
                                    if (dataInputStream != null) {
                                        dataInputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (r14 != 0) {
                                        r14.close();
                                    }
                                    byteArrayOutputStream.close();
                                    if (EqualsIgnoreCase != 0) {
                                        EqualsIgnoreCase.disconnect();
                                    }
                                    cVar3 = this.f766b;
                                    if (cVar3 != null) {
                                        cVar3.onFinish(new e(), 0);
                                    }
                                    return new e();
                                } catch (SSLHandshakeException e38) {
                                    e = e38;
                                    r14 = gZIPInputStream2;
                                    dataInputStream = null;
                                    cVar2 = this.f766b;
                                    if (cVar2 != null) {
                                        cVar2.onError(-3, "ssl handshake exception");
                                    }
                                    cause = e.getCause();
                                    if (cause == null) {
                                        throw cause;
                                    }
                                    if (dataInputStream != null) {
                                        dataInputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (r14 != 0) {
                                        r14.close();
                                    }
                                    byteArrayOutputStream.close();
                                    if (EqualsIgnoreCase != 0) {
                                        EqualsIgnoreCase.disconnect();
                                    }
                                    cVar3 = this.f766b;
                                    if (cVar3 != null) {
                                        cVar3.onFinish(new e(), 0);
                                    }
                                    return new e();
                                    if (r12 != 0) {
                                        r12.close();
                                    }
                                    if (r16 != 0) {
                                        r16.close();
                                    }
                                    if (r6 != 0) {
                                        r6.close();
                                    }
                                    byteArrayOutputStream.close();
                                    if (r13 == 0) {
                                        throw th2;
                                    }
                                    r13.disconnect();
                                    throw th2;
                                } catch (Throwable th5) {
                                    th = th5;
                                    message = th.getMessage();
                                    cVar = this.f766b;
                                    if (cVar != null) {
                                        cVar.onError(-4, "network exception: " + message);
                                    }
                                    th.printStackTrace();
                                    byteArrayOutputStream.reset();
                                    throw new NetWorkErrorException(message);
                                }
                            }
                            int i14 = 2048;
                            try {
                                byte[] bArr = new byte[2048];
                                int i15 = 0;
                                while (true) {
                                    int i16 = dataInputStream2.read(bArr, 0, i14);
                                    if (i16 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i16);
                                    c<e> cVar9 = this.f766b;
                                    if (cVar9 != null) {
                                        i15 += i16;
                                        if (i15 > contentLength) {
                                            contentLength = i15;
                                        }
                                        cVar9.onProcess((int) ((i15 / contentLength) * 100.0f));
                                        i14 = 2048;
                                    }
                                    cVar6 = this.f766b;
                                    if (cVar6 != null) {
                                        cVar6.onError(-2, "connect file is too large");
                                    }
                                    throw e;
                                }
                                eVar.b(byteArrayOutputStream.toByteArray());
                                inputStream = inputStream;
                                r14 = gZIPInputStream;
                                dataInputStream = dataInputStream2;
                            } catch (HttpOverFlowException e39) {
                                e = e39;
                            } catch (RedirectException e42) {
                                e = e42;
                                cVar5 = this.f766b;
                                if (cVar5 != null) {
                                    cVar5.onError(-1, "too many redirect");
                                }
                                throw e;
                            } catch (OutOfMemoryError e43) {
                                e = e43;
                                inputStream = inputStream;
                                r14 = gZIPInputStream;
                                dataInputStream = dataInputStream2;
                                cVar4 = this.f766b;
                                if (cVar4 != null) {
                                    cVar4.onError(-5, "out of memory error");
                                }
                                e.printStackTrace();
                                byteArrayOutputStream.reset();
                                if (dataInputStream != null) {
                                    dataInputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (r14 != 0) {
                                    r14.close();
                                }
                                byteArrayOutputStream.close();
                                if (EqualsIgnoreCase != 0) {
                                    EqualsIgnoreCase.disconnect();
                                }
                                cVar3 = this.f766b;
                                if (cVar3 != null) {
                                    cVar3.onFinish(new e(), 0);
                                }
                                return new e();
                            } catch (SSLHandshakeException e44) {
                                e = e44;
                                inputStream = inputStream;
                                r14 = gZIPInputStream;
                                dataInputStream = dataInputStream2;
                                cVar2 = this.f766b;
                                if (cVar2 != null) {
                                    cVar2.onError(-3, "ssl handshake exception");
                                }
                                cause = e.getCause();
                                if (cause == null) {
                                    throw cause;
                                }
                                if (dataInputStream != null) {
                                    dataInputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (r14 != 0) {
                                    r14.close();
                                }
                                byteArrayOutputStream.close();
                                if (EqualsIgnoreCase != 0) {
                                    EqualsIgnoreCase.disconnect();
                                }
                                cVar3 = this.f766b;
                                if (cVar3 != null) {
                                    cVar3.onFinish(new e(), 0);
                                }
                                return new e();
                                if (r12 != 0) {
                                    r12.close();
                                }
                                if (r16 != 0) {
                                    r16.close();
                                }
                                if (r6 != 0) {
                                    r6.close();
                                }
                                byteArrayOutputStream.close();
                                if (r13 == 0) {
                                    throw th2;
                                }
                                r13.disconnect();
                                throw th2;
                            } catch (Throwable th6) {
                                th = th6;
                                message = th.getMessage();
                                cVar = this.f766b;
                                if (cVar != null) {
                                    cVar.onError(-4, "network exception: " + message);
                                }
                                th.printStackTrace();
                                byteArrayOutputStream.reset();
                                throw new NetWorkErrorException(message);
                            }
                        } catch (HttpOverFlowException e45) {
                            e = e45;
                        } catch (RedirectException e46) {
                            e = e46;
                            cVar5 = this.f766b;
                            if (cVar5 != null) {
                                cVar5.onError(-1, "too many redirect");
                            }
                            throw e;
                        } catch (OutOfMemoryError e47) {
                            e = e47;
                            r14 = 0;
                        } catch (SSLHandshakeException e48) {
                            e = e48;
                            r14 = 0;
                        } catch (Throwable th7) {
                            th = th7;
                            message = th.getMessage();
                            cVar = this.f766b;
                            if (cVar != null) {
                                cVar.onError(-4, "network exception: " + message);
                            }
                            th.printStackTrace();
                            byteArrayOutputStream.reset();
                            throw new NetWorkErrorException(message);
                        }
                    }
                    try {
                        c<e> cVar10 = this.f766b;
                        if (cVar10 != null) {
                            cVar10.onFinish(eVar, 0);
                        }
                        if (dataInputStream != null) {
                            try {
                                dataInputStream.close();
                            } catch (Exception e49) {
                                e49.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e52) {
                                e52.printStackTrace();
                            }
                        }
                        if (r14 != 0) {
                            try {
                                r14.close();
                            } catch (Exception e53) {
                                e53.printStackTrace();
                            }
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception e54) {
                            e54.printStackTrace();
                        }
                        EqualsIgnoreCase.disconnect();
                        return eVar;
                    } catch (HttpOverFlowException e55) {
                        e = e55;
                    } catch (RedirectException e56) {
                        e = e56;
                        cVar5 = this.f766b;
                        if (cVar5 != null) {
                            cVar5.onError(-1, "too many redirect");
                        }
                        throw e;
                    } catch (OutOfMemoryError e57) {
                        e = e57;
                        cVar4 = this.f766b;
                        if (cVar4 != null) {
                            cVar4.onError(-5, "out of memory error");
                        }
                        e.printStackTrace();
                        byteArrayOutputStream.reset();
                        if (dataInputStream != null) {
                            dataInputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (r14 != 0) {
                            r14.close();
                        }
                        byteArrayOutputStream.close();
                        if (EqualsIgnoreCase != 0) {
                            EqualsIgnoreCase.disconnect();
                        }
                        cVar3 = this.f766b;
                        if (cVar3 != null) {
                            cVar3.onFinish(new e(), 0);
                        }
                        return new e();
                    } catch (SSLHandshakeException e58) {
                        e = e58;
                        cVar2 = this.f766b;
                        if (cVar2 != null) {
                            cVar2.onError(-3, "ssl handshake exception");
                        }
                        cause = e.getCause();
                        if (cause == null) {
                            throw cause;
                        }
                        if (dataInputStream != null) {
                            dataInputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (r14 != 0) {
                            r14.close();
                        }
                        byteArrayOutputStream.close();
                        if (EqualsIgnoreCase != 0) {
                            EqualsIgnoreCase.disconnect();
                        }
                        cVar3 = this.f766b;
                        if (cVar3 != null) {
                            cVar3.onFinish(new e(), 0);
                        }
                        return new e();
                        if (r12 != 0) {
                            r12.close();
                        }
                        if (r16 != 0) {
                            r16.close();
                        }
                        if (r6 != 0) {
                            r6.close();
                        }
                        byteArrayOutputStream.close();
                        if (r13 == 0) {
                            throw th2;
                        }
                        r13.disconnect();
                        throw th2;
                    } catch (Throwable th8) {
                        th = th8;
                        message = th.getMessage();
                        cVar = this.f766b;
                        if (cVar != null) {
                            cVar.onError(-4, "network exception: " + message);
                        }
                        th.printStackTrace();
                        byteArrayOutputStream.reset();
                        throw new NetWorkErrorException(message);
                    }
                } catch (Throwable th9) {
                    r6 = obj;
                    r16 = 1;
                    th2 = th9;
                    r12 = str;
                    if (r12 != 0) {
                        r12.close();
                    }
                    if (r16 != 0) {
                        r16.close();
                    }
                    if (r6 != 0) {
                        r6.close();
                    }
                    byteArrayOutputStream.close();
                    if (r13 == 0) {
                        throw th2;
                    }
                    r13.disconnect();
                    throw th2;
                }
            } catch (HttpOverFlowException e59) {
                e = e59;
            } catch (RedirectException e62) {
                e = e62;
            } catch (OutOfMemoryError e63) {
                e = e63;
                r14 = 0;
                EqualsIgnoreCase = 0;
            } catch (SSLHandshakeException e64) {
                e = e64;
                r14 = 0;
                EqualsIgnoreCase = 0;
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            r6 = r14;
            r12 = dataInputStream;
            th2 = th11;
            r13 = EqualsIgnoreCase;
            r16 = inputStream;
        }
    }

    public final e c(d dVar, c<e> cVar) {
        this.f766b = cVar;
        this.f765a = 0;
        try {
            return a(dVar);
        } catch (HttpOverFlowException e12) {
            e12.printStackTrace();
            e12.toString();
            return new e();
        } catch (HttpsErrorException e13) {
            e13.printStackTrace();
            e13.toString();
            return new e();
        } catch (NetWorkErrorException e14) {
            e14.printStackTrace();
            e14.toString();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException unused) {
                n.g();
            }
            return new e();
        } catch (RedirectException e15) {
            e15.printStackTrace();
            e15.toString();
            return new e();
        }
    }
}
