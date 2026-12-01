package dh0;

import com.alibaba.felin.core.popup.IcsListPopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IcsListPopupWindow f51356a;

    public y(IcsListPopupWindow icsListPopupWindow) {
        this.f51356a = icsListPopupWindow;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764188623")) {
            iSurgeon.surgeon$dispatch("1764188623", new Object[]{this});
        } else {
            this.f51356a.a();
        }
    }
}
