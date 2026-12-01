package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PopularEmailSuffix;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class m extends GdmOceanNetScene<PopularEmailSuffix> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public m() {
        super("member.getPopularEmailSuffixes", "mtop.aliexpress.buyer.popularemailsuffixes.get", "100", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146027688")) {
            iSurgeon.surgeon$dispatch("-1146027688", new Object[]{this, str});
        } else {
            putRequest("country", str);
        }
    }
}
