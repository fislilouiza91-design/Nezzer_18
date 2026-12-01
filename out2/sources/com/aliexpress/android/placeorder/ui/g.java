package com.aliexpress.android.placeorder.ui;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PageConfig;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements com.aliexpress.android.placeorder.viewmodel.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d80.h a;

    @NotNull
    public final d80.g b;

    @NotNull
    public final WeakReference<FragmentActivity> c;

    @NotNull
    public final WeakReference<ke.f> d;

    @NotNull
    public PageConfig e;

    @Nullable
    public JSONObject f;

    @NotNull
    public final Map<String, Object> g;

    public g(@NotNull d80.h hVar, @NotNull d80.g gVar, @NotNull FragmentActivity fragmentActivity, @Nullable ke.f fVar) {
        kotlin.jvm.internal.i.f(hVar, "sharedStore");
        kotlin.jvm.internal.i.f(gVar, "eventHub");
        this.a = hVar;
        this.b = gVar;
        this.c = new WeakReference<>(fragmentActivity);
        this.d = new WeakReference<>(fVar);
        this.e = new PageConfig();
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        kotlin.jvm.internal.i.e(mapSynchronizedMap, "synchronizedMap(mutableMapOf<String, Any?>())");
        this.g = mapSynchronizedMap;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.g
    @NotNull
    public final d80.h a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1461893986") ? (d80.h) iSurgeon.surgeon$dispatch("1461893986", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.g
    @NotNull
    public final d80.g b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1889206824") ? (d80.g) iSurgeon.surgeon$dispatch("-1889206824", new Object[]{this}) : this.b;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.g
    @NotNull
    public final PageConfig c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "979429983") ? (PageConfig) iSurgeon.surgeon$dispatch("979429983", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.g
    @NotNull
    public final Map<String, Object> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231481776") ? (Map) iSurgeon.surgeon$dispatch("-231481776", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.g
    @Nullable
    public final ke.f e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1523848270") ? (ke.f) iSurgeon.surgeon$dispatch("-1523848270", new Object[]{this}) : this.d.get();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.g
    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435971714") ? (JSONObject) iSurgeon.surgeon$dispatch("435971714", new Object[]{this}) : this.f;
    }

    public final void g(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594034138")) {
            iSurgeon.surgeon$dispatch("594034138", new Object[]{this, jSONObject});
        } else {
            this.f = jSONObject;
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.g
    @Nullable
    public final Activity getActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "190321568") ? (Activity) iSurgeon.surgeon$dispatch("190321568", new Object[]{this}) : this.c.get();
    }

    public final void h(@NotNull PageConfig pageConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225912713")) {
            iSurgeon.surgeon$dispatch("225912713", new Object[]{this, pageConfig});
        } else {
            this.e = pageConfig;
        }
    }
}
