package u;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import android.text.format.Time;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.cookie.Cookie;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Callable<j> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final m f16259m = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f16260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f16261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f16262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HttpUriRequest f16263d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CookieManager f16266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AbstractHttpEntity f16267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HttpHost f16268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public URL f16269j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f16271l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HttpContext f16264e = new BasicHttpContext();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CookieStore f16265f = new BasicCookieStore();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16270k = 0;

    public i(f fVar, g gVar) {
        this.f16260a = fVar;
        this.f16261b = fVar.f16244a;
        this.f16262c = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    public static void d(HttpResponse httpResponse) {
        Header firstHeader;
        String value;
        Matcher matcher;
        Matcher matcher2;
        int iB;
        int iD;
        int iA;
        d.a aVarC;
        int i10;
        int i11;
        int i12;
        String str;
        Header firstHeader2 = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader2 != null) {
            String[] strArrSplit = firstHeader2.getValue().split("=");
            if (strArrSplit.length >= 2) {
                for (int i13 = 0; i13 < strArrSplit.length; i13++) {
                    try {
                        if ("max-age".equalsIgnoreCase(strArrSplit[i13]) && (str = strArrSplit[i13 + 1]) != null) {
                            try {
                                Long.parseLong(str);
                                break;
                            } catch (Exception unused) {
                                continue;
                            }
                        }
                    } catch (NumberFormatException unused2) {
                        firstHeader = httpResponse.getFirstHeader("Expires");
                        if (firstHeader != null) {
                            value = firstHeader.getValue();
                            matcher = d.f16236a.matcher(value);
                            if (matcher.find()) {
                                iA = d.a(matcher.group(1));
                                iB = d.b(matcher.group(2));
                                iD = d.d(matcher.group(3));
                                aVarC = d.c(matcher.group(4));
                            } else {
                                matcher2 = d.f16237b.matcher(value);
                                if (!matcher2.find()) {
                                    throw new IllegalArgumentException();
                                }
                                iB = d.b(matcher2.group(1));
                                int iA2 = d.a(matcher2.group(2));
                                d.a aVarC2 = d.c(matcher2.group(3));
                                iD = d.d(matcher2.group(4));
                                iA = iA2;
                                aVarC = aVarC2;
                            }
                            if (iD >= 2038) {
                                i10 = 1;
                                i11 = 0;
                                i12 = 2038;
                            } else {
                                i10 = iA;
                                i11 = iB;
                                i12 = iD;
                            }
                            Time time = new Time("UTC");
                            time.set(aVarC.f16240c, aVarC.f16239b, aVarC.f16238a, i10, i11, i12);
                            time.toMillis(false);
                            System.currentTimeMillis();
                        }
                    }
                }
            } else {
                firstHeader = httpResponse.getFirstHeader("Expires");
                if (firstHeader != null) {
                    value = firstHeader.getValue();
                    matcher = d.f16236a.matcher(value);
                    if (matcher.find()) {
                        iA = d.a(matcher.group(1));
                        iB = d.b(matcher.group(2));
                        iD = d.d(matcher.group(3));
                        aVarC = d.c(matcher.group(4));
                    } else {
                        matcher2 = d.f16237b.matcher(value);
                        if (!matcher2.find()) {
                            throw new IllegalArgumentException();
                        }
                        iB = d.b(matcher2.group(1));
                        int iA3 = d.a(matcher2.group(2));
                        d.a aVarC3 = d.c(matcher2.group(3));
                        iD = d.d(matcher2.group(4));
                        iA = iA3;
                        aVarC = aVarC3;
                    }
                    if (iD >= 2038) {
                        i10 = 1;
                        i11 = 0;
                        i12 = 2038;
                    } else {
                        i10 = iA;
                        i11 = iB;
                        i12 = iD;
                    }
                    Time time2 = new Time("UTC");
                    time2.set(aVarC.f16240c, aVarC.f16239b, aVarC.f16238a, i10, i11, i12);
                    time2.toMillis(false);
                    System.currentTimeMillis();
                }
            }
        } else {
            firstHeader = httpResponse.getFirstHeader("Expires");
            if (firstHeader != null) {
                value = firstHeader.getValue();
                matcher = d.f16236a.matcher(value);
                if (matcher.find()) {
                    iA = d.a(matcher.group(1));
                    iB = d.b(matcher.group(2));
                    iD = d.d(matcher.group(3));
                    aVarC = d.c(matcher.group(4));
                } else {
                    matcher2 = d.f16237b.matcher(value);
                    if (!matcher2.find()) {
                        throw new IllegalArgumentException();
                    }
                    iB = d.b(matcher2.group(1));
                    int iA4 = d.a(matcher2.group(2));
                    d.a aVarC4 = d.c(matcher2.group(3));
                    iD = d.d(matcher2.group(4));
                    iA = iA4;
                    aVarC = aVarC4;
                }
                if (iD >= 2038) {
                    i10 = 1;
                    i11 = 0;
                    i12 = 2038;
                } else {
                    i10 = iA;
                    i11 = iB;
                    i12 = iD;
                }
                Time time3 = new Time("UTC");
                time3.set(aVarC.f16240c, aVarC.f16239b, aVarC.f16238a, i10, i11, i12);
                time3.toMillis(false);
                System.currentTimeMillis();
            }
        }
        Header contentType = httpResponse.getEntity().getContentType();
        if (contentType != null) {
            String value2 = contentType.getValue();
            HashMap map = new HashMap();
            for (String str2 : value2.split(";")) {
                String[] strArrSplit2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
                map.put(strArrSplit2[0], strArrSplit2[1]);
            }
        }
        System.currentTimeMillis();
    }

    public final h a(HttpResponse httpResponse) throws Throwable {
        f fVar = this.f16260a;
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        httpResponse.getStatusLine().getReasonPhrase();
        if (statusCode != 200 && statusCode != 304) {
            throw new a.a.b.a.a.a.f(Integer.valueOf(httpResponse.getStatusLine().getStatusCode()), httpResponse.getStatusLine().getReasonPhrase());
        }
        Thread.currentThread().getId();
        HttpEntity entity = httpResponse.getEntity();
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (entity == null || httpResponse.getStatusLine().getStatusCode() != 200) {
            if (entity == null) {
                httpResponse.getStatusLine().getStatusCode();
            }
            return null;
        }
        Thread.currentThread().getId();
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c(entity, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                fVar.f16249f += System.currentTimeMillis() - jCurrentTimeMillis;
                fVar.f16247d += (long) byteArray.length;
                a.a.b.a.a.a.i iVar = new a.a.b.a.a.a.i();
                for (Header header : httpResponse.getAllHeaders()) {
                    iVar.f3a.put(header.getName(), header.getValue());
                }
                h hVar = new h();
                hVar.f16258b = iVar;
                hVar.f16272a = byteArray;
                d(httpResponse);
                try {
                    byteArrayOutputStream2.close();
                    return hVar;
                } catch (IOException e10) {
                    throw new RuntimeException("ArrayOutputStream close error!", e10.getCause());
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e11) {
                        throw new RuntimeException("ArrayOutputStream close error!", e11.getCause());
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void b() {
        HttpUriRequest httpUriRequest = this.f16263d;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(org.apache.http.HttpEntity r4, java.io.ByteArrayOutputStream r5) throws java.io.IOException {
        /*
            r3 = this;
            java.io.InputStream r0 = r4.getContent()
            if (r0 != 0) goto L7
            goto L23
        L7:
            org.apache.http.Header r1 = r4.getContentEncoding()
            if (r1 != 0) goto Le
            goto L23
        Le:
            java.lang.String r1 = r1.getValue()
            if (r1 != 0) goto L15
            goto L23
        L15:
            java.lang.String r2 = "gzip"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L23
            java.util.zip.GZIPInputStream r1 = new java.util.zip.GZIPInputStream
            r1.<init>(r0)
            r0 = r1
        L23:
            r4.getContentLength()
            r4 = 2048(0x800, float:2.87E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
        L2a:
            int r1 = r0.read(r4)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r2 = -1
            if (r1 == r2) goto L42
            u.g r2 = r3.f16262c     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r2.getClass()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r2 = 0
            r5.write(r4, r2, r1)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r3.l()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            goto L2a
        L3e:
            r4 = move-exception
            goto L67
        L40:
            r4 = move-exception
            goto L49
        L42:
            r5.flush()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r0.close()     // Catch: java.io.IOException -> L48
        L48:
            return
        L49:
            r4.getCause()     // Catch: java.lang.Throwable -> L3e
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L3e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
            r1.<init>()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = "HttpWorker Request Error!"
            r1.append(r2)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L3e
            r1.append(r4)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L3e
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L3e
            throw r5     // Catch: java.lang.Throwable -> L3e
        L67:
            if (r0 == 0) goto L6c
            r0.close()     // Catch: java.io.IOException -> L6c
        L6c:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: u.i.c(org.apache.http.HttpEntity, java.io.ByteArrayOutputStream):void");
    }

    public final void e() throws IOException {
        g gVar = this.f16262c;
        ArrayList<Header> arrayList = gVar.f16255d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<Header> it = arrayList.iterator();
            while (it.hasNext()) {
                i().addHeader(it.next());
            }
        }
        i().addHeader("Accept-Encoding", "gzip");
        i().addHeader("Connection", "Keep-Alive");
        HttpUriRequest httpUriRequestI = i();
        CookieManager cookieManager = this.f16266g;
        if (cookieManager == null) {
            cookieManager = CookieManager.getInstance();
            this.f16266g = cookieManager;
        }
        httpUriRequestI.addHeader("cookie", cookieManager.getCookie(gVar.f16252a));
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final j call() throws Throwable {
        byte[] bArr;
        g gVar = this.f16262c;
        try {
            if (!d.d.z(this.f16261b)) {
                throw new a.a.b.a.a.a.f(1, "The network is not available");
            }
            l();
            e();
            ((BasicHttpContext) this.f16264e).setAttribute("http.cookie-store", this.f16265f);
            h().b(f16259m);
            long jCurrentTimeMillis = System.currentTimeMillis();
            HttpResponse httpResponseG = g();
            this.f16260a.b(System.currentTimeMillis() - jCurrentTimeMillis);
            List<Cookie> cookies = ((BasicCookieStore) this.f16265f).getCookies();
            if (gVar.b()) {
                CookieManager cookieManager = this.f16266g;
                if (cookieManager == null) {
                    cookieManager = CookieManager.getInstance();
                    this.f16266g = cookieManager;
                }
                cookieManager.removeAllCookie();
            }
            if (!cookies.isEmpty()) {
                for (Cookie cookie : cookies) {
                    if (cookie.getDomain() != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(cookie.getName());
                        sb2.append("=");
                        sb2.append(cookie.getValue());
                        sb2.append("; domain=");
                        sb2.append(cookie.getDomain());
                        sb2.append(cookie.isSecure() ? "; Secure" : CodeInputView.EMPTY_TEXT);
                        String string = sb2.toString();
                        CookieManager cookieManager2 = this.f16266g;
                        if (cookieManager2 == null) {
                            cookieManager2 = CookieManager.getInstance();
                            this.f16266g = cookieManager2;
                        }
                        cookieManager2.setCookie(gVar.f16252a, string);
                        CookieSyncManager.getInstance().sync();
                    }
                }
            }
            h hVarA = a(httpResponseG);
            if (((hVarA == null || (bArr = hVarA.f16272a) == null) ? -1L : bArr.length) == -1 && android.taobao.windvane.embed.a.d(hVarA)) {
                try {
                    Long.parseLong(hVarA.a().a("Content-Length"));
                } catch (Exception unused) {
                }
            }
            if (gVar.f16252a != null && !TextUtils.isEmpty(j())) {
                j();
            }
            return hVarA;
        } catch (a.a.b.a.a.a.f e10) {
            b();
            l();
            e10.toString();
            throw e10;
        } catch (NullPointerException e11) {
            b();
            int i10 = this.f16270k;
            if (i10 < 1) {
                this.f16270k = i10 + 1;
                return call();
            }
            e11.toString();
            throw new a.a.b.a.a.a.f(0, e11 + CodeInputView.EMPTY_TEXT);
        } catch (SocketTimeoutException e12) {
            b();
            l();
            e12.toString();
            throw new a.a.b.a.a.a.f(4, e12 + CodeInputView.EMPTY_TEXT);
        } catch (URISyntaxException e13) {
            throw new RuntimeException("Url parser error!", e13.getCause());
        } catch (UnknownHostException e14) {
            b();
            l();
            e14.toString();
            throw new a.a.b.a.a.a.f(9, e14 + CodeInputView.EMPTY_TEXT);
        } catch (SSLHandshakeException e15) {
            b();
            l();
            e15.toString();
            throw new a.a.b.a.a.a.f(2, e15 + CodeInputView.EMPTY_TEXT);
        } catch (SSLPeerUnverifiedException e16) {
            b();
            l();
            e16.toString();
            throw new a.a.b.a.a.a.f(2, e16 + CodeInputView.EMPTY_TEXT);
        } catch (SSLException e17) {
            b();
            l();
            e17.toString();
            throw new a.a.b.a.a.a.f(6, e17 + CodeInputView.EMPTY_TEXT);
        } catch (NoHttpResponseException e18) {
            b();
            l();
            e18.toString();
            throw new a.a.b.a.a.a.f(5, e18 + CodeInputView.EMPTY_TEXT);
        } catch (ConnectionPoolTimeoutException e19) {
            b();
            l();
            e19.toString();
            throw new a.a.b.a.a.a.f(3, e19 + CodeInputView.EMPTY_TEXT);
        } catch (ConnectTimeoutException e20) {
            b();
            l();
            e20.toString();
            throw new a.a.b.a.a.a.f(3, e20 + CodeInputView.EMPTY_TEXT);
        } catch (HttpHostConnectException e21) {
            b();
            l();
            throw new a.a.b.a.a.a.f(8, e21 + CodeInputView.EMPTY_TEXT);
        } catch (IOException e22) {
            b();
            l();
            e22.toString();
            throw new a.a.b.a.a.a.f(6, e22 + CodeInputView.EMPTY_TEXT);
        } catch (Exception e23) {
            b();
            l();
            throw new a.a.b.a.a.a.f(0, e23 + CodeInputView.EMPTY_TEXT);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003d  */
    public final HttpResponse g() {
        HttpHost httpHost;
        j();
        this.f16263d.getURI().toString();
        f fVar = this.f16260a;
        HttpParams params = fVar.f16246c.f16229a.getParams();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f16261b.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            httpHost = null;
        } else {
            String defaultHost = Proxy.getDefaultHost();
            int defaultPort = Proxy.getDefaultPort();
            if (defaultHost != null) {
                httpHost = new HttpHost(defaultHost, defaultPort);
            } else {
                httpHost = null;
            }
        }
        params.setParameter("http.route.default-proxy", (httpHost != null && TextUtils.equals(httpHost.getHostName(), "127.0.0.1") && httpHost.getPort() == 8087) ? null : httpHost);
        HttpHost httpHost2 = this.f16268i;
        if (httpHost2 == null) {
            URL urlK = k();
            String host = urlK.getHost();
            URL urlK2 = k();
            HttpHost httpHost3 = new HttpHost(host, urlK2.getPort() == -1 ? urlK2.getDefaultPort() : urlK2.getPort(), urlK.getProtocol());
            this.f16268i = httpHost3;
            httpHost2 = httpHost3;
        }
        URL urlK3 = k();
        if ((urlK3.getPort() == -1 ? urlK3.getDefaultPort() : urlK3.getPort()) == 80) {
            httpHost2 = new HttpHost(k().getHost());
        }
        return fVar.f16246c.f16229a.execute(httpHost2, this.f16263d, this.f16264e);
    }

    public final a h() {
        return this.f16260a.f16246c;
    }

    public final HttpUriRequest i() throws IOException {
        ByteArrayEntity byteArrayEntity;
        HttpUriRequest httpUriRequest = this.f16263d;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        AbstractHttpEntity abstractHttpEntity = this.f16267h;
        g gVar = this.f16262c;
        if (abstractHttpEntity == null) {
            byte[] bArr = gVar.f16253b;
            HashMap map = gVar.f16256e;
            String str = map == null ? null : (String) map.get("gzip");
            if (bArr != null) {
                if (TextUtils.equals(str, "true")) {
                    if (bArr.length < 160) {
                        byteArrayEntity = new ByteArrayEntity(bArr);
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        gZIPOutputStream.write(bArr);
                        gZIPOutputStream.close();
                        ByteArrayEntity byteArrayEntity2 = new ByteArrayEntity(byteArrayOutputStream.toByteArray());
                        byteArrayEntity2.setContentEncoding("gzip");
                        byteArrayEntity2.getContentLength();
                        byteArrayEntity = byteArrayEntity2;
                    }
                    this.f16267h = byteArrayEntity;
                } else {
                    this.f16267h = new ByteArrayEntity(bArr);
                }
                this.f16267h.setContentType(gVar.f16254c);
            }
            abstractHttpEntity = this.f16267h;
        }
        if (abstractHttpEntity != null) {
            String str2 = gVar.f16252a;
            if (str2 == null) {
                throw new RuntimeException("url should not be null");
            }
            HttpPost httpPost = new HttpPost(new URI(str2));
            httpPost.setEntity(abstractHttpEntity);
            this.f16263d = httpPost;
        } else {
            String str3 = gVar.f16252a;
            if (str3 == null) {
                throw new RuntimeException("url should not be null");
            }
            this.f16263d = new HttpGet(new URI(str3));
        }
        return this.f16263d;
    }

    public final String j() {
        if (!TextUtils.isEmpty(this.f16271l)) {
            return this.f16271l;
        }
        HashMap map = this.f16262c.f16256e;
        String str = map == null ? null : (String) map.get("operationType");
        this.f16271l = str;
        return str;
    }

    public final URL k() {
        URL url = this.f16269j;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.f16262c.f16252a);
        this.f16269j = url2;
        return url2;
    }

    public final void l() {
        this.f16262c.getClass();
    }
}
