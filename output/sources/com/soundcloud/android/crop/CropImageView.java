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
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CropImageView extends ImageViewTouchBase {
    Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f48659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f48660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f48661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f48662h;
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
        Rect rect = highlightView.f48664b;
        float fMax = Math.max(1.0f, Math.min((getWidth() / rect.width()) * 0.6f, (getHeight() / rect.height()) * 0.6f) * getScale());
        if (Math.abs(fMax - getScale()) / fMax > 0.1d) {
            float[] fArr = {highlightView.f48663a.centerX(), highlightView.f48663a.centerY()};
            getUnrotatedMatrix().mapPoints(fArr);
            zoomTo(fMax, fArr[0], fArr[1], 300.0f);
        }
        Rect rect2 = highlightView.f48664b;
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
            Paint paint = highlightView.f48668f;
            paint.setStrokeWidth(highlightView.f48679q);
            if (highlightView.f48680r) {
                Rect rect = new Rect();
                highlightView.f48670h.getDrawingRect(rect);
                path.addRect(new RectF(highlightView.f48664b), Path.Direction.CW);
                paint.setColor(highlightView.f48673k);
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawRect(rect, highlightView.f48667e);
                canvas.restore();
                canvas.drawPath(path, paint);
                if (highlightView.f48671i) {
                    paint.setStrokeWidth(1.0f);
                    Rect rect2 = highlightView.f48664b;
                    int i12 = rect2.right;
                    int i13 = rect2.left;
                    float f12 = (i12 - i13) / 3;
                    int i14 = rect2.bottom;
                    int i15 = rect2.top;
                    float f13 = (i14 - i15) / 3;
                    float f14 = i13 + f12;
                    float f15 = i14;
                    canvas2 = canvas;
                    canvas2.drawLine(f14, i15, f14, f15, paint);
                    Rect rect3 = highlightView.f48664b;
                    float f16 = (f12 * 2.0f) + rect3.left;
                    canvas2.drawLine(f16, rect3.top, f16, rect3.bottom, paint);
                    Rect rect4 = highlightView.f48664b;
                    float f17 = rect4.left;
                    float f18 = rect4.top + f13;
                    canvas2.drawLine(f17, f18, rect4.right, f18, paint);
                    Rect rect5 = highlightView.f48664b;
                    float f19 = rect5.left;
                    float f22 = (f13 * 2.0f) + rect5.top;
                    canvas2.drawLine(f19, f22, rect5.right, f22, paint);
                } else {
                    canvas2 = canvas;
                }
                if (highlightView.f48672j) {
                    paint.setStrokeWidth(1.0f);
                    canvas2.drawOval(new RectF(highlightView.f48664b), paint);
                }
                HighlightView.HandleMode handleMode = highlightView.f48675m;
                if (handleMode == HighlightView.HandleMode.Always || (handleMode == HighlightView.HandleMode.Changing && highlightView.f48674l == HighlightView.ModifyMode.Grow)) {
                    Rect rect6 = highlightView.f48664b;
                    int i16 = rect6.left;
                    int iA = androidx.appcompat.widget.a.a(rect6.right, i16, 2, i16);
                    int i17 = rect6.top;
                    float fA = androidx.appcompat.widget.a.a(rect6.bottom, i17, 2, i17);
                    float f23 = highlightView.f48678p;
                    Paint paint2 = highlightView.f48669g;
                    canvas2.drawCircle(i16, fA, f23, paint2);
                    float f24 = iA;
                    canvas2.drawCircle(f24, highlightView.f48664b.top, highlightView.f48678p, paint2);
                    canvas2.drawCircle(highlightView.f48664b.right, fA, highlightView.f48678p, paint2);
                    canvas2.drawCircle(f24, highlightView.f48664b.bottom, highlightView.f48678p, paint2);
                }
            } else {
                paint.setColor(-16777216);
                canvas.drawRect(highlightView.f48664b, paint);
                canvas2 = canvas;
            }
            canvas = canvas2;
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i12, KeyEvent keyEvent) {
        return super.onKeyDown(i12, keyEvent);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i12, KeyEvent keyEvent) {
        return super.onKeyUp(i12, keyEvent);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        if (this.bitmapDisplayed.f48716a != null) {
            for (HighlightView highlightView : this.highlightViews) {
                highlightView.f48665c.set(getUnrotatedMatrix());
                highlightView.f48664b = highlightView.a();
                if (highlightView.f48680r) {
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
                float x12 = motionEvent.getX();
                float y12 = motionEvent.getY();
                Rect rectA = highlightView.a();
                boolean z12 = y12 >= ((float) rectA.top) - 20.0f && y12 < ((float) rectA.bottom) + 20.0f;
                float f12 = rectA.left;
                boolean z13 = x12 >= f12 - 20.0f && x12 < ((float) rectA.right) + 20.0f;
                int i12 = (Math.abs(f12 - x12) >= 20.0f || !z12) ? 1 : 3;
                if (Math.abs(rectA.right - x12) < 20.0f && z12) {
                    i12 |= 4;
                }
                if (Math.abs(rectA.top - y12) < 20.0f && z13) {
                    i12 |= 8;
                }
                if (Math.abs(rectA.bottom - y12) < 20.0f && z13) {
                    i12 |= 16;
                }
                if (i12 == 1 && rectA.contains((int) x12, (int) y12)) {
                    i12 = 32;
                }
                if (i12 != 1) {
                    this.f48661g = i12;
                    this.motionHighlightView = highlightView;
                    this.f48659e = motionEvent.getX();
                    this.f48660f = motionEvent.getY();
                    this.f48662h = motionEvent.getPointerId(motionEvent.getActionIndex());
                    HighlightView highlightView2 = this.motionHighlightView;
                    HighlightView.ModifyMode modifyMode = i12 == 32 ? HighlightView.ModifyMode.Move : HighlightView.ModifyMode.Grow;
                    if (modifyMode == highlightView2.f48674l) {
                        break;
                    }
                    highlightView2.f48674l = modifyMode;
                    highlightView2.f48670h.invalidate();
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
                    if (modifyMode2 != highlightView4.f48674l) {
                        highlightView4.f48674l = modifyMode2;
                        highlightView4.f48670h.invalidate();
                    }
                }
                this.motionHighlightView = null;
                center();
                return true;
            }
            if (action == 2) {
                if (this.motionHighlightView != null && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.f48662h) {
                    HighlightView highlightView5 = this.motionHighlightView;
                    int i13 = this.f48661g;
                    float x13 = motionEvent.getX() - this.f48659e;
                    float y13 = motionEvent.getY() - this.f48660f;
                    Rect rectA2 = highlightView5.a();
                    CropImageView cropImageView = highlightView5.f48670h;
                    if (i13 == 32) {
                        float fWidth = (highlightView5.f48663a.width() / rectA2.width()) * x13;
                        float fHeight = (highlightView5.f48663a.height() / rectA2.height()) * y13;
                        Rect rect = new Rect(highlightView5.f48664b);
                        highlightView5.f48663a.offset(fWidth, fHeight);
                        RectF rectF = highlightView5.f48663a;
                        rectF.offset(Math.max(0.0f, highlightView5.f48666d.left - rectF.left), Math.max(0.0f, highlightView5.f48666d.top - highlightView5.f48663a.top));
                        RectF rectF2 = highlightView5.f48663a;
                        rectF2.offset(Math.min(0.0f, highlightView5.f48666d.right - rectF2.right), Math.min(0.0f, highlightView5.f48666d.bottom - highlightView5.f48663a.bottom));
                        Rect rectA3 = highlightView5.a();
                        highlightView5.f48664b = rectA3;
                        rect.union(rectA3);
                        int i14 = -((int) highlightView5.f48678p);
                        rect.inset(i14, i14);
                        cropImageView.invalidate(rect);
                    } else {
                        if ((i13 & 6) == 0) {
                            x13 = 0.0f;
                        }
                        if ((i13 & 24) == 0) {
                            y13 = 0.0f;
                        }
                        float fWidth2 = (highlightView5.f48663a.width() / rectA2.width()) * x13;
                        float fHeight2 = (highlightView5.f48663a.height() / rectA2.height()) * y13;
                        float fWidth3 = ((i13 & 2) != 0 ? -1 : 1) * fWidth2;
                        float fHeight3 = ((i13 & 8) == 0 ? 1 : -1) * fHeight2;
                        if (highlightView5.f48676n) {
                            if (fWidth3 != 0.0f) {
                                fHeight3 = fWidth3 / highlightView5.f48677o;
                            } else if (fHeight3 != 0.0f) {
                                fWidth3 = fHeight3 * highlightView5.f48677o;
                            }
                        }
                        RectF rectF3 = new RectF(highlightView5.f48663a);
                        if (fWidth3 > 0.0f) {
                            if ((fWidth3 * 2.0f) + rectF3.width() > highlightView5.f48666d.width()) {
                                fWidth3 = (highlightView5.f48666d.width() - rectF3.width()) / 2.0f;
                                if (highlightView5.f48676n) {
                                    fHeight3 = fWidth3 / highlightView5.f48677o;
                                }
                            }
                        }
                        if (fHeight3 > 0.0f) {
                            if ((fHeight3 * 2.0f) + rectF3.height() > highlightView5.f48666d.height()) {
                                fHeight3 = (highlightView5.f48666d.height() - rectF3.height()) / 2.0f;
                                if (highlightView5.f48676n) {
                                    fWidth3 = highlightView5.f48677o * fHeight3;
                                }
                            }
                        }
                        rectF3.inset(-fWidth3, -fHeight3);
                        if (rectF3.width() < 25.0f) {
                            rectF3.inset((-(25.0f - rectF3.width())) / 2.0f, 0.0f);
                        }
                        float f13 = highlightView5.f48676n ? 25.0f / highlightView5.f48677o : 25.0f;
                        if (rectF3.height() < f13) {
                            rectF3.inset(0.0f, (-(f13 - rectF3.height())) / 2.0f);
                        }
                        float f14 = rectF3.left;
                        RectF rectF4 = highlightView5.f48666d;
                        float f15 = rectF4.left;
                        if (f14 < f15) {
                            rectF3.offset(f15 - f14, 0.0f);
                        } else {
                            float f16 = rectF3.right;
                            float f17 = rectF4.right;
                            if (f16 > f17) {
                                rectF3.offset(-(f16 - f17), 0.0f);
                            }
                        }
                        float f18 = rectF3.top;
                        RectF rectF5 = highlightView5.f48666d;
                        float f19 = rectF5.top;
                        if (f18 < f19) {
                            rectF3.offset(0.0f, f19 - f18);
                        } else {
                            float f22 = rectF3.bottom;
                            float f23 = rectF5.bottom;
                            if (f22 > f23) {
                                rectF3.offset(0.0f, -(f22 - f23));
                            }
                        }
                        highlightView5.f48663a.set(rectF3);
                        highlightView5.f48664b = highlightView5.a();
                        cropImageView.invalidate();
                    }
                    this.f48659e = motionEvent.getX();
                    this.f48660f = motionEvent.getY();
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
    public void postTranslate(float f12, float f13) {
        super.postTranslate(f12, f13);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.f48665c.postTranslate(f12, f13);
            highlightView.f48664b = highlightView.a();
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.widget.ImageView
    public /* bridge */ /* synthetic */ void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageBitmapResetBase(Bitmap bitmap, boolean z12) {
        super.setImageBitmapResetBase(bitmap, z12);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageRotateBitmapResetBase(l lVar, boolean z12) {
        super.setImageRotateBitmapResetBase(lVar, z12);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setRecycler(ImageViewTouchBase.c cVar) {
        super.setRecycler(cVar);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public void zoomIn() {
        super.zoomIn();
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.f48665c.set(getUnrotatedMatrix());
            highlightView.f48664b = highlightView.a();
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public void zoomOut() {
        super.zoomOut();
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.f48665c.set(getUnrotatedMatrix());
            highlightView.f48664b = highlightView.a();
        }
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public void zoomTo(float f12, float f13, float f14) {
        super.zoomTo(f12, f13, f14);
        for (HighlightView highlightView : this.highlightViews) {
            highlightView.f48665c.set(getUnrotatedMatrix());
            highlightView.f48664b = highlightView.a();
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
