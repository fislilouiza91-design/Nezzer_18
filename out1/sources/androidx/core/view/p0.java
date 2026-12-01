package androidx.core.view;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p0 extends ViewCompat.b<CharSequence> {
    @Override // androidx.core.view.ViewCompat.b
    @RequiresApi(28)
    public final CharSequence a(View view) {
        return ViewCompat.m.b(view);
    }

    @Override // androidx.core.view.ViewCompat.b
    @RequiresApi(28)
    public final void b(View view, CharSequence charSequence) {
        ViewCompat.m.h(view, charSequence);
    }

    @Override // androidx.core.view.ViewCompat.b
    public final boolean d(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
