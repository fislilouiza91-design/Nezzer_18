package gp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ f a;

    public g(f fVar) {
        this.a = fVar;
    }

    public final void onResult(int i, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258569115")) {
            iSurgeon.surgeon$dispatch("-258569115", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        new ArrayList();
        if (200 == i) {
            this.a.b();
        }
    }
}
