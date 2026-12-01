package dh0;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f51322a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f51324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final f f51325d = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f51323b = new AtomicBoolean(false);

    public static final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817268556")) {
            iSurgeon.surgeon$dispatch("-817268556", new Object[]{f51325d});
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(e.f51321a, 50L);
        }
    }

    @JvmStatic
    public static final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean z12 = false;
        if (InstrumentAPI.support(iSurgeon, "369739725")) {
            iSurgeon.surgeon$dispatch("369739725", new Object[0]);
            return;
        }
        boolean zI = i();
        f fVar = f51325d;
        if (zI && fVar.e()) {
            z12 = true;
        }
        if (Boolean.valueOf(z12).equals(f51322a)) {
            return;
        }
        fVar.k(z12);
    }

    @JvmStatic
    public static final void c() {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897046804")) {
            iSurgeon.surgeon$dispatch("-1897046804", new Object[0]);
            return;
        }
        try {
            if (f51323b.compareAndSet(false, true)) {
                f fVar = f51325d;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-663513091")) {
                    iSurgeon2.surgeon$dispatch("-663513091", new Object[]{fVar});
                } else {
                    com.aidc.immortal.a.f8351a.registerComponentCallbacks(new d());
                }
                fVar.m();
                b.f51314b.a();
            }
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            thM200exceptionOrNullimpl.printStackTrace();
        }
    }

    @JvmStatic
    public static final boolean d() {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean z12 = false;
        if (InstrumentAPI.support(iSurgeon, "1971662429")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1971662429", new Object[0])).booleanValue();
        }
        if (f51322a == null) {
            try {
                if (i() && f51325d.e()) {
                    z12 = true;
                }
                f51322a = Boolean.valueOf(z12);
                objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
            if (thM200exceptionOrNullimpl != null) {
                thM200exceptionOrNullimpl.printStackTrace();
                f51322a = Boolean.FALSE;
            }
        }
        return kotlin.jvm.internal.i.a(f51322a, Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1685851604") ? ((Boolean) iSurgeon.surgeon$dispatch("-1685851604", new Object[0])).booleanValue() : c.f51320c.d();
    }

    @JvmStatic
    public static final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1217654250") ? ((Boolean) iSurgeon.surgeon$dispatch("-1217654250", new Object[0])).booleanValue() : f51325d.f();
    }

    @JvmStatic
    public static final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725745938")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-725745938", new Object[0])).booleanValue();
        }
        if (f51324c == null) {
            AEApp aEApp = com.aidc.immortal.a.f8351a;
            kotlin.jvm.internal.i.e(aEApp, "ApplicationContext.getContext()");
            Resources resources = aEApp.getResources();
            kotlin.jvm.internal.i.e(resources, "ApplicationContext.getContext().resources");
            f51324c = Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
        }
        return kotlin.jvm.internal.i.a(f51324c, Boolean.TRUE);
    }

    @JvmStatic
    public static final void j(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251534151")) {
            iSurgeon.surgeon$dispatch("1251534151", new Object[]{view, Boolean.FALSE});
        } else {
            if (Build.VERSION.SDK_INT < 29 || view == null) {
                return;
            }
            view.setForceDarkAllowed(false);
        }
    }

    @JvmStatic
    public static final void l(boolean z12) {
        Object objM197constructorimpl;
        boolean z13 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031815229")) {
            iSurgeon.surgeon$dispatch("-1031815229", new Object[]{Boolean.valueOf(z12)});
            return;
        }
        try {
            c.f51320c.e(z12);
            if (i() && z12) {
                z13 = true;
            }
            if (kotlin.jvm.internal.i.a(f51322a, Boolean.valueOf(z13))) {
                return;
            }
            f51325d.k(z13);
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            thM200exceptionOrNullimpl.printStackTrace();
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439370412")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-439370412", new Object[]{this})).booleanValue();
        }
        return f() && g();
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821706500")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1821706500", new Object[]{this})).booleanValue();
        }
        try {
            if (c.f51320c.c()) {
                return !b.f51314b.a();
            }
        } catch (Throwable th2) {
            Throwable thA = s6.a.a(th2);
            if (thA != null) {
                thA.printStackTrace();
            }
        }
        return false;
    }

    public final void k(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200699846")) {
            iSurgeon.surgeon$dispatch("-200699846", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        f51322a = Boolean.valueOf(z12);
        l2.a.b(com.aidc.immortal.a.f8351a).d(new Intent("dark_mode_change_broadcast"));
        m();
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147892163")) {
            iSurgeon.surgeon$dispatch("1147892163", new Object[]{this});
        } else if (d()) {
            AppCompatDelegate.setDefaultNightMode(2);
        } else {
            AppCompatDelegate.setDefaultNightMode(1);
        }
    }
}
