package si;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.ref.SoftReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f15893a;

    public a(b bVar) {
        this.f15893a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10;
        SoftReference<EditText> softReference;
        String string = charSequence.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        String string2 = charSequence.toString();
        b bVar = this.f15893a;
        boolean z11 = bVar.f15896c;
        boolean z12 = true;
        String strReplaceAll = CodeInputView.EMPTY_TEXT;
        if (z11 || !com.alibaba.felin.core.utils.b.f10306a.matcher(string).find()) {
            z10 = false;
        } else {
            if (!TextUtils.isEmpty(string)) {
                string = string.replaceAll("[一-龥]", CodeInputView.EMPTY_TEXT);
            }
            z10 = true;
        }
        if (!bVar.f15897d) {
            Pattern pattern = com.alibaba.felin.core.utils.b.f10306a;
            if (string != null && (string.contains(" ") || string.contains("@") || string.contains(" ") || string.contains(Constants.Prefix.COLOR_PREFIX) || string.contains("＃") || string.contains("\\") || string.contains("\t"))) {
                string = string.replace(" ", CodeInputView.EMPTY_TEXT).replace("@", CodeInputView.EMPTY_TEXT).replace(Constants.Prefix.COLOR_PREFIX, CodeInputView.EMPTY_TEXT).replace("＃", CodeInputView.EMPTY_TEXT).replace("\\", CodeInputView.EMPTY_TEXT).replace("\t", CodeInputView.EMPTY_TEXT);
                z10 = true;
            }
        }
        if (bVar.f15895b) {
            z12 = z10;
        } else {
            Pattern pattern2 = com.alibaba.felin.core.utils.b.f10307b;
            if (pattern2.matcher(string).find()) {
                if (string != null) {
                    strReplaceAll = pattern2.matcher(string).find() ? string.replaceAll("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", CodeInputView.EMPTY_TEXT) : string;
                }
                string = strReplaceAll;
            } else {
                z12 = z10;
            }
        }
        if (!z12 || string2.equals(string) || (softReference = bVar.f15894a) == null || softReference.get() == null) {
            return;
        }
        bVar.f15894a.get().setText(string);
        bVar.f15894a.get().setSelection(string.length());
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
