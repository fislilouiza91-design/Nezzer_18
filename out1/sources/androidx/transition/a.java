package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import s2.k;
import s2.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f3528a;

    public a(View view) {
        this.f3528a = view;
    }

    @Override // androidx.transition.Transition.d
    public final void d(@NonNull Transition transition) {
        m mVar = k.f15730a;
        mVar.c(this.f3528a, 1.0f);
        mVar.getClass();
        transition.z(this);
    }
}
