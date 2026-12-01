package hy1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements iy1.a {
    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x006a, please report this as an issue */
    @Override // iy1.a
    public final String c(gy1.g gVar) {
        boolean z;
        int i;
        SsrResponse ssrResponse = gVar.f;
        int i2 = ssrResponse.code;
        String str = ssrResponse.message;
        String strA = fx1.a.a("x-retcode", ssrResponse.headers);
        if (TextUtils.isEmpty(strA)) {
            if (i2 != 200) {
                strA = "SSRE_NETWORK_ERROR";
                if (!TextUtils.equals(strA, "SUCCESS")) {
                    if (i2 == -200) {
                        strA = "SSRE_NO_NETWORK";
                        str = "无网络";
                    } else {
                        if (i2 == -202) {
                            z = false;
                            if (i2 == 500) {
                                strA = "SSRE_MTOP_INTERNAL_ERROR";
                                str = "MTOP 内部错误(500)";
                            } else if (i2 == 502) {
                                strA = "SSRE_SERVICE_FAILED";
                                str = "业务错误";
                            } else if (TextUtils.equals(strA, "SSRE_URL_BLOCKED")) {
                                str = "URL被管控";
                            } else if (TextUtils.equals(strA, "SSRE_NETWORK_ERROR")) {
                            }
                            if (TextUtils.isEmpty(str)) {
                                str = "其他网络失败";
                            }
                            if (i2 != 200) {
                                TBSdkLog.d("ssr.SsrErrorMappingAfterFilter", gVar.b, "[doAfter].code=" + ssrResponse.code + ", retCode = " + strA + ", msg = " + str);
                            }
                            SsrResponse.Builder builder = new SsrResponse.Builder();
                            if (z) {
                                i = 417;
                            } else {
                                i = ssrResponse.code;
                            }
                            gVar.f = builder.code(i).netErrorCode(ssrResponse.netErrorCode).headers(ssrResponse.headers).retCode(strA).message(str).build();
                            gVar.d.u = 1;
                            return "CONTINUE";
                        }
                        strA = "SSRE_NETWORK_TIMEOUT";
                        str = "网络超时";
                    }
                    z = true;
                    if (TextUtils.isEmpty(str)) {
                        str = "其他网络失败";
                    }
                    if (i2 != 200) {
                        TBSdkLog.d("ssr.SsrErrorMappingAfterFilter", gVar.b, "[doAfter].code=" + ssrResponse.code + ", retCode = " + strA + ", msg = " + str);
                    }
                    SsrResponse.Builder builder2 = new SsrResponse.Builder();
                    if (z) {
                        i = 417;
                    } else {
                        i = ssrResponse.code;
                    }
                    gVar.f = builder2.code(i).netErrorCode(ssrResponse.netErrorCode).headers(ssrResponse.headers).retCode(strA).message(str).build();
                    gVar.d.u = 1;
                    return "CONTINUE";
                }
            }
        } else if (!TextUtils.equals(strA, "SUCCESS")) {
            if (i2 == -200) {
                strA = "SSRE_NO_NETWORK";
                str = "无网络";
            } else {
                if (i2 == -202) {
                    z = false;
                    if (i2 == 500) {
                        strA = "SSRE_MTOP_INTERNAL_ERROR";
                        str = "MTOP 内部错误(500)";
                    } else if (i2 == 502) {
                        strA = "SSRE_SERVICE_FAILED";
                        str = "业务错误";
                    } else if (TextUtils.equals(strA, "SSRE_URL_BLOCKED")) {
                        str = "URL被管控";
                    } else if (TextUtils.equals(strA, "SSRE_NETWORK_ERROR")) {
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = "其他网络失败";
                    }
                    if (i2 != 200) {
                        TBSdkLog.d("ssr.SsrErrorMappingAfterFilter", gVar.b, "[doAfter].code=" + ssrResponse.code + ", retCode = " + strA + ", msg = " + str);
                    }
                    SsrResponse.Builder builder3 = new SsrResponse.Builder();
                    if (z) {
                        i = 417;
                    } else {
                        i = ssrResponse.code;
                    }
                    gVar.f = builder3.code(i).netErrorCode(ssrResponse.netErrorCode).headers(ssrResponse.headers).retCode(strA).message(str).build();
                    gVar.d.u = 1;
                    return "CONTINUE";
                }
                strA = "SSRE_NETWORK_TIMEOUT";
                str = "网络超时";
            }
            z = true;
            if (TextUtils.isEmpty(str)) {
                str = "其他网络失败";
            }
            if (i2 != 200) {
                TBSdkLog.d("ssr.SsrErrorMappingAfterFilter", gVar.b, "[doAfter].code=" + ssrResponse.code + ", retCode = " + strA + ", msg = " + str);
            }
            SsrResponse.Builder builder4 = new SsrResponse.Builder();
            if (z) {
                i = 417;
            } else {
                i = ssrResponse.code;
            }
            gVar.f = builder4.code(i).netErrorCode(ssrResponse.netErrorCode).headers(ssrResponse.headers).retCode(strA).message(str).build();
            gVar.d.u = 1;
            return "CONTINUE";
        }
        return "CONTINUE";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "ssr.SsrErrorMappingAfterFilter";
    }
}
