package com.alibaba.felin.core.seekbar;

import android.view.View;
import dj.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f10062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dj.a f10063b;

    public a(dj.a aVar, b bVar) {
        this.f10063b = aVar;
        this.f10062a = bVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        dj.a aVar = this.f10063b;
        aVar.f10044a.setOnSeekBarChangeListener(aVar.f10055l);
        aVar.f10044a.getViewTreeObserver().addOnGlobalLayoutListener(this.f10062a);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        dj.a aVar = this.f10063b;
        aVar.f10044a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f10062a);
        aVar.a();
    }
}
