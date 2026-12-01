package hs;

import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import gs.e;
import gs.j;
import gs.m;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public e b;

    @Nullable
    public j.a c;

    @Nullable
    public VisibilityLifecycle d;
    public long e;

    @NotNull
    public final AtomicBoolean a = new AtomicBoolean(false);

    @NotNull
    public final C0137a f = new C0137a();

    /* JADX INFO: renamed from: hs.a$a, reason: collision with other inner class name */
    public static final class C0137a implements com.alibaba.aliexpress.masonry.track.visibility.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0137a() {
        }

        public final void onInVisible(@Nullable le.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-68869043")) {
                iSurgeon.surgeon$dispatch("-68869043", new Object[]{this, aVar});
                return;
            }
            a aVar2 = a.this;
            e eVar = aVar2.b;
            m mVarB = eVar != null ? eVar.b() : null;
            if (mVarB == null && aVar2.a.get()) {
                aVar2.a.set(false);
            }
            if (mVarB != null && mVarB.q() && !mVarB.r() && mVarB.e() - aVar2.e < 5000) {
                d.a.g("LifecycleDetectionTrigger onInVisible, home page white within 5s, allow re-detect");
                aVar2.a.set(false);
            }
            if (aVar2.a.compareAndSet(false, true)) {
                d.a.g("LifecycleDetectionTrigger onInVisible performDetection");
                e eVar2 = aVar2.b;
                if (eVar2 != null) {
                    eVar2.a("leavePage");
                }
            }
            j.a aVar3 = aVar2.c;
            if (aVar3 != null) {
                aVar3.a();
            }
        }

        public final void onVisible(@Nullable le.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1679134584")) {
                iSurgeon.surgeon$dispatch("-1679134584", new Object[]{this, aVar});
            }
        }

        public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1979208417")) {
                iSurgeon.surgeon$dispatch("1979208417", new Object[]{this, aVar, visibleState});
            } else {
                i.f(visibleState, "visibleState");
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1794723761")) {
            iSurgeon.surgeon$dispatch("1794723761", new Object[]{this});
            return;
        }
        this.b = null;
        this.c = null;
        VisibilityLifecycle visibilityLifecycle = this.d;
        if (visibilityLifecycle != null) {
            visibilityLifecycle.c(this.f);
        }
    }

    public final void b(@NotNull AEBasicActivity aEBasicActivity, @NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627866653")) {
            iSurgeon.surgeon$dispatch("-1627866653", new Object[]{this, aEBasicActivity, eVar});
            return;
        }
        i.f(aEBasicActivity, "activity");
        i.f(eVar, "algorithm");
        d(eVar, aEBasicActivity.getVisibilityLifecycle());
    }

    public final void c(@NotNull AEBasicFragment aEBasicFragment, @NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533858276")) {
            iSurgeon.surgeon$dispatch("533858276", new Object[]{this, aEBasicFragment, eVar});
            return;
        }
        i.f(aEBasicFragment, "fragment");
        i.f(eVar, "algorithm");
        d(eVar, aEBasicFragment.getVisibilityLifecycle());
    }

    public final void d(e eVar, VisibilityLifecycle visibilityLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360819025")) {
            iSurgeon.surgeon$dispatch("1360819025", new Object[]{this, eVar, visibilityLifecycle});
            return;
        }
        this.b = eVar;
        this.d = visibilityLifecycle;
        this.e = System.currentTimeMillis();
        if (visibilityLifecycle != null) {
            visibilityLifecycle.b(this.f);
        }
    }

    public final void e(@NotNull j.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898418545")) {
            iSurgeon.surgeon$dispatch("-898418545", new Object[]{this, aVar});
        } else {
            this.c = aVar;
        }
    }
}
