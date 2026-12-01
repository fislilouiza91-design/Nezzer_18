package dm;

import com.alibaba.sky.auth.snsuser.ui.SnsLoginActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ SnsLoginActivity b;

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1073261472")) {
                iSurgeon.surgeon$dispatch("1073261472", new Object[]{this, businessResult});
            } else {
                h.a(businessResult, f.this.b);
            }
        }
    }

    public f(SnsLoginActivity snsLoginActivity, String str) {
        this.a = str;
        this.b = snsLoginActivity;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258695468")) {
            return iSurgeon.surgeon$dispatch("-1258695468", new Object[]{this, bVar});
        }
        bm.d dVar = new bm.d();
        dVar.b(this.a);
        dVar.asyncRequest(new a());
        return null;
    }
}
