package my1;

import com.braintreepayments.api.c3;
import com.taobao.mtop.SsrResponse;
import gy1.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public HashMap a;
    public ReentrantLock b;

    public final void a(Mtop mtop, f fVar) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            String strA = c3.a(mtop.c, "DEFAULT");
            HashMap map = this.a;
            List arrayList = (List) map.get(strA);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(fVar);
            map.put(strA, arrayList);
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb = new StringBuilder(64);
                sb.append(strA);
                sb.append(" [addToRequestPool] add ssrBusiness to RequestPool.");
                TBSdkLog.d("ssr.SsrRequestPool", fVar.c, sb.toString());
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(Mtop mtop, String str, String str2) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            String strA = c3.a(mtop.c, "DEFAULT");
            List<f> list = (List) this.a.remove(strA);
            if (list != null && !list.isEmpty()) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb = new StringBuilder(64);
                    sb.append(strA);
                    sb.append(" [failAllRequest]fail all request,current size=");
                    sb.append(list.size());
                    TBSdkLog.d("ssr.SsrRequestPool", null, sb.toString());
                }
                for (f fVar : list) {
                    SsrResponse ssrResponseBuild = new SsrResponse.Builder().code(200).netErrorCode(200).retCode(str).message(str2).build();
                    jy1.a aVar = jy1.a.a;
                    jy1.b bVar = new jy1.b();
                    bVar.a = null;
                    bVar.b = fVar;
                    bVar.c = ssrResponseBuild;
                    jy1.a.a().obtainMessage(2, bVar).sendToTarget();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(Mtop mtop) {
        this.b.lock();
        try {
            String strA = c3.a(mtop.c, "DEFAULT");
            List<f> list = (List) this.a.remove(strA);
            if (list != null && !list.isEmpty()) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb = new StringBuilder(64);
                    sb.append(strA);
                    sb.append(" [retryAllRequest] retry all request,current size=");
                    sb.append(list.size());
                    TBSdkLog.d("ssr.SsrRequestPool", null, sb.toString());
                }
                for (f fVar : list) {
                    if (!fVar.i) {
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("ssr.SsrBusiness", fVar.c, fVar.f.url);
                        }
                        fVar.g++;
                        fVar.a();
                        fVar.e();
                    }
                }
            }
        } finally {
            this.b.unlock();
        }
    }
}
