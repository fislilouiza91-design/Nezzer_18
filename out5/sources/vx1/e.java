package vx1;

import android.os.Handler;
import java.io.IOException;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback$MtopStreamListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements by1.e {
    public final hx1.a a;
    public final mx1.b b;
    public final MtopCallback$MtopStreamListener c;

    public e(hx1.a aVar) {
        this.a = aVar;
        if (aVar != null) {
            Mtop mtop = aVar.a;
            if (mtop != null) {
                this.b = mtop.d.D;
            }
            mtopsdk.mtop.common.b bVar = aVar.e;
            if (bVar instanceof MtopCallback$MtopStreamListener) {
                this.c = (MtopCallback$MtopStreamListener) bVar;
            }
        }
    }

    public static MtopResponse b(e eVar, cy1.c cVar) {
        hx1.a aVar = eVar.a;
        MtopResponse mtopResponse = new MtopResponse(aVar.b.getApiName(), aVar.b.getVersion(), null, null);
        mtopResponse.setResponseCode(cVar.b);
        mtopResponse.setNetErrorCode(cVar.c);
        mtopResponse.setHeaderFields(cVar.e);
        mtopResponse.setMtopStat(aVar.g);
        mtopResponse.setStreamModeData(cVar.i);
        byte[] bArr = cVar.h;
        if (bArr != null) {
            mtopResponse.setBytedata(bArr);
            return mtopResponse;
        }
        cy1.d dVar = cVar.f;
        if (dVar != null) {
            try {
                mtopResponse.setBytedata(dVar.a());
                return mtopResponse;
            } catch (IOException e) {
                TBSdkLog.e("mtopsdk.StreamNetworkCallbackAdapter", aVar.h, "call getBytes of response.body() error.", e);
            }
        }
        return mtopResponse;
    }

    @Override // by1.e
    public final void a(cy1.c cVar) {
        Object obj = cVar.a.q;
        hx1.a aVar = this.a;
        f fVar = aVar.g;
        fVar.A = true;
        fVar.L = f.e();
        MtopNetworkProp mtopNetworkProp = aVar.d;
        mtopNetworkProp.reqContext = obj;
        d dVar = new d(this, cVar);
        if (mtopNetworkProp.useThreadSwitchOpt) {
            dVar.run();
            return;
        }
        Handler handler = mtopNetworkProp.handler;
        aVar.h.getClass();
        nx1.a.e(handler, dVar);
    }
}
