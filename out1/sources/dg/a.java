package dg;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.EmptyBody;
import dh.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends va0.a<EmptyBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super(cg.a.f4720a);
        t.a("NSAccountDialogAction");
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443109090")) {
            iSurgeon.surgeon$dispatch("443109090", new Object[]{this});
        } else {
            putRequest("messageTypeId", "30");
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934998693")) {
            iSurgeon.surgeon$dispatch("-1934998693", new Object[]{this, str});
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606766305")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-606766305", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "694602287")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("694602287", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713344462")) {
            iSurgeon.surgeon$dispatch("-1713344462", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }

    public final void setFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658876322")) {
            iSurgeon.surgeon$dispatch("658876322", new Object[]{this});
        } else {
            putRequest("from", "push");
        }
    }

    public final void setLocal(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762952189")) {
            iSurgeon.surgeon$dispatch("762952189", new Object[]{this, str});
        } else {
            putRequest("local", str);
        }
    }

    public final void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198037955")) {
            iSurgeon.surgeon$dispatch("198037955", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }

    public final void setStatus(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856492060")) {
            iSurgeon.surgeon$dispatch("-856492060", new Object[]{this, str});
        } else {
            putRequest(AHEScrollableLayout.MSG_PROPERTY_status, str);
        }
    }
}
