package sv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.getcoupon.PublicCodeResult;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.service.utils.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class g extends va0.a<PublicCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ec.g a;

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423759665")) {
            iSurgeon.surgeon$dispatch("-1423759665", new Object[]{this, str});
        } else if (x.f(str)) {
            ec.g.a aVar = new ec.g.a();
            aVar.a(AsacHolder.ASAC, str);
            this.a = aVar.c();
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-308774843")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-308774843", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final ec.g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964467482")) {
            return (ec.g) iSurgeon.surgeon$dispatch("964467482", new Object[]{this});
        }
        ec.g gVar = this.a;
        return gVar != null ? gVar : super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getExtraHeaders();
    }

    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294412841")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-294412841", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1235447735")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1235447735", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
