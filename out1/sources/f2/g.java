package f2;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f13277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f13278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13279c = true;

    @RequiresApi(19)
    public static class a extends EmojiCompat.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f13280a;

        public a(EditText editText) {
            this.f13280a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.d
        public final void onInitialized() {
            super.onInitialized();
            g.a((EditText) this.f13280a.get(), 1);
        }
    }

    public g(EditText editText) {
        this.f13277a = editText;
    }

    public static void a(@Nullable EditText editText, int i10) {
        int length;
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat emojiCompatA = EmojiCompat.a();
            if (editableText == null) {
                length = 0;
            } else {
                emojiCompatA.getClass();
                length = editableText.length();
            }
            emojiCompatA.e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        EditText editText = this.f13277a;
        if (editText.isInEditMode() || !this.f13279c || EmojiCompat.f2298j == null || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iB = EmojiCompat.a().b();
        if (iB != 0) {
            if (iB == 1) {
                EmojiCompat.a().e((Spannable) charSequence, i10, i12 + i10);
                return;
            } else if (iB != 3) {
                return;
            }
        }
        EmojiCompat emojiCompatA = EmojiCompat.a();
        if (this.f13278b == null) {
            this.f13278b = new a(editText);
        }
        emojiCompatA.f(this.f13278b);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
