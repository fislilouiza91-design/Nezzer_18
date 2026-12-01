package zh;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements b {
    @Override // zh.b
    public final String a(String str) {
        return !TextUtils.isEmpty(str) ? str : CodeInputView.EMPTY_TEXT;
    }
}
