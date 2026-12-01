package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends AbstractEventHandler {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f9070n;

    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, rh.e
    public final void g(@NonNull String str, @Nullable Map map, @Nullable m mVar, @NonNull List list, @Nullable com.twitter.sdk.android.core.g gVar) {
        double d10;
        double d11;
        Object obj;
        Map map2;
        boolean zBooleanValue;
        Object obj2;
        super.g(str, map, mVar, list, gVar);
        u uVar = this.f9070n;
        if (uVar != null) {
            d10 = uVar.f9128e;
            d11 = uVar.f9127d;
            b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = uVar.f9124a;
            if (choreographerFrameCallbackC0080b != null) {
                choreographerFrameCallbackC0080b.b();
            }
            uVar.f9129f = false;
        } else {
            d10 = 0.0d;
            d11 = 0.0d;
        }
        u uVar2 = new u();
        this.f9070n = uVar2;
        uVar2.f9125b = this;
        uVar2.f9126c = this;
        Map<String, Object> map3 = this.f9033m;
        if (map3 == null) {
            map2 = Collections.EMPTY_MAP;
        } else {
            map2 = (TextUtils.isEmpty("eventConfig") || (obj = map3.get("eventConfig")) == null || !(obj instanceof Map)) ? Collections.EMPTY_MAP : (Map) obj;
            if (map2.get("initialVelocity") == null) {
                if (map2.isEmpty()) {
                    map2 = new HashMap();
                }
                map2.put("initialVelocity", Double.valueOf(d10));
            }
            if (map2.get("fromValue") == null) {
                if (map2.isEmpty()) {
                    map2 = new HashMap();
                }
                map2.put("fromValue", Double.valueOf(d11));
            }
        }
        double dB = v.b(map2, "initialVelocity", 0.0d);
        u.a aVar = uVar2.f9147n;
        aVar.f9154b = dB;
        uVar2.f9128e = dB;
        uVar2.f9142i = v.b(map2, "stiffness", 100.0d);
        uVar2.f9143j = v.b(map2, "damping", 10.0d);
        uVar2.f9144k = v.b(map2, "mass", 1.0d);
        uVar2.f9145l = aVar.f9154b;
        uVar2.f9127d = v.b(map2, "fromValue", 0.0d);
        uVar2.f9149p = v.b(map2, "toValue", 1.0d);
        uVar2.f9150q = v.b(map2, "restSpeedThreshold", 0.001d);
        uVar2.f9151r = v.b(map2, "restDisplacementThreshold", 0.001d);
        if (map2 == null || TextUtils.isEmpty("overshootClamping") || (obj2 = map2.get("overshootClamping")) == null) {
            zBooleanValue = false;
        } else if (obj2 instanceof Boolean) {
            zBooleanValue = ((Boolean) obj2).booleanValue();
        } else if (obj2 instanceof String) {
            try {
                zBooleanValue = Boolean.parseBoolean((String) obj2);
            } catch (Throwable unused) {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        uVar2.f9146m = zBooleanValue;
        uVar2.f9129f = false;
        uVar2.f9152s = 0.0d;
        uVar2.f9141h = false;
        if (uVar2.f9124a == null) {
            uVar2.f9124a = b.a();
        }
        uVar2.f9124a.c(uVar2);
        u uVar3 = this.f9070n;
        t("start", uVar3.f9127d, uVar3.f9128e, new Object[0]);
    }

    @Override // rh.e
    public final boolean h(@NonNull String str) {
        o();
        u uVar = this.f9070n;
        if (uVar == null) {
            return true;
        }
        t("end", uVar.f9127d, uVar.f9128e, new Object[0]);
        u uVar2 = this.f9070n;
        uVar2.f9126c = null;
        uVar2.f9125b = null;
        b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = uVar2.f9124a;
        if (choreographerFrameCallbackC0080b != null) {
            choreographerFrameCallbackC0080b.b();
        }
        uVar2.f9129f = false;
        return true;
    }

    @Override // rh.e
    public final boolean l(@NonNull String str) {
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void r(@NonNull Map<String, Object> map) {
        t("exit", ((Double) map.get("p")).doubleValue(), ((Double) map.get("v")).doubleValue(), new Object[0]);
        u uVar = this.f9070n;
        if (uVar != null) {
            b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = uVar.f9124a;
            if (choreographerFrameCallbackC0080b != null) {
                choreographerFrameCallbackC0080b.b();
            }
            uVar.f9129f = false;
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        u uVar = this.f9070n;
        if (uVar != null) {
            t("interceptor", uVar.f9127d, uVar.f9128e, Collections.singletonMap("interceptor", str));
        }
    }

    public final void t(String str, double d10, double d11, Object... objArr) {
        if (this.f9023c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            mapB.put("position", Double.valueOf(d10));
            mapB.put("velocity", Double.valueOf(d11));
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
