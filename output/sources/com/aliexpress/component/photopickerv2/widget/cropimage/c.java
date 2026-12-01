package com.aliexpress.component.photopickerv2.widget.cropimage;

import android.view.MotionEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CropImageView.c f26891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f26892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f26894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f26895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f26896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f26897g;

    public final float a(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700998031")) {
            return ((Float) iSurgeon.surgeon$dispatch("700998031", new Object[]{this, motionEvent})).floatValue();
        }
        this.f26894d = motionEvent.getX(0);
        this.f26895e = motionEvent.getY(0);
        this.f26896f = motionEvent.getX(1);
        float y12 = motionEvent.getY(1);
        this.f26897g = y12;
        return (y12 - this.f26895e) / (this.f26896f - this.f26894d);
    }

    public final void b(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361274138")) {
            iSurgeon.surgeon$dispatch("-361274138", new Object[]{this, motionEvent});
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 2) {
            if ((actionMasked == 5 || actionMasked == 6) && motionEvent.getPointerCount() == 2) {
                this.f26892b = a(motionEvent);
                return;
            }
            return;
        }
        if (motionEvent.getPointerCount() > 1) {
            float fA = a(motionEvent);
            this.f26893c = fA;
            double degrees = Math.toDegrees(Math.atan(fA)) - Math.toDegrees(Math.atan(this.f26892b));
            if (Math.abs(degrees) <= 120.0d) {
                this.f26891a.a((float) degrees, (this.f26896f + this.f26894d) / 2.0f, (this.f26897g + this.f26895e) / 2.0f);
            }
            this.f26892b = this.f26893c;
        }
    }
}
