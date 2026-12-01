package com.alibaba.felin.core.horizon;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HorizontalListView f9673a;

    public a(HorizontalListView horizontalListView) {
        this.f9673a = horizontalListView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f9673a.f9637a.onTouchEvent(motionEvent);
    }
}
