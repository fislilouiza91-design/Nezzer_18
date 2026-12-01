package mtopsdk.mtop.intf;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.global.init.IExtendMtopInitTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {
    public final /* synthetic */ EnvModeEnum a;
    public final /* synthetic */ Mtop b;

    public a(Mtop mtop, EnvModeEnum envModeEnum) {
        this.b = mtop;
        this.a = envModeEnum;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Mtop mtop = this.b;
        ux1.a aVar = mtop.e;
        mtop.e();
        tx1.a aVar2 = mtop.d;
        EnvModeEnum envModeEnum = aVar2.c;
        EnvModeEnum envModeEnum2 = this.a;
        String str = mtop.c;
        if (envModeEnum == envModeEnum2) {
            TBSdkLog.g("mtopsdk.Mtop", null, str + " [switchEnvMode] Current EnvMode matches target EnvMode,envMode=" + envModeEnum2);
            return;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.Mtop", null, str + " [switchEnvMode]MtopSDK switchEnvMode start");
        }
        aVar2.c = envModeEnum2;
        try {
            mtop.m();
            if (EnvModeEnum.ONLINE == envModeEnum2) {
                TBSdkLog.a = false;
            }
            aVar.executeCoreTask(aVar2);
            if (aVar instanceof IExtendMtopInitTask) {
                ((IExtendMtopInitTask) aVar).executeSignTask(aVar2);
            }
            aVar.executeExtraTask(aVar2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.Mtop", null, str + " [switchEnvMode]MtopSDK switchEnvMode end. envMode =" + envModeEnum2);
        }
    }
}
