package hy1;

import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import java.util.HashMap;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements iy1.b {
    public j a;

    @Override // iy1.b
    public final String d(gy1.g gVar) {
        HashMap mapB;
        Throwable th;
        SsrResponse ssrResponseBuild = null;
        try {
            mapB = this.a.b(gVar);
            if (mapB != null) {
                try {
                    if (mapB.get("sign") == null) {
                        ssrResponseBuild = new SsrResponse.Builder().code(417).netErrorCode(417).retCode("SSRE_SIGN_FAILED").message("签名失败").build();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    TBSdkLog.e("ssr.SsrProtocolParamBuilderBeforeFilter", gVar.b, "[deBefore]execute ProtocolParamBuilder buildParams error.", th);
                    ssrResponseBuild = new SsrResponse.Builder().code(417).netErrorCode(417).retCode("SSRE_SIGN_FAILED").message("签名失败").build();
                }
            } else {
                ssrResponseBuild = new SsrResponse.Builder().code(417).netErrorCode(417).retCode("SSRE_SIGN_FAILED").message("签名失败").build();
            }
        } catch (Throwable th3) {
            mapB = null;
            th = th3;
        }
        if (ssrResponseBuild == null) {
            gVar.c = mapB;
            return "CONTINUE";
        }
        gVar.f = ssrResponseBuild;
        ny1.a.b(gVar);
        return "STOP";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "ssr.SsrProtocolParamBuilderBeforeFilter";
    }
}
