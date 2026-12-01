package sg;

import com.alibaba.aliexpresshd.push.pojo.NotificationSettingResultV1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends va0.a<NotificationSettingResultV1> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super(yg.a.f17319a);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936658909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1936658909", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83911601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("83911601", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830080752")) {
            iSurgeon.surgeon$dispatch("830080752", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }
}
