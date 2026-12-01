package uf;

import android.os.Handler;
import android.os.Looper;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Handler f16477a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: uf.a$a, reason: collision with other inner class name */
    public static final class C0210a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0210a f16478a = new C0210a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public static final Handler f16479b = new Handler(a0.b("IO handler").getLooper());

        @Nullable
        public final Handler a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-658157528") ? (Handler) iSurgeon.surgeon$dispatch("-658157528", new Object[]{this}) : f16479b;
        }
    }

    @JvmStatic
    public static final void a(@Nullable Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779564028")) {
            iSurgeon.surgeon$dispatch("-779564028", new Object[]{runnable});
            return;
        }
        Handler handlerA = C0210a.f16478a.a();
        if (handlerA == null) {
            return;
        }
        handlerA.post(runnable);
    }

    @JvmStatic
    public static final void b(@Nullable Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "465768150")) {
            iSurgeon.surgeon$dispatch("465768150", new Object[]{runnable});
        } else {
            f16477a.post(runnable);
        }
    }

    @JvmStatic
    public static final void c(@Nullable og.a.RunnableC0173a runnableC0173a, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557315958")) {
            iSurgeon.surgeon$dispatch("557315958", new Object[]{runnableC0173a, Integer.valueOf(i10)});
        } else {
            f16477a.postDelayed(runnableC0173a, i10);
        }
    }
}
