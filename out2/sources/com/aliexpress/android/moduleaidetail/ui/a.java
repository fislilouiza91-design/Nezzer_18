package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967235486")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1967235486", new Object[]{this})).booleanValue();
        }
        JSONObject fields = getData().getFields();
        return fields != null && (fields.isEmpty() ^ true);
    }
}
