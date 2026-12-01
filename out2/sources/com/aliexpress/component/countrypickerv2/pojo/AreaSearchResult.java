package com.aliexpress.component.countrypickerv2.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchResult;", InitSecurityBridge.BLANK_STRING, "()V", "result", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchItem;", "getResult", "()Ljava/util/List;", "setResult", "(Ljava/util/List;)V", "library_release"}, k = 1, mv = {1, 1, 15})
public final class AreaSearchResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<AreaSearchItem> result;

    @Nullable
    public final List<AreaSearchItem> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1405828506") ? (List) iSurgeon.surgeon$dispatch("-1405828506", new Object[]{this}) : this.result;
    }

    public final void setResult(@Nullable List<AreaSearchItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18220762")) {
            iSurgeon.surgeon$dispatch("-18220762", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
