package com.alibaba.widget;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Runnable {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ IconToolTip b;

    /* JADX INFO: renamed from: com.alibaba.widget.a$a, reason: collision with other inner class name */
    public class ViewTreeObserverOnPreDrawListenerC0015a implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ Rect a;

        public ViewTreeObserverOnPreDrawListenerC0015a(Rect rect) {
            this.a = rect;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            a aVar = a.this;
            aVar.b.b.setup(this.a, aVar.a.getWidth());
            aVar.b.b.getViewTreeObserver().removeOnPreDrawListener(this);
            return false;
        }
    }

    public a(IconToolTip iconToolTip, ViewGroup viewGroup) {
        this.b = iconToolTip;
        this.a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        IconToolTip iconToolTip = this.b;
        iconToolTip.a.getGlobalVisibleRect(rect);
        int[] iArr = new int[2];
        iconToolTip.a.getLocationOnScreen(iArr);
        rect.left = iArr[0];
        ViewGroup viewGroup = this.a;
        IconToolTip.TooltipView tooltipView = iconToolTip.b;
        viewGroup.addView(tooltipView, -2, -2);
        tooltipView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC0015a(rect));
    }
}
