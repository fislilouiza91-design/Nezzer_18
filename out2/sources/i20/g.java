package i20;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1831592260")) {
                iSurgeon.surgeon$dispatch("-1831592260", new Object[]{this, businessResult});
            } else {
                if (businessResult == null || !businessResult.isSuccessful()) {
                    return;
                }
                g.this.a(businessResult);
            }
        }
    }

    public final void a(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181419958")) {
            iSurgeon.surgeon$dispatch("181419958", new Object[]{this, businessResult});
            return;
        }
        try {
            yt.b.e.a = JSON.parseObject((String) businessResult.getData()).getJSONObject("result").getIntValue("experimentPO");
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194566459")) {
            iSurgeon.surgeon$dispatch("1194566459", new Object[]{this});
        } else if (j61.a.b().k()) {
            new i().asyncRequest(new a());
        } else {
            yt.b.e.a = 0;
        }
    }
}
