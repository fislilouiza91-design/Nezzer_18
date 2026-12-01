package cy1;

import android.text.TextUtils;
import aq0.a0;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public final String a;
    public final String b;
    public final Map<String, String> c;
    public final ParcelableRequestBodyImpl d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;

    @Deprecated
    public final int k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final int p;
    public final Object q;
    public final String r;
    public String s;
    public Map<String, String> t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;

    /* JADX INFO: renamed from: cy1.a$a, reason: collision with other inner class name */
    public static class C0066a {
        public String a;
        public ParcelableRequestBodyImpl d;
        public String e;
        public int j;

        @Deprecated
        public int k;
        public String l;
        public String m;
        public String n;
        public String o;
        public int p;
        public Object q;
        public String r;
        public boolean u;
        public int f = 0;
        public int g = 0;
        public int h = 0;
        public int i = 0;
        public boolean s = true;
        public boolean t = false;
        public boolean v = false;
        public String b = "GET";
        public Map<String, String> c = new HashMap();

        public final a a() {
            if (this.a != null) {
                return new a(this);
            }
            throw new IllegalStateException("url == null");
        }

        public final void b(String str, ParcelableRequestBodyImpl parcelableRequestBodyImpl) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            this.b = str;
            this.d = parcelableRequestBodyImpl;
        }
    }

    public a(C0066a c0066a) {
        this.a = c0066a.a;
        this.b = c0066a.b;
        this.c = c0066a.c;
        this.d = c0066a.d;
        this.e = c0066a.e;
        this.f = c0066a.f;
        this.g = c0066a.g;
        this.j = c0066a.j;
        this.k = c0066a.k;
        this.l = c0066a.l;
        this.n = c0066a.m;
        this.m = c0066a.n;
        this.o = c0066a.o;
        this.p = c0066a.p;
        this.q = c0066a.q;
        this.r = c0066a.r;
        this.u = c0066a.s;
        this.v = c0066a.t;
        this.x = c0066a.v;
        this.w = c0066a.u;
        this.h = c0066a.h;
        this.i = c0066a.i;
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "Request{ url=");
        sbA.append(this.a);
        sbA.append(", method=");
        sbA.append(this.b);
        sbA.append(", appKey=");
        sbA.append(this.m);
        sbA.append(", authCode=");
        sbA.append(this.o);
        sbA.append(", headers=");
        sbA.append(this.c);
        sbA.append(", body=");
        sbA.append(this.d);
        sbA.append(", seqNo=");
        sbA.append(this.e);
        sbA.append(", connectTimeoutMills=");
        sbA.append(this.f);
        sbA.append(", readTimeoutMills=");
        sbA.append(this.g);
        sbA.append(", retryTimes=");
        sbA.append(this.j);
        sbA.append(", bizId=");
        String strValueOf = this.l;
        if (TextUtils.isEmpty(strValueOf)) {
            strValueOf = String.valueOf(this.k);
        }
        sbA.append(strValueOf);
        sbA.append(", pTraceId=");
        sbA.append(this.n);
        sbA.append(", env=");
        sbA.append(this.p);
        sbA.append(", reqContext=");
        sbA.append(this.q);
        sbA.append(", api=");
        return a0.b(sbA, this.r, "}");
    }
}
