package com.aliexpress.android.aeflash.health.rendering;

import android.app.Activity;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import gv.f;
import gv.g;
import gv.h;
import gv.i;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ViewTreeObserver.OnScrollChangedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long A;
    public int B;
    public long C;
    public long D;
    public int E;
    public long F;
    public long G;
    public long H;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final a c;

    @NotNull
    public final i d;
    public final float e;
    public final long f;

    @NotNull
    public ArrayList<f> g;

    @NotNull
    public ArrayList<Long> h;
    public int i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public boolean r;
    public int s;
    public long t;
    public int u;
    public long v;
    public int w;
    public long x;
    public boolean y;
    public int z;

    public interface a {
        void a(@NotNull String str, @NotNull String str2, @NotNull String str3, float f, long j, int i, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i2, long j9, int i3, long j11, int i4, long j12, int i5, long j13, int i6, long j14, int i7, long j15, long j16, long j17, long j18, boolean z, long j19, @NotNull ArrayList arrayList, @NotNull ArrayList arrayList2);
    }

    public b(@NotNull String str, @NotNull String str2, @NotNull Activity activity, @NotNull a aVar) {
        WindowManager windowManager;
        Display defaultDisplay;
        kotlin.jvm.internal.i.f(aVar, "onJankReportListener");
        this.a = str;
        this.b = str2;
        this.c = aVar;
        androidx.credentials.playservices.a aVar2 = new androidx.credentials.playservices.a(this, 3);
        i.a aVar3 = i.e;
        Window window = activity.getWindow();
        kotlin.jvm.internal.i.e(window, "activity.window");
        this.d = aVar3.a(window, aVar2);
        Float fValueOf = null;
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = activity.getDisplay();
            if (display != null) {
                fValueOf = Float.valueOf(display.getRefreshRate());
            }
        } else {
            Window window2 = activity.getWindow();
            if (window2 != null && (windowManager = window2.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                fValueOf = Float.valueOf(defaultDisplay.getRefreshRate());
            }
        }
        float fFloatValue = fValueOf == null ? 60.0f : fValueOf.floatValue();
        this.e = fFloatValue;
        this.f = (long) (1.0E9f / fFloatValue);
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.r = true;
    }

    public static void a(b bVar, f fVar) {
        long jI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199745569")) {
            iSurgeon.surgeon$dispatch("-199745569", new Object[]{bVar, fVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "this$0");
        kotlin.jvm.internal.i.f(fVar, "frameData");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "922620327")) {
            jI = ((Long) iSurgeon2.surgeon$dispatch("922620327", new Object[]{bVar, fVar})).longValue();
        } else if (fVar instanceof h) {
            jI = ((h) fVar).o();
        } else {
            jI = fVar instanceof g ? ((g) fVar).i() : fVar.b();
        }
        if (jI < 0 || jI >= 4611686018427387903L) {
            return;
        }
        bVar.i++;
        bVar.h.add(Long.valueOf(jI));
        bVar.j += jI;
        boolean z = fVar instanceof g;
        if (z) {
            g gVar = (g) fVar;
            bVar.l = gVar.l() + bVar.l;
            bVar.m = gVar.j() + bVar.m;
            bVar.n = gVar.k() + bVar.n;
            bVar.o = gVar.h() + bVar.o;
            bVar.p = gVar.h() + bVar.p;
            if (gVar.k() > 500000) {
                bVar.s++;
                bVar.t += jI;
                if (bVar.H == 0) {
                    bVar.H = System.nanoTime();
                }
                if (jI > 700000000) {
                    bVar.w++;
                    bVar.x += jI;
                }
            }
        }
        if (bVar.y) {
            bVar.z++;
            bVar.A += jI;
            if (bVar.G == 0) {
                bVar.G = System.nanoTime();
            }
            if (fVar.e()) {
                bVar.B++;
                bVar.C += jI;
            }
            if (jI > 700000000) {
                bVar.E++;
                bVar.F += jI;
            }
            bVar.D = Math.max(jI - bVar.f, 0L) + bVar.D;
            bVar.y = false;
        }
        if (fVar.e()) {
            bVar.k += jI;
            if (z && ((g) fVar).k() > 500000) {
                bVar.u++;
                bVar.v += jI;
            }
            bVar.g.add(fVar.a());
            if (bVar.g.size() >= 1000) {
                e(bVar);
            }
        }
    }

    public static void e(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476160740")) {
            iSurgeon.surgeon$dispatch("1476160740", new Object[]{bVar, "Frames", InitSecurityBridge.BLANK_STRING});
            return;
        }
        ArrayList arrayList = new ArrayList(bVar.h);
        ArrayList arrayList2 = new ArrayList(bVar.g);
        int i = bVar.i;
        long j = bVar.j >> 20;
        long j2 = bVar.k >> 20;
        long j3 = bVar.l >> 20;
        long j4 = bVar.m >> 20;
        long j5 = bVar.n >> 20;
        long j6 = bVar.o >> 20;
        long j7 = bVar.p >> 20;
        int i2 = bVar.u;
        long j8 = bVar.v >> 20;
        int i3 = bVar.s;
        long j9 = bVar.t >> 20;
        int i4 = bVar.w;
        long j11 = bVar.x >> 20;
        int i5 = bVar.z;
        long j12 = bVar.A >> 20;
        int i6 = bVar.B;
        long j13 = bVar.C >> 20;
        int i7 = bVar.E;
        long j14 = bVar.F >> 20;
        long j15 = bVar.D >> 20;
        long jNanoTime = System.nanoTime();
        long j16 = bVar.q;
        long j17 = (jNanoTime - j16) >> 20;
        long j18 = j16 >> 20;
        long j19 = bVar.G - j16;
        bVar.c.a("Frames", bVar.a, bVar.b, bVar.e, j18, i, j, j2, j3, j4, j5, j6, j7, i2, j8, i3, j9, i4, j11, i5, j12, i6, j13, i7, j14, j15, j19 > 0 ? j19 >> 20 : -1L, j19 > 0 ? (bVar.H - j16) >> 20 : -1L, bVar.r, j17, arrayList, arrayList2);
        bVar.g = new ArrayList<>();
        bVar.h = new ArrayList<>();
        bVar.i = 0;
        bVar.j = 0L;
        bVar.k = 0L;
        bVar.l = 0L;
        bVar.m = 0L;
        bVar.n = 0L;
        bVar.o = 0L;
        bVar.p = 0L;
        bVar.u = 0;
        bVar.v = 0L;
        bVar.s = 0;
        bVar.t = 0L;
        bVar.w = 0;
        bVar.x = 0L;
        bVar.z = 0;
        bVar.A = 0L;
        bVar.B = 0;
        bVar.C = 0L;
        bVar.E = 0;
        bVar.F = 0L;
        bVar.D = 0L;
        bVar.G = 0L;
        bVar.H = 0L;
        bVar.q = System.nanoTime();
        bVar.r = false;
    }

    public final void b(@Nullable Activity activity, @Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248312281")) {
            iSurgeon.surgeon$dispatch("-248312281", new Object[]{this, activity, bVar});
            return;
        }
        try {
            ViewTreeObserver viewTreeObserverD = d(activity);
            if (viewTreeObserverD != null && viewTreeObserverD.isAlive()) {
                viewTreeObserverD.addOnScrollChangedListener(bVar);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final i c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1992259366") ? (i) iSurgeon.surgeon$dispatch("-1992259366", new Object[]{this}) : this.d;
    }

    public final ViewTreeObserver d(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587346590")) {
            return (ViewTreeObserver) iSurgeon.surgeon$dispatch("-1587346590", new Object[]{this, activity});
        }
        Window window = activity.getWindow();
        if (window == null) {
            return null;
        }
        View decorView = window.getDecorView();
        kotlin.jvm.internal.i.e(decorView, "window.decorView");
        return decorView.getViewTreeObserver();
    }

    public final void f(@Nullable Activity activity, @Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617478594")) {
            iSurgeon.surgeon$dispatch("617478594", new Object[]{this, activity, bVar});
            return;
        }
        try {
            ViewTreeObserver viewTreeObserverD = d(activity);
            if (viewTreeObserverD != null) {
                viewTreeObserverD.removeOnScrollChangedListener(bVar);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void g(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718059368")) {
            iSurgeon.surgeon$dispatch("-718059368", new Object[]{this, Long.valueOf(j)});
        } else {
            this.q = j;
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114361303")) {
            iSurgeon.surgeon$dispatch("-114361303", new Object[]{this});
        } else {
            this.y = true;
        }
    }
}
