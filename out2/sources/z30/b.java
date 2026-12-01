package z30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super("mtop.aliexpress.ug.event.report", "mtop.aliexpress.ug.event.report", "1.0", NetType.POST);
        putRequest("class", "com.alibaba.global.usergrowth.poplayer.facade.request.EventReportRequest");
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818918941")) {
            iSurgeon.surgeon$dispatch("-1818918941", new Object[]{this, str});
        } else {
            putRequest("accountId", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475869348")) {
            iSurgeon.surgeon$dispatch("-475869348", new Object[]{this, str});
        } else {
            putRequest("appVersion", str);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528545774")) {
            iSurgeon.surgeon$dispatch("1528545774", new Object[]{this, "android"});
        } else {
            putRequest("clientType", "android");
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720374782")) {
            iSurgeon.surgeon$dispatch("-720374782", new Object[]{this, str});
        } else {
            putRequest("currency", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333737986")) {
            iSurgeon.surgeon$dispatch("1333737986", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918422804")) {
            iSurgeon.surgeon$dispatch("1918422804", new Object[]{this, str});
        } else {
            putRequest("distributionId", str);
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142322611")) {
            iSurgeon.surgeon$dispatch("2142322611", new Object[]{this, str});
        } else {
            putRequest("eventList", str);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595811177")) {
            iSurgeon.surgeon$dispatch("-1595811177", new Object[]{this, "houyi"});
        } else {
            putRequest("eventType", "houyi");
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746726774")) {
            iSurgeon.surgeon$dispatch("-1746726774", new Object[]{this, str});
        } else {
            putRequest(LoginRefererHolder.EXT_PARAM, str);
        }
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814198406")) {
            iSurgeon.surgeon$dispatch("1814198406", new Object[]{this, str});
        } else {
            putRequest(TrackConst.HOUYI_TRACK, str);
        }
    }

    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149048763")) {
            iSurgeon.surgeon$dispatch("-1149048763", new Object[]{this, str});
        } else {
            putRequest("lang", str);
        }
    }

    public final void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568990980")) {
            iSurgeon.surgeon$dispatch("-568990980", new Object[]{this, str});
        } else {
            putRequest("shipTo", str);
        }
    }
}
