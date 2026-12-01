package ah;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f562a = new a();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1580276284") ? ((Boolean) iSurgeon.surgeon$dispatch("-1580276284", new Object[]{this})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(OrangeConfig.getInstance().getConfig("notification_subscribe", "need_check_noti_status", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }
}
