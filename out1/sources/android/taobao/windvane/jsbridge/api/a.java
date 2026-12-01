package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import dl1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements f.a {
    public static WVResult b(String str, String str2) {
        WVResult wVResult = new WVResult();
        wVResult.addData(str, str2);
        return wVResult;
    }

    public String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : CodeInputView.EMPTY_TEXT;
    }
}
