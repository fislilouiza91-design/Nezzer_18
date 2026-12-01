package ls;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.android.aeflash.health.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aeflash.health.q
    @NotNull
    public final String getBizName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-725592112") ? (String) iSurgeon.surgeon$dispatch("-725592112", new Object[]{this}) : "AEPageFlashPreload";
    }

    @Override // com.aliexpress.android.aeflash.health.q
    public final int getCacheSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-817887746") ? ((Integer) iSurgeon.surgeon$dispatch("-817887746", new Object[]{this})).intValue() : (int) PageFlashCenter.j.a().m();
    }

    @Override // com.aliexpress.android.aeflash.health.q
    public final int getMaxSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "110051356") ? ((Integer) iSurgeon.surgeon$dispatch("110051356", new Object[]{this})).intValue() : (int) ms.a.a.b(is.a.m.m());
    }

    @Override // com.aliexpress.android.aeflash.health.q
    public final void onTrimMemory(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456125715")) {
            iSurgeon.surgeon$dispatch("-456125715", new Object[]{this, Integer.valueOf(i)});
        }
    }
}
