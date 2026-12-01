package rr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.job.core.DAGTaskChain;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f67635a = new AtomicBoolean(false);

    public abstract void a(@Nullable DAGTaskChain<String> dAGTaskChain);

    public final void b(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106769739")) {
            iSurgeon.surgeon$dispatch("2106769739", new Object[]{this, dAGTaskChain});
        } else if (this.f67635a.compareAndSet(false, true)) {
            a(dAGTaskChain);
        }
    }

    public final void c(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788136281")) {
            iSurgeon.surgeon$dispatch("-788136281", new Object[]{this, dAGTaskChain});
        } else if (e()) {
            b(dAGTaskChain);
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "851311487") ? ((Boolean) iSurgeon.surgeon$dispatch("851311487", new Object[]{this})).booleanValue() : this.f67635a.get();
    }

    public abstract boolean e();
}
