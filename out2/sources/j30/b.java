package j30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.layermanager.config.BizConfig;
import com.aliexpress.android.globalhouyi.layermanager.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements j30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final b a = new b();
    }

    public static j30.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099107274")) {
            return (j30.a) iSurgeon.surgeon$dispatch("2099107274", new Object[0]);
        }
        return !PopLayer.m().x() ? c.a() : a.a;
    }

    @Override // j30.a
    public final BizConfig getLMBizConfig(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "586374000") ? (BizConfig) iSurgeon.surgeon$dispatch("586374000", new Object[]{this, str}) : d.f().c().b(str);
    }

    @Override // j30.a
    public final boolean isLMConfigUpdating() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427957886") ? ((Boolean) iSurgeon.surgeon$dispatch("-1427957886", new Object[]{this})).booleanValue() : d.f().c().c();
    }
}
