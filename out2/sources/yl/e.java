package yl;

import android.content.Context;
import android.widget.Toast;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d.a.C0241a a;
    public final /* synthetic */ d b;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ BusinessResult a;

        public a(BusinessResult businessResult) {
            this.a = businessResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1859358204")) {
                iSurgeon.surgeon$dispatch("-1859358204", new Object[]{this});
                return;
            }
            BusinessResult businessResult = this.a;
            if (businessResult.isSuccessful()) {
                Object data = businessResult.getData();
                if (!(data instanceof RegisterCheckRules)) {
                    Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) businessResult.getException().getMessage(), 0).show();
                    return;
                }
                RegisterCheckRules registerCheckRules = (RegisterCheckRules) data;
                boolean success = registerCheckRules.getSuccess();
                d.a.C0241a c0241a = e.this.a;
                if (success) {
                    c0241a.onSuccess(registerCheckRules);
                } else {
                    c0241a.onFailed(businessResult.mResultCode, businessResult.getResultMsg());
                }
            }
        }
    }

    public e(d dVar, d.a.C0241a c0241a) {
        this.b = dVar;
        this.a = c0241a;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1883323569")) {
            iSurgeon.surgeon$dispatch("-1883323569", new Object[]{this, businessResult});
        } else {
            this.b.a.post(new a(businessResult));
        }
    }
}
