package z30;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.common.io.net.akita.net.NetType;
import ec.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class d extends va0.a<PopxListResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final long a;
    public g b;

    public d() {
        super("mtop.aliexpress.ug.popx.list", "mtop.aliexpress.ug.popx.list", "1.0", NetType.POST);
        this.b = null;
        this.a = SystemClock.elapsedRealtime();
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-641484261") ? ((Long) iSurgeon.surgeon$dispatch("-641484261", new Object[]{this})).longValue() : SystemClock.elapsedRealtime() - this.a;
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485706044")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-485706044", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1624698363")) {
            return (g) iSurgeon.surgeon$dispatch("1624698363", new Object[]{this});
        }
        g gVar = this.b;
        return gVar != null ? gVar : super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getExtraHeaders();
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083980778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2083980778", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
