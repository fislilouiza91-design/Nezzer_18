package com.aliexpress.module.base.tab.repository.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/aliexpress/module/base/tab/repository/model/BaseCellTypeBean;", "Ljava/io/Serializable;", "renderType", "", "(Ljava/lang/String;)V", "getRenderType", "()Ljava/lang/String;", "setRenderType", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public class BaseCellTypeBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String renderType;

    public BaseCellTypeBean(@NotNull String renderType) {
        i.f(renderType, "renderType");
        this.renderType = renderType;
    }

    @NotNull
    public final String getRenderType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2116537885") ? (String) iSurgeon.surgeon$dispatch("2116537885", new Object[]{this}) : this.renderType;
    }

    public final void setRenderType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921718431")) {
            iSurgeon.surgeon$dispatch("-921718431", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.renderType = str;
        }
    }
}
