package j30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.layermanager.config.BizConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements j30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f56917a = new c();
    }

    public static j30.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-431273694") ? (j30.a) iSurgeon.surgeon$dispatch("-431273694", new Object[0]) : a.f56917a;
    }

    @Override // j30.a
    public final BizConfig getLMBizConfig(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1426731752") ? (BizConfig) iSurgeon.surgeon$dispatch("-1426731752", new Object[]{this, str}) : y20.a.X().E(str);
    }

    @Override // j30.a
    public final boolean isLMConfigUpdating() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-715699494") ? ((Boolean) iSurgeon.surgeon$dispatch("-715699494", new Object[]{this})).booleanValue() : y20.a.X().g0();
    }
}
