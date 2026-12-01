package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e0 extends GdmOceanNetScene<UserInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public e0() {
        super("member.queryProfileById", "member.queryProfileById", "100", NetType.POST);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "851440857")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("851440857", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127114549")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2127114549", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
