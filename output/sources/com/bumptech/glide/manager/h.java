package com.bumptech.glide.manager;

import android.app.Activity;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(26)
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<Activity> f41792a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f41793b;

    @Override // com.bumptech.glide.manager.i
    public final void a(FragmentActivity fragmentActivity) {
        if (!this.f41793b && this.f41792a.add(fragmentActivity)) {
            View decorView = fragmentActivity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new g(this, decorView));
        }
    }
}
