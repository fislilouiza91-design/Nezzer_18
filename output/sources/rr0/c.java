package rr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.job.core.DAGTaskChain;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rr0.a
    public final void a(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624442389")) {
            iSurgeon.surgeon$dispatch("-624442389", new Object[]{this, dAGTaskChain});
        } else {
            if (dAGTaskChain == null) {
                return;
            }
            dAGTaskChain.createInitialTask("InitAccsAgooAsync");
            dAGTaskChain.createInitialTask("UGCMTK");
        }
    }

    @Override // rr0.a
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037725155")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1037725155", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
