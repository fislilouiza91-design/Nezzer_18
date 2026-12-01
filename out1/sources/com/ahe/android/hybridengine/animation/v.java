package com.ahe.android.hybridengine.animation;

import android.util.Pair;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f5019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5021c;

    public v(JSONObject jSONObject, View view, Object obj) {
        this.f5019a = jSONObject;
        this.f5020b = view;
        this.f5021c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-732997086")) {
            iSurgeon.surgeon$dispatch("-732997086", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.f5019a;
        int iB = g.b(jSONObject);
        View view = this.f5020b;
        int iE = g.e(iB, view.getContext());
        Pair pairF = g.f(view, g.d(jSONObject));
        if (iE != 0) {
            view.setCameraDistance(iE);
        }
        if (pairF != null) {
            view.setPivotX(((Float) pairF.first).floatValue());
            view.setPivotY(((Float) pairF.second).floatValue());
        }
        view.setRotation((float) ((Double) this.f5021c).doubleValue());
    }
}
