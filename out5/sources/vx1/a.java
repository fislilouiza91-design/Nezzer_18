package vx1;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback$MtopHeaderListener;
import mtopsdk.mtop.common.MtopHeaderEvent;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {
    public final /* synthetic */ cy1.c a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ b c;

    public a(b bVar, cy1.c cVar, Object obj) {
        this.c = bVar;
        this.a = cVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.c;
        cy1.c cVar = this.a;
        try {
            Object obj = this.b;
            hx1.a aVar = bVar.c;
            MtopCallback$MtopHeaderListener mtopCallback$MtopHeaderListener = bVar.b;
            Map<String, List<String>> map = cVar.e;
            int i = cVar.b;
            if (mtopCallback$MtopHeaderListener != null) {
                try {
                    MtopHeaderEvent mtopHeaderEvent = new MtopHeaderEvent(i, map);
                    mtopHeaderEvent.seqNo = aVar.h;
                    mtopCallback$MtopHeaderListener.onHeader(mtopHeaderEvent, obj);
                } catch (Throwable th) {
                    TBSdkLog.e("mtopsdk.NetworkCallbackAdapter", aVar.h, "onHeader failed.", th);
                }
            }
            hx1.a aVar2 = bVar.c;
            hx1.a aVar3 = bVar.c;
            f fVar = aVar2.g;
            fVar.getClass();
            fVar.M = f.e();
            f fVar2 = aVar3.g;
            fVar2.T0 = System.currentTimeMillis();
            mtopsdk.mtop.util.c.a(fVar2.p1, "bizRspProcessStart", "");
            aVar3.g.Z0 = cVar.g;
            MtopResponse mtopResponse = new MtopResponse(aVar3.b.getApiName(), aVar3.b.getVersion(), null, null);
            mtopResponse.setResponseCode(i);
            mtopResponse.setNetErrorCode(cVar.c);
            mtopResponse.setHeaderFields(map);
            mtopResponse.setMtopStat(aVar3.g);
            cy1.d dVar = cVar.f;
            if (dVar != null) {
                try {
                    mtopResponse.setBytedata(dVar.a());
                } catch (IOException e) {
                    TBSdkLog.e("mtopsdk.NetworkCallbackAdapter", aVar3.h, "call getBytes of response.body() error.", e);
                }
            }
            aVar3.c = mtopResponse;
            bVar.d.c(aVar3);
        } catch (Throwable th2) {
            TBSdkLog.e("mtopsdk.NetworkCallbackAdapter", bVar.c.h, "onFinish failed.", th2);
        }
    }
}
