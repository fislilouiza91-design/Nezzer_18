package kx1;

import java.util.HashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements ix1.b {
    public final rm0.a a;

    public d(rm0.a aVar) {
        this.a = aVar;
    }

    @Override // ix1.b
    public final String b(hx1.a aVar) {
        HashMap mapB;
        Throwable th;
        MtopRequest mtopRequest = aVar.b;
        MtopResponse mtopResponse = null;
        try {
            mapB = this.a.b(aVar);
            try {
                if (mapB == null) {
                    mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), "ANDROID_SYS_INIT_MTOP_ISIGN_ERROR", "初始化Mtop签名类ISign失败");
                } else if (mapB.get("sign") == null) {
                    String str = (String) mapB.get("SG_ERROR_CODE");
                    StringBuilder sb = new StringBuilder(48);
                    sb.append("ANDROID_SYS_GENERATE_MTOP_SIGN_ERROR");
                    if (str != null) {
                        sb.append("(");
                        sb.append(str);
                        sb.append(")");
                    }
                    mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), sb.toString(), "生成Mtop签名sign失败");
                }
            } catch (Throwable th2) {
                th = th2;
                TBSdkLog.e("mtopsdk.ProtocolParamBuilderBeforeFilter", aVar.h, "[deBefore]execute ProtocolParamBuilder buildParams error.", th);
                mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), "ANDROID_SYS_BUILD_PROTOCOL_PARAMS_ERROR", "组装MTOP协议参数错误");
            }
        } catch (Throwable th3) {
            mapB = null;
            th = th3;
        }
        if (mtopResponse == null) {
            aVar.i = mapB;
            return "CONTINUE";
        }
        aVar.c = mtopResponse;
        nx1.a.b(aVar);
        return "STOP";
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.ProtocolParamBuilderBeforeFilter";
    }
}
