package lx1;

import com.braintreepayments.api.c3;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements ix1.b, ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        MtopResponse mtopResponse = aVar.c;
        if (420 != mtopResponse.getResponseCode()) {
            return "CONTINUE";
        }
        String key = aVar.b.getKey();
        ox1.b.a(tx1.b.a(), 0L, key);
        nx1.a.c(mtopResponse);
        if (c3.c(mtopResponse.getRetCode())) {
            aVar.c.setRetCode("ANDROID_SYS_API_FLOW_LIMIT_LOCKED");
            aVar.c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(420)");
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
            String str = aVar.h;
            StringBuilder sbA = androidx.appcompat.view.a.a("[doAfter] execute FlowLimitDuplexFilter apiKey=", key, " ,retCode=");
            sbA.append(mtopResponse.getRetCode());
            TBSdkLog.i("mtopsdk.FlowLimitDuplexFilter", str, sbA.toString());
        }
        nx1.a.b(aVar);
        return "STOP";
    }

    @Override // ix1.b
    public final String b(hx1.a aVar) {
        ConcurrentHashMap<String, ox1.c> concurrentHashMap;
        ox1.c cVar;
        MtopNetworkProp mtopNetworkProp = aVar.d;
        if (mtopNetworkProp != null && mtopNetworkProp.priorityFlag) {
            return "CONTINUE";
        }
        MtopRequest mtopRequest = aVar.b;
        String key = mtopRequest.getKey();
        if (!mtopsdk.common.util.c.c.contains(key)) {
            long jA = tx1.b.a();
            ConcurrentHashMap<String, ox1.c> concurrentHashMap2 = ox1.b.a;
            boolean z = false;
            if (!c3.c(key) && (cVar = (concurrentHashMap = ox1.b.a).get(key)) != null) {
                if (Math.abs(jA - cVar.b) < cVar.c) {
                    z = true;
                } else {
                    concurrentHashMap.remove(key);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                        TBSdkLog.i("mtopsdk.ApiLockHelper", null, "[iSApiLocked]remove apiKey=" + key);
                    }
                }
                if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                    StringBuilder sbA = sf.g.a("[iSApiLocked] isLocked=", ", ", z);
                    StringBuilder sb = new StringBuilder(32);
                    sb.append(", currentTime=");
                    sb.append(jA);
                    sb.append(", lockEntity=");
                    sb.append(cVar.toString());
                    sbA.append((Object) sb);
                    TBSdkLog.i("mtopsdk.ApiLockHelper", null, sbA.toString());
                }
            }
            if (z) {
                aVar.c = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), "ANDROID_SYS_API_FLOW_LIMIT_LOCKED", "哎哟喂,被挤爆啦,请稍后重试(420)");
                if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                    TBSdkLog.i("mtopsdk.FlowLimitDuplexFilter", aVar.h, "[doBefore] execute FlowLimitDuplexFilter apiKey=" + key);
                }
                nx1.a.b(aVar);
                return "STOP";
            }
        }
        return "CONTINUE";
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.FlowLimitDuplexFilter";
    }
}
