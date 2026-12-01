package dp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.bases.AbsBaseActivity;
import com.lazada.msg.ui.view.viewwraper.Titlebar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dp1.l
    public final xp1.a e(AbsBaseActivity absBaseActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1771797972") ? (xp1.a) iSurgeon.surgeon$dispatch("-1771797972", new Object[]{this, absBaseActivity}) : new Titlebar(absBaseActivity);
    }
}
