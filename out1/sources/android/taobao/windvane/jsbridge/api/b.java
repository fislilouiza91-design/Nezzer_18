package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.android.aehome.page.repo.m;
import dl1.f;
import dq0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements zg0.d, f.a {
    public static JSONObject b(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, (Object) str2);
        jSONObject.put(str3, (Object) str4);
        return jSONObject;
    }

    public String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? CodeInputView.EMPTY_TEXT : String.valueOf(m.a(applicationInfo));
    }

    public void onConfigUpdate(String str) {
        g.a(str);
    }
}
