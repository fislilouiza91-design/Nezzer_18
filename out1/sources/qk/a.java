package qk;

import android.content.res.Resources;
import androidx.annotation.StringRes;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.app.AEApp;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static String a(@StringRes int i10, String str) {
        String string;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        try {
            if (g.f15541b != null && g.f15542c != null) {
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                i.b(aEApp, "ApplicationContext.getContext()");
                String resourceEntryName = aEApp.getResources().getResourceEntryName(i10);
                Resources resources = g.f15541b;
                int identifier = resources != null ? resources.getIdentifier(resourceEntryName, Constants.DefType.DEF_TYPE_STRING, g.f15542c) : 0;
                if (identifier != 0) {
                    Resources resources2 = g.f15541b;
                    return (resources2 == null || (string = resources2.getString(identifier)) == null) ? CodeInputView.EMPTY_TEXT : string;
                }
            }
        } catch (Throwable th2) {
            ph.e.f("resourcePatch", i.a.a(th2, new StringBuilder("GlobalResourceManager getString fail: ")));
            b.a("getResourceString", th2.getMessage());
        }
        return str;
    }
}
