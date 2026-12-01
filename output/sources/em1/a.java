package em1;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.huawei.secure.android.common.util.LogsUtil;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    @TargetApi(9)
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            Pattern pattern = LogsUtil.f47752a;
            if (TextUtils.isEmpty("url is null")) {
                return str;
            }
            TextUtils.isEmpty("url is null");
            return str;
        }
        try {
            if (URLUtil.isNetworkUrl(str)) {
                return new URL(str.replaceAll("[\\\\#]", MMYYInputEditText.Separator)).getHost();
            }
            LogsUtil.a("url don't starts with http or https");
            return "";
        } catch (MalformedURLException e12) {
            LogsUtil.a("getHostByURI error  MalformedURLException : " + e12.getMessage());
            return "";
        }
    }
}
