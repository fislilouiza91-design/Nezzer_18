package com.ahe.android.hybridengine.animation;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f4935c;

    public b(c cVar) {
        this.f4935c = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659850583")) {
            iSurgeon.surgeon$dispatch("659850583", new Object[]{this, recyclerView, Integer.valueOf(i10)});
            return;
        }
        super.onScrollStateChanged(recyclerView, i10);
        c cVar = this.f4935c;
        if (i10 == 1) {
            JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("sourceId", "out_scroll");
            jSONObjectA.put("offsetX", (Object) Integer.valueOf(this.f4933a));
            jSONObjectA.put("offsetY", (Object) Integer.valueOf(this.f4934b));
            jSONObjectA.put("action", (Object) "scroll_beigin");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("params", (Object) jSONObjectA);
            cVar.b(jSONObject);
            return;
        }
        if (i10 == 0) {
            JSONObject jSONObjectA2 = com.aliexpress.android.aeaicart.ui.a.a("sourceId", "out_scroll");
            jSONObjectA2.put("offsetX", (Object) Integer.valueOf(this.f4933a));
            jSONObjectA2.put("offsetY", (Object) Integer.valueOf(this.f4934b));
            jSONObjectA2.put("action", (Object) "scroll_end");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("params", (Object) jSONObjectA2);
            cVar.b(jSONObject2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642317032")) {
            iSurgeon.surgeon$dispatch("1642317032", new Object[]{this, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        super.onScrolled(recyclerView, i10, i11);
        this.f4933a += i10;
        this.f4934b += i11;
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("sourceId", "out_scroll");
        jSONObjectA.put("offsetX", (Object) Integer.valueOf(this.f4933a));
        jSONObjectA.put("offsetY", (Object) Integer.valueOf(this.f4934b));
        jSONObjectA.put("action", (Object) "scrolling");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params", (Object) jSONObjectA);
        this.f4935c.b(jSONObject);
    }
}
