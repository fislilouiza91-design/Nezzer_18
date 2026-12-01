package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.content.Context;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements d5.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f6859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f6860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f6861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f6862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f6863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AHEListBean f6864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb.a f6865g;

    public d(e eVar, Context context, JSONObject jSONObject, x0 x0Var, FrameLayout frameLayout, AHEListBean aHEListBean, qb.a aVar) {
        this.f6859a = eVar;
        this.f6860b = context;
        this.f6861c = jSONObject;
        this.f6862d = x0Var;
        this.f6863e = frameLayout;
        this.f6864f = aHEListBean;
        this.f6865g = aVar;
    }

    @Override // d5.g
    public final void onNotificationListener(@Nullable d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449354926")) {
            iSurgeon.surgeon$dispatch("-449354926", new Object[]{this, cVar});
            return;
        }
        ArrayList arrayList = cVar.f12778a;
        if (arrayList != null && arrayList.size() > 0) {
            AHETemplateItem aHETemplateItem = (AHETemplateItem) cVar.f12778a.get(0);
            kotlin.jvm.internal.i.e(aHETemplateItem, "downloadTemplate");
            this.f6859a.g(this.f6860b, this.f6861c, this.f6862d, this.f6863e, aHETemplateItem, this.f6864f, this.f6865g);
        }
    }
}
