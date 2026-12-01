package android.taobao.windvane.webview;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aesearch.srp.config.SrpSwitcher;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements APSecuritySdk.InitResultListener, zg0.c {
    public static String a(StringBuilder sb2, int i10, char c10) {
        sb2.append(i10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String b(StringBuilder sb2, JSONObject jSONObject, char c10) {
        sb2.append(jSONObject);
        sb2.append(c10);
        return sb2.toString();
    }

    public void onConfigUpdate(String str, Map map) {
        SrpSwitcher.a(str, map);
    }

    public void onResult(APSecuritySdk.TokenResult tokenResult) {
        InitSecurityBridge.c(tokenResult);
    }
}
