package jx1;

import androidx.annotation.NonNull;
import com.braintreepayments.api.c3;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        String str = aVar.h;
        tx1.c cVar = tx1.c.q;
        tx1.c.s.getClass();
        mtopsdk.common.util.d dVar = tx1.c.r;
        if (!dVar.b) {
            TBSdkLog.g("mtopsdk.ErrorCodeMappingAfterFilter", str, "GlobalErrorCodeMappingOpen=false,Don't do ErrorCode Mapping.");
            return "CONTINUE";
        }
        MtopResponse mtopResponse = aVar.c;
        if (!mtopResponse.isApiSuccess()) {
            try {
                if (mtopResponse.isNoNetwork()) {
                    aVar.g.b = true;
                }
                if (mtopResponse.isNetworkError()) {
                    mtopResponse.mappingCodeSuffix = mtopsdk.mtop.util.a.a.get(mtopResponse.getRetCode());
                    mtopResponse.mappingCode = mtopsdk.mtop.util.a.a(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                    String strA = cVar.a("NETWORK_ERROR_MAPPING");
                    if (strA == null) {
                        strA = "网络竟然崩溃了";
                    }
                    mtopResponse.setRetMsg(strA);
                    aVar.g.x = 1;
                    return "CONTINUE";
                }
                aVar.g.x = 2;
                if (!mtopResponse.is41XResult() && !mtopResponse.isApiLockedResult()) {
                    if (mtopResponse.isMtopServerError()) {
                        if (c3.c(mtopResponse.mappingCodeSuffix)) {
                            String str2 = mtopsdk.mtop.util.a.a.get(mtopResponse.getRetCode());
                            mtopResponse.mappingCodeSuffix = c3.e(str2) ? str2 : "ES00000";
                        }
                        mtopResponse.mappingCode = mtopsdk.mtop.util.a.a(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                        String strA2 = cVar.a("SERVICE_ERROR_MAPPING");
                        mtopResponse.setRetMsg(strA2 != null ? strA2 : "服务竟然出错了");
                        return "CONTINUE";
                    }
                    if (mtopResponse.isMtopSdkError()) {
                        String retCode = mtopResponse.getRetCode();
                        String str3 = mtopsdk.mtop.util.a.a.get(retCode);
                        if (retCode != null && retCode.startsWith("ANDROID_SYS_GENERATE_MTOP_SIGN_ERROR")) {
                            str3 = "EC40002";
                        }
                        if (!c3.e(str3)) {
                            str3 = "EC00000";
                        }
                        mtopResponse.mappingCodeSuffix = str3;
                        mtopResponse.mappingCode = mtopsdk.mtop.util.a.a(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                        String strA3 = cVar.a("SERVICE_ERROR_MAPPING");
                        mtopResponse.setRetMsg(strA3 != null ? strA3 : "服务竟然出错了");
                        return "CONTINUE";
                    }
                    aVar.g.x = 3;
                    if (c3.e(mtopResponse.mappingCodeSuffix)) {
                        mtopResponse.mappingCode = mtopResponse.mappingCodeSuffix;
                        return "CONTINUE";
                    }
                    String retCode2 = mtopResponse.getRetCode();
                    mtopResponse.mappingCode = retCode2;
                    if (c3.c(retCode2)) {
                        return "CONTINUE";
                    }
                    if (!dVar.c) {
                        TBSdkLog.g("mtopsdk.ErrorCodeMappingAfterFilter", str, "BizErrorCodeMappingOpen=false,Don't do BizErrorCode Mapping.");
                        return "CONTINUE";
                    }
                    if (retCode2.length() == 17 && retCode2.charAt(1) == '-') {
                        return "CONTINUE";
                    }
                    if (cVar.b != null) {
                        String key = aVar.b.getKey();
                        if (cVar.b.contains(key)) {
                            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                                TBSdkLog.g("mtopsdk.ErrorCodeMappingAfterFilter", str, "apiKey in degradeBizErrorMappingApiSet,apiKey=" + key);
                            }
                            return "CONTINUE";
                        }
                    }
                    try {
                        if (mtopsdk.common.util.c.e(retCode2)) {
                            mtopResponse.mappingCode = "TERR00000";
                            TBSdkLog.d("mtopsdk.ErrorCodeMappingAfterFilter", str, "retCode contain chinese character,retCode=".concat(retCode2));
                            return "CONTINUE";
                        }
                        String strA4 = mtopsdk.common.util.c.a(retCode2);
                        if (c3.e(strA4)) {
                            long j = dVar.d;
                            if (strA4.length() <= j || j <= 0) {
                                mtopResponse.mappingCode = strA4;
                            } else {
                                mtopResponse.mappingCode = strA4.substring(0, (int) j);
                            }
                        }
                    } catch (Exception e) {
                        TBSdkLog.e("mtopsdk.ErrorCodeMappingAfterFilter", str, "Mapping biz retCode to mappingCode error.retCode=".concat(retCode2), e);
                    }
                }
                String str4 = mtopsdk.mtop.util.a.a.get(mtopResponse.getRetCode());
                mtopResponse.mappingCodeSuffix = c3.e(str4) ? str4 : "ES00000";
                mtopResponse.mappingCode = mtopsdk.mtop.util.a.a(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
                String strA5 = cVar.a("FLOW_LIMIT_ERROR_MAPPING");
                if (strA5 == null) {
                    strA5 = "前方拥挤，亲稍等再试试";
                }
                mtopResponse.setRetMsg(strA5);
                return "CONTINUE";
            } finally {
                TBSdkLog.d("mtopsdk.ErrorCodeMappingAfterFilter", str, mtopResponse.getResponseLog());
                TBSdkLog.d("mtopsdk.ErrorCodeMappingAfterFilter", str, aVar.b.getRequestLog() + aVar.a());
                zx1.c.a aVar2 = zx1.c.a;
            }
        }
        return "CONTINUE";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "mtopsdk.ErrorCodeMappingAfterFilter";
    }
}
