package jx1;

import com.braintreepayments.api.c3;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        MtopResponse mtopResponse = aVar.c;
        MtopNetworkProp mtopNetworkProp = aVar.d;
        if (!mtopResponse.isExpiredRequest() || mtopNetworkProp.timeCalibrated) {
            return "CONTINUE";
        }
        mtopNetworkProp.timeCalibrated = true;
        mtopNetworkProp.skipCacheCallback = true;
        try {
            String strA = fx1.a.a("x-systime", mtopResponse.getHeaderFields());
            if (!c3.e(strA)) {
                return "CONTINUE";
            }
            mtopsdk.xstate.b.f(null, "t_offset", String.valueOf(Long.parseLong(strA) - (System.currentTimeMillis() / 1000)));
            mx1.b bVar = aVar.a.d.D;
            if (bVar == null) {
                return "CONTINUE";
            }
            bVar.d("mtopsdk.ProtocolParamBuilderBeforeFilter", aVar);
            return "STOP";
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.TimeCalibrationAfterFilter", aVar.h, "parse x-systime from mtop response header error", e);
            return "CONTINUE";
        }
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.TimeCalibrationAfterFilter";
    }
}
