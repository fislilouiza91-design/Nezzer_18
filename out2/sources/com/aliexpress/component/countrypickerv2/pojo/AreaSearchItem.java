package com.aliexpress.component.countrypickerv2.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/pojo/AreaSearchItem;", "Ljava/io/Serializable;", "()V", AHEWrapperView.DATA, "Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemData;", "getData", "()Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemData;", "setData", "(Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemData;)V", "display", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemDisplay;", "getDisplay", "()Ljava/util/List;", "setDisplay", "(Ljava/util/List;)V", "library_release"}, k = 1, mv = {1, 1, 15})
public final class AreaSearchItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private SearchItemData data;

    @Nullable
    private List<SearchItemDisplay> display;

    @Nullable
    public final SearchItemData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "337457531") ? (SearchItemData) iSurgeon.surgeon$dispatch("337457531", new Object[]{this}) : this.data;
    }

    @Nullable
    public final List<SearchItemDisplay> getDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1288665933") ? (List) iSurgeon.surgeon$dispatch("-1288665933", new Object[]{this}) : this.display;
    }

    public final void setData(@Nullable SearchItemData searchItemData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061908909")) {
            iSurgeon.surgeon$dispatch("1061908909", new Object[]{this, searchItemData});
        } else {
            this.data = searchItemData;
        }
    }

    public final void setDisplay(@Nullable List<SearchItemDisplay> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102976017")) {
            iSurgeon.surgeon$dispatch("2102976017", new Object[]{this, list});
        } else {
            this.display = list;
        }
    }
}
