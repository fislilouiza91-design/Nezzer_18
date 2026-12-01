package sg;

import com.alibaba.aliexpresshd.push.pojo.NotificationSettingsResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends va0.a<NotificationSettingsResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public c() {
        super(yg.a.f17323e);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17671698")) {
            iSurgeon.surgeon$dispatch("-17671698", new Object[]{this, str});
        } else {
            putRequest("_lang", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038078895")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2038078895", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749751199")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1749751199", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931500738")) {
            iSurgeon.surgeon$dispatch("931500738", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }

    public final void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879227821")) {
            iSurgeon.surgeon$dispatch("-879227821", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }
}
