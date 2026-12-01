package kx1;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.f;
import vx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements ix1.b {
    @Override // ix1.b
    public final String b(hx1.a aVar) {
        try {
            zx1.c.a aVar2 = zx1.c.a;
            f fVar = aVar.g;
            fVar.getClass();
            fVar.K = f.e();
            by1.c.a aVar3 = aVar.a.d.C;
            if (aVar3 == null) {
                TBSdkLog.d("mtopsdk.ExecuteCallBeforeFilter", aVar.h, "call Factory of mtopInstance is null.instanceId=" + aVar.a.c);
                MtopResponse mtopResponse = new MtopResponse("ANDROID_SYS_MTOP_MISS_CALL_FACTORY", "Mtop实例没有设置Call Factory");
                mtopResponse.setApi(aVar.b.getApiName());
                mtopResponse.setV(aVar.b.getVersion());
                aVar.c = mtopResponse;
                nx1.a.b(aVar);
                return "STOP";
            }
            by1.c cVarA = aVar3.a(aVar.k);
            cy1.a aVar4 = aVar.k;
            if (aVar4 == null || !aVar4.w) {
                cVarA.b(new vx1.b(aVar));
            } else {
                cVarA.b(new e(aVar));
            }
            ApiID apiID = aVar.f;
            if (apiID == null) {
                return "CONTINUE";
            }
            apiID.setCall(cVarA);
            return "CONTINUE";
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.ExecuteCallBeforeFilter", aVar.h, "invoke call.enqueue of mtopInstance error,apiKey=" + aVar.b.getKey(), e);
            return "STOP";
        }
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.ExecuteCallBeforeFilter";
    }
}
