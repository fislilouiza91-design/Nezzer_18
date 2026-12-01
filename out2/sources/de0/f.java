package de0;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements u9.b<x9.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ DetailStoreRcmdManager a;

    public f(DetailStoreRcmdManager detailStoreRcmdManager) {
        this.a = detailStoreRcmdManager;
    }

    public final void b(@Nullable JSONObject jSONObject, boolean z, @Nullable String str, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794970424")) {
            iSurgeon.surgeon$dispatch("794970424", new Object[]{this, jSONObject, Boolean.valueOf(z), str, Boolean.valueOf(z2)});
        }
    }

    public final void c(@Nullable w9.b bVar) {
        x9.a aVar = (x9.a) bVar;
        DetailStoreRcmdManager detailStoreRcmdManager = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157770416")) {
            iSurgeon.surgeon$dispatch("157770416", new Object[]{this, aVar});
            return;
        }
        if (aVar != null) {
            try {
                if (aVar.getOriginData() == null) {
                    return;
                }
                JSONObject jSONObject = aVar.getOriginData().getJSONObject("body");
                detailStoreRcmdManager.o = i.c(jSONObject);
                int iB = i.b(jSONObject);
                boolean z = detailStoreRcmdManager.n;
                if (iB >= 11) {
                    JSONObject jSONObject2 = (JSONObject) JSON.parse(jSONObject.toString());
                    i.d(jSONObject2, 6, 11);
                    detailStoreRcmdManager.h = jSONObject2;
                    jSONObject2.put("isTopRcmdData", "true");
                    detailStoreRcmdManager.h.put("isTopDinamicStyle", Boolean.valueOf(z));
                    DetailStoreRcmdManager.a(detailStoreRcmdManager, detailStoreRcmdManager.h);
                } else {
                    JSONObject jSONObject3 = (JSONObject) JSON.parse(jSONObject.toString());
                    i.a(jSONObject3);
                    detailStoreRcmdManager.h = jSONObject3;
                    jSONObject3.put("isTopRcmdData", "true");
                    detailStoreRcmdManager.h.put("isTopDinamicStyle", Boolean.valueOf(z));
                    DetailStoreRcmdManager.a(detailStoreRcmdManager, detailStoreRcmdManager.h);
                }
                i.d(jSONObject, 0, 6);
                detailStoreRcmdManager.i = jSONObject;
                DetailStoreRcmdManager.a(detailStoreRcmdManager, jSONObject);
                DetailStoreRcmdManager.c(detailStoreRcmdManager, detailStoreRcmdManager.h, detailStoreRcmdManager.i);
            } catch (Exception unused) {
            }
        }
    }

    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044922177")) {
            iSurgeon.surgeon$dispatch("1044922177", new Object[]{this});
        }
    }
}
