package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends AbstractEventHandler implements View.OnTouchListener, GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9075o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f9076p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f9077q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public GestureDetector f9078r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public VelocityTracker f9079s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9080t;

    @Override // rh.e
    public final boolean h(@NonNull String str) {
        View viewA = this.f9028h.f15684b.a(str, TextUtils.isEmpty(this.f9026f) ? this.f9025e : this.f9026f);
        if (viewA != null) {
            viewA.setOnTouchListener(null);
        }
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

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, rh.e
    public final void onDestroy() {
        super.onDestroy();
        if (this.f9021a != null) {
            this.f9021a.clear();
            this.f9021a = null;
        }
        this.f9030j = null;
        this.f9023c = null;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float rawY;
        float f12;
        if (motionEvent == null) {
            f12 = this.f9074n;
            rawY = this.f9075o;
        } else {
            float rawX = motionEvent.getRawX();
            rawY = motionEvent.getRawY();
            f12 = rawX;
        }
        if (motionEvent2 != null) {
            float rawX2 = motionEvent2.getRawX() - f12;
            float rawY2 = motionEvent2.getRawY() - rawY;
            try {
                if (rh.g.f15682a) {
                    String.format(Locale.getDefault(), "[TouchHandler] pan moved. (x:%f,y:%f)", Float.valueOf(rawX2), Float.valueOf(rawY2));
                }
                JSMath.applyXYToScope(this.f9024d, rawX2, rawY2, this.f9028h.f15683a);
                if (!q(this.f9030j, this.f9024d)) {
                    p("pan", this.f9021a, this.f9024d);
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            if (this.f9079s == null) {
                this.f9079s = VelocityTracker.obtain();
            }
            this.f9079s.addMovement(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f9074n = motionEvent.getRawX();
                this.f9075o = motionEvent.getRawY();
                t("start", 0.0d, 0.0d, 0.0f, 0.0f, new Object[0]);
            } else if (actionMasked == 1) {
                this.f9074n = 0.0f;
                this.f9075o = 0.0f;
                o();
                this.f9079s.computeCurrentVelocity(1000, this.f9080t);
                t("end", this.f9076p, this.f9077q, this.f9079s.getXVelocity(), this.f9079s.getYVelocity(), new Object[0]);
                this.f9076p = 0.0d;
                this.f9077q = 0.0d;
                VelocityTracker velocityTracker = this.f9079s;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f9079s = null;
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.f9074n = 0.0f;
                    this.f9075o = 0.0f;
                    o();
                    t("cancel", this.f9076p, this.f9077q, 0.0f, 0.0f, new Object[0]);
                    VelocityTracker velocityTracker2 = this.f9079s;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f9079s = null;
                    }
                }
            } else if (this.f9074n == 0.0f && this.f9075o == 0.0f) {
                this.f9074n = motionEvent.getRawX();
                this.f9075o = motionEvent.getRawY();
                t("start", 0.0d, 0.0d, 0.0f, 0.0f, new Object[0]);
            } else {
                this.f9076p = motionEvent.getRawX() - this.f9074n;
                this.f9077q = motionEvent.getRawY() - this.f9075o;
            }
        } catch (Exception unused) {
        }
        return this.f9078r.onTouchEvent(motionEvent);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void r(@NonNull Map<String, Object> map) {
        t("exit", ((Double) map.get("internal_x")).doubleValue(), ((Double) map.get("internal_y")).doubleValue(), 0.0f, 0.0f, new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        t("interceptor", ((Double) map.get("internal_x")).doubleValue(), ((Double) map.get("internal_y")).doubleValue(), 0.0f, 0.0f, Collections.singletonMap("interceptor", str));
    }

    public final void t(String str, double d10, double d11, float f10, float f11, Object... objArr) {
        if (this.f9023c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            rh.h hVar = this.f9028h;
            ((sh.c) hVar.f15683a).getClass();
            ((sh.c) hVar.f15683a).getClass();
            mapB.put("deltaX", Double.valueOf(d10));
            mapB.put("deltaY", Double.valueOf(d11));
            if ("end".equals(str)) {
                mapB.put("velocityX", Float.valueOf(f10));
                mapB.put("velocityY", Float.valueOf(f11));
            }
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
}
