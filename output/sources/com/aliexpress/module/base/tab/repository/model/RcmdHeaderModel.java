package com.aliexpress.module.base.tab.repository.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/module/base/tab/repository/model/RcmdHeaderModel;", "", "()V", "headerText", "", "getHeaderText", "()Ljava/lang/String;", "setHeaderText", "(Ljava/lang/String;)V", "visible", "", "getVisible", "()Z", "setVisible", "(Z)V", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class RcmdHeaderModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String headerText = "Quality picks for you";
    private boolean visible = true;

    @NotNull
    public final String getHeaderText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-254357828") ? (String) iSurgeon.surgeon$dispatch("-254357828", new Object[]{this}) : this.headerText;
    }

    public final boolean getVisible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "296144862") ? ((Boolean) iSurgeon.surgeon$dispatch("296144862", new Object[]{this})).booleanValue() : this.visible;
    }

    public final void setHeaderText(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405041502")) {
            iSurgeon.surgeon$dispatch("-1405041502", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.headerText = str;
        }
    }

    public final void setVisible(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181134418")) {
            iSurgeon.surgeon$dispatch("-1181134418", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.visible = z12;
        }
    }
}
