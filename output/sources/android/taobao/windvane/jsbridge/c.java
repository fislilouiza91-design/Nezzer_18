package android.taobao.windvane.jsbridge;

import com.facebook.login.widget.LoginButton;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements androidx.p003activity.result.a {
    public static HashMap a(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put(str, str2);
        map.put(str3, str4);
        return map;
    }

    @Override // androidx.p003activity.result.a
    public void c(Object obj) {
        LoginButton.Companion companion = LoginButton.INSTANCE;
    }
}
