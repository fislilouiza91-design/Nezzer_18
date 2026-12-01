package l3;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anet.channel.request.ByteArrayEntry;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import aq0.a0;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.analysis.v3.Constants;
import com.taobao.orange.OConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import u3.i;
import u3.q;
import u3.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f60460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f60461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f60462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public URL f60463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, String> f60465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<String, String> f60466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f60467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BodyEntry f60468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f60469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f60470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f60471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f60472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f60473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f60474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f60475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final r f60476q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RequestStatistic f60477r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f60478s;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f60479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i f60480b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<String, String> f60483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f60484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public BodyEntry f60485g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public r f60488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f60489k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f60490l;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f60495q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f60481c = "GET";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Map<String, String> f60482d = new HashMap();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f60486h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f60487i = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f60491m = 10000;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f60492n = 10000;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f60493o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public RequestStatistic f60494p = null;

        public final void a(String str, String str2) {
            this.f60482d.put(str, str2);
        }

        public final c b() {
            if (this.f60485g == null && this.f60483e == null && b.a(this.f60481c)) {
                ALog.e("awcn.Request", a0.b(new StringBuilder("method "), this.f60481c, " must have a request body"), null, new Object[0]);
            }
            if (this.f60485g != null) {
                String str = this.f60481c;
                if (!b.a(str) && !str.equals("DELETE") && !str.equals("OPTIONS")) {
                    ALog.e("awcn.Request", a0.b(new StringBuilder("method "), this.f60481c, " should not have a request body"), null, new Object[0]);
                    this.f60485g = null;
                }
            }
            BodyEntry bodyEntry = this.f60485g;
            if (bodyEntry != null && bodyEntry.getContentType() != null) {
                a(HttpUrlTransport.HEADER_CONTENT_TYPE, this.f60485g.getContentType());
            }
            return new c(this);
        }

        public final void c() {
            this.f60485g = null;
        }

        public final void d(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("method is null or empty");
            }
            if ("GET".equalsIgnoreCase(str)) {
                this.f60481c = "GET";
                return;
            }
            if ("POST".equalsIgnoreCase(str)) {
                this.f60481c = "POST";
                return;
            }
            if ("OPTIONS".equalsIgnoreCase(str)) {
                this.f60481c = "OPTIONS";
                return;
            }
            if ("HEAD".equalsIgnoreCase(str)) {
                this.f60481c = "HEAD";
                return;
            }
            if ("PUT".equalsIgnoreCase(str)) {
                this.f60481c = "PUT";
            } else if ("DELETE".equalsIgnoreCase(str)) {
                this.f60481c = "DELETE";
            } else {
                this.f60481c = "GET";
            }
        }

        public final void e(int i12) {
            this.f60487i = i12;
        }

        public final void f() {
            this.f60488j = null;
        }

        public final void g(String str) {
            i iVarB = i.b(str);
            this.f60479a = iVarB;
            this.f60480b = null;
            if (iVarB == null) {
                throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("toURL is invalid! toURL = ", str));
            }
        }

        public final void h(i iVar) {
            this.f60479a = iVar;
            this.f60480b = null;
        }
    }

    public static final class b {
        public static boolean a(String str) {
            return str.equals("POST") || str.equals("PUT");
        }
    }

    public c(a aVar) {
        this.f60464e = "GET";
        this.f60469j = true;
        this.f60472m = 0;
        this.f60473n = 10000;
        this.f60474o = 10000;
        this.f60475p = -1;
        String str = aVar.f60481c;
        this.f60464e = str;
        Map<String, String> map = aVar.f60482d;
        this.f60465f = map;
        Map<String, String> map2 = aVar.f60483e;
        this.f60466g = map2;
        this.f60468i = aVar.f60485g;
        String str2 = aVar.f60484f;
        this.f60467h = str2;
        this.f60469j = aVar.f60486h;
        this.f60472m = aVar.f60487i;
        this.f60476q = aVar.f60488j;
        this.f60470k = aVar.f60489k;
        this.f60471l = aVar.f60490l;
        this.f60473n = aVar.f60491m;
        this.f60474o = aVar.f60492n;
        this.f60475p = aVar.f60493o;
        i iVar = aVar.f60479a;
        this.f60460a = iVar;
        i iVar2 = aVar.f60480b;
        this.f60461b = iVar2;
        if (iVar2 == null) {
            String strB = s3.b.b(map2, str2 == null ? "UTF-8" : str2);
            if (!TextUtils.isEmpty(strB)) {
                if (b.a(str) && this.f60468i == null) {
                    try {
                        String str3 = this.f60467h;
                        if (str3 == null) {
                            str3 = "UTF-8";
                        }
                        this.f60468i = new ByteArrayEntry(strB.getBytes(str3));
                        StringBuilder sb2 = new StringBuilder("application/x-www-form-urlencoded; charset=");
                        String str4 = this.f60467h;
                        sb2.append(str4 != null ? str4 : "UTF-8");
                        map.put(HttpUrlTransport.HEADER_CONTENT_TYPE, sb2.toString());
                    } catch (UnsupportedEncodingException unused) {
                    }
                } else {
                    String str5 = iVar.f70286e;
                    StringBuilder sb3 = new StringBuilder(str5);
                    if (sb3.indexOf(WVUtils.URL_DATA_CHAR) == -1) {
                        sb3.append('?');
                    } else if (str5.charAt(str5.length() - 1) != '&') {
                        sb3.append('&');
                    }
                    sb3.append(strB);
                    i iVarB = i.b(sb3.toString());
                    if (iVarB != null) {
                        this.f60461b = iVarB;
                    }
                }
            }
            if (this.f60461b == null) {
                this.f60461b = iVar;
            }
        }
        RequestStatistic requestStatistic = aVar.f60494p;
        this.f60477r = requestStatistic == null ? new RequestStatistic(this.f60461b.f70283b, this.f60470k) : requestStatistic;
        this.f60478s = aVar.f60495q;
    }

    public final byte[] a() {
        if (this.f60468i == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        try {
            BodyEntry bodyEntry = this.f60468i;
            if (bodyEntry != null) {
                bodyEntry.writeTo(byteArrayOutputStream);
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final String b() {
        return this.f60461b.f70283b;
    }

    public final int c() {
        return this.f60472m;
    }

    public final String d() {
        return this.f60471l;
    }

    public final URL e() {
        URL url;
        if (this.f60463d == null) {
            i iVar = this.f60462c;
            URL url2 = null;
            try {
                if (iVar != null) {
                    url = new URL(iVar.f70286e);
                } else {
                    i iVar2 = this.f60461b;
                    iVar2.getClass();
                    url = new URL(iVar2.f70286e);
                }
                url2 = url;
            } catch (MalformedURLException unused) {
            }
            this.f60463d = url2;
        }
        return this.f60463d;
    }

    public final a f() {
        a aVar = new a();
        aVar.f60481c = this.f60464e;
        boolean zV = anet.channel.b.V();
        Map<String, String> map = this.f60465f;
        if (zV) {
            map = new HashMap(map);
        }
        aVar.f60482d = map;
        aVar.f60483e = this.f60466g;
        aVar.f60485g = this.f60468i;
        aVar.f60484f = this.f60467h;
        aVar.f60486h = this.f60469j;
        aVar.f60487i = this.f60472m;
        aVar.f60488j = this.f60476q;
        aVar.f60479a = this.f60460a;
        aVar.f60480b = this.f60461b;
        aVar.f60489k = this.f60470k;
        aVar.f60490l = this.f60471l;
        aVar.f60491m = this.f60473n;
        aVar.f60492n = this.f60474o;
        aVar.f60493o = this.f60475p;
        aVar.f60494p = this.f60477r;
        aVar.f60495q = this.f60478s;
        return aVar;
    }

    public final void g(int i12, String str) {
        if (str != null) {
            if (this.f60462c == null) {
                this.f60462c = new i(this.f60461b);
            }
            this.f60462c.c(i12, str);
        } else {
            this.f60462c = null;
        }
        this.f60463d = null;
        this.f60477r.setIPAndPort(str, i12);
    }

    public final void h(boolean z12) {
        if (this.f60462c == null) {
            this.f60462c = new i(this.f60461b);
        }
        i iVar = this.f60462c;
        String str = z12 ? OConstant.HTTPS : OConstant.HTTP;
        if (!iVar.f70289h && !str.equalsIgnoreCase(iVar.f70282a)) {
            iVar.f70282a = str;
            String str2 = iVar.f70286e;
            String strB = q.b(str, Constants.Symbol.COLON, str2.substring(str2.indexOf(WVUtils.URL_SEPARATOR)));
            iVar.f70286e = strB;
            iVar.f70287f = q.b(str, Constants.Symbol.COLON, iVar.f70287f.substring(strB.indexOf(WVUtils.URL_SEPARATOR)));
        }
        this.f60463d = null;
    }
}
