package ro1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.m0;
import com.taobao.message.opensdk.util.DisplayUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;

    public g(h hVar) {
        this.a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073332791")) {
            iSurgeon.surgeon$dispatch("-1073332791", new Object[]{this});
            return;
        }
        h hVar = this.a;
        hVar.c.getInputPanel().closeTranslation();
        if (m0.e()) {
            return;
        }
        m0.k();
        new j(hVar.a).showAtLocation(hVar.b, 48, DisplayUtil.dip2px(12.0f), DisplayUtil.dip2px(84.0f));
    }
}
