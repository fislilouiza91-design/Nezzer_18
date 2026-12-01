package jx1;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.braintreepayments.api.c3;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopCallback$MtopStreamListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        mtopsdk.mtop.util.f fVar = aVar.g;
        MtopResponse mtopResponse = aVar.c;
        mtopsdk.mtop.util.c.b(fVar);
        String str = aVar.h;
        MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
        mtopFinishEvent.seqNo = str;
        fVar.i1 = fx1.a.a("x-s-traceid", mtopResponse.getHeaderFields());
        fVar.j1 = fx1.a.a("eagleeye-traceid", mtopResponse.getHeaderFields());
        Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
        try {
            String strA = fx1.a.a("s-rt", headerFields);
            if (!c3.c(strA)) {
                fVar.e2 = Long.parseLong(strA);
            }
            String strA2 = fx1.a.a("s-brt", headerFields);
            if (!c3.c(strA2)) {
                fVar.f2 = Long.parseLong(strA2);
            }
            String strA3 = fx1.a.a("s-cunit", headerFields);
            if (!c3.c(strA3)) {
                fVar.g2 = Integer.parseInt(strA3);
            }
        } catch (Exception e) {
            TBSdkLog.d("mtopsdk.MtopStatistics", fVar.e1, "[parseServerStat]error ---" + e.toString());
        }
        fVar.v = mtopResponse.getRetCode();
        fVar.t = mtopResponse.getResponseCode();
        fVar.u = mtopResponse.getNetErrorCode();
        fVar.y = mtopResponse.getMappingCode();
        mtopsdk.mtop.common.b bVar = aVar.e;
        try {
            boolean z = false;
            if (aVar.n instanceof MtopBusiness) {
                MtopNetworkProp mtopNetworkProp = aVar.d;
                Handler handler = mtopNetworkProp.handler;
                if (handler != null) {
                    fVar.n1 = handler.getLooper().equals(Looper.getMainLooper());
                } else if (mtopNetworkProp.executorService != null) {
                    fVar.n1 = false;
                }
            } else {
                fVar.n1 = false;
                z = true;
            }
            fVar.j();
            if (z) {
                mtopsdk.mtop.util.c.d(fVar);
            }
            if (bVar instanceof MtopCallback$MtopFinishListener) {
                ((MtopCallback$MtopFinishListener) bVar).onFinished(mtopFinishEvent, aVar.d.reqContext);
            } else if (bVar instanceof MtopCallback$MtopStreamListener) {
                ((MtopCallback$MtopStreamListener) bVar).onFinish(mtopFinishEvent, aVar.d.reqContext);
            }
            zx1.c.a aVar2 = zx1.c.a;
            if (zx1.c.a != null) {
                String strA4 = fx1.a.a("MTOP-x-ali-ab", aVar.c.getHeaderFields());
                if (!TextUtils.isEmpty(strA4)) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("MTOP-x-ali-ab", strA4);
                    map.put("key_data_seq", aVar.h);
                    zx1.c.a.onCommit("TYPE_RESPONSE", map);
                }
            }
            if (tx1.c.r.D && zx1.c.b != null) {
                for (Map.Entry<String, zx1.a> entry : zx1.c.b.entrySet()) {
                    String strA5 = fx1.a.a(entry.getKey(), aVar.c.getHeaderFields());
                    if (c3.e(strA5)) {
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put(entry.getKey(), strA5);
                        map2.put("key_data_seq", aVar.h);
                        entry.getValue().onCommit("TYPE_RESPONSE", map2);
                    }
                }
            }
            if (!z) {
                return "CONTINUE";
            }
            mtopsdk.mtop.util.c.c(fVar);
            fVar.b();
            return "CONTINUE";
        } catch (Throwable th) {
            TBSdkLog.e("mtopsdk.ExecuteCallbackAfterFilter", str, "call MtopFinishListener error,apiKey=" + aVar.b.getKey(), th);
            return "CONTINUE";
        }
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.ExecuteCallbackAfterFilter";
    }
}
