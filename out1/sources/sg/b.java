package sg;

import com.alibaba.aliexpresshd.push.pojo.NotificationSettingResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends va0.a<NotificationSettingResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super(yg.a.f17320b);
        t.a("NSGetMsgReceiveSettingsV2");
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426124732")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1426124732", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591463410")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1591463410", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319546575")) {
            iSurgeon.surgeon$dispatch("319546575", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }
}
