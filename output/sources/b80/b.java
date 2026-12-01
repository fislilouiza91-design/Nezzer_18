package b80;

import a9.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f5680a = new b();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-414532183") ? ((Boolean) iSurgeon.surgeon$dispatch("-414532183", new Object[]{this})).booleanValue() : f.b("ae_android_placeorder_switch", "stdProtocolAsyncOptEnabled", "false", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1386805440") ? ((Boolean) iSurgeon.surgeon$dispatch("-1386805440", new Object[]{this})).booleanValue() : f.b("ae_android_placeorder_switch", "stdProtocolCompCacheEnabled", "false", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313550725") ? ((Boolean) iSurgeon.surgeon$dispatch("1313550725", new Object[]{this})).booleanValue() : f.b("ae_android_placeorder_switch", "stdProtocolDeltaEnabled", "false", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }
}
