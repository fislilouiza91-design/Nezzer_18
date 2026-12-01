package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.aliexpress.module.global.payment.floor.widgets.AHEAePaymentPageRefreshEventHandler;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends AbstractEventHandler implements View.OnTouchListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f11175n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double f11176o;

    @Override // rh.e
    public final boolean h(@NonNull String str) {
        View viewA = this.f11135h.f67439b.a(str, TextUtils.isEmpty(this.f11133f) ? this.f11132e : this.f11133f);
        if (viewA == null) {
            return false;
        }
        viewA.setOnTouchListener(null);
        return true;
    }

    @Override // rh.e
    public final boolean l(@NonNull String str) {
        View viewA = this.f11135h.f67439b.a(str, TextUtils.isEmpty(this.f11133f) ? this.f11132e : this.f11133f);
        if (viewA == null) {
            return false;
        }
        viewA.setOnTouchListener(this);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        s sVar = this.f11175n;
        sVar.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            sVar.f11243c = false;
            sVar.f11244d[0] = motionEvent.getPointerId(motionEvent.getActionIndex());
            sVar.f11244d[1] = -1;
            return true;
        }
        if (actionMasked == 1) {
            sVar.a();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 5) {
                if (actionMasked == 6 && sVar.f11243c) {
                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    int[] iArr = sVar.f11244d;
                    if (pointerId == iArr[0] || pointerId == iArr[1]) {
                        sVar.a();
                        return true;
                    }
                }
            } else if (!sVar.f11243c) {
                sVar.f11244d[1] = motionEvent.getPointerId(motionEvent.getActionIndex());
                sVar.f11243c = true;
                motionEvent.getEventTime();
                sVar.f11241a = Double.NaN;
                sVar.b(motionEvent);
                f fVar = sVar.f11245e;
                if (fVar != null) {
                    fVar.t("start", 0.0d, new Object[0]);
                    return true;
                }
            }
        } else if (sVar.f11243c) {
            int[] iArr2 = sVar.f11244d;
            if (iArr2[0] != -1 && iArr2[1] != -1) {
                sVar.b(motionEvent);
                if (sVar.f11245e != null && Math.toDegrees(sVar.f11242b) != 0.0d) {
                    f fVar2 = sVar.f11245e;
                    fVar2.getClass();
                    try {
                        fVar2.f11176o += Math.toDegrees(sVar.f11242b);
                        if (rh.g.f67437a) {
                            String.format(Locale.getDefault(), "[RotationHandler] current rotation in degrees: %f", Double.valueOf(fVar2.f11176o));
                        }
                        JSMath.applyRotationInDegreesToScope(fVar2.f11131d, fVar2.f11176o);
                        if (!fVar2.q(fVar2.f11137j, fVar2.f11131d)) {
                            fVar2.p("rotation", fVar2.f11128a, fVar2.f11131d);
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
        t(AHEAePaymentPageRefreshEventHandler.AHE_EVENT_EXIT, ((Double) map.get("r")).doubleValue(), new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        t("interceptor", ((Double) map.get("r")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    public final void t(String str, double d12, Object... objArr) {
        if (this.f11130c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            mapB.put("rotation", Double.valueOf(d12));
            mapB.put("token", this.f11134g);
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Map) {
                    mapB.putAll((Map) obj);
                }
            }
            this.f11130c.a(mapB);
        }
    }
}
