package si;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.SoftReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f68296a;

    public a(b bVar) {
        this.f68296a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        boolean z12;
        SoftReference<EditText> softReference;
        String string = charSequence.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        String string2 = charSequence.toString();
        b bVar = this.f68296a;
        boolean z13 = true;
        String strReplaceAll = "";
        if (bVar.f68299c || !com.alibaba.felin.core.utils.b.f12415a.matcher(string).find()) {
            z12 = false;
        } else {
            if (!TextUtils.isEmpty(string)) {
                string = string.replaceAll("[一-龥]", "");
            }
            z12 = true;
        }
        if (!bVar.f68300d) {
            Pattern pattern = com.alibaba.felin.core.utils.b.f12415a;
            if (string != null && (string.contains(" ") || string.contains("@") || string.contains(" ") || string.contains("#") || string.contains("＃") || string.contains("\\") || string.contains("\t"))) {
                string = string.replace(" ", "").replace("@", "").replace("#", "").replace("＃", "").replace("\\", "").replace("\t", "");
                z12 = true;
            }
        }
        if (bVar.f68298b) {
            z13 = z12;
        } else {
            Pattern pattern2 = com.alibaba.felin.core.utils.b.f12416b;
            if (pattern2.matcher(string).find()) {
                if (string != null) {
                    strReplaceAll = pattern2.matcher(string).find() ? string.replaceAll("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", "") : string;
                }
                string = strReplaceAll;
            } else {
                z13 = z12;
            }
        }
        if (!z13 || string2.equals(string) || (softReference = bVar.f68297a) == null || softReference.get() == null) {
            return;
        }
        bVar.f68297a.get().setText(string);
        bVar.f68297a.get().setSelection(string.length());
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
    }
}
