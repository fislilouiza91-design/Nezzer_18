package jx1;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        MtopResponse mtopResponse = aVar.c;
        if (mtopResponse.getResponseCode() >= 0) {
            int responseCode = mtopResponse.getResponseCode();
            if (!tx1.c.r.p) {
                return "CONTINUE";
            }
            if ((responseCode != 400 && responseCode != 414 && responseCode != 431 && responseCode != 500) || aVar.o <= 8192) {
                return "CONTINUE";
            }
            mtopResponse.setRetCode("ANDROID_SYS_PARAM_TOO_LONG");
            mtopResponse.setRetMsg("请求参数超长");
            nx1.a.b(aVar);
            return "STOP";
        }
        ApiID apiID = aVar.f;
        if (apiID != null && apiID.getCall() != null && (aVar.f.getCall() instanceof by1.b) && ((by1.b) aVar.f.getCall()).a(mtopResponse.getResponseCode())) {
            mtopResponse.setRetCode("ANDROID_SYS_NO_NETWORK");
            mtopResponse.setRetMsg("无网络");
        } else if (mtopResponse.getResponseCode() == -9) {
            mtopResponse.setRetCode("ANDROID_SYS_STREAM_BODY_TIMEOUT");
            mtopResponse.setRetMsg("包包超时");
        } else {
            mtopResponse.setRetCode("ANDROID_SYS_NETWORK_ERROR");
            mtopResponse.setRetMsg("网络错误");
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
            StringBuilder sbA = androidx.fragment.app.a.a(128, "api=");
            sbA.append(mtopResponse.getApi());
            sbA.append(",v=");
            sbA.append(mtopResponse.getV());
            sbA.append(",retCode =");
            sbA.append(mtopResponse.getRetCode());
            sbA.append(",netErrorCode =");
            sbA.append(mtopResponse.getNetErrorCode());
            sbA.append(",responseCode =");
            sbA.append(mtopResponse.getResponseCode());
            sbA.append(",responseHeader=");
            sbA.append(mtopResponse.getHeaderFields());
            TBSdkLog.d("mtopsdk.NetworkErrorAfterFilter", aVar.h, sbA.toString());
        }
        nx1.a.b(aVar);
        return "STOP";
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.NetworkErrorAfterFilter";
    }
}
