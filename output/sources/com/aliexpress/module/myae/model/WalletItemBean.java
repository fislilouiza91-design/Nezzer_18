package com.aliexpress.module.myae.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/module/myae/model/WalletItemBean;", "Ljava/io/Serializable;", "()V", "clickUrl", "", "getClickUrl", "()Ljava/lang/String;", "setClickUrl", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "icon", "getIcon", "setIcon", "redPoint", "", "getRedPoint", "()Ljava/lang/Boolean;", "setRedPoint", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "title", "getTitle", "setTitle", "type", "getType", "setType", "module-account_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletItemBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String clickUrl;

    @Nullable
    private String content;

    @Nullable
    private String icon;

    @Nullable
    private Boolean redPoint = Boolean.FALSE;

    @Nullable
    private String title;

    @Nullable
    private String type;

    @Nullable
    public final String getClickUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "711159915") ? (String) iSurgeon.surgeon$dispatch("711159915", new Object[]{this}) : this.clickUrl;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1565356875") ? (String) iSurgeon.surgeon$dispatch("1565356875", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1497089635") ? (String) iSurgeon.surgeon$dispatch("-1497089635", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final Boolean getRedPoint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1893233318") ? (Boolean) iSurgeon.surgeon$dispatch("-1893233318", new Object[]{this}) : this.redPoint;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1813974678") ? (String) iSurgeon.surgeon$dispatch("-1813974678", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-264396322") ? (String) iSurgeon.surgeon$dispatch("-264396322", new Object[]{this}) : this.type;
    }

    public final void setClickUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "688793043")) {
            iSurgeon.surgeon$dispatch("688793043", new Object[]{this, str});
        } else {
            this.clickUrl = str;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334830709")) {
            iSurgeon.surgeon$dispatch("-334830709", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542104801")) {
            iSurgeon.surgeon$dispatch("542104801", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setRedPoint(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495083748")) {
            iSurgeon.surgeon$dispatch("-495083748", new Object[]{this, bool});
        } else {
            this.redPoint = bool;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092727372")) {
            iSurgeon.surgeon$dispatch("2092727372", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100891840")) {
            iSurgeon.surgeon$dispatch("100891840", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
