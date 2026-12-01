package h;

import android.content.Context;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.dp.DeviceSecuritySDK;
import com.taobao.dp.http.IUrlRequestService;
import com.twitter.sdk.android.core.models.e;
import d.d;
import o.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f13628a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f13629b = false;

    public static synchronized String a(Context context) {
        try {
            if (d.y(f13628a)) {
                f13628a = p.a.a(context, "xxxwww_v2", "umidtk");
                if (d.y(f13628a)) {
                    String securityToken = CodeInputView.EMPTY_TEXT;
                    try {
                        securityToken = DeviceSecuritySDK.getInstance(context).getSecurityToken();
                    } catch (Throwable th2) {
                        b.e("SEC_SDK-apdid", th2);
                    }
                    f13628a = b(context, securityToken);
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f13628a;
    }

    public static String b(Context context, String str) {
        if (!d.y(str)) {
            if (!(str == null ? false : str.equals("000000000000000000000000"))) {
                return str;
            }
        }
        String strX = d.x(context);
        return ((strX == null || !strX.contains(WVUtils.URL_DATA_CHAR)) && !d.y(strX)) ? strX : CodeInputView.EMPTY_TEXT;
    }

    public static void c(Context context) {
        String securityToken = CodeInputView.EMPTY_TEXT;
        try {
            f13629b = false;
            DeviceSecuritySDK.getInstance(context).initAsync(CodeInputView.EMPTY_TEXT, 0, (IUrlRequestService) null, new e());
            for (int i10 = 3000; !f13629b && i10 > 0; i10 -= 10) {
                Thread.sleep(10);
            }
            securityToken = DeviceSecuritySDK.getInstance(context).getSecurityToken();
        } catch (Throwable th2) {
            b.d("SEC_SDK-apdid", "umid request error", th2);
        }
        String strB = b(context, securityToken);
        if (d.A(strB)) {
            p.a.b(context, "xxxwww_v2", "umidtk", strB);
            f13628a = strB;
        }
    }
}
