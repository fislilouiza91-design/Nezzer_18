package com.ahe.android.hybridengine.animation;

import android.util.Pair;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f5024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5026c;

    public w(JSONObject jSONObject, View view, Object obj) {
        this.f5024a = jSONObject;
        this.f5025b = view;
        this.f5026c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850530680")) {
            iSurgeon.surgeon$dispatch("-1850530680", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.f5024a;
        int iB = g.b(jSONObject);
        View view = this.f5025b;
        int iE = g.e(iB, view.getContext());
        Pair pairF = g.f(view, g.d(jSONObject));
        if (iE != 0) {
            view.setCameraDistance(iE);
        }
        if (pairF != null) {
            view.setPivotX(((Float) pairF.first).floatValue());
            view.setPivotY(((Float) pairF.second).floatValue());
        }
        view.setRotationX((float) ((Double) this.f5026c).doubleValue());
    }
}
