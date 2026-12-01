package hy1;

import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements iy1.b {
    @Override // iy1.b
    public final String d(gy1.g gVar) {
        try {
            gy1.b bVar = gVar.d;
            bVar.getClass();
            bVar.y = gy1.b.c();
            by1.c cVarA = gVar.j.d.C.a(gVar.e);
            cVarA.b(new ly1.g(gVar));
            ky1.a aVar = gVar.i;
            if (aVar == null) {
                return "CONTINUE";
            }
            aVar.b = cVarA;
            return "CONTINUE";
        } catch (Exception e) {
            TBSdkLog.e("ssr.SsrExecuteCallBeforeFilter", gVar.b, "invoke call.enqueue of mtopInstance error,apiKey=" + gVar.g.url, e);
            return "STOP";
        }
    }

    @Override // ix1.c
    public final String getName() {
        return "ssr.SsrExecuteCallBeforeFilter";
    }
}
