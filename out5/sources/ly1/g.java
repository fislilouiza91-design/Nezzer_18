package ly1;

import android.os.Handler;
import android.text.TextUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements by1.e {
    public final gy1.g a;
    public final hy1.g b;
    public boolean c = false;

    public g(gy1.g gVar) {
        this.a = gVar;
        hy1.g gVar2 = gVar.j.d.E;
        if (gVar2 != null) {
            this.b = gVar2;
        }
    }

    public static void b(g gVar, String str) {
        gy1.g gVar2 = gVar.a;
        by1.c.a aVar = gVar2.j.d.C;
        cy1.a aVar2 = gVar2.e;
        aVar2.getClass();
        cy1.a.C0066a c0066a = new cy1.a.C0066a();
        c0066a.f = 0;
        c0066a.g = 0;
        c0066a.h = 0;
        c0066a.i = 0;
        c0066a.s = true;
        c0066a.t = false;
        c0066a.v = false;
        c0066a.a = aVar2.a;
        c0066a.b = aVar2.b;
        c0066a.d = aVar2.d;
        c0066a.c = new HashMap(aVar2.c);
        c0066a.e = aVar2.e;
        c0066a.f = aVar2.f;
        c0066a.g = aVar2.g;
        c0066a.j = aVar2.j;
        c0066a.k = aVar2.k;
        c0066a.l = aVar2.l;
        c0066a.m = aVar2.n;
        c0066a.n = aVar2.m;
        c0066a.o = aVar2.o;
        c0066a.q = aVar2.q;
        c0066a.r = aVar2.r;
        c0066a.s = aVar2.u;
        c0066a.t = aVar2.v;
        c0066a.v = aVar2.x;
        c0066a.u = aVar2.w;
        c0066a.h = aVar2.h;
        c0066a.i = aVar2.i;
        if (str == null) {
            throw new IllegalArgumentException("url == null");
        }
        c0066a.a = str;
        cy1.a aVarA = c0066a.a();
        gVar2.e = aVarA;
        aVar.a(aVarA).b(new g(gVar2));
        gVar2.h.n++;
    }

    @Override // by1.e
    public final void a(cy1.c cVar) {
        gy1.g gVar = this.a;
        gy1.b bVar = gVar.d;
        bVar.getClass();
        bVar.z = gy1.b.c();
        d dVar = new d(this, cVar);
        Handler handler = gVar.a.handler;
        gVar.b.getClass();
        ny1.a.c(handler, dVar);
    }

    public final boolean c(String str) {
        if (!mtopsdk.mtop.util.a.c(str)) {
            return false;
        }
        gy1.f fVar = this.a.h;
        return fVar.g == 0 && !TextUtils.equals(fVar.l, SchedulerSupport.NONE);
    }

    public final boolean d(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        gy1.g gVar = this.a;
        return i >= 300 && i < 400 && i != 304 && gVar.h.n < 10 && gVar.a.allowRedirect;
    }
}
