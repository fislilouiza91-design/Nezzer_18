package com.aliexpress.component.photopicker.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CropImageView extends ImageViewTouchBase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Context context;
    public float e;
    public float f;
    public int g;
    public int h;
    ArrayList<HighlightView> highlightViews;
    HighlightView motionHighlightView;

    public CropImageView(Context context) {
        super(context);
        this.highlightViews = new ArrayList<>();
    }

    public void add(HighlightView highlightView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708243378")) {
            iSurgeon.surgeon$dispatch("708243378", new Object[]{this, highlightView});
        } else {
            this.highlightViews.add(highlightView);
            invalidate();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ Matrix getUnrotatedMatrix() {
        return super.getUnrotatedMatrix();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150211548")) {
            iSurgeon.surgeon$dispatch("-1150211548", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        Iterator<HighlightView> it = this.highlightViews.iterator();
        while (it.hasNext()) {
            it.next().c(canvas);
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i, KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703785543")) {
            iSurgeon.surgeon$dispatch("-1703785543", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (this.bitmapDisplayed.a() != null) {
            for (HighlightView highlightView : this.highlightViews) {
                highlightView.c.set(getUnrotatedMatrix());
                highlightView.g();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053417795")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2053417795", new Object[]{this, motionEvent})).booleanValue();
        }
        if (((CropActivity) this.context).isSaving()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            for (HighlightView highlightView : this.highlightViews) {
                int iD = highlightView.d(motionEvent.getX(), motionEvent.getY());
                if (iD != 1) {
                    this.g = iD;
                    this.motionHighlightView = highlightView;
                    this.e = motionEvent.getX();
                    this.f = motionEvent.getY();
                    this.h = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.motionHighlightView.i(iD == 32 ? HighlightView.ModifyMode.Move : HighlightView.ModifyMode.Grow);
                    break;
                }
            }
        } else {
            if (action == 1) {
                HighlightView highlightView2 = this.motionHighlightView;
                if (highlightView2 != null) {
                    highlightView2.i(HighlightView.ModifyMode.None);
                }
                this.motionHighlightView = null;
                center();
                return true;
            }
            if (action == 2) {
                if (this.motionHighlightView != null && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.h) {
                    this.motionHighlightView.f(motionEvent.getX() - this.e, motionEvent.getY() - this.f, this.g);
                    this.e = motionEvent.getX();
                    this.f = motionEvent.getY();
                }
                if (getScale() == 1.0f) {
                    center();
                    return true;
                }
            }
        }
        return true;
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public void postTranslate(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071038024")) {
            iSurgeon.surgeon$dispatch("-1071038024", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        super.postTranslate(f, f2);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.postTranslate(f, f2);
            highlightView.g();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.widget.ImageView
    public /* bridge */ /* synthetic */ void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageBitmapResetBase(Bitmap bitmap, boolean z) {
        super.setImageBitmapResetBase(bitmap, z);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageRotateBitmapResetBase(i iVar, boolean z) {
        super.setImageRotateBitmapResetBase(iVar, z);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setRecycler(ImageViewTouchBase.c cVar) {
        super.setRecycler(cVar);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public void zoomIn() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204526164")) {
            iSurgeon.surgeon$dispatch("-204526164", new Object[]{this});
            return;
        }
        super.zoomIn();
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.set(getUnrotatedMatrix());
            highlightView.g();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public void zoomOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864842389")) {
            iSurgeon.surgeon$dispatch("-1864842389", new Object[]{this});
            return;
        }
        super.zoomOut();
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.set(getUnrotatedMatrix());
            highlightView.g();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public void zoomTo(float f, float f2, float f3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129596266")) {
            iSurgeon.surgeon$dispatch("129596266", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
            return;
        }
        super.zoomTo(f, f2, f3);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.set(getUnrotatedMatrix());
            highlightView.g();
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.highlightViews = new ArrayList<>();
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.highlightViews = new ArrayList<>();
    }
}
