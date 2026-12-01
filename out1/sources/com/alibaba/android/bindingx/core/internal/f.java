package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends AbstractEventHandler implements View.OnTouchListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f9068n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double f9069o;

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

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        s sVar = this.f9068n;
        sVar.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            sVar.f9136c = false;
            sVar.f9137d[0] = motionEvent.getPointerId(motionEvent.getActionIndex());
            sVar.f9137d[1] = -1;
            return true;
        }
        if (actionMasked == 1) {
            sVar.a();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 5) {
                if (actionMasked == 6 && sVar.f9136c) {
                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    int[] iArr = sVar.f9137d;
                    if (pointerId == iArr[0] || pointerId == iArr[1]) {
                        sVar.a();
                        return true;
                    }
                }
            } else if (!sVar.f9136c) {
                sVar.f9137d[1] = motionEvent.getPointerId(motionEvent.getActionIndex());
                sVar.f9136c = true;
                motionEvent.getEventTime();
                sVar.f9134a = Double.NaN;
                sVar.b(motionEvent);
                f fVar = sVar.f9138e;
                if (fVar != null) {
                    fVar.t("start", 0.0d, new Object[0]);
                    return true;
                }
            }
        } else if (sVar.f9136c) {
            int[] iArr2 = sVar.f9137d;
            if (iArr2[0] != -1 && iArr2[1] != -1) {
                sVar.b(motionEvent);
                if (sVar.f9138e != null && Math.toDegrees(sVar.f9135b) != 0.0d) {
                    f fVar2 = sVar.f9138e;
                    fVar2.getClass();
                    try {
                        fVar2.f9069o += Math.toDegrees(sVar.f9135b);
                        if (rh.g.f15682a) {
                            String.format(Locale.getDefault(), "[RotationHandler] current rotation in degrees: %f", Double.valueOf(fVar2.f9069o));
                        }
                        JSMath.applyRotationInDegreesToScope(fVar2.f9024d, fVar2.f9069o);
                        if (!fVar2.q(fVar2.f9030j, fVar2.f9024d)) {
                            fVar2.p("rotation", fVar2.f9021a, fVar2.f9024d);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void r(@NonNull Map<String, Object> map) {
        t("exit", ((Double) map.get("r")).doubleValue(), new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        t("interceptor", ((Double) map.get("r")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    public final void t(String str, double d10, Object... objArr) {
        if (this.f9023c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            mapB.put("rotation", Double.valueOf(d10));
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
