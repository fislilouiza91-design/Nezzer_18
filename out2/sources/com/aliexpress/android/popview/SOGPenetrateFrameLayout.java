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
    public int a;
    public boolean b;

    public SOGPenetrateFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = CommonSearchBar.STROKE_ALPHA_OPAQUE;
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
            this.b = true;
        } catch (Throwable unused) {
        }
    }

    public final int getPenetrateAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1494183039") ? ((Integer) iSurgeon.surgeon$dispatch("-1494183039", new Object[]{this})).intValue() : this.a;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791661291")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-791661291", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            int i = this.a;
            if (255 != i) {
                if (i != 0) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (x >= 0 && y >= 0) {
                        if (motionEvent.getAction() == 0) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1814297085")) {
                                iSurgeon2.surgeon$dispatch("1814297085", new Object[]{this});
                            } else if (this.b) {
                                destroyDrawingCache();
                                buildDrawingCache();
                                this.b = false;
                            }
                        }
                        Bitmap drawingCache = getDrawingCache();
                        if (x > drawingCache.getWidth() || y > drawingCache.getHeight() || CommonSearchBar.STROKE_ALPHA_OPAQUE - Color.alpha(drawingCache.getPixel(x, y)) > this.a) {
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable unused) {
        }
    }

    public final void setPenetrateAlpha(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833760447")) {
            iSurgeon.surgeon$dispatch("-833760447", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i > 255) {
            i = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        } else if (i < 0) {
            i = 0;
        }
        this.a = i;
    }

    public SOGPenetrateFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        a(context);
    }

    public SOGPenetrateFrameLayout(Context context) {
        super(context);
        this.a = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        a(context);
    }
}
