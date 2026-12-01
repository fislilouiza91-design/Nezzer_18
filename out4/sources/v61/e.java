package v61;

import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements zl.j<CheckIfAccountExistResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public e(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    public final void onFailed(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003338910")) {
            iSurgeon.surgeon$dispatch("2003338910", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        SkyReloginPassFragment skyReloginPassFragment = this.a;
        skyReloginPassFragment.F = false;
        SkyReloginPassFragment.R2(skyReloginPassFragment);
    }

    public final void onSuccess(Object obj) {
        boolean z = true;
        CheckIfAccountExistResult checkIfAccountExistResult = (CheckIfAccountExistResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684666083")) {
            iSurgeon.surgeon$dispatch("-1684666083", new Object[]{this, checkIfAccountExistResult});
            return;
        }
        boolean zF = x.f(checkIfAccountExistResult.getReturnObject());
        SkyReloginPassFragment skyReloginPassFragment = this.a;
        if (zF) {
            if (!"LOGIN_OR_PSK".equals(checkIfAccountExistResult.getReturnObject()) && !"LOGIN_OR_PSK_NO_PSWD".equals(checkIfAccountExistResult.getReturnObject())) {
                z = false;
            }
            skyReloginPassFragment.F = z;
        }
        SkyReloginPassFragment.R2(skyReloginPassFragment);
    }
}
