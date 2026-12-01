package gv;

import android.os.Handler;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.MainThread;
import androidx.annotation.RequiresApi;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@RequiresApi(24)
public final class c implements Window.OnFrameMetricsAvailableListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @Nullable
    public static Handler c;

    @NotNull
    public final ArrayList a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @RequiresApi(24)
        @MainThread
        public final void a(@NotNull Window window, @NotNull s sVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1890672908")) {
                iSurgeon.surgeon$dispatch("-1890672908", new Object[]{this, window, sVar});
                return;
            }
            kotlin.jvm.internal.i.f(window, "window");
            kotlin.jvm.internal.i.f(sVar, "delegate");
            c cVar = (c) window.getDecorView().getTag(2131365050);
            if (cVar != null) {
                cVar.a(sVar);
                return;
            }
            c cVar2 = new c(kotlin.collections.r.i(new Window.OnFrameMetricsAvailableListener[]{sVar}));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if ((InstrumentAPI.support(iSurgeon2, "-1748619100") ? (Handler) iSurgeon2.surgeon$dispatch("-1748619100", new Object[]{this}) : c.c) == null) {
                Handler handler = new Handler(androidx.core.app.a0.b("FrameMetricsAggregator").getLooper());
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1454899834")) {
                    iSurgeon3.surgeon$dispatch("-1454899834", new Object[]{this, handler});
                } else {
                    c.c = handler;
                }
            }
            window.getDecorView().setTag(2131365050, cVar2);
            ISurgeon iSurgeon4 = $surgeonFlag;
            window.addOnFrameMetricsAvailableListener(cVar2, InstrumentAPI.support(iSurgeon4, "-1748619100") ? (Handler) iSurgeon4.surgeon$dispatch("-1748619100", new Object[]{this}) : c.c);
        }

        @RequiresApi(24)
        @MainThread
        public final void b(@NotNull Window window, @NotNull s sVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1258507962")) {
                iSurgeon.surgeon$dispatch("1258507962", new Object[]{this, window, sVar});
                return;
            }
            kotlin.jvm.internal.i.f(window, "window");
            kotlin.jvm.internal.i.f(sVar, "delegate");
            c cVar = (c) window.getDecorView().getTag(2131365050);
            if (cVar != null) {
                cVar.c(sVar);
                if (cVar.b().isEmpty()) {
                    try {
                        window.removeOnFrameMetricsAvailableListener(cVar);
                        window.getDecorView().setTag(2131365050, null);
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            }
        }
    }

    public c(@NotNull ArrayList arrayList) {
        this.a = arrayList;
    }

    @MainThread
    public final void a(@NotNull s sVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604406339")) {
            iSurgeon.surgeon$dispatch("604406339", new Object[]{this, sVar});
            return;
        }
        kotlin.jvm.internal.i.f(sVar, "delegate");
        synchronized (this) {
            b().add(sVar);
        }
    }

    @NotNull
    public final List<Window.OnFrameMetricsAvailableListener> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-150990666") ? (List) iSurgeon.surgeon$dispatch("-150990666", new Object[]{this}) : this.a;
    }

    @MainThread
    public final void c(@NotNull s sVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510346494")) {
            iSurgeon.surgeon$dispatch("510346494", new Object[]{this, sVar});
            return;
        }
        kotlin.jvm.internal.i.f(sVar, "delegate");
        synchronized (this) {
            b().remove(sVar);
        }
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(@Nullable Window window, @Nullable FrameMetrics frameMetrics, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418003324")) {
            iSurgeon.surgeon$dispatch("418003324", new Object[]{this, window, frameMetrics, Integer.valueOf(i)});
            return;
        }
        synchronized (this) {
            try {
                Iterator<Window.OnFrameMetricsAvailableListener> it = b().iterator();
                while (it.hasNext()) {
                    com.google.android.gms.internal.auth.v.a(androidx.browser.trusted.c.b(it.next()), window, frameMetrics, i);
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
