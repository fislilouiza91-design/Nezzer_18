package k;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14262a = "";

    public static String a(Context context) {
        String str;
        SharedPreferences.Editor editorEdit;
        synchronized (c.class) {
            try {
                if (d.d.y(f14262a)) {
                    String string = context.getSharedPreferences("alipay_vkey_random", 0).getString("random", CodeInputView.EMPTY_TEXT);
                    f14262a = string;
                    if (d.d.y(string)) {
                        String strB = d.d.B(UUID.randomUUID().toString());
                        f14262a = strB;
                        if (strB != null && (editorEdit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) != null) {
                            editorEdit.putString("random", strB);
                            try {
                                editorEdit.apply();
                            } catch (Throwable th2) {
                                o.b.e("SEC_SDK-apdid", th2);
                            }
                        }
                    }
                }
                str = f14262a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return str;
    }
}
