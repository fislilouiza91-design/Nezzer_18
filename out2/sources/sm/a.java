package sm;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.ui.SnsAuthActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsAuthActivity a;

    public a(SnsAuthActivity snsAuthActivity) {
        this.a = snsAuthActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152302580")) {
            iSurgeon.surgeon$dispatch("1152302580", new Object[]{this});
            return;
        }
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.err_code = 100;
        snsAuthErrorInfo.err_msg = "Initialize failed";
        SnsAuthActivity.access$100(this.a, snsAuthErrorInfo);
    }
}
