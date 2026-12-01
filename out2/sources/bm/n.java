package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class n extends GdmOceanNetScene<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public n() {
        super("NSMemberLogoutRequest", "mtop.aliexpress.member.logout", "1.0", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045100853")) {
            iSurgeon.surgeon$dispatch("-1045100853", new Object[]{this, str});
        } else {
            putRequest("accessToken", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872695008")) {
            iSurgeon.surgeon$dispatch("1872695008", new Object[]{this, str});
        } else {
            putRequest("appkey", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671397379")) {
            iSurgeon.surgeon$dispatch("-671397379", new Object[]{this, "android"});
        } else {
            putRequest("channel", "android");
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407019104")) {
            iSurgeon.surgeon$dispatch("1407019104", new Object[]{this, str});
        } else {
            putRequest("refreshToken", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740997575")) {
            iSurgeon.surgeon$dispatch("1740997575", new Object[]{this, str});
        } else {
            putRequest("xman_t", str);
        }
    }
}
