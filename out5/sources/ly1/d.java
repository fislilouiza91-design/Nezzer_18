package ly1;

import com.taobao.mtop.SsrResponse;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ cy1.c a;
    public final /* synthetic */ g b;

    public d(g gVar, cy1.c cVar) {
        this.b = gVar;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cy1.c cVar = this.a;
        Map<String, List<String>> map = cVar.e;
        g gVar = this.b;
        try {
            String strA = fx1.a.a("x-retcode", map);
            String strA2 = fx1.a.a("x-sec-reason", map);
            String strC = u3.h.c("Location", map);
            boolean zC = gVar.c(strA);
            int i = cVar.b;
            gy1.g gVar2 = gVar.a;
            if (!zC && !gVar.c(strA2) && gVar.d(i, strC)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.d("ssr.SsrNetworkCallbackAdapter", gVar2.b, "redirect location=" + strC);
                }
                g.b(gVar, strC);
                return;
            }
            gy1.b bVar = gVar2.d;
            bVar.getClass();
            bVar.A = gy1.b.c();
            gy1.b bVar2 = gVar2.d;
            bVar2.D = System.currentTimeMillis();
            gy1.h.a(bVar2.P, "bizRspProcessStart", "");
            gVar2.d.I = cVar.g;
            gVar2.f = new SsrResponse.Builder().code(i).netErrorCode(cVar.c).retCode(strA).headers(map).message(cVar.d).build();
            gVar.b.a(gVar2);
        } catch (Throwable th) {
            TBSdkLog.e("ssr.SsrNetworkCallbackAdapter", gVar.a.b, "onFinish failed.", th);
        }
    }
}
