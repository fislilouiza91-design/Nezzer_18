package com.alibaba.android.bindingx.core.internal;

import android.view.MotionEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f11241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f11242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f11244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f11245e;

    public final void a() {
        if (this.f11243c) {
            this.f11243c = false;
            int[] iArr = this.f11244d;
            iArr[0] = -1;
            iArr[1] = -1;
            f fVar = this.f11245e;
            if (fVar != null) {
                fVar.t("end", fVar.f11176o, new Object[0]);
                fVar.f11176o = 0.0d;
            }
            this.f11242b = 0.0d;
            this.f11241a = 0.0d;
        }
    }

    public final void b(MotionEvent motionEvent) {
        motionEvent.getEventTime();
        int[] iArr = this.f11244d;
        int iFindPointerIndex = motionEvent.findPointerIndex(iArr[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(iArr[1]);
        if (iFindPointerIndex == -1 || iFindPointerIndex2 == -1) {
            return;
        }
        double d12 = -Math.atan2(motionEvent.getY(iFindPointerIndex2) - motionEvent.getY(iFindPointerIndex), motionEvent.getX(iFindPointerIndex2) - motionEvent.getX(iFindPointerIndex));
        if (Double.isNaN(this.f11241a)) {
            this.f11242b = 0.0d;
        } else {
            this.f11242b = this.f11241a - d12;
        }
        this.f11241a = d12;
        double d13 = this.f11242b;
        if (d13 > 3.141592653589793d) {
            this.f11242b = d13 - 3.141592653589793d;
        } else if (d13 < -3.141592653589793d) {
            this.f11242b = d13 + 3.141592653589793d;
        }
        double d14 = this.f11242b;
        if (d14 > 1.5707963267948966d) {
            this.f11242b = d14 - 3.141592653589793d;
        } else if (d14 < -1.5707963267948966d) {
            this.f11242b = d14 + 3.141592653589793d;
        }
    }
}
