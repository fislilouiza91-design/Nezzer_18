package sg;

import com.alibaba.aliexpresshd.push.pojo.WhatsAppSettingsResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d extends va0.a<WhatsAppSettingsResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d() {
        super(yg.a.f17324f);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593370112")) {
            iSurgeon.surgeon$dispatch("593370112", new Object[]{this, str});
        } else {
            putRequest("_lang", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658487005")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1658487005", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756345679")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-756345679", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551908848")) {
            iSurgeon.surgeon$dispatch("551908848", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }

    public final void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883199105")) {
            iSurgeon.surgeon$dispatch("883199105", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }
}
