package rc0;

import android.text.TextUtils;
import com.aliexpress.component.marketing.pojo.MobilePlatformCouponWrapInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f extends va0.a<MobilePlatformCouponWrapInfo> {
    public f(String str) {
        super(qc0.a.g);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        putRequest("scene", str);
    }

    public final boolean checkLogin() {
        return false;
    }

    public final boolean needToken() {
        return false;
    }
}
