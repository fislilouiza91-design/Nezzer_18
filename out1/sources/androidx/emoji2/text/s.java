package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.text.PrecomputedTextCompat;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2369a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public Spannable f2370b;

    public static class a {
        public boolean a(CharSequence charSequence) {
            return charSequence instanceof PrecomputedTextCompat;
        }
    }

    @RequiresApi(28)
    public static class b extends a {
        @Override // androidx.emoji2.text.s.a
        public final boolean a(CharSequence charSequence) {
            return t.a(charSequence) || (charSequence instanceof PrecomputedTextCompat);
        }
    }

    public s(@NonNull Spannable spannable) {
        this.f2370b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f2370b;
        if (!this.f2369a) {
            if ((Build.VERSION.SDK_INT < 28 ? new a() : new b()).a(spannable)) {
                this.f2370b = new SpannableString(spannable);
            }
        }
        this.f2369a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f2370b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    @NonNull
    @RequiresApi(api = 24)
    public final IntStream chars() {
        return this.f2370b.chars();
    }

    @Override // java.lang.CharSequence
    @NonNull
    @RequiresApi(api = 24)
    public final IntStream codePoints() {
        return this.f2370b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f2370b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f2370b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f2370b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f2370b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f2370b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f2370b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f2370b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f2370b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final CharSequence subSequence(int i10, int i11) {
        return this.f2370b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final String toString() {
        return this.f2370b.toString();
    }

    public s(@NonNull CharSequence charSequence) {
        this.f2370b = new SpannableString(charSequence);
    }
}
