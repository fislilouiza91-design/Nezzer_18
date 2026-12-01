package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class s0 extends GdmOceanNetScene<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public s0() {
        super("mtop.global.message.box.aeusertouche.setting.batch.update", "mtop.global.message.box.aeusertouche.setting.batch.update", "1.0", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414861115")) {
            iSurgeon.surgeon$dispatch("-1414861115", new Object[]{this, str});
        } else {
            putRequest("requests", str);
        }
    }
}
