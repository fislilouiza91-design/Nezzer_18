package com.aliexpress.android.globalhouyiadapter.view;

import android.content.Context;
import c40.l;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements d40.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AHETemplateItem a;
    public final /* synthetic */ com.aliexpress.android.globalhouyi.trigger.k b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ JSONObject d;
    public final /* synthetic */ JSONObject e;
    public final /* synthetic */ AHEngine f;
    public final /* synthetic */ PopLayerAHEView g;

    public d(PopLayerAHEView popLayerAHEView, Context context, com.aliexpress.android.globalhouyi.trigger.k kVar, JSONObject jSONObject, JSONObject jSONObject2, AHEngine aHEngine, AHETemplateItem aHETemplateItem) {
        this.g = popLayerAHEView;
        this.a = aHETemplateItem;
        this.b = kVar;
        this.c = context;
        this.d = jSONObject;
        this.e = jSONObject2;
        this.f = aHEngine;
    }

    @Override // d40.c
    public final void a(ArrayList arrayList) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278046449")) {
            iSurgeon.surgeon$dispatch("1278046449", new Object[]{this, arrayList});
            return;
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AHETemplateItem aHETemplateItem = (AHETemplateItem) it.next();
                String str2 = aHETemplateItem.name;
                if (str2 != null) {
                    AHETemplateItem aHETemplateItem2 = this.a;
                    if (str2.equals(aHETemplateItem2.name) && aHETemplateItem.version == aHETemplateItem2.version && (str = aHETemplateItem.templateUrl) != null && str.equals(aHETemplateItem2.templateUrl)) {
                        AEHouyiProcessor aEHouyiProcessorS = AEHouyiProcessor.s();
                        PopLayerAHEView popLayerAHEView = this.g;
                        aEHouyiProcessorS.M(popLayerAHEView.v);
                        if (popLayerAHEView.isClosed()) {
                            LogUtil.w("PopLayerAHEView", "loadDataTemplate, IAHEDownloadTemplateListener onFinished, isDestroyed true, trackUuid: " + popLayerAHEView.w, new Object[0]);
                            b40.f.g(this.b, "Failed_ViewDestroyed_DownloadTemplateFinish", null);
                            return;
                        }
                        LogUtil.d("PopLayerAHEView", "loadDataTemplate, IAHEDownloadTemplateListener onFinished, it: " + aHETemplateItem + ", trackUuid: " + popLayerAHEView.w, new Object[0]);
                        try {
                            this.g.m(this.c, this.b, this.d, this.e, this.f, aHETemplateItem);
                        } catch (Throwable th) {
                            l.b("PoplayerAHEView_renderDataTemplate", th);
                            LogUtil.e("PopLayerAHEView", "loadDataTemplate, createViewAndRender, trackUuid: " + popLayerAHEView.w, th, new Object[0]);
                        }
                    }
                }
            }
        }
    }
}
