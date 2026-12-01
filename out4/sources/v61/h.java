package v61;

import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements zl.j<CheckIfAccountExistResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhoneLoginInputParams a;
    public final /* synthetic */ SkyReloginPassFragment b;

    public h(SkyReloginPassFragment skyReloginPassFragment, PhoneLoginInputParams phoneLoginInputParams) {
        this.b = skyReloginPassFragment;
        this.a = phoneLoginInputParams;
    }

    public final void onFailed(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1858565794")) {
            iSurgeon.surgeon$dispatch("1858565794", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        SkyReloginPassFragment skyReloginPassFragment = this.b;
        skyReloginPassFragment.F = false;
        SkyReloginPassFragment.X2(skyReloginPassFragment, this.a);
    }

    public final void onSuccess(Object obj) {
        boolean z = true;
        CheckIfAccountExistResult checkIfAccountExistResult = (CheckIfAccountExistResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211783903")) {
            iSurgeon.surgeon$dispatch("-1211783903", new Object[]{this, checkIfAccountExistResult});
            return;
        }
        boolean zF = x.f(checkIfAccountExistResult.getReturnObject());
        SkyReloginPassFragment skyReloginPassFragment = this.b;
        if (zF) {
            if (!"LOGIN_OR_PSK".equals(checkIfAccountExistResult.getReturnObject()) && !"LOGIN_OR_PSK_NO_PSWD".equals(checkIfAccountExistResult.getReturnObject())) {
                z = false;
            }
            skyReloginPassFragment.F = z;
        }
        SkyReloginPassFragment.X2(skyReloginPassFragment, this.a);
    }
}
