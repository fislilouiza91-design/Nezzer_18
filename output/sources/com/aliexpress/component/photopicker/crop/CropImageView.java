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

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f26565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f26566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26568h;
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
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i12, KeyEvent keyEvent) {
        return super.onKeyDown(i12, keyEvent);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i12, KeyEvent keyEvent) {
        return super.onKeyUp(i12, keyEvent);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703785543")) {
            iSurgeon.surgeon$dispatch("-1703785543", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        if (this.bitmapDisplayed.a() != null) {
            for (HighlightView highlightView : this.highlightViews) {
                highlightView.f26571c.set(getUnrotatedMatrix());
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
                    this.f26567g = iD;
                    this.motionHighlightView = highlightView;
                    this.f26565e = motionEvent.getX();
                    this.f26566f = motionEvent.getY();
                    this.f26568h = motionEvent.getPointerId(motionEvent.getActionIndex());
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
                if (this.motionHighlightView != null && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.f26568h) {
                    this.motionHighlightView.f(motionEvent.getX() - this.f26565e, motionEvent.getY() - this.f26566f, this.f26567g);
                    this.f26565e = motionEvent.getX();
                    this.f26566f = motionEvent.getY();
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
    public void postTranslate(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071038024")) {
            iSurgeon.surgeon$dispatch("-1071038024", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        super.postTranslate(f12, f13);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.f26571c.postTranslate(f12, f13);
            highlightView.g();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.widget.ImageView
    public /* bridge */ /* synthetic */ void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageBitmapResetBase(Bitmap bitmap, boolean z12) {
        super.setImageBitmapResetBase(bitmap, z12);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageRotateBitmapResetBase(i iVar, boolean z12) {
        super.setImageRotateBitmapResetBase(iVar, z12);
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
            highlightView.f26571c.set(getUnrotatedMatrix());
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
            highlightView.f26571c.set(getUnrotatedMatrix());
            highlightView.g();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public void zoomTo(float f12, float f13, float f14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129596266")) {
            iSurgeon.surgeon$dispatch("129596266", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
            return;
        }
        super.zoomTo(f12, f13, f14);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.f26571c.set(getUnrotatedMatrix());
            highlightView.g();
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.highlightViews = new ArrayList<>();
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.highlightViews = new ArrayList<>();
    }
}
