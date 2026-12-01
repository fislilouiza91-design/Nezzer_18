package p40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.pojo.SassChecker;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends va0.a<SassChecker> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] a = {"check_saas", "mtop.aliexpress.address.checksaas", "1.0", NetType.POST};

    public a() {
        super(a);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868336839")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("868336839", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326544263")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("326544263", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
