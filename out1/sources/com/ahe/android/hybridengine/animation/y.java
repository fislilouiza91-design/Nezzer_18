package com.ahe.android.hybridengine.animation;

import android.util.Pair;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f5032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5034c;

    public y(JSONObject jSONObject, View view, Object obj) {
        this.f5032a = jSONObject;
        this.f5033b = view;
        this.f5034c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671035333")) {
            iSurgeon.surgeon$dispatch("-1671035333", new Object[]{this});
            return;
        }
        String strD = g.d(this.f5032a);
        View view = this.f5033b;
        Pair pairF = g.f(view, strD);
        if (pairF != null) {
            view.setPivotX(((Float) pairF.first).floatValue());
            view.setPivotY(((Float) pairF.second).floatValue());
        }
        Object obj = this.f5034c;
        if (obj instanceof Double) {
            float fDoubleValue = (float) ((Double) obj).doubleValue();
            view.setScaleX(fDoubleValue);
            view.setScaleY(fDoubleValue);
        } else if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            if (arrayList.size() >= 2 && (arrayList.get(0) instanceof Double) && (arrayList.get(1) instanceof Double)) {
                double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
                double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
                view.setScaleX((float) dDoubleValue);
                view.setScaleY((float) dDoubleValue2);
            }
        }
    }
}
