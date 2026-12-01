package com.aliexpress.android.aehome.modules.searchBar.ui;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d5.g;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    public final void onNotificationListener(@Nullable d5.c cVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407554880")) {
            iSurgeon.surgeon$dispatch("-1407554880", new Object[]{this, cVar});
            return;
        }
        ArrayList<AHETemplateItem> arrayList = cVar.a;
        if (arrayList == null || (str = this.a.f) == null || arrayList.isEmpty()) {
            return;
        }
        for (AHETemplateItem aHETemplateItem : arrayList) {
            if (i.a(aHETemplateItem != null ? aHETemplateItem.templateUrl : null, str)) {
                this.a.f = null;
                invoke();
                return;
            }
        }
    }
}
