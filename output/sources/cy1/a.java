package cy1;

import android.text.TextUtils;
import aq0.a0;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f50534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ParcelableRequestBodyImpl f50535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f50537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f50538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f50539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f50540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f50541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public final int f50542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f50543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f50544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f50545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f50546o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f50547p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f50548q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f50549r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f50550s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Map<String, String> f50551t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f50552u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f50553v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f50554w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f50555x;

    /* JADX INFO: renamed from: cy1.a$a, reason: collision with other inner class name */
    public static class C0477a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f50556a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ParcelableRequestBodyImpl f50559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f50560e;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f50565j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Deprecated
        public int f50566k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f50567l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f50568m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f50569n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f50570o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f50571p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Object f50572q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f50573r;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f50576u;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f50561f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f50562g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f50563h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f50564i = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f50574s = true;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f50575t = false;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f50577v = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f50557b = "GET";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Map<String, String> f50558c = new HashMap();

        public final a a() {
            if (this.f50556a != null) {
                return new a(this);
            }
            throw new IllegalStateException("url == null");
        }

        public final void b(String str, ParcelableRequestBodyImpl parcelableRequestBodyImpl) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            this.f50557b = str;
            this.f50559d = parcelableRequestBodyImpl;
        }
    }

    public a(C0477a c0477a) {
        this.f50532a = c0477a.f50556a;
        this.f50533b = c0477a.f50557b;
        this.f50534c = c0477a.f50558c;
        this.f50535d = c0477a.f50559d;
        this.f50536e = c0477a.f50560e;
        this.f50537f = c0477a.f50561f;
        this.f50538g = c0477a.f50562g;
        this.f50541j = c0477a.f50565j;
        this.f50542k = c0477a.f50566k;
        this.f50543l = c0477a.f50567l;
        this.f50545n = c0477a.f50568m;
        this.f50544m = c0477a.f50569n;
        this.f50546o = c0477a.f50570o;
        this.f50547p = c0477a.f50571p;
        this.f50548q = c0477a.f50572q;
        this.f50549r = c0477a.f50573r;
        this.f50552u = c0477a.f50574s;
        this.f50553v = c0477a.f50575t;
        this.f50555x = c0477a.f50577v;
        this.f50554w = c0477a.f50576u;
        this.f50539h = c0477a.f50563h;
        this.f50540i = c0477a.f50564i;
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "Request{ url=");
        sbA.append(this.f50532a);
        sbA.append(", method=");
        sbA.append(this.f50533b);
        sbA.append(", appKey=");
        sbA.append(this.f50544m);
        sbA.append(", authCode=");
        sbA.append(this.f50546o);
        sbA.append(", headers=");
        sbA.append(this.f50534c);
        sbA.append(", body=");
        sbA.append(this.f50535d);
        sbA.append(", seqNo=");
        sbA.append(this.f50536e);
        sbA.append(", connectTimeoutMills=");
        sbA.append(this.f50537f);
        sbA.append(", readTimeoutMills=");
        sbA.append(this.f50538g);
        sbA.append(", retryTimes=");
        sbA.append(this.f50541j);
        sbA.append(", bizId=");
        String strValueOf = this.f50543l;
        if (TextUtils.isEmpty(strValueOf)) {
            strValueOf = String.valueOf(this.f50542k);
        }
        sbA.append(strValueOf);
        sbA.append(", pTraceId=");
        sbA.append(this.f50545n);
        sbA.append(", env=");
        sbA.append(this.f50547p);
        sbA.append(", reqContext=");
        sbA.append(this.f50548q);
        sbA.append(", api=");
        return a0.b(sbA, this.f50549r, "}");
    }
}
