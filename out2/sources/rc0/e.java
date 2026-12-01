package rc0;

import android.text.TextUtils;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.marketing.pojo.MarketingPreferentialInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e extends va0.a<MarketingPreferentialInfo> {
    public e(String str, String str2, String str3) {
        super(qc0.a.a);
        putRequest("sellerId", str);
        if (!TextUtils.isEmpty(str2)) {
            putRequest("productId", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            putRequest("scene", str3);
        }
        String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
        if (TextUtils.isEmpty(strN)) {
            return;
        }
        putRequest("originalUrl", strN);
    }

    public final boolean checkLogin() {
        return true;
    }

    public final boolean needToken() {
        return true;
    }
}
