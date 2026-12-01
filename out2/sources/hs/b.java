package hs;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.framework.base.detect.WhiteScreenRecorder;
import gs.e;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public AtomicBoolean a;

    @Nullable
    public e b;

    @Nullable
    public WhiteScreenRecorder c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-906007930")) {
                iSurgeon.surgeon$dispatch("-906007930", new Object[]{this});
                return;
            }
            b bVar = b.this;
            if (bVar.a.compareAndSet(false, true)) {
                d.a.g("RenderEndTrigger onRenderFinish performDetection");
                e eVar = bVar.b;
                if (eVar != null) {
                    eVar.a("renderEnd");
                }
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "365185079")) {
            iSurgeon.surgeon$dispatch("365185079", new Object[]{this});
            return;
        }
        this.b = null;
        WhiteScreenRecorder whiteScreenRecorder = this.c;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.m((a) null);
        }
    }

    public final void b(@NotNull AEBasicActivity aEBasicActivity, @NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057367965")) {
            iSurgeon.surgeon$dispatch("1057367965", new Object[]{this, aEBasicActivity, eVar});
            return;
        }
        i.f(aEBasicActivity, "activity");
        i.f(eVar, "algorithm");
        WhiteScreenRecorder whiteScreenRecorder = aEBasicActivity.getWhiteScreenRecorder();
        i.e(whiteScreenRecorder, "activity.whiteScreenRecorder");
        d(eVar, whiteScreenRecorder);
    }

    public final void c(@NotNull AEBasicFragment aEBasicFragment, @NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075874402")) {
            iSurgeon.surgeon$dispatch("-1075874402", new Object[]{this, aEBasicFragment, eVar});
            return;
        }
        i.f(aEBasicFragment, "fragment");
        i.f(eVar, "algorithm");
        WhiteScreenRecorder whiteScreenRecorder = aEBasicFragment.getWhiteScreenRecorder();
        i.e(whiteScreenRecorder, "fragment.whiteScreenRecorder");
        d(eVar, whiteScreenRecorder);
    }

    public final void d(e eVar, WhiteScreenRecorder whiteScreenRecorder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723484475")) {
            iSurgeon.surgeon$dispatch("723484475", new Object[]{this, eVar, whiteScreenRecorder});
            return;
        }
        this.b = eVar;
        this.c = whiteScreenRecorder;
        whiteScreenRecorder.m(new a());
    }
}
