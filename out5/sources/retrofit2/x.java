package retrofit2;

import com.taobao.tao.image.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.c0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final okhttp3.t b;

    @Nullable
    public String c;

    @Nullable
    public okhttp3.t.a d;
    public final okhttp3.y.a e = new okhttp3.y.a();
    public final okhttp3.s.a f;

    @Nullable
    public okhttp3.v g;
    public final boolean h;

    @Nullable
    public final okhttp3.w.a i;

    @Nullable
    public final okhttp3.r.a j;

    @Nullable
    public c0 k;

    public static class a extends c0 {
        public final c0 b;
        public final okhttp3.v c;

        public a(c0 c0Var, okhttp3.v vVar) {
            this.b = c0Var;
            this.c = vVar;
        }

        @Override // okhttp3.c0
        public final long a() throws IOException {
            return this.b.a();
        }

        @Override // okhttp3.c0
        public final okhttp3.v b() {
            return this.c;
        }

        @Override // okhttp3.c0
        public final void d(gz1.i iVar) throws IOException {
            this.b.d(iVar);
        }
    }

    public x(String str, okhttp3.t tVar, @Nullable String str2, @Nullable okhttp3.s sVar, @Nullable okhttp3.v vVar, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = tVar;
        this.c = str2;
        this.g = vVar;
        this.h = z;
        if (sVar != null) {
            this.f = sVar.e();
        } else {
            this.f = new okhttp3.s.a();
        }
        if (z2) {
            this.j = new okhttp3.r.a();
        } else if (z3) {
            okhttp3.w.a aVar = new okhttp3.w.a();
            this.i = aVar;
            aVar.a(okhttp3.w.g);
        }
    }

    public final void a(String name, String str, boolean z) {
        okhttp3.r.a aVar = this.j;
        if (!z) {
            aVar.a(name, str);
            return;
        }
        aVar.getClass();
        kotlin.jvm.internal.i.f(name, "name");
        ArrayList arrayList = aVar.a;
        okhttp3.t.b bVar = okhttp3.t.l;
        arrayList.add(okhttp3.t.b.a(bVar, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
        aVar.b.add(okhttp3.t.b.a(bVar, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
    }

    public final void b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f.a(str, str2);
            return;
        }
        try {
            okhttp3.v.f.getClass();
            this.g = okhttp3.v.a.a(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Malformed content type: ", str2), e);
        }
    }

    public final void c(String name, @Nullable String str, boolean z) {
        String str2 = this.c;
        if (str2 != null) {
            okhttp3.t tVar = this.b;
            okhttp3.t.a aVarG = tVar.g(str2);
            this.d = aVarG;
            if (aVarG == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + tVar + ", Relative: " + this.c);
            }
            this.c = null;
        }
        if (z) {
            this.d.a(name, str);
            return;
        }
        okhttp3.t.a aVar = this.d;
        aVar.getClass();
        kotlin.jvm.internal.i.f(name, "name");
        if (aVar.g == null) {
            aVar.g = new ArrayList();
        }
        ArrayList arrayList = aVar.g;
        kotlin.jvm.internal.i.c(arrayList);
        okhttp3.t.b bVar = okhttp3.t.l;
        arrayList.add(okhttp3.t.b.a(bVar, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219));
        ArrayList arrayList2 = aVar.g;
        kotlin.jvm.internal.i.c(arrayList2);
        arrayList2.add(str != null ? okhttp3.t.b.a(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219) : null);
    }
}
