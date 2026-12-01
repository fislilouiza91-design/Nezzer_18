package di0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2113708649") ? (String) iSurgeon.surgeon$dispatch("2113708649", new Object[0]) : androidx.recyclerview.widget.b.a("myae_login_config", "needJump2LoginCountry", "", "getInstance().getConfig(…         \"\"\n            )");
    }

    public static final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-637795108") ? ((Boolean) iSurgeon.surgeon$dispatch("-637795108", new Object[0])).booleanValue() : a9.f.b("myae_config", "useCacheWishlist", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }
}
