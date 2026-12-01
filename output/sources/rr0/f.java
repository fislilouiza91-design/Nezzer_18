package rr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.biz.task.InitWindVaneCompleteWithUCAsync;
import com.taobao.android.job.core.DAGTaskChain;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rr0.a
    public final void a(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601663088")) {
            iSurgeon.surgeon$dispatch("-1601663088", new Object[]{this, dAGTaskChain});
        } else {
            if (dAGTaskChain == null) {
                return;
            }
            dAGTaskChain.createInitialTask(InitWindVaneCompleteWithUCAsync.TAG);
            dAGTaskChain.createInitialTask("AEDowngrade");
        }
    }

    @Override // rr0.a
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305301410")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-305301410", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
