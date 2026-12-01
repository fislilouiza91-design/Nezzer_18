package n0;

import android.annotation.SuppressLint;
import android.taobao.windvane.webview.n;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import z0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends e {
    @Override // z0.e
    @SuppressLint({"NewApi", "DefaultLocale"})
    public final n b(String str) {
        if (c1.n.e()) {
            c1.n.a();
        }
        if (TextUtils.isEmpty(str) || str.length() <= 6 || !str.substring(0, 7).toLowerCase().startsWith("file://")) {
            return null;
        }
        return new n(CodeInputView.EMPTY_TEXT, "utf-8", null, null);
    }
}
