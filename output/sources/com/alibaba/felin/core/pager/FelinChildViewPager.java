package com.alibaba.felin.core.pager;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.view.t0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinChildViewPager extends ViewPagerFixed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f11881b;
    PointF curP;
    PointF downP;
    a onSingleTouchListener;

    public interface a {
    }

    public FelinChildViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.downP = new PointF();
        this.curP = new PointF();
        this.f11881b = Boolean.TRUE;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Method method = t0.f2505a;
        int scaledPagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.f11880a = scaledPagingTouchSlop * scaledPagingTouchSlop;
    }

    public a getSinleTouchListener() {
        return null;
    }

    @Override // com.alibaba.felin.core.pager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void onSingleTouch() {
    }

    @Override // com.alibaba.felin.core.pager.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            this.curP.x = motionEvent.getX();
            this.curP.y = motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                this.f11881b = Boolean.TRUE;
                this.downP.x = motionEvent.getX();
                this.downP.y = motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (motionEvent.getAction() == 2) {
                PointF pointF = this.curP;
                float f12 = pointF.x;
                PointF pointF2 = this.downP;
                int i12 = (int) (f12 - pointF2.x);
                int i13 = (int) (pointF.y - pointF2.y);
                if ((i13 * i13) + (i12 * i12) > this.f11880a) {
                    this.f11881b = Boolean.FALSE;
                    if (Math.abs(i12) < Math.abs(i13)) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            if (motionEvent.getAction() == 1 && this.f11881b.booleanValue()) {
                onSingleTouch();
                return true;
            }
        } catch (IllegalArgumentException unused) {
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused2) {
            return false;
        }
    }

    public void setOnSingleTouchListener(a aVar) {
    }

    public FelinChildViewPager(Context context) {
        super(context);
        this.downP = new PointF();
        this.curP = new PointF();
        this.f11881b = Boolean.TRUE;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Method method = t0.f2505a;
        int scaledPagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.f11880a = scaledPagingTouchSlop * scaledPagingTouchSlop;
    }
}
