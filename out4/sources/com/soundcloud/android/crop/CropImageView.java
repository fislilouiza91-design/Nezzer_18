package com.soundcloud.android.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CropImageView extends ImageViewTouchBase {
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
        this.highlightViews.add(highlightView);
        invalidate();
    }

    public final void c(HighlightView highlightView) {
        Rect rect = highlightView.b;
        float fMax = Math.max(1.0f, Math.min((getWidth() / rect.width()) * 0.6f, (getHeight() / rect.height()) * 0.6f) * getScale());
        if (Math.abs(fMax - getScale()) / fMax > 0.1d) {
            float[] fArr = {highlightView.a.centerX(), highlightView.a.centerY()};
            getUnrotatedMatrix().mapPoints(fArr);
            zoomTo(fMax, fArr[0], fArr[1], 300.0f);
        }
        Rect rect2 = highlightView.b;
        int iMax = Math.max(0, getLeft() - rect2.left);
        int iMin = Math.min(0, getRight() - rect2.right);
        int iMax2 = Math.max(0, getTop() - rect2.top);
        int iMin2 = Math.min(0, getBottom() - rect2.bottom);
        if (iMax == 0) {
            iMax = iMin;
        }
        if (iMax2 == 0) {
            iMax2 = iMin2;
        }
        if (iMax == 0 && iMax2 == 0) {
            return;
        }
        panBy(iMax, iMax2);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ Matrix getUnrotatedMatrix() {
        return super.getUnrotatedMatrix();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.getClass();
            canvas.save();
            Path path = new Path();
            Paint paint = highlightView.f;
            paint.setStrokeWidth(highlightView.q);
            if (highlightView.r) {
                Rect rect = new Rect();
                highlightView.h.getDrawingRect(rect);
                path.addRect(new RectF(highlightView.b), Path.Direction.CW);
                paint.setColor(highlightView.k);
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawRect(rect, highlightView.e);
                canvas.restore();
                canvas.drawPath(path, paint);
                if (highlightView.i) {
                    paint.setStrokeWidth(1.0f);
                    Rect rect2 = highlightView.b;
                    int i = rect2.right;
                    int i2 = rect2.left;
                    float f = (i - i2) / 3;
                    int i3 = rect2.bottom;
                    int i4 = rect2.top;
                    float f2 = (i3 - i4) / 3;
                    float f3 = i2 + f;
                    float f4 = i3;
                    canvas2 = canvas;
                    canvas2.drawLine(f3, i4, f3, f4, paint);
                    Rect rect3 = highlightView.b;
                    float f5 = (f * 2.0f) + rect3.left;
                    canvas2.drawLine(f5, rect3.top, f5, rect3.bottom, paint);
                    Rect rect4 = highlightView.b;
                    float f6 = rect4.left;
                    float f7 = rect4.top + f2;
                    canvas2.drawLine(f6, f7, rect4.right, f7, paint);
                    Rect rect5 = highlightView.b;
                    float f8 = rect5.left;
                    float f9 = (f2 * 2.0f) + rect5.top;
                    canvas2.drawLine(f8, f9, rect5.right, f9, paint);
                } else {
                    canvas2 = canvas;
                }
                if (highlightView.j) {
                    paint.setStrokeWidth(1.0f);
                    canvas2.drawOval(new RectF(highlightView.b), paint);
                }
                HighlightView.HandleMode handleMode = highlightView.m;
                if (handleMode == HighlightView.HandleMode.Always || (handleMode == HighlightView.HandleMode.Changing && highlightView.l == HighlightView.ModifyMode.Grow)) {
                    Rect rect6 = highlightView.b;
                    int i5 = rect6.left;
                    int iA = androidx.appcompat.widget.a.a(rect6.right, i5, 2, i5);
                    int i6 = rect6.top;
                    float fA = androidx.appcompat.widget.a.a(rect6.bottom, i6, 2, i6);
                    float f10 = highlightView.p;
                    Paint paint2 = highlightView.g;
                    canvas2.drawCircle(i5, fA, f10, paint2);
                    float f11 = iA;
                    canvas2.drawCircle(f11, highlightView.b.top, highlightView.p, paint2);
                    canvas2.drawCircle(highlightView.b.right, fA, highlightView.p, paint2);
                    canvas2.drawCircle(f11, highlightView.b.bottom, highlightView.p, paint2);
                }
            } else {
                paint.setColor(-16777216);
                canvas.drawRect(highlightView.b, paint);
                canvas2 = canvas;
            }
            canvas = canvas2;
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i, KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.bitmapDisplayed.a != null) {
            for (HighlightView highlightView : this.highlightViews) {
                highlightView.c.set(getUnrotatedMatrix());
                highlightView.b = highlightView.a();
                if (highlightView.r) {
                    c(highlightView);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (((CropImageActivity) this.context).isSaving()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            for (HighlightView highlightView : this.highlightViews) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Rect rectA = highlightView.a();
                boolean z = y >= ((float) rectA.top) - 20.0f && y < ((float) rectA.bottom) + 20.0f;
                float f = rectA.left;
                boolean z2 = x >= f - 20.0f && x < ((float) rectA.right) + 20.0f;
                int i = (Math.abs(f - x) >= 20.0f || !z) ? 1 : 3;
                if (Math.abs(rectA.right - x) < 20.0f && z) {
                    i |= 4;
                }
                if (Math.abs(rectA.top - y) < 20.0f && z2) {
                    i |= 8;
                }
                if (Math.abs(rectA.bottom - y) < 20.0f && z2) {
                    i |= 16;
                }
                if (i == 1 && rectA.contains((int) x, (int) y)) {
                    i = 32;
                }
                if (i != 1) {
                    this.g = i;
                    this.motionHighlightView = highlightView;
                    this.e = motionEvent.getX();
                    this.f = motionEvent.getY();
                    this.h = motionEvent.getPointerId(motionEvent.getActionIndex());
                    HighlightView highlightView2 = this.motionHighlightView;
                    HighlightView.ModifyMode modifyMode = i == 32 ? HighlightView.ModifyMode.Move : HighlightView.ModifyMode.Grow;
                    if (modifyMode == highlightView2.l) {
                        break;
                    }
                    highlightView2.l = modifyMode;
                    highlightView2.h.invalidate();
                    break;
                }
            }
        } else {
            if (action == 1) {
                HighlightView highlightView3 = this.motionHighlightView;
                if (highlightView3 != null) {
                    c(highlightView3);
                    HighlightView highlightView4 = this.motionHighlightView;
                    HighlightView.ModifyMode modifyMode2 = HighlightView.ModifyMode.None;
                    if (modifyMode2 != highlightView4.l) {
                        highlightView4.l = modifyMode2;
                        highlightView4.h.invalidate();
                    }
                }
                this.motionHighlightView = null;
                center();
                return true;
            }
            if (action == 2) {
                if (this.motionHighlightView != null && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.h) {
                    HighlightView highlightView5 = this.motionHighlightView;
                    int i2 = this.g;
                    float x2 = motionEvent.getX() - this.e;
                    float y2 = motionEvent.getY() - this.f;
                    Rect rectA2 = highlightView5.a();
                    CropImageView cropImageView = highlightView5.h;
                    if (i2 == 32) {
                        float fWidth = (highlightView5.a.width() / rectA2.width()) * x2;
                        float fHeight = (highlightView5.a.height() / rectA2.height()) * y2;
                        Rect rect = new Rect(highlightView5.b);
                        highlightView5.a.offset(fWidth, fHeight);
                        RectF rectF = highlightView5.a;
                        rectF.offset(Math.max(BitmapDescriptorFactory.HUE_RED, highlightView5.d.left - rectF.left), Math.max(BitmapDescriptorFactory.HUE_RED, highlightView5.d.top - highlightView5.a.top));
                        RectF rectF2 = highlightView5.a;
                        rectF2.offset(Math.min(BitmapDescriptorFactory.HUE_RED, highlightView5.d.right - rectF2.right), Math.min(BitmapDescriptorFactory.HUE_RED, highlightView5.d.bottom - highlightView5.a.bottom));
                        Rect rectA3 = highlightView5.a();
                        highlightView5.b = rectA3;
                        rect.union(rectA3);
                        int i3 = -((int) highlightView5.p);
                        rect.inset(i3, i3);
                        cropImageView.invalidate(rect);
                    } else {
                        if ((i2 & 6) == 0) {
                            x2 = BitmapDescriptorFactory.HUE_RED;
                        }
                        if ((i2 & 24) == 0) {
                            y2 = BitmapDescriptorFactory.HUE_RED;
                        }
                        float fWidth2 = (highlightView5.a.width() / rectA2.width()) * x2;
                        float fHeight2 = (highlightView5.a.height() / rectA2.height()) * y2;
                        float fWidth3 = ((i2 & 2) != 0 ? -1 : 1) * fWidth2;
                        float fHeight3 = ((i2 & 8) == 0 ? 1 : -1) * fHeight2;
                        if (highlightView5.n) {
                            if (fWidth3 != BitmapDescriptorFactory.HUE_RED) {
                                fHeight3 = fWidth3 / highlightView5.o;
                            } else if (fHeight3 != BitmapDescriptorFactory.HUE_RED) {
                                fWidth3 = fHeight3 * highlightView5.o;
                            }
                        }
                        RectF rectF3 = new RectF(highlightView5.a);
                        if (fWidth3 > BitmapDescriptorFactory.HUE_RED) {
                            if ((fWidth3 * 2.0f) + rectF3.width() > highlightView5.d.width()) {
                                fWidth3 = (highlightView5.d.width() - rectF3.width()) / 2.0f;
                                if (highlightView5.n) {
                                    fHeight3 = fWidth3 / highlightView5.o;
                                }
                            }
                        }
                        if (fHeight3 > BitmapDescriptorFactory.HUE_RED) {
                            if ((fHeight3 * 2.0f) + rectF3.height() > highlightView5.d.height()) {
                                fHeight3 = (highlightView5.d.height() - rectF3.height()) / 2.0f;
                                if (highlightView5.n) {
                                    fWidth3 = highlightView5.o * fHeight3;
                                }
                            }
                        }
                        rectF3.inset(-fWidth3, -fHeight3);
                        if (rectF3.width() < 25.0f) {
                            rectF3.inset((-(25.0f - rectF3.width())) / 2.0f, BitmapDescriptorFactory.HUE_RED);
                        }
                        float f2 = highlightView5.n ? 25.0f / highlightView5.o : 25.0f;
                        if (rectF3.height() < f2) {
                            rectF3.inset(BitmapDescriptorFactory.HUE_RED, (-(f2 - rectF3.height())) / 2.0f);
                        }
                        float f3 = rectF3.left;
                        RectF rectF4 = highlightView5.d;
                        float f4 = rectF4.left;
                        if (f3 < f4) {
                            rectF3.offset(f4 - f3, BitmapDescriptorFactory.HUE_RED);
                        } else {
                            float f5 = rectF3.right;
                            float f6 = rectF4.right;
                            if (f5 > f6) {
                                rectF3.offset(-(f5 - f6), BitmapDescriptorFactory.HUE_RED);
                            }
                        }
                        float f7 = rectF3.top;
                        RectF rectF5 = highlightView5.d;
                        float f8 = rectF5.top;
                        if (f7 < f8) {
                            rectF3.offset(BitmapDescriptorFactory.HUE_RED, f8 - f7);
                        } else {
                            float f9 = rectF3.bottom;
                            float f10 = rectF5.bottom;
                            if (f9 > f10) {
                                rectF3.offset(BitmapDescriptorFactory.HUE_RED, -(f9 - f10));
                            }
                        }
                        highlightView5.a.set(rectF3);
                        highlightView5.b = highlightView5.a();
                        cropImageView.invalidate();
                    }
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

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public void postTranslate(float f, float f2) {
        super.postTranslate(f, f2);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.postTranslate(f, f2);
            highlightView.b = highlightView.a();
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.widget.ImageView
    public /* bridge */ /* synthetic */ void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageBitmapResetBase(Bitmap bitmap, boolean z) {
        super.setImageBitmapResetBase(bitmap, z);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageRotateBitmapResetBase(l lVar, boolean z) {
        super.setImageRotateBitmapResetBase(lVar, z);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setRecycler(ImageViewTouchBase.c cVar) {
        super.setRecycler(cVar);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public void zoomIn() {
        super.zoomIn();
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.set(getUnrotatedMatrix());
            highlightView.b = highlightView.a();
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public void zoomOut() {
        super.zoomOut();
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.set(getUnrotatedMatrix());
            highlightView.b = highlightView.a();
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public void zoomTo(float f, float f2, float f3) {
        super.zoomTo(f, f2, f3);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.c.set(getUnrotatedMatrix());
            highlightView.b = highlightView.a();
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
