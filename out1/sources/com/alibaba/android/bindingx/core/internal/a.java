package com.alibaba.android.bindingx.core.internal;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a extends AbstractEventHandler {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9041o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9042p;

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, rh.e
    @CallSuper
    public final void onDestroy() {
        super.onDestroy();
        this.f9042p = false;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void r(@NonNull Map<String, Object> map) {
        t("exit", ((Double) map.get("internal_x")).doubleValue(), ((Double) map.get("internal_y")).doubleValue(), 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        t("interceptor", ((Double) map.get("internal_x")).doubleValue(), ((Double) map.get("internal_y")).doubleValue(), ((Double) map.get("dx")).doubleValue(), ((Double) map.get("dy")).doubleValue(), ((Double) map.get("tdx")).doubleValue(), ((Double) map.get("tdy")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    public final void t(String str, double d10, double d11, double d12, double d13, double d14, double d15, Object... objArr) {
        if (this.f9023c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            rh.h hVar = this.f9028h;
            ((sh.c) hVar.f15683a).getClass();
            ((sh.c) hVar.f15683a).getClass();
            mapB.put("x", Double.valueOf(d10));
            mapB.put("y", Double.valueOf(d11));
            ((sh.c) hVar.f15683a).getClass();
            ((sh.c) hVar.f15683a).getClass();
            mapB.put("dx", Double.valueOf(d12));
            mapB.put("dy", Double.valueOf(d13));
            ((sh.c) hVar.f15683a).getClass();
            ((sh.c) hVar.f15683a).getClass();
            mapB.put("tdx", Double.valueOf(d14));
            mapB.put("tdy", Double.valueOf(d15));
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
