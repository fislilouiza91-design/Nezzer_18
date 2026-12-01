package com.alibaba.felin.optional.gestrueimageview;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10704b;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.f10703a = f10;
        this.f10704b = f11;
        return true;
    }
}
