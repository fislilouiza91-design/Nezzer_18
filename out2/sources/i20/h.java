package i20;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2094110296")) {
                iSurgeon.surgeon$dispatch("2094110296", new Object[]{this, businessResult});
            } else {
                if (businessResult == null || !businessResult.isSuccessful()) {
                    return;
                }
                h.this.a(businessResult);
            }
        }
    }

    public final void a(BusinessResult businessResult) {
        f fVar = yt.b.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1383298918")) {
            iSurgeon.surgeon$dispatch("-1383298918", new Object[]{this, businessResult});
            return;
        }
        try {
            JSONObject object = JSON.parseObject((String) businessResult.getData());
            if (object == null) {
                return;
            }
            fVar.a = object.getIntValue("experimentPO");
            fVar.b = object.getString("checkoutMode");
            JSONObject jSONObject = object.getJSONObject("stepGuideTextMap");
            if (jSONObject != null) {
                s.a = jSONObject;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842831657")) {
            iSurgeon.surgeon$dispatch("-1842831657", new Object[]{this});
        } else if (j61.a.b().k()) {
            new j().asyncRequest(new a());
        } else {
            yt.b.e.a = 0;
        }
    }
}
