package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends AbstractEventHandler implements View.OnTouchListener, ScaleGestureDetector.OnScaleGestureListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ScaleGestureDetector f9064n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f9066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f9067q;

    @Override // rh.e
    public final boolean h(@NonNull String str) {
        View viewA = this.f9028h.f15684b.a(str, TextUtils.isEmpty(this.f9026f) ? this.f9025e : this.f9026f);
        if (viewA == null) {
            return false;
        }
        viewA.setOnTouchListener(null);
        return true;
    }

    @Override // rh.e
    public final boolean l(@NonNull String str) {
        View viewA = this.f9028h.f15684b.a(str, TextUtils.isEmpty(this.f9026f) ? this.f9025e : this.f9026f);
        if (viewA == null) {
            return false;
        }
        viewA.setOnTouchListener(this);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
            this.f9067q *= (double) scaleFactor;
            try {
                if (rh.g.f15682a) {
                    String.format(Locale.getDefault(), "[PinchHandler] current scale factor: %f", Double.valueOf(this.f9067q));
                }
                JSMath.applyScaleFactorToScope(this.f9024d, this.f9067q);
                if (!q(this.f9030j, this.f9024d)) {
                    p("pinch", this.f9021a, this.f9024d);
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int pointerId;
        int actionMasked = motionEvent.getActionMasked();
        int[] iArr = this.f9066p;
        if (actionMasked == 0) {
            this.f9065o = false;
            iArr[0] = motionEvent.getPointerId(motionEvent.getActionIndex());
            iArr[1] = -1;
        } else if (actionMasked == 1) {
            u();
        } else if (actionMasked != 5) {
            if (actionMasked == 6 && this.f9065o && ((pointerId = motionEvent.getPointerId(motionEvent.getActionIndex())) == iArr[0] || pointerId == iArr[1])) {
                u();
            }
        } else if (!this.f9065o) {
            iArr[1] = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f9065o = true;
            t("start", 1.0d, new Object[0]);
        }
        return this.f9064n.onTouchEvent(motionEvent);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void r(@NonNull Map<String, Object> map) {
        t("exit", ((Double) map.get("s")).doubleValue(), new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        t("interceptor", ((Double) map.get("s")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    public final void t(String str, double d10, Object... objArr) {
        if (this.f9023c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            mapB.put("scale", Double.valueOf(d10));
            mapB.put("token", this.f9027g);
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Map) {
                    mapB.putAll((Map) obj);
                }
            }
            this.f9023c.a(mapB);
        }
    }

    public final void u() {
        if (this.f9065o) {
            t("end", this.f9067q, new Object[0]);
            this.f9065o = false;
            int[] iArr = this.f9066p;
            iArr[0] = -1;
            iArr[1] = -1;
            this.f9067q = 1.0d;
        }
    }
}
