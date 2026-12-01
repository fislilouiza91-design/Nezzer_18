package xn1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.network.IResultListener
    public final void onResult(int i12, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647025665")) {
            iSurgeon.surgeon$dispatch("647025665", new Object[]{this, Integer.valueOf(i12), map});
        }
    }
}
