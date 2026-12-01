package com.aliexpress.android.aesearch.srp.module.appbar.banner;

import android.content.Context;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.ahe.AppBarAHEFloorHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sz.b;
import xz.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/banner/BigSaleBannerAHEFloorHolder;", "Lcom/aliexpress/android/aesearch/srp/module/appbar/ahe/AppBarAHEFloorHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BigSaleBannerAHEFloorHolder extends AppBarAHEFloorHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout g;

    @NotNull
    public final e h;

    @Nullable
    public final x0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigSaleBannerAHEFloorHolder(@NotNull FrameLayout frameLayout, @NotNull e eVar, @Nullable x0 x0Var, @Nullable l<? super String, kotlin.l> lVar, @Nullable l<? super JSONObject, kotlin.l> lVar2) {
        super(frameLayout, x0Var, lVar, lVar2);
        i.f(eVar, "manager");
        this.g = frameLayout;
        this.h = eVar;
        this.i = x0Var;
    }

    @Override // com.aliexpress.android.aesearch.srp.module.appbar.ahe.AppBarAHEFloorHolder, com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: T */
    public final void onBind(@Nullable b bVar) {
        AHERootView aHERootViewE;
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919815304")) {
            iSurgeon.surgeon$dispatch("919815304", new Object[]{this, bVar});
            return;
        }
        a aVar = bVar instanceof a ? (a) bVar : null;
        if (aVar == null || !aVar.isShow()) {
            super.onBind(bVar);
            return;
        }
        JSONObject jSONObjectY0 = aVar.y0();
        String jSONString = jSONObjectY0 != null ? JSON.toJSONString(jSONObjectY0, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}) : null;
        FrameLayout frameLayout = this.g;
        e eVar = this.h;
        if (jSONString == null || (aHERootViewE = eVar.e(jSONString)) == null) {
            Context applicationContext = frameLayout.getContext().getApplicationContext();
            i.e(applicationContext, "container.context.applicationContext");
            eVar.g(applicationContext, aVar);
            super.onBind(bVar);
            return;
        }
        try {
            frameLayout.setVisibility(0);
            frameLayout.removeAllViews();
            frameLayout.addView(aHERootViewE);
            x0 x0Var = this.i;
            if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
                aHEngineH.F(aHERootViewE);
            }
            Context applicationContext2 = frameLayout.getContext().getApplicationContext();
            i.e(applicationContext2, "container.context.applicationContext");
            eVar.g(applicationContext2, aVar);
        } catch (Exception unused) {
            frameLayout.removeAllViews();
            super.onBind(bVar);
        }
    }
}
