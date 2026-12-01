package androidx.core.view;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q0 extends ViewCompat.b<CharSequence> {
    @Override // androidx.core.view.ViewCompat.b
    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public final CharSequence a(View view) {
        return ViewCompat.o.a(view);
    }

    @Override // androidx.core.view.ViewCompat.b
    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public final void b(View view, CharSequence charSequence) {
        ViewCompat.o.b(view, charSequence);
    }

    @Override // androidx.core.view.ViewCompat.b
    public final boolean d(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
