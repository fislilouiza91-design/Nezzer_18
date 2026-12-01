package z61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.app.BaseActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements m61.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyBindActivity a;

    public d(SkyPasskeyBindActivity skyPasskeyBindActivity) {
        this.a = skyPasskeyBindActivity;
    }

    @Override // m61.i
    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454954914")) {
            iSurgeon.surgeon$dispatch("-1454954914", new Object[]{this, str});
            return;
        }
        BaseActivity baseActivity = this.a;
        if (!baseActivity.isAlive() && baseActivity.isFinishing() && baseActivity.isDestroyed()) {
            return;
        }
        SkyPasskeyBindActivity.access$onBtnEnable(baseActivity);
        SkyPasskeyBindActivity.access$onWarning(baseActivity, str);
    }

    @Override // m61.i
    public final void onSuccess(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173463264")) {
            iSurgeon.surgeon$dispatch("1173463264", new Object[]{this, str});
            return;
        }
        BaseActivity baseActivity = this.a;
        baseActivity.setMSecurityTicket(str);
        if (!baseActivity.isAlive() && baseActivity.isFinishing() && baseActivity.isDestroyed()) {
            return;
        }
        SkyPasskeyBindActivity.access$onBtnEnable(baseActivity);
        SkyPasskeyBindActivity.access$jumpToVerifyActivity(baseActivity, 1);
    }
}
