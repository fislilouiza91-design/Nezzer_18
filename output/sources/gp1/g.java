package gp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f53830a;

    public g(f fVar) {
        this.f53830a = fVar;
    }

    @Override // com.taobao.message.kit.network.IResultListener
    public final void onResult(int i12, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258569115")) {
            iSurgeon.surgeon$dispatch("-258569115", new Object[]{this, Integer.valueOf(i12), map});
            return;
        }
        new ArrayList();
        if (200 == i12) {
            this.f53830a.b();
        }
    }
}
