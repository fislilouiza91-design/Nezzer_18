package androidx.core.view;

import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r0 extends ViewCompat.b<Boolean> {
    @Override // androidx.core.view.ViewCompat.b
    @RequiresApi(28)
    public final Boolean a(View view) {
        return Boolean.valueOf(ViewCompat.m.c(view));
    }

    @Override // androidx.core.view.ViewCompat.b
    @RequiresApi(28)
    public final void b(View view, Boolean bool) {
        ViewCompat.m.g(view, bool.booleanValue());
    }

    @Override // androidx.core.view.ViewCompat.b
    public final boolean d(Boolean bool, Boolean bool2) {
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
    }
}
