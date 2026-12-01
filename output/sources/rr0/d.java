package rr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.biz.task.InitWorkManager;
import com.taobao.android.job.core.DAGTaskChain;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rr0.a
    public final void a(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467180856")) {
            iSurgeon.surgeon$dispatch("-1467180856", new Object[]{this, dAGTaskChain});
        } else {
            if (dAGTaskChain == null) {
                return;
            }
            dAGTaskChain.createInitialTask(InitWorkManager.TAG);
            dAGTaskChain.createInitialTask("InitMessageSDK");
            dAGTaskChain.createInitialTask("InitMessageSDKAsync");
            dAGTaskChain.createTaskPair("InitMessageSDK", "InitMessageSDKAsync");
        }
    }

    @Override // rr0.a
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1644812838")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1644812838", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
