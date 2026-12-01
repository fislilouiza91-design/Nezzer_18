package com.alibaba.felin.core.scrollviewplus;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TouchInterceptionFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PointF f10039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MotionEvent f10040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f10041g;

    public interface a {
    }

    public TouchInterceptionFrameLayout(Context context) {
        super(context);
    }

    public final void a(MotionEvent motionEvent, MotionEvent... motionEventArr) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt != null) {
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                if (rect.contains((int) motionEventObtainNoHistory.getX(), (int) motionEventObtainNoHistory.getY())) {
                    float f10 = -childAt.getLeft();
                    float f11 = -childAt.getTop();
                    boolean zDispatchTouchEvent = false;
                    for (MotionEvent motionEvent2 : motionEventArr) {
                        if (motionEvent2 != null) {
                            MotionEvent motionEventObtainNoHistory2 = MotionEvent.obtainNoHistory(motionEvent2);
                            motionEventObtainNoHistory2.offsetLocation(f10, f11);
                            zDispatchTouchEvent |= childAt.dispatchTouchEvent(motionEventObtainNoHistory2);
                        }
                    }
                    motionEventObtainNoHistory.offsetLocation(f10, f11);
                    if (childAt.dispatchTouchEvent(motionEventObtainNoHistory) | zDispatchTouchEvent) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f10041g == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f10039e = new PointF(motionEvent.getX(), motionEvent.getY());
            this.f10040f = MotionEvent.obtainNoHistory(motionEvent);
            this.f10036b = true;
            boolean zD = this.f10041g.d(motionEvent, false, 0.0f, 0.0f);
            this.f10035a = zD;
            this.f10037c = zD;
            this.f10038d = false;
            return zD;
        }
        if (actionMasked != 2) {
            return false;
        }
        if (this.f10039e == null) {
            this.f10039e = new PointF(motionEvent.getX(), motionEvent.getY());
        }
        boolean zD2 = this.f10041g.d(motionEvent, true, motionEvent.getX() - this.f10039e.x, motionEvent.getY() - this.f10039e.y);
        this.f10035a = zD2;
        return zD2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r2 != 3) goto L44;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.felin.core.scrollviewplus.TouchInterceptionFrameLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setScrollInterceptionListener(a aVar) {
        this.f10041g = aVar;
    }

    public TouchInterceptionFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TouchInterceptionFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @TargetApi(JSONToken.SET)
    public TouchInterceptionFrameLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
