package dm;

import com.alibaba.sky.auth.snsuser.ui.SnsLoginActivity;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BusinessResult a;
    public final /* synthetic */ SnsLoginActivity b;

    public g(BusinessResult businessResult, SnsLoginActivity snsLoginActivity) {
        this.a = businessResult;
        this.b = snsLoginActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669605636")) {
            iSurgeon.surgeon$dispatch("-669605636", new Object[]{this});
            return;
        }
        BusinessResult businessResult = this.a;
        if (!businessResult.isSuccessful()) {
            h.c(String.valueOf(businessResult.mResultCode), businessResult.getResultMsg());
            return;
        }
        Object data = businessResult.getData();
        if (!(data instanceof RegisterCheckRules)) {
            h.c(String.valueOf(businessResult.mResultCode), businessResult.getResultMsg());
            return;
        }
        RegisterCheckRules registerCheckRules = (RegisterCheckRules) data;
        if (registerCheckRules.getCode() == 10 || registerCheckRules.getSuccess()) {
            h.b(this.b, registerCheckRules);
        } else {
            h.c(String.valueOf(registerCheckRules.getCode()), registerCheckRules.getCodeInfo());
        }
    }
}
