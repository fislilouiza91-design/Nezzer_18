package z61;

import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.app.BaseActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements m61.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeySettingActivity a;

    public r(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        this.a = skyPasskeySettingActivity;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.sky.exception.SkyNeedLoginException */
    @Override // m61.f
    public final void a(@Nullable PasskeyChallengeResult passkeyChallengeResult) throws SkyNeedLoginException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420444418")) {
            iSurgeon.surgeon$dispatch("-420444418", new Object[]{this, passkeyChallengeResult});
            return;
        }
        BaseActivity baseActivity = this.a;
        if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
            return;
        }
        baseActivity.setMPasskeyChallengeResult(passkeyChallengeResult);
        SkyPasskeySettingActivity.access$createPasskey(baseActivity);
    }

    @Override // m61.f
    public final void onFailed(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891629748")) {
            iSurgeon.surgeon$dispatch("-1891629748", new Object[]{this, str, str2});
            return;
        }
        BaseActivity baseActivity = this.a;
        if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
            return;
        }
        baseActivity.q();
        if (!"9999".equals(str)) {
            ToastUtil.b(com.aidc.immortal.a.a, 0, str2);
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
        }
    }
}
