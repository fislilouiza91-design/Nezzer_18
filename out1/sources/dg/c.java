package dg;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.EmptyBody;
import dh.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends va0.a<EmptyBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public c() {
        super(cg.a.f4721b);
        t.a("NSHomeDialogAction");
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913569526")) {
            iSurgeon.surgeon$dispatch("-913569526", new Object[]{this});
        } else {
            putRequest("messageTypeId", "30");
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635316551")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1635316551", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757093113")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-757093113", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528738394")) {
            iSurgeon.surgeon$dispatch("528738394", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }

    public final void setFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563860870")) {
            iSurgeon.surgeon$dispatch("-1563860870", new Object[]{this});
        } else {
            putRequest("from", "appHomePop");
        }
    }

    public final void setLocal(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1203233317")) {
            iSurgeon.surgeon$dispatch("1203233317", new Object[]{this, str});
        } else {
            putRequest("local", str);
        }
    }

    public final void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216770027")) {
            iSurgeon.surgeon$dispatch("216770027", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }

    public final void setStatus(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-92678980")) {
            iSurgeon.surgeon$dispatch("-92678980", new Object[]{this, str});
        } else {
            putRequest(AHEScrollableLayout.MSG_PROPERTY_status, str);
        }
    }
}
