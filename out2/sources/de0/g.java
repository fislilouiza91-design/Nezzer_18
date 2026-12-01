package de0;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ DetailStoreRcmdManager c;

    public g(DetailStoreRcmdManager detailStoreRcmdManager, JSONObject jSONObject, JSONObject jSONObject2) {
        this.c = detailStoreRcmdManager;
        this.a = jSONObject;
        this.b = jSONObject2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        DetailStoreRcmdManager detailStoreRcmdManager = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "831085805")) {
            iSurgeon.surgeon$dispatch("831085805", new Object[]{this});
            return;
        }
        try {
            RelativeLayout relativeLayout = detailStoreRcmdManager.j;
            l8.b bVar = detailStoreRcmdManager.q;
            if (relativeLayout != null && (jSONObject = this.a) != null) {
                detailStoreRcmdManager.d(jSONObject, true);
                FrameLayout frameLayout = new FrameLayout(detailStoreRcmdManager.j.getContext());
                detailStoreRcmdManager.a.l(frameLayout, detailStoreRcmdManager.o, jSONObject, bVar.d());
                detailStoreRcmdManager.j.removeAllViews();
                detailStoreRcmdManager.j.addView(frameLayout);
            }
            HashMap<String, String> map = detailStoreRcmdManager.f;
            JSONObject jSONObject2 = this.b;
            if (map != null && map.containsKey("cellStyle") && Objects.equals(detailStoreRcmdManager.f.get("cellStyle"), "slider")) {
                FrameLayout frameLayout2 = detailStoreRcmdManager.k;
                if (frameLayout2 == null || jSONObject2 == null) {
                    return;
                }
                detailStoreRcmdManager.a.l(frameLayout2, detailStoreRcmdManager.o, jSONObject2, bVar.d());
                return;
            }
            if (detailStoreRcmdManager.k == null || jSONObject2 == null) {
                return;
            }
            detailStoreRcmdManager.d(jSONObject2, false);
            detailStoreRcmdManager.a.l(detailStoreRcmdManager.k, detailStoreRcmdManager.o, jSONObject2, bVar.d());
        } catch (Exception unused) {
        }
    }
}
