package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends AbstractEventHandler implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f9071n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b.ChoreographerFrameCallbackC0080b f9072o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9073p;

    @Override // com.alibaba.android.bindingx.core.internal.b.a
    public final void b() {
        long jCurrentAnimationTimeMillis = 0;
        if (this.f9071n == 0) {
            this.f9071n = AnimationUtils.currentAnimationTimeMillis();
            this.f9073p = false;
        } else {
            jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.f9071n;
        }
        try {
            if (rh.g.f15682a) {
                String.format(Locale.getDefault(), "[TimingHandler] timing elapsed. (t:%d)", Long.valueOf(jCurrentAnimationTimeMillis));
            }
            JSMath.applyTimingValuesToScope(this.f9024d, jCurrentAnimationTimeMillis);
            if (!this.f9073p) {
                p("timing", this.f9021a, this.f9024d);
            }
            this.f9073p = q(this.f9030j, this.f9024d);
        } catch (Exception unused) {
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, rh.e
    public final void g(@NonNull String str, @Nullable Map map, @Nullable m mVar, @NonNull List list, @Nullable com.twitter.sdk.android.core.g gVar) {
        super.g(str, map, mVar, list, gVar);
        if (this.f9072o == null) {
            this.f9072o = b.a();
        }
        t("start", 0L, new Object[0]);
        this.f9072o.b();
        this.f9072o.c(this);
    }

    @Override // rh.e
    public final boolean h(@NonNull String str) {
        t("end", System.currentTimeMillis() - this.f9071n, new Object[0]);
        o();
        b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = this.f9072o;
        if (choreographerFrameCallbackC0080b != null) {
            choreographerFrameCallbackC0080b.b();
        }
        this.f9071n = 0L;
        return true;
    }

    @Override // rh.e
    public final boolean l(@NonNull String str) {
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, rh.e
    public final void onDestroy() {
        super.onDestroy();
        o();
        b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = this.f9072o;
        if (choreographerFrameCallbackC0080b != null) {
            choreographerFrameCallbackC0080b.b();
            choreographerFrameCallbackC0080b.f9043a = null;
            this.f9072o = null;
        }
        this.f9071n = 0L;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void r(@NonNull Map<String, Object> map) {
        t("exit", (long) ((Double) map.get("t")).doubleValue(), new Object[0]);
        b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = this.f9072o;
        if (choreographerFrameCallbackC0080b != null) {
            choreographerFrameCallbackC0080b.b();
        }
        this.f9071n = 0L;
        if (this.f9029i == null || TextUtils.isEmpty(this.f9027g)) {
            return;
        }
        rh.f fVar = this.f9029i;
        String str = this.f9027g;
        HashMap map2 = ((rh.a) fVar).f15669a;
        if (map2 != null) {
            map2.remove(str);
        }
        this.f9029i = null;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        t("interceptor", (long) ((Double) map.get("t")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    public final void t(String str, long j10, Object... objArr) {
        if (this.f9023c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            mapB.put("t", Long.valueOf(j10));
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
