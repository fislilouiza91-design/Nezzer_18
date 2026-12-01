package gv;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.MainThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.sdk.monitor.ErrorInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();

    @NotNull
    public static final Field f;

    @NotNull
    public final Choreographer a;

    @NotNull
    public final ArrayList b;

    @NotNull
    public final WeakReference<View> c;

    @NotNull
    public final a0.b d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @MainThread
        public final void a(@NotNull View view, @NotNull Choreographer choreographer, @NotNull z zVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "55032240")) {
                iSurgeon.surgeon$dispatch("55032240", new Object[]{this, view, choreographer, zVar});
                return;
            }
            kotlin.jvm.internal.i.f(choreographer, "choreographer");
            kotlin.jvm.internal.i.f(zVar, "delegate");
            e eVar = (e) view.getTag(2131365050);
            if (eVar != null) {
                eVar.b(zVar);
                return;
            }
            e eVar2 = new e(view, choreographer, kotlin.collections.r.i(new z[]{zVar}));
            view.getViewTreeObserver().addOnPreDrawListener(eVar2);
            view.setTag(2131365050, eVar2);
        }

        @NotNull
        public final Field b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1197514853") ? (Field) iSurgeon.surgeon$dispatch("1197514853", new Object[]{this}) : e.f;
        }

        public final long c(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1974909128")) {
                return ((Long) iSurgeon.surgeon$dispatch("1974909128", new Object[]{this, view})).longValue();
            }
            y.a aVar = y.a;
            if (aVar.a() < 0) {
                Window window = null;
                if ((view == null ? null : view.getContext()) instanceof Activity) {
                    Context context = view.getContext();
                    if (context == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                    }
                    window = ((Activity) context).getWindow();
                }
                float f = 60.0f;
                float refreshRate = window != null ? window.getWindowManager().getDefaultDisplay().getRefreshRate() : 60.0f;
                if (refreshRate >= 30.0f && refreshRate <= 200.0f) {
                    f = refreshRate;
                }
                aVar.b((long) ((SecExceptionCode.SEC_ERROR_ATLAS_ENC / f) * ErrorInfo.SUB_CODE_BASE));
            }
            return aVar.a();
        }

        @MainThread
        public final void d(@NotNull View view, @NotNull z zVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "950767226")) {
                iSurgeon.surgeon$dispatch("950767226", new Object[]{this, view, zVar});
                return;
            }
            kotlin.jvm.internal.i.f(zVar, "delegate");
            e eVar = (e) view.getTag(2131365050);
            if (eVar == null) {
                return;
            }
            eVar.d(zVar);
            if (eVar.c().isEmpty()) {
                view.getViewTreeObserver().removeOnPreDrawListener(eVar);
                view.setTag(2131365050, null);
            }
        }
    }

    static {
        Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
        kotlin.jvm.internal.i.e(declaredField, "Choreographer::class.jav…ld(\"mLastFrameTimeNanos\")");
        f = declaredField;
        declaredField.setAccessible(true);
    }

    public e(@NotNull View view, @NotNull Choreographer choreographer, @NotNull ArrayList arrayList) {
        kotlin.jvm.internal.i.f(choreographer, "choreographer");
        this.a = choreographer;
        this.b = arrayList;
        this.c = new WeakReference<>(view);
        this.d = a0.f.b(view);
    }

    public static void a(View view, e eVar, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545756370")) {
            iSurgeon.surgeon$dispatch("-1545756370", new Object[]{view, eVar, Long.valueOf(j)});
            return;
        }
        long jNanoTime = System.nanoTime();
        long jC = e.c(view);
        synchronized (eVar) {
            try {
                Iterator<z> it = eVar.c().iterator();
                while (it.hasNext()) {
                    long j2 = j;
                    it.next().a(j2, jNanoTime - j, jC);
                    j = j2;
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        a0 a0VarA = (InstrumentAPI.support(iSurgeon2, "1189911778") ? (a0.b) iSurgeon2.surgeon$dispatch("1189911778", new Object[]{eVar}) : eVar.d).a();
        if (a0VarA == null) {
            return;
        }
        a0VarA.b();
    }

    public final void b(@NotNull z zVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599337158")) {
            iSurgeon.surgeon$dispatch("-1599337158", new Object[]{this, zVar});
            return;
        }
        kotlin.jvm.internal.i.f(zVar, "delegate");
        synchronized (this) {
            c().add(zVar);
        }
    }

    @NotNull
    public final List<z> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "289683654") ? (List) iSurgeon.surgeon$dispatch("289683654", new Object[]{this}) : this.b;
    }

    @MainThread
    public final void d(@NotNull z zVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899522453")) {
            iSurgeon.surgeon$dispatch("899522453", new Object[]{this, zVar});
            return;
        }
        kotlin.jvm.internal.i.f(zVar, "delegate");
        synchronized (this) {
            c().remove(zVar);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() throws IllegalAccessException {
        final long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131312243")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2131312243", new Object[]{this})).booleanValue();
        }
        final View view = this.c.get();
        if (view != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1256913613")) {
                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("1256913613", new Object[]{this})).longValue();
            } else {
                Object obj = f.get(this.a);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                jLongValue = ((Long) obj).longValue();
            }
            Handler handler = view.getHandler();
            Message messageObtain = Message.obtain(view.getHandler(), new Runnable() { // from class: gv.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.a(view, this, jLongValue);
                }
            });
            if (Build.VERSION.SDK_INT >= 22) {
                androidx.core.os.v.a.b(messageObtain, true);
            } else if (androidx.core.os.v.a) {
                try {
                    androidx.core.os.v.a.b(messageObtain, true);
                } catch (NoSuchMethodError unused) {
                    androidx.core.os.v.a = false;
                }
            }
            kotlin.l lVar = kotlin.l.a;
            handler.sendMessageAtFrontOfQueue(messageObtain);
        }
        return true;
    }
}
