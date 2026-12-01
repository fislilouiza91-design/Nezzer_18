package com.aliexpress.component.countrypickerv2;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/HierarchyNode;", "Ljava/io/Serializable;", "code", InitSecurityBridge.BLANK_STRING, "displayName", "areaLevel", "Lcom/aliexpress/component/countrypickerv2/AREA_LEVEL;", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/component/countrypickerv2/AREA_LEVEL;)V", "getAreaLevel", "()Lcom/aliexpress/component/countrypickerv2/AREA_LEVEL;", "getCode", "()Ljava/lang/String;", "getDisplayName", "convert2SelectedNodeInfo", "Lcom/aliexpress/component/countrypickerv2/SelectedNodeInfo;", "library_release"}, k = 1, mv = {1, 1, 15})
public final class HierarchyNode implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final AREA_LEVEL areaLevel;

    @NotNull
    private final String code;

    @NotNull
    private final String displayName;

    public HierarchyNode(@NotNull String str, @NotNull String str2, @NotNull AREA_LEVEL area_level) {
        i.g(str, "code");
        i.g(str2, "displayName");
        i.g(area_level, "areaLevel");
        this.code = str;
        this.displayName = str2;
        this.areaLevel = area_level;
    }

    @NotNull
    public final SelectedNodeInfo convert2SelectedNodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881857465")) {
            return (SelectedNodeInfo) iSurgeon.surgeon$dispatch("-1881857465", new Object[]{this});
        }
        SelectedNodeInfo selectedNodeInfo = new SelectedNodeInfo();
        selectedNodeInfo.setCode(this.code);
        selectedNodeInfo.setName(this.displayName);
        return selectedNodeInfo;
    }

    @NotNull
    public final AREA_LEVEL getAreaLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "158867529") ? (AREA_LEVEL) iSurgeon.surgeon$dispatch("158867529", new Object[]{this}) : this.areaLevel;
    }

    @NotNull
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1885158676") ? (String) iSurgeon.surgeon$dispatch("1885158676", new Object[]{this}) : this.code;
    }

    @NotNull
    public final String getDisplayName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1548440996") ? (String) iSurgeon.surgeon$dispatch("-1548440996", new Object[]{this}) : this.displayName;
    }
}
