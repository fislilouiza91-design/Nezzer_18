package sg;

import com.alibaba.aliexpresshd.push.pojo.WhatsAppSubscriptionsInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g extends va0.a<WhatsAppSubscriptionsInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public g() {
        super(yg.a.f17325g);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944740737")) {
            iSurgeon.surgeon$dispatch("-1944740737", new Object[]{this, str});
        } else {
            putRequest("_lang", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903755074")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-903755074", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546474672")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("546474672", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488825886")) {
            iSurgeon.surgeon$dispatch("-488825886", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }

    public final void setNewStatus(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892895669")) {
            iSurgeon.surgeon$dispatch("1892895669", new Object[]{this, str});
        } else {
            putRequest("newStatus", str);
        }
    }

    public final void setSubCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352884730")) {
            iSurgeon.surgeon$dispatch("1352884730", new Object[]{this, str});
        } else {
            putRequest("subCode", str);
        }
    }
}
