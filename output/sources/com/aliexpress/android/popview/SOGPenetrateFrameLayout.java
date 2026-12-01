package com.aliexpress.android.popview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SOGPenetrateFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24911b;

    public SOGPenetrateFrameLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f24910a = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        a(context);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568891560")) {
            iSurgeon.surgeon$dispatch("568891560", new Object[]{this, context});
        } else {
            setLayoutTransition(null);
        }
    }

    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315264544")) {
            iSurgeon.surgeon$dispatch("-315264544", new Object[]{this});
        } else {
            removeAllViews();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165163859")) {
            iSurgeon.surgeon$dispatch("1165163859", new Object[]{this, canvas});
            return;
        }
        try {
            super.dispatchDraw(canvas);
            this.f24911b = true;
        } catch (Throwable unused) {
        }
    }

    public final int getPenetrateAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1494183039") ? ((Integer) iSurgeon.surgeon$dispatch("-1494183039", new Object[]{this})).intValue() : this.f24910a;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791661291")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-791661291", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            int i12 = this.f24910a;
            if (255 != i12) {
                if (i12 != 0) {
                    int x12 = (int) motionEvent.getX();
                    int y12 = (int) motionEvent.getY();
                    if (x12 >= 0 && y12 >= 0) {
                        if (motionEvent.getAction() == 0) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1814297085")) {
                                iSurgeon2.surgeon$dispatch("1814297085", new Object[]{this});
                            } else if (this.f24911b) {
                                destroyDrawingCache();
                                buildDrawingCache();
                                this.f24911b = false;
                            }
                        }
                        Bitmap drawingCache = getDrawingCache();
                        if (x12 > drawingCache.getWidth() || y12 > drawingCache.getHeight() || CommonSearchBar.STROKE_ALPHA_OPAQUE - Color.alpha(drawingCache.getPixel(x12, y12)) > this.f24910a) {
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable unused) {
        }
    }

    public final void setPenetrateAlpha(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833760447")) {
            iSurgeon.surgeon$dispatch("-833760447", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 > 255) {
            i12 = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        } else if (i12 < 0) {
            i12 = 0;
        }
        this.f24910a = i12;
    }

    public SOGPenetrateFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24910a = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        a(context);
    }

    public SOGPenetrateFrameLayout(Context context) {
        super(context);
        this.f24910a = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        a(context);
    }
}
