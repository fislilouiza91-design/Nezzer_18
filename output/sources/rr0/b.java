package rr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.job.core.DAGTaskChain;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rr0.a
    public final void a(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710613651")) {
            iSurgeon.surgeon$dispatch("1710613651", new Object[]{this, dAGTaskChain});
        } else {
            if (dAGTaskChain == null) {
                return;
            }
            dAGTaskChain.createInitialTask("InitMessageSDK");
            dAGTaskChain.createInitialTask("InitMessageSDKAsync");
            dAGTaskChain.createTaskPair("InitMessageSDK", "InitMessageSDKAsync");
            dAGTaskChain.createInitialTask("InitAccsAgooAsync");
        }
    }

    @Override // rr0.a
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141213125")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2141213125", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
