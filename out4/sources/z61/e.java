package z61;

import com.alibaba.sky.auth.user.pojo.SkyPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.app.BaseActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements m61.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyBindActivity a;

    public static final class a implements m61.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SkyPasskeyBindActivity a;

        public a(SkyPasskeyBindActivity skyPasskeyBindActivity) {
            this.a = skyPasskeyBindActivity;
        }

        @Override // m61.i
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-841142241")) {
                iSurgeon.surgeon$dispatch("-841142241", new Object[]{this, str});
                return;
            }
            SkyPasskeyBindActivity skyPasskeyBindActivity = this.a;
            SkyPasskeyBindActivity.access$onBtnEnable(skyPasskeyBindActivity);
            SkyPasskeyBindActivity.access$onWarning(skyPasskeyBindActivity, str);
        }

        @Override // m61.i
        public final void onSuccess(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1273180353")) {
                iSurgeon.surgeon$dispatch("-1273180353", new Object[]{this, str});
                return;
            }
            BaseActivity baseActivity = this.a;
            baseActivity.setMSecurityTicket(str);
            if (!baseActivity.isAlive() && baseActivity.isFinishing() && baseActivity.isDestroyed()) {
                return;
            }
            SkyPasskeyBindActivity.access$onBtnEnable(baseActivity);
            SkyPasskeyBindActivity.access$jumpToVerifyActivity(baseActivity, 2);
        }
    }

    public e(SkyPasskeyBindActivity skyPasskeyBindActivity) {
        this.a = skyPasskeyBindActivity;
    }

    @Override // m61.a
    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660551372")) {
            iSurgeon.surgeon$dispatch("660551372", new Object[]{this, str});
            return;
        }
        SkyPasskeyBindActivity skyPasskeyBindActivity = this.a;
        SkyPasskeyBindActivity.access$onBtnEnable(skyPasskeyBindActivity);
        SkyPasskeyBindActivity.access$onWarning(skyPasskeyBindActivity, str);
    }

    @Override // m61.a
    public final void b(@Nullable SkyPhonePrecheckResult skyPhonePrecheckResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135830027")) {
            iSurgeon.surgeon$dispatch("2135830027", new Object[]{this, skyPhonePrecheckResult});
            return;
        }
        com.aliexpress.sky.user.manager.r rVar = com.aliexpress.sky.user.manager.r.a;
        SkyPasskeyBindActivity skyPasskeyBindActivity = this.a;
        rVar.v(skyPasskeyBindActivity.d, new a(skyPasskeyBindActivity));
    }
}
