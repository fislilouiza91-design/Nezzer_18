package v0;

import android.text.TextUtils;
import c1.n;
import c1.p;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.zcache.ZCacheInitTask;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.model.ZCacheResourceResponse;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c {
    public static InputStream getInputStreamByUrl(String str) {
        String strC = p.c(str);
        String strReplaceAll = TextUtils.isEmpty(strC) ? CodeInputView.EMPTY_TEXT : strC.replaceAll("^((?i)https:)?//", "http://");
        ZCacheInitTask.getInstance().init();
        ZCacheResourceResponse zCacheResource = ZCacheManager.instance().getZCacheResource(strReplaceAll);
        if (zCacheResource != null) {
            boolean z10 = zCacheResource.isSuccess;
        }
        n.f();
        if (zCacheResource == null || !zCacheResource.isSuccess) {
            return null;
        }
        return zCacheResource.inputStream;
    }

    @Deprecated
    public static String getLocPathByUrl(String str, boolean z10) {
        return CodeInputView.EMPTY_TEXT;
    }

    @Deprecated
    public static String getStreamByUrl(String str) {
        InputStream inputStreamByUrl = getInputStreamByUrl(str);
        if (inputStreamByUrl == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStreamByUrl.read(bArr);
                if (i10 == -1) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static String getStreamByUrl(String str, String str2) {
        return null;
    }
}
