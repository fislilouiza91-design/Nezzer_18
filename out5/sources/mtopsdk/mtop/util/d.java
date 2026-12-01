package mtopsdk.mtop.util;

import com.alibaba.fastjson.JSON;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    @Deprecated
    public static BaseOutDo a(byte[] bArr, Class<?> cls) {
        if (cls == null || bArr == null || bArr.length == 0) {
            TBSdkLog.d("mtopsdk.MtopConvert", null, "[jsonToOutputDO]outClass is null or jsonData is blank");
            return null;
        }
        try {
            return (BaseOutDo) JSON.parseObject(new String(bArr, "UTF-8"), cls);
        } catch (Throwable th) {
            TBSdkLog.e("mtopsdk.MtopConvert", null, "[jsonToOutputDO]invoke JSON.parseObject error ---Class=".concat(cls.getName()), th);
            return null;
        }
    }

    @Deprecated
    public static BaseOutDo b(MtopResponse mtopResponse, Class<?> cls) {
        if (cls != null) {
            return a(mtopResponse.getBytedata(), cls);
        }
        TBSdkLog.d("mtopsdk.MtopConvert", null, "outClass is null or response is null");
        return null;
    }
}
