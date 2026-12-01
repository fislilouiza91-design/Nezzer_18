package com.ahe.android.hybridengine.monitor;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.jscore.sdk.tracker.JSCoreTrackInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements JSCoreTrackInterface {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5271a;

    public d(String str) {
        this.f5271a = str;
    }

    @Override // com.ahe.jscore.sdk.tracker.JSCoreTrackInterface
    public final void trackError(String str, String str2, Object obj, int i10, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030264269")) {
            iSurgeon.surgeon$dispatch("1030264269", new Object[]{this, str, str2, obj, Integer.valueOf(i10), str3});
            return;
        }
        try {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(this.f5271a);
            if (obj != null && (obj instanceof AHETemplateItem)) {
                hVar.f5155b = (AHETemplateItem) obj;
            }
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(str, str2, i10);
            aVar.f5163e = str3;
            ArrayList arrayList = new ArrayList();
            hVar.f5156c = arrayList;
            arrayList.add(aVar);
            AHEAppMonitor.h(hVar);
        } catch (Throwable unused) {
        }
    }
}
