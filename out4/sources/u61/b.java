package u61;

import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import zl.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements j<CheckIfAccountExistResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ SkySMSLoginVerifyFragment b;

    public b(SkySMSLoginVerifyFragment skySMSLoginVerifyFragment, String str) {
        this.b = skySMSLoginVerifyFragment;
        this.a = str;
    }

    public final void onFailed(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429865450")) {
            iSurgeon.surgeon$dispatch("429865450", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.b;
        skySMSLoginVerifyFragment.y = false;
        SkySMSLoginVerifyFragment.P2(skySMSLoginVerifyFragment, this.a);
    }

    public final void onSuccess(Object obj) {
        boolean z = true;
        CheckIfAccountExistResult checkIfAccountExistResult = (CheckIfAccountExistResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225083497")) {
            iSurgeon.surgeon$dispatch("225083497", new Object[]{this, checkIfAccountExistResult});
            return;
        }
        boolean zF = x.f(checkIfAccountExistResult.getReturnObject());
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.b;
        if (zF) {
            if (!"LOGIN_OR_PSK".equals(checkIfAccountExistResult.getReturnObject()) && !"LOGIN_OR_PSK_NO_PSWD".equals(checkIfAccountExistResult.getReturnObject())) {
                z = false;
            }
            skySMSLoginVerifyFragment.y = z;
        }
        SkySMSLoginVerifyFragment.P2(skySMSLoginVerifyFragment, this.a);
    }
}
