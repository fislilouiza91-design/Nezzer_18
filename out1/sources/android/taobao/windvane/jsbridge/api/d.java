package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.firebase.FirebaseCommonRegistrar;
import dl1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements f.a {
    public static String b(String str, String str2) {
        return str + str2;
    }

    public static String c(String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(str + str2 + str3);
        return sb2.toString();
    }

    public String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? FirebaseCommonRegistrar.a(installerPackageName) : CodeInputView.EMPTY_TEXT;
    }
}
