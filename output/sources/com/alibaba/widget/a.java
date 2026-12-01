package com.alibaba.widget;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f14996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IconToolTip f14997b;

    /* JADX INFO: renamed from: com.alibaba.widget.a$a, reason: collision with other inner class name */
    public class ViewTreeObserverOnPreDrawListenerC0147a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Rect f14998a;

        public ViewTreeObserverOnPreDrawListenerC0147a(Rect rect) {
            this.f14998a = rect;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            a aVar = a.this;
            aVar.f14997b.f14967b.setup(this.f14998a, aVar.f14996a.getWidth());
            aVar.f14997b.f14967b.getViewTreeObserver().removeOnPreDrawListener(this);
            return false;
        }
    }

    public a(IconToolTip iconToolTip, ViewGroup viewGroup) {
        this.f14997b = iconToolTip;
        this.f14996a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        IconToolTip iconToolTip = this.f14997b;
        iconToolTip.f14966a.getGlobalVisibleRect(rect);
        int[] iArr = new int[2];
        iconToolTip.f14966a.getLocationOnScreen(iArr);
        rect.left = iArr[0];
        ViewGroup viewGroup = this.f14996a;
        IconToolTip.TooltipView tooltipView = iconToolTip.f14967b;
        viewGroup.addView(tooltipView, -2, -2);
        tooltipView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC0147a(rect));
    }
}
