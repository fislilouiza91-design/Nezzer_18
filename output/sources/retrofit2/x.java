package retrofit2;

import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.tao.image.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.c0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f67323l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F'};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f67324m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okhttp3.t f67326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f67327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public okhttp3.t.a f67328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final okhttp3.y.a f67329e = new okhttp3.y.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final okhttp3.s.a f67330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public okhttp3.v f67331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f67332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final okhttp3.w.a f67333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final okhttp3.r.a f67334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public c0 f67335k;

    public static class a extends c0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c0 f67336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final okhttp3.v f67337c;

        public a(c0 c0Var, okhttp3.v vVar) {
            this.f67336b = c0Var;
            this.f67337c = vVar;
        }

        @Override // okhttp3.c0
        public final long a() throws IOException {
            return this.f67336b.a();
        }

        @Override // okhttp3.c0
        public final okhttp3.v b() {
            return this.f67337c;
        }

        @Override // okhttp3.c0
        public final void d(gz1.i iVar) throws IOException {
            this.f67336b.d(iVar);
        }
    }

    public x(String str, okhttp3.t tVar, @Nullable String str2, @Nullable okhttp3.s sVar, @Nullable okhttp3.v vVar, boolean z12, boolean z13, boolean z14) {
        this.f67325a = str;
        this.f67326b = tVar;
        this.f67327c = str2;
        this.f67331g = vVar;
        this.f67332h = z12;
        if (sVar != null) {
            this.f67330f = sVar.e();
        } else {
            this.f67330f = new okhttp3.s.a();
        }
        if (z13) {
            this.f67334j = new okhttp3.r.a();
        } else if (z14) {
            okhttp3.w.a aVar = new okhttp3.w.a();
            this.f67333i = aVar;
            aVar.a(okhttp3.w.f64773g);
        }
    }

    public final void a(String name, String str, boolean z12) {
        okhttp3.r.a aVar = this.f67334j;
        if (!z12) {
            aVar.a(name, str);
            return;
        }
        aVar.getClass();
        kotlin.jvm.internal.i.f(name, "name");
        ArrayList arrayList = aVar.f64741a;
        okhttp3.t.b bVar = okhttp3.t.f64747l;
        arrayList.add(okhttp3.t.b.a(bVar, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
        aVar.f64742b.add(okhttp3.t.b.a(bVar, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
    }

    public final void b(String str, String str2) {
        if (!HttpUrlTransport.HEADER_CONTENT_TYPE.equalsIgnoreCase(str)) {
            this.f67330f.a(str, str2);
            return;
        }
        try {
            okhttp3.v.f64768f.getClass();
            this.f67331g = okhttp3.v.a.a(str2);
        } catch (IllegalArgumentException e12) {
            throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Malformed content type: ", str2), e12);
        }
    }

    public final void c(String name, @Nullable String str, boolean z12) {
        String str2 = this.f67327c;
        if (str2 != null) {
            okhttp3.t tVar = this.f67326b;
            okhttp3.t.a aVarG = tVar.g(str2);
            this.f67328d = aVarG;
            if (aVarG == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + tVar + ", Relative: " + this.f67327c);
            }
            this.f67327c = null;
        }
        if (z12) {
            this.f67328d.a(name, str);
            return;
        }
        okhttp3.t.a aVar = this.f67328d;
        aVar.getClass();
        kotlin.jvm.internal.i.f(name, "name");
        if (aVar.f64764g == null) {
            aVar.f64764g = new ArrayList();
        }
        ArrayList arrayList = aVar.f64764g;
        kotlin.jvm.internal.i.c(arrayList);
        okhttp3.t.b bVar = okhttp3.t.f64747l;
        arrayList.add(okhttp3.t.b.a(bVar, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219));
        ArrayList arrayList2 = aVar.f64764g;
        kotlin.jvm.internal.i.c(arrayList2);
        arrayList2.add(str != null ? okhttp3.t.b.a(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219) : null);
    }
}
