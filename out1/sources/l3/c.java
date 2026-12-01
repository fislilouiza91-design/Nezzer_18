package l3;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anet.channel.request.ByteArrayEntry;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import aq0.a0;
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
    public final i f14512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f14513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f14514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public URL f14515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, String> f14517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<String, String> f14518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f14519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BodyEntry f14520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f14521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f14522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f14523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f14524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f14525n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f14526o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f14527p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final r f14528q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RequestStatistic f14529r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f14530s;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f14531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i f14532b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<String, String> f14535e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f14536f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public BodyEntry f14537g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public r f14540j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f14541k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f14542l;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f14547q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f14533c = "GET";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Map<String, String> f14534d = new HashMap();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f14538h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14539i = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f14543m = 10000;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f14544n = 10000;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f14545o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public RequestStatistic f14546p = null;

        public final void a(String str, String str2) {
            this.f14534d.put(str, str2);
        }

        public final c b() {
            if (this.f14537g == null && this.f14535e == null && b.a(this.f14533c)) {
                ALog.e("awcn.Request", a0.b(new StringBuilder("method "), this.f14533c, " must have a request body"), null, new Object[0]);
            }
            if (this.f14537g != null) {
                String str = this.f14533c;
                if (!b.a(str) && !str.equals("DELETE") && !str.equals("OPTIONS")) {
                    ALog.e("awcn.Request", a0.b(new StringBuilder("method "), this.f14533c, " should not have a request body"), null, new Object[0]);
                    this.f14537g = null;
                }
            }
            BodyEntry bodyEntry = this.f14537g;
            if (bodyEntry != null && bodyEntry.getContentType() != null) {
                a("Content-Type", this.f14537g.getContentType());
            }
            return new c(this);
        }

        public final void c() {
            this.f14537g = null;
        }

        public final void d(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("method is null or empty");
            }
            if ("GET".equalsIgnoreCase(str)) {
                this.f14533c = "GET";
                return;
            }
            if ("POST".equalsIgnoreCase(str)) {
                this.f14533c = "POST";
                return;
            }
            if ("OPTIONS".equalsIgnoreCase(str)) {
                this.f14533c = "OPTIONS";
                return;
            }
            if ("HEAD".equalsIgnoreCase(str)) {
                this.f14533c = "HEAD";
                return;
            }
            if ("PUT".equalsIgnoreCase(str)) {
                this.f14533c = "PUT";
            } else if ("DELETE".equalsIgnoreCase(str)) {
                this.f14533c = "DELETE";
            } else {
                this.f14533c = "GET";
            }
        }

        public final void e(int i10) {
            this.f14539i = i10;
        }

        public final void f() {
            this.f14540j = null;
        }

        public final void g(String str) {
            i iVarB = i.b(str);
            this.f14531a = iVarB;
            this.f14532b = null;
            if (iVarB == null) {
                throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("toURL is invalid! toURL = ", str));
            }
        }

        public final void h(i iVar) {
            this.f14531a = iVar;
            this.f14532b = null;
        }
    }

    public static final class b {
        public static boolean a(String str) {
            return str.equals("POST") || str.equals("PUT");
        }
    }

    public c(a aVar) {
        this.f14516e = "GET";
        this.f14521j = true;
        this.f14524m = 0;
        this.f14525n = 10000;
        this.f14526o = 10000;
        this.f14527p = -1;
        String str = aVar.f14533c;
        this.f14516e = str;
        Map<String, String> map = aVar.f14534d;
        this.f14517f = map;
        Map<String, String> map2 = aVar.f14535e;
        this.f14518g = map2;
        this.f14520i = aVar.f14537g;
        String str2 = aVar.f14536f;
        this.f14519h = str2;
        this.f14521j = aVar.f14538h;
        this.f14524m = aVar.f14539i;
        this.f14528q = aVar.f14540j;
        this.f14522k = aVar.f14541k;
        this.f14523l = aVar.f14542l;
        this.f14525n = aVar.f14543m;
        this.f14526o = aVar.f14544n;
        this.f14527p = aVar.f14545o;
        i iVar = aVar.f14531a;
        this.f14512a = iVar;
        i iVar2 = aVar.f14532b;
        this.f14513b = iVar2;
        if (iVar2 == null) {
            String strB = s3.b.b(map2, str2 == null ? "UTF-8" : str2);
            if (!TextUtils.isEmpty(strB)) {
                if (b.a(str) && this.f14520i == null) {
                    try {
                        String str3 = this.f14519h;
                        if (str3 == null) {
                            str3 = "UTF-8";
                        }
                        this.f14520i = new ByteArrayEntry(strB.getBytes(str3));
                        StringBuilder sb2 = new StringBuilder("application/x-www-form-urlencoded; charset=");
                        String str4 = this.f14519h;
                        sb2.append(str4 != null ? str4 : "UTF-8");
                        map.put("Content-Type", sb2.toString());
                    } catch (UnsupportedEncodingException unused) {
                    }
                } else {
                    String str5 = iVar.f16359e;
                    StringBuilder sb3 = new StringBuilder(str5);
                    if (sb3.indexOf(WVUtils.URL_DATA_CHAR) == -1) {
                        sb3.append('?');
                    } else if (str5.charAt(str5.length() - 1) != '&') {
                        sb3.append('&');
                    }
                    sb3.append(strB);
                    i iVarB = i.b(sb3.toString());
                    if (iVarB != null) {
                        this.f14513b = iVarB;
                    }
                }
            }
            if (this.f14513b == null) {
                this.f14513b = iVar;
            }
        }
        RequestStatistic requestStatistic = aVar.f14546p;
        this.f14529r = requestStatistic == null ? new RequestStatistic(this.f14513b.f16356b, this.f14522k) : requestStatistic;
        this.f14530s = aVar.f14547q;
    }

    public final byte[] a() {
        if (this.f14520i == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        try {
            BodyEntry bodyEntry = this.f14520i;
            if (bodyEntry != null) {
                bodyEntry.writeTo(byteArrayOutputStream);
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final String b() {
        return this.f14513b.f16356b;
    }

    public final int c() {
        return this.f14524m;
    }

    public final String d() {
        return this.f14523l;
    }

    public final URL e() {
        URL url;
        if (this.f14515d == null) {
            i iVar = this.f14514c;
            URL url2 = null;
            try {
                if (iVar != null) {
                    url = new URL(iVar.f16359e);
                } else {
                    i iVar2 = this.f14513b;
                    iVar2.getClass();
                    url = new URL(iVar2.f16359e);
                }
                url2 = url;
            } catch (MalformedURLException unused) {
            }
            this.f14515d = url2;
        }
        return this.f14515d;
    }

    public final a f() {
        a aVar = new a();
        aVar.f14533c = this.f14516e;
        boolean zV = anet.channel.b.V();
        Map<String, String> map = this.f14517f;
        if (zV) {
            map = new HashMap(map);
        }
        aVar.f14534d = map;
        aVar.f14535e = this.f14518g;
        aVar.f14537g = this.f14520i;
        aVar.f14536f = this.f14519h;
        aVar.f14538h = this.f14521j;
        aVar.f14539i = this.f14524m;
        aVar.f14540j = this.f14528q;
        aVar.f14531a = this.f14512a;
        aVar.f14532b = this.f14513b;
        aVar.f14541k = this.f14522k;
        aVar.f14542l = this.f14523l;
        aVar.f14543m = this.f14525n;
        aVar.f14544n = this.f14526o;
        aVar.f14545o = this.f14527p;
        aVar.f14546p = this.f14529r;
        aVar.f14547q = this.f14530s;
        return aVar;
    }

    public final void g(int i10, String str) {
        if (str != null) {
            if (this.f14514c == null) {
                this.f14514c = new i(this.f14513b);
            }
            this.f14514c.c(i10, str);
        } else {
            this.f14514c = null;
        }
        this.f14515d = null;
        this.f14529r.setIPAndPort(str, i10);
    }

    public final void h(boolean z10) {
        if (this.f14514c == null) {
            this.f14514c = new i(this.f14513b);
        }
        i iVar = this.f14514c;
        String str = z10 ? "https" : "http";
        if (!iVar.f16362h && !str.equalsIgnoreCase(iVar.f16355a)) {
            iVar.f16355a = str;
            String str2 = iVar.f16359e;
            String strB = q.b(str, ":", str2.substring(str2.indexOf(WVUtils.URL_SEPARATOR)));
            iVar.f16359e = strB;
            iVar.f16360f = q.b(str, ":", iVar.f16360f.substring(strB.indexOf(WVUtils.URL_SEPARATOR)));
        }
        this.f14515d = null;
    }
}
