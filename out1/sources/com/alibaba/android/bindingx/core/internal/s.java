package com.alibaba.android.bindingx.core.internal;

import android.view.MotionEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f9134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f9135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f9137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f9138e;

    public final void a() {
        if (this.f9136c) {
            this.f9136c = false;
            int[] iArr = this.f9137d;
            iArr[0] = -1;
            iArr[1] = -1;
            f fVar = this.f9138e;
            if (fVar != null) {
                fVar.t("end", fVar.f9069o, new Object[0]);
                fVar.f9069o = 0.0d;
            }
            this.f9135b = 0.0d;
            this.f9134a = 0.0d;
        }
    }

    public final void b(MotionEvent motionEvent) {
        motionEvent.getEventTime();
        int[] iArr = this.f9137d;
        int iFindPointerIndex = motionEvent.findPointerIndex(iArr[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(iArr[1]);
        if (iFindPointerIndex == -1 || iFindPointerIndex2 == -1) {
            return;
        }
        double d10 = -Math.atan2(motionEvent.getY(iFindPointerIndex2) - motionEvent.getY(iFindPointerIndex), motionEvent.getX(iFindPointerIndex2) - motionEvent.getX(iFindPointerIndex));
        if (Double.isNaN(this.f9134a)) {
            this.f9135b = 0.0d;
        } else {
            this.f9135b = this.f9134a - d10;
        }
        this.f9134a = d10;
        double d11 = this.f9135b;
        if (d11 > 3.141592653589793d) {
            this.f9135b = d11 - 3.141592653589793d;
        } else if (d11 < -3.141592653589793d) {
            this.f9135b = d11 + 3.141592653589793d;
        }
        double d12 = this.f9135b;
        if (d12 > 1.5707963267948966d) {
            this.f9135b = d12 - 3.141592653589793d;
        } else if (d12 < -1.5707963267948966d) {
            this.f9135b = d12 + 3.141592653589793d;
        }
    }
}
