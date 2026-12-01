package p;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import d.d;
import java.util.HashMap;
import o.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static synchronized String a(Context context, String str, String str2) {
        if (context != null) {
            if (!d.y(str) && !d.y(str2)) {
                try {
                    String string = context.getSharedPreferences(str, 0).getString(str2, CodeInputView.EMPTY_TEXT);
                    if (d.y(string)) {
                        return null;
                    }
                    return d.g(d.r(), string);
                } catch (Throwable th2) {
                    b.e("SEC_SDK-tool", th2);
                    return null;
                }
                throw th;
            }
        }
        return null;
    }

    public static synchronized void b(Context context, String str, String str2, String str3) {
        if (d.y(str) || d.y(str2) || context == null) {
            return;
        }
        try {
            String strS = d.s(d.r(), str3);
            HashMap map = new HashMap(1);
            map.put(str2, strS);
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            if (editorEdit != null) {
                for (String str4 : map.keySet()) {
                    editorEdit.putString(str4, (String) map.get(str4));
                }
                try {
                    editorEdit.apply();
                } catch (Throwable th2) {
                    b.e("SEC_SDK-apdid", th2);
                }
            }
        } catch (Throwable th3) {
            b.e("SEC_SDK-tool", th3);
        }
    }
}
