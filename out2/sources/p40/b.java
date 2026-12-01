package p40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.pojo.ShipToSwitch;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends va0.a<ShipToSwitch> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] a = {"shipto_switch", "mtop.ru.aliexpress.shipto.switch", "1.0", NetType.POST};

    public b() {
        super(a);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440640724")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1440640724", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347730982")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-347730982", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
