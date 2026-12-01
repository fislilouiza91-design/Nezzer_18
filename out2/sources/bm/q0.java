package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class q0 extends GdmOceanNetScene<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public q0() {
        super("mtop.global.ug.channel.promotion.authorizev2", "mtop.global.ug.channel.promotion.authorizev2", "1.0", NetType.POST);
        putRequest("channel", "SMS");
        putRequest("source", "app");
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398382787")) {
            iSurgeon.surgeon$dispatch("398382787", new Object[]{this, str});
        } else {
            putRequest("scene", str);
        }
    }
}
