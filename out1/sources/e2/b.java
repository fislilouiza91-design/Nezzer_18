package e2;

import android.view.View;
import androidx.annotation.RestrictTo;
import e2.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b<T extends b<T>> implements e2.a.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0112b f12985l = new C0112b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f12986m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f12987n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e f12988o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f12989p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f12990q = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.progressindicator.g f12994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.progressindicator.g.a f12995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f12997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f12998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f12999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<h> f13000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<i> f13001k;

    public static class a extends j {
    }

    /* JADX INFO: renamed from: e2.b$b, reason: collision with other inner class name */
    public static class C0112b extends j {
    }

    public static class c extends j {
    }

    public static class d extends j {
    }

    public static class e extends j {
    }

    public static class f extends j {
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f13002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f13003b;
    }

    public interface h {
        void a();
    }

    public interface i {
        void a();
    }

    public static abstract class j extends e2.c<View> {
    }

    public b(com.google.android.material.progressindicator.g gVar) {
        d dVar = com.google.android.material.progressindicator.g.r;
        this.f12991a = 0.0f;
        this.f12992b = Float.MAX_VALUE;
        this.f12993c = false;
        this.f12996f = false;
        this.f12997g = -3.4028235E38f;
        this.f12998h = 0L;
        this.f13000j = new ArrayList<>();
        this.f13001k = new ArrayList<>();
        this.f12994d = gVar;
        this.f12995e = dVar;
        if (dVar == f12987n || dVar == f12988o || dVar == f12989p) {
            this.f12999i = 0.1f;
            return;
        }
        if (dVar == f12990q) {
            this.f12999i = 0.00390625f;
        } else if (dVar == f12985l || dVar == f12986m) {
            this.f12999i = 0.00390625f;
        } else {
            this.f12999i = 1.0f;
        }
    }

    @Override // e2.a.b
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean a(long j10) {
        boolean z10;
        long j11 = this.f12998h;
        if (j11 == 0) {
            this.f12998h = j10;
            c(this.f12992b);
            return false;
        }
        long j12 = j10 - j11;
        this.f12998h = j10;
        e2.d dVar = (e2.d) this;
        if (dVar.f13005s != Float.MAX_VALUE) {
            e2.e eVar = dVar.f13004r;
            double d10 = eVar.f13014i;
            long j13 = j12 / 2;
            g gVarA = eVar.a(j13, dVar.f12992b, dVar.f12991a);
            e2.e eVar2 = dVar.f13004r;
            eVar2.f13014i = dVar.f13005s;
            dVar.f13005s = Float.MAX_VALUE;
            g gVarA2 = eVar2.a(j13, gVarA.f13002a, gVarA.f13003b);
            dVar.f12992b = gVarA2.f13002a;
            dVar.f12991a = gVarA2.f13003b;
        } else {
            g gVarA3 = dVar.f13004r.a(j12, dVar.f12992b, dVar.f12991a);
            dVar.f12992b = gVarA3.f13002a;
            dVar.f12991a = gVarA3.f13003b;
        }
        float fMax = Math.max(dVar.f12992b, dVar.f12997g);
        dVar.f12992b = fMax;
        float fMin = Math.min(fMax, Float.MAX_VALUE);
        dVar.f12992b = fMin;
        float f10 = dVar.f12991a;
        e2.e eVar3 = dVar.f13004r;
        eVar3.getClass();
        if (Math.abs(f10) >= eVar3.f13010e || Math.abs(fMin - ((float) eVar3.f13014i)) >= eVar3.f13009d) {
            z10 = false;
        } else {
            dVar.f12992b = (float) dVar.f13004r.f13014i;
            dVar.f12991a = 0.0f;
            z10 = true;
        }
        float fMin2 = Math.min(this.f12992b, Float.MAX_VALUE);
        this.f12992b = fMin2;
        float fMax2 = Math.max(fMin2, this.f12997g);
        this.f12992b = fMax2;
        c(fMax2);
        if (z10) {
            b(false);
        }
        return z10;
    }

    public final void b(boolean z10) {
        ArrayList<h> arrayList;
        int i10 = 0;
        this.f12996f = false;
        ThreadLocal<e2.a> threadLocal = e2.a.f12974f;
        if (threadLocal.get() == null) {
            threadLocal.set(new e2.a());
        }
        e2.a aVar = threadLocal.get();
        aVar.f12975a.remove(this);
        ArrayList<e2.a.b> arrayList2 = aVar.f12976b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            aVar.f12979e = true;
        }
        this.f12998h = 0L;
        this.f12993c = false;
        while (true) {
            arrayList = this.f13000j;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).a();
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void c(float f10) {
        ArrayList<i> arrayList;
        this.f12995e.getClass();
        com.google.android.material.progressindicator.g.h(this.f12994d, f10 / 10000.0f);
        int i10 = 0;
        while (true) {
            arrayList = this.f13001k;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).a();
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }
}
