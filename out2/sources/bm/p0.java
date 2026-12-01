package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.SetPasswordResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class p0 extends GdmOceanNetScene<SetPasswordResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public p0() {
        super("mtop.aliexpress.member.member.center.changeAccountPassword", "mtop.aliexpress.member.member.center.changeAccountPassword", "1.0", NetType.POST);
        putRequest("initPassword", "true");
        putRequest("actionType", "h5_ae_password_modify");
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913697312")) {
            iSurgeon.surgeon$dispatch("1913697312", new Object[]{this, str});
        } else {
            putRequest("changePassword", str);
        }
    }
}
