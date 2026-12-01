package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f extends GdmOceanNetScene<RefreshTokenInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public f() {
        super("mtop.aliexpress.member.accesstoken.get", "mtop.aliexpress.member.accesstoken.get", "1.0", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "438702727")) {
            iSurgeon.surgeon$dispatch("438702727", new Object[]{this, str});
        } else {
            putRequest("appkey", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234433849")) {
            iSurgeon.surgeon$dispatch("-234433849", new Object[]{this, str});
        } else {
            putRequest("refreshToken", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276186256")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-276186256", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957301826")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-957301826", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001190804")) {
            iSurgeon.surgeon$dispatch("2001190804", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }
}
