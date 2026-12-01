package mtopsdk.ssrcore.callback;

import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import gy1.b;
import gy1.f;
import gy1.h;
import java.util.List;
import java.util.Map;
import jy1.a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.c;
import mtopsdk.mtop.util.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SsrCallbackImpl implements SsrCallbackListener {
    private static final String TAG = "ssr.SsrCallbackImpl";
    f ssrBusiness;

    public SsrCallbackImpl(f fVar) {
        this.ssrBusiness = fVar;
    }

    private void commitFullTrace(SsrFinishEvent ssrFinishEvent, String str) {
        b bVar;
        if (ssrFinishEvent != null) {
            try {
                if (ssrFinishEvent.getSsrResponse() == null || (bVar = ssrFinishEvent.statistics) == null) {
                    return;
                }
                bVar.t = true;
                bVar.F = System.currentTimeMillis();
                h.a(bVar.P, "bizRspCbStart", "");
                bVar.G = System.currentTimeMillis();
                h.a(bVar.P, "bizRspCbEnd", "");
                bVar.b();
            } catch (Throwable th) {
                TBSdkLog.e(TAG, str, "commitFullTrace error.", th);
            }
        }
    }

    @Override // mtopsdk.ssrcore.callback.SsrCallbackListener
    public void onFinish(SsrFinishEvent ssrFinishEvent) {
        String str = this.ssrBusiness.c;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, str, "SSR onFinish received.");
        }
        if (this.ssrBusiness.i) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.d(TAG, str, "The request of SsrBusiness is canceled.");
            }
            commitFullTrace(ssrFinishEvent, str);
        }
        if (ssrFinishEvent == null) {
            TBSdkLog.d(TAG, str, "SsrCallbackImpl is null.");
            return;
        }
        SsrResponse ssrResponse = ssrFinishEvent.getSsrResponse();
        if (ssrResponse == null) {
            TBSdkLog.d(TAG, str, "The SsrResponse of SsrFinishEvent is null.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.ssrBusiness;
        a aVar = a.a;
        jy1.b bVar = new jy1.b();
        bVar.a = ssrFinishEvent;
        bVar.b = fVar;
        bVar.c = ssrResponse;
        b bVar2 = ssrFinishEvent.statistics;
        if (bVar2 != null) {
            b.C0072b c0072bE = bVar2.e();
            c0072bE.a = jCurrentTimeMillis - this.ssrBusiness.h;
            c0072bE.b = b.c() - bVar2.A;
        }
        if (this.ssrBusiness.b.handler == null) {
            if (bVar2 != null) {
                bVar2.E = System.currentTimeMillis();
                h.a(bVar2.P, "bizRspCbDispatch", "");
            }
            a.a().obtainMessage(2, bVar).sendToTarget();
            return;
        }
        if (bVar2 != null) {
            bVar2.F = System.currentTimeMillis();
            h.a(bVar2.P, "bizRspCbStart", "");
        }
        bVar.b.b(bVar.c);
        if (bVar2 != null) {
            bVar2.G = System.currentTimeMillis();
            h.a(bVar2.P, "bizRspCbEnd", "");
            bVar2.b();
            bVar2.a = true;
            if (c.f()) {
                e.h(new gy1.c(bVar2, 0));
            } else {
                bVar2.d();
            }
        }
    }

    @Override // mtopsdk.ssrcore.callback.SsrCallbackListener
    public void onReceiveData(SsrRequest ssrRequest, byte[] bArr) {
        String str = this.ssrBusiness.c;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, str, "SSR onReceiveData  received.");
        }
        f fVar = this.ssrBusiness;
        if (fVar.b.handler != null) {
            fVar.c(ssrRequest, bArr);
            return;
        }
        a aVar = a.a;
        jy1.b bVar = new jy1.b();
        bVar.b = fVar;
        bVar.d = ssrRequest;
        bVar.g = bArr;
        a.a().obtainMessage(1, bVar).sendToTarget();
    }

    @Override // mtopsdk.ssrcore.callback.SsrCallbackListener
    public void onResponse(SsrRequest ssrRequest, int i, Map<String, List<String>> map) {
        String str = this.ssrBusiness.c;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, str, "SSR onResponse  received.");
        }
        f fVar = this.ssrBusiness;
        if (fVar.b.handler != null) {
            fVar.d(ssrRequest, i, map);
            return;
        }
        a aVar = a.a;
        jy1.b bVar = new jy1.b();
        bVar.b = fVar;
        bVar.d = ssrRequest;
        bVar.e = i;
        bVar.f = map;
        a.a().obtainMessage(0, bVar).sendToTarget();
    }
}
