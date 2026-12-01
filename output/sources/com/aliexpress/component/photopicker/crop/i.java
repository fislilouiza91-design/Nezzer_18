package com.aliexpress.component.photopicker.crop;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f26621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26622b;

    public i(Bitmap bitmap, int i12) {
        this.f26621a = bitmap;
        this.f26622b = i12 % 360;
    }

    public final Bitmap a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1038605255") ? (Bitmap) iSurgeon.surgeon$dispatch("-1038605255", new Object[]{this}) : this.f26621a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891604138")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-891604138", new Object[]{this})).intValue();
        }
        if (this.f26621a == null) {
            return 0;
        }
        return f() ? this.f26621a.getWidth() : this.f26621a.getHeight();
    }

    public final Matrix c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453855686")) {
            return (Matrix) iSurgeon.surgeon$dispatch("-1453855686", new Object[]{this});
        }
        Matrix matrix = new Matrix();
        Bitmap bitmap = this.f26621a;
        if (bitmap != null && this.f26622b != 0) {
            matrix.preTranslate(-(bitmap.getWidth() / 2), -(this.f26621a.getHeight() / 2));
            matrix.postRotate(this.f26622b);
            matrix.postTranslate(e() / 2, b() / 2);
        }
        return matrix;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "945797215") ? ((Integer) iSurgeon.surgeon$dispatch("945797215", new Object[]{this})).intValue() : this.f26622b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714350285")) {
            return ((Integer) iSurgeon.surgeon$dispatch("714350285", new Object[]{this})).intValue();
        }
        if (this.f26621a == null) {
            return 0;
        }
        return f() ? this.f26621a.getHeight() : this.f26621a.getWidth();
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952406240")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1952406240", new Object[]{this})).booleanValue();
        }
        return (this.f26622b / 90) % 2 != 0;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924866579")) {
            iSurgeon.surgeon$dispatch("-924866579", new Object[]{this});
            return;
        }
        Bitmap bitmap = this.f26621a;
        if (bitmap != null) {
            bitmap.recycle();
            this.f26621a = null;
        }
    }

    public final void h(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199495743")) {
            iSurgeon.surgeon$dispatch("1199495743", new Object[]{this, bitmap});
        } else {
            this.f26621a = bitmap;
        }
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165724963")) {
            iSurgeon.surgeon$dispatch("165724963", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f26622b = i12;
        }
    }
}
