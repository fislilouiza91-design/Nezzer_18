package e2;

import android.view.View;
import androidx.annotation.RestrictTo;
import e2.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b<T extends b<T>> implements e2.a.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0506b f51839l = new C0506b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f51840m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f51841n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e f51842o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f51843p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f51844q = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f51845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f51846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f51847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.progressindicator.g f51848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.progressindicator.g.a f51849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f51850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f51851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f51852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f51853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<h> f51854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<i> f51855k;

    public static class a extends j {
    }

    /* JADX INFO: renamed from: e2.b$b, reason: collision with other inner class name */
    public static class C0506b extends j {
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
        public float f51856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f51857b;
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
        com.google.android.material.progressindicator.g.a aVar = com.google.android.material.progressindicator.g.f45603r;
        this.f51845a = 0.0f;
        this.f51846b = Float.MAX_VALUE;
        this.f51847c = false;
        this.f51850f = false;
        this.f51851g = -3.4028235E38f;
        this.f51852h = 0L;
        this.f51854j = new ArrayList<>();
        this.f51855k = new ArrayList<>();
        this.f51848d = gVar;
        this.f51849e = aVar;
        if (aVar == f51841n || aVar == f51842o || aVar == f51843p) {
            this.f51853i = 0.1f;
            return;
        }
        if (aVar == f51844q) {
            this.f51853i = 0.00390625f;
        } else if (aVar == f51839l || aVar == f51840m) {
            this.f51853i = 0.00390625f;
        } else {
            this.f51853i = 1.0f;
        }
    }

    @Override // e2.a.b
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean a(long j12) {
        boolean z12;
        long j13 = this.f51852h;
        if (j13 == 0) {
            this.f51852h = j12;
            c(this.f51846b);
            return false;
        }
        long j14 = j12 - j13;
        this.f51852h = j12;
        e2.d dVar = (e2.d) this;
        if (dVar.f51859s != Float.MAX_VALUE) {
            e2.e eVar = dVar.f51858r;
            double d12 = eVar.f51868i;
            long j15 = j14 / 2;
            g gVarA = eVar.a(j15, dVar.f51846b, dVar.f51845a);
            e2.e eVar2 = dVar.f51858r;
            eVar2.f51868i = dVar.f51859s;
            dVar.f51859s = Float.MAX_VALUE;
            g gVarA2 = eVar2.a(j15, gVarA.f51856a, gVarA.f51857b);
            dVar.f51846b = gVarA2.f51856a;
            dVar.f51845a = gVarA2.f51857b;
        } else {
            g gVarA3 = dVar.f51858r.a(j14, dVar.f51846b, dVar.f51845a);
            dVar.f51846b = gVarA3.f51856a;
            dVar.f51845a = gVarA3.f51857b;
        }
        float fMax = Math.max(dVar.f51846b, dVar.f51851g);
        dVar.f51846b = fMax;
        float fMin = Math.min(fMax, Float.MAX_VALUE);
        dVar.f51846b = fMin;
        float f12 = dVar.f51845a;
        e2.e eVar3 = dVar.f51858r;
        eVar3.getClass();
        if (Math.abs(f12) >= eVar3.f51864e || Math.abs(fMin - ((float) eVar3.f51868i)) >= eVar3.f51863d) {
            z12 = false;
        } else {
            dVar.f51846b = (float) dVar.f51858r.f51868i;
            dVar.f51845a = 0.0f;
            z12 = true;
        }
        float fMin2 = Math.min(this.f51846b, Float.MAX_VALUE);
        this.f51846b = fMin2;
        float fMax2 = Math.max(fMin2, this.f51851g);
        this.f51846b = fMax2;
        c(fMax2);
        if (z12) {
            b(false);
        }
        return z12;
    }

    public final void b(boolean z12) {
        ArrayList<h> arrayList;
        int i12 = 0;
        this.f51850f = false;
        ThreadLocal<e2.a> threadLocal = e2.a.f51828f;
        if (threadLocal.get() == null) {
            threadLocal.set(new e2.a());
        }
        e2.a aVar = threadLocal.get();
        aVar.f51829a.remove(this);
        ArrayList<e2.a.b> arrayList2 = aVar.f51830b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            aVar.f51833e = true;
        }
        this.f51852h = 0L;
        this.f51847c = false;
        while (true) {
            arrayList = this.f51854j;
            if (i12 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i12) != null) {
                arrayList.get(i12).a();
            }
            i12++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void c(float f12) {
        ArrayList<i> arrayList;
        this.f51849e.getClass();
        this.f51848d.setIndicatorFraction(f12 / 10000.0f);
        int i12 = 0;
        while (true) {
            arrayList = this.f51855k;
            if (i12 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i12) != null) {
                arrayList.get(i12).a();
            }
            i12++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }
}
