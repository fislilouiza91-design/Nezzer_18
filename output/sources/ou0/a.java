package ou0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f65119a = new a();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465757739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1465757739", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_feedback", "isForceDropletV2", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452136364")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("452136364", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_feedback", "newLeaveFeedback", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002602739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2002602739", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_feedback", "notFixDivideZero", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993929954")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("993929954", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_feedback", "notShowHintIfError", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }
}
