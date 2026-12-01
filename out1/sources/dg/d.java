package dg;

import com.alibaba.aliexpresshd.push.pojo.EdmDialogInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d extends va0.a<EdmDialogInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d() {
        super(cg.a.f4722c);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859717187")) {
            iSurgeon.surgeon$dispatch("-1859717187", new Object[]{this});
        } else {
            putRequest("clientType", "android");
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246812247")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-246812247", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537497701")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1537497701", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353390404")) {
            iSurgeon.surgeon$dispatch("-1353390404", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }

    public final void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "719298381")) {
            iSurgeon.surgeon$dispatch("719298381", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }
}
