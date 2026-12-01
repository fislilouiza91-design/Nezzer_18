package f2;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f13266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f13267b;

    @RequiresApi(19)
    public static class a extends EmojiCompat.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f13268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference f13269b;

        public a(TextView textView, d dVar) {
            this.f13268a = new WeakReference(textView);
            this.f13269b = new WeakReference(dVar);
        }

        @Override // androidx.emoji2.text.EmojiCompat.d
        public final void onInitialized() {
            InputFilter[] filters;
            int length;
            super.onInitialized();
            TextView textView = (TextView) this.f13268a.get();
            InputFilter inputFilter = (InputFilter) this.f13269b.get();
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    if (textView.isAttachedToWindow()) {
                        CharSequence text = textView.getText();
                        EmojiCompat emojiCompatA = EmojiCompat.a();
                        if (text == null) {
                            length = 0;
                        } else {
                            emojiCompatA.getClass();
                            length = text.length();
                        }
                        CharSequence charSequenceE = emojiCompatA.e(text, 0, length);
                        if (text == charSequenceE) {
                            return;
                        }
                        int selectionStart = Selection.getSelectionStart(charSequenceE);
                        int selectionEnd = Selection.getSelectionEnd(charSequenceE);
                        textView.setText(charSequenceE);
                        if (charSequenceE instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequenceE;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public d(@NonNull TextView textView) {
        this.f13266a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        TextView textView = this.f13266a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iB = EmojiCompat.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return EmojiCompat.a().e(charSequence, 0, charSequence.length());
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        EmojiCompat emojiCompatA = EmojiCompat.a();
        if (this.f13267b == null) {
            this.f13267b = new a(textView, this);
        }
        emojiCompatA.f(this.f13267b);
        return charSequence;
    }
}
