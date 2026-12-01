package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR(\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenStepsPageData;", "Ljava/io/Serializable;", "()V", "button", "", "getButton", "()Ljava/lang/String;", "setButton", "(Ljava/lang/String;)V", "doneStep", "getDoneStep", "setDoneStep", "processItems", "", "Lcom/aliexpress/w/library/page/open/bean/ProcessItem;", "getProcessItems", "()Ljava/util/List;", "setProcessItems", "(Ljava/util/List;)V", "subTitle", "getSubTitle", "setSubTitle", "title", "getTitle", "setTitle", "utMap", "", "getUtMap", "()Ljava/util/Map;", "setUtMap", "(Ljava/util/Map;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenStepsPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String button;

    @Nullable
    private String doneStep;

    @Nullable
    private List<ProcessItem> processItems;

    @Nullable
    private String subTitle;

    @Nullable
    private String title;

    @Nullable
    private Map<String, String> utMap;

    @Nullable
    public final String getButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1032499372") ? (String) iSurgeon.surgeon$dispatch("1032499372", new Object[]{this}) : this.button;
    }

    @Nullable
    public final String getDoneStep() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1067036968") ? (String) iSurgeon.surgeon$dispatch("1067036968", new Object[]{this}) : this.doneStep;
    }

    @Nullable
    public final List<ProcessItem> getProcessItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1218463822") ? (List) iSurgeon.surgeon$dispatch("-1218463822", new Object[]{this}) : this.processItems;
    }

    @Nullable
    public final String getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1584245070") ? (String) iSurgeon.surgeon$dispatch("-1584245070", new Object[]{this}) : this.subTitle;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "105169300") ? (String) iSurgeon.surgeon$dispatch("105169300", new Object[]{this}) : this.title;
    }

    @Nullable
    public final Map<String, String> getUtMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "121810044") ? (Map) iSurgeon.surgeon$dispatch("121810044", new Object[]{this}) : this.utMap;
    }

    public final void setButton(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547617458")) {
            iSurgeon.surgeon$dispatch("547617458", new Object[]{this, str});
        } else {
            this.button = str;
        }
    }

    public final void setDoneStep(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163920202")) {
            iSurgeon.surgeon$dispatch("-1163920202", new Object[]{this, str});
        } else {
            this.doneStep = str;
        }
    }

    public final void setProcessItems(@Nullable List<ProcessItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322009510")) {
            iSurgeon.surgeon$dispatch("-322009510", new Object[]{this, list});
        } else {
            this.processItems = list;
        }
    }

    public final void setSubTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749284756")) {
            iSurgeon.surgeon$dispatch("-1749284756", new Object[]{this, str});
        } else {
            this.subTitle = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456648546")) {
            iSurgeon.surgeon$dispatch("1456648546", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setUtMap(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284921966")) {
            iSurgeon.surgeon$dispatch("-284921966", new Object[]{this, map});
        } else {
            this.utMap = map;
        }
    }
}
