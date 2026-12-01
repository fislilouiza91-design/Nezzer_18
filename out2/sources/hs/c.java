package hs;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.monitor.h;
import com.aliexpress.adc.utils.d;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import gs.e;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<e> a;

    @NotNull
    public AtomicBoolean b;

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "102488031")) {
                iSurgeon.surgeon$dispatch("102488031", new Object[]{this});
                return;
            }
            c cVar = c.this;
            if (cVar.b.get()) {
                return;
            }
            d.a.g("ScheduleDetectionTrigger after 3500, performDetection");
            WeakReference<e> weakReference = cVar.a;
            if (weakReference == null || (eVar = weakReference.get()) == null) {
                return;
            }
            eVar.a("timer");
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228291918")) {
            iSurgeon.surgeon$dispatch("1228291918", new Object[]{this});
            return;
        }
        this.b.set(true);
        WeakReference<e> weakReference = this.a;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    public final void b(@NotNull AEBasicActivity aEBasicActivity, @NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342944474")) {
            iSurgeon.surgeon$dispatch("-1342944474", new Object[]{this, aEBasicActivity, eVar});
            return;
        }
        i.f(aEBasicActivity, "activity");
        i.f(eVar, "algorithm");
        d(eVar);
    }

    public final void c(@NotNull AEBasicFragment aEBasicFragment, @NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818780455")) {
            iSurgeon.surgeon$dispatch("818780455", new Object[]{this, aEBasicFragment, eVar});
            return;
        }
        i.f(aEBasicFragment, "fragment");
        i.f(eVar, "algorithm");
        d(eVar);
    }

    public final void d(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108114296")) {
            iSurgeon.surgeon$dispatch("-1108114296", new Object[]{this, eVar});
        } else {
            this.a = new WeakReference<>(eVar);
            h.a.c(new a());
        }
    }
}
