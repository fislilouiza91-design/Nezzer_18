package jx1;

import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        ResponseSource responseSource;
        MtopResponse mtopResponse;
        MtopResponse mtopResponse2 = aVar.c;
        if (304 == mtopResponse2.getResponseCode() && (responseSource = aVar.j) != null && (mtopResponse = responseSource.cacheResponse) != null) {
            aVar.c = mtopResponse;
            nx1.a.b(aVar);
            return "STOP";
        }
        if (mtopResponse2.getBytedata() != null) {
            nx1.a.c(mtopResponse2);
            return "CONTINUE";
        }
        mtopResponse2.setRetCode("ANDROID_SYS_JSONDATA_BLANK");
        mtopResponse2.setRetMsg("返回JSONDATA为空");
        nx1.a.b(aVar);
        return "STOP";
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.BusinessErrorAfterFilter";
    }
}
