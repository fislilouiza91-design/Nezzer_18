package i20;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1627588145")) {
                iSurgeon.surgeon$dispatch("1627588145", new Object[]{this, businessResult});
            } else {
                if (businessResult == null || !businessResult.isSuccessful()) {
                    return;
                }
                k.this.a(businessResult);
            }
        }
    }

    public final void a(BusinessResult businessResult) {
        f fVar = yt.b.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-600166239")) {
            iSurgeon.surgeon$dispatch("-600166239", new Object[]{this, businessResult});
            return;
        }
        try {
            JSONObject object = JSON.parseObject((String) businessResult.getData());
            fVar.e = object.getString("country");
            fVar.c = object.getBooleanValue("countryForRouting");
            d20.a aVar = d20.a.a;
            aVar.e((String) fVar.e);
            aVar.f(fVar.c);
            ib0.a.c().x("LastTimeUserProfile", System.currentTimeMillis());
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1302359472")) {
            iSurgeon.surgeon$dispatch("1302359472", new Object[]{this});
        } else {
            new l().asyncRequest(new a());
        }
    }
}
