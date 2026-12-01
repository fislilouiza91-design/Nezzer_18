package com.alibaba.felin.core.seekbar;

import android.view.View;
import dj.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f12171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dj.a f12172b;

    public a(dj.a aVar, b bVar) {
        this.f12172b = aVar;
        this.f12171a = bVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        dj.a aVar = this.f12172b;
        aVar.f12153a.setOnSeekBarChangeListener(aVar.f12164l);
        aVar.f12153a.getViewTreeObserver().addOnGlobalLayoutListener(this.f12171a);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        dj.a aVar = this.f12172b;
        aVar.f12153a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f12171a);
        aVar.a();
    }
}
