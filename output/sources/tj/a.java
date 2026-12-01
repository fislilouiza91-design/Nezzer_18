package tj;

import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.analysis.v3.FalcoSpanStatus;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final HashMap<String, String> a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "33392891") ? (HashMap) iSurgeon.surgeon$dispatch("33392891", new Object[]{this, str}) : androidx.appcompat.widget.k.b("result", str);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471873088")) {
            iSurgeon.surgeon$dispatch("471873088", new Object[]{this});
        } else {
            p.b(DictionaryKeys.V2_PAGENAME, "gp2AvailableCheck", null);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478223842")) {
            iSurgeon.surgeon$dispatch("-478223842", new Object[]{this});
        } else {
            p.b(DictionaryKeys.V2_PAGENAME, "gp2AvailableCheckResult", a("available"));
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011347433")) {
            iSurgeon.surgeon$dispatch("-2011347433", new Object[]{this});
        } else {
            p.b(DictionaryKeys.V2_PAGENAME, "gp2AvailableCheckResult", a(FalcoSpanStatus.CANCEL));
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732235887")) {
            iSurgeon.surgeon$dispatch("-1732235887", new Object[]{this});
        } else {
            p.b(DictionaryKeys.V2_PAGENAME, "gp2AvailableCheckResult", a("error"));
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429956937")) {
            iSurgeon.surgeon$dispatch("-1429956937", new Object[]{this});
        } else {
            p.b(DictionaryKeys.V2_PAGENAME, "gp2AvailableCheckResult", a("unavailable"));
        }
    }
}
