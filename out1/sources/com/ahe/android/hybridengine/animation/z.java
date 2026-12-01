package com.ahe.android.hybridengine.animation;

import android.util.Pair;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f5036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5038c;

    public z(JSONObject jSONObject, View view, Object obj) {
        this.f5036a = jSONObject;
        this.f5037b = view;
        this.f5038c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864945265")) {
            iSurgeon.surgeon$dispatch("-864945265", new Object[]{this});
            return;
        }
        String strD = g.d(this.f5036a);
        View view = this.f5037b;
        Pair pairF = g.f(view, strD);
        if (pairF != null) {
            view.setPivotX(((Float) pairF.first).floatValue());
            view.setPivotY(((Float) pairF.second).floatValue());
        }
        view.setScaleX((float) ((Double) this.f5038c).doubleValue());
    }
}
