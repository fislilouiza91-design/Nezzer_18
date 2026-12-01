package com.alibaba.felin.optional.gestrueimageview;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12813b;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
        this.f12812a = f12;
        this.f12813b = f13;
        return true;
    }
}
