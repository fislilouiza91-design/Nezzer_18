package com.alibaba.aliexpress.android.search.core.header.rapid;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000bR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid/AIFilter;", "Ljava/io/Serializable;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "toString", "()Ljava/lang/String;", "algoParams", "Ljava/lang/String;", "getAlgoParams", "setAlgoParams", "(Ljava/lang/String;)V", "clkType", "getClkType", "setClkType", CodeInputView.EMPTY_TEXT, "isSelected", "Z", "()Z", "setSelected", "(Z)V", "Lkotlin/Function0;", "Lkotlin/l;", "unSelect", "Lkv1/a;", "getUnSelect", "()Lkv1/a;", "setUnSelect", "(Lkv1/a;)V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AIFilter implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String algoParams;

    @Nullable
    private String clkType;
    private boolean isSelected;

    @Nullable
    private a<l> unSelect;

    @Nullable
    public final String getAlgoParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-115389765") ? (String) iSurgeon.surgeon$dispatch("-115389765", new Object[]{this}) : this.algoParams;
    }

    @Nullable
    public final String getClkType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-113714960") ? (String) iSurgeon.surgeon$dispatch("-113714960", new Object[]{this}) : this.clkType;
    }

    @Nullable
    public final a<l> getUnSelect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1787137812") ? (a) iSurgeon.surgeon$dispatch("1787137812", new Object[]{this}) : this.unSelect;
    }

    public final boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "138051253") ? ((Boolean) iSurgeon.surgeon$dispatch("138051253", new Object[]{this})).booleanValue() : this.isSelected;
    }

    public final void setAlgoParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391998845")) {
            iSurgeon.surgeon$dispatch("-1391998845", new Object[]{this, str});
        } else {
            this.algoParams = str;
        }
    }

    public final void setClkType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846450042")) {
            iSurgeon.surgeon$dispatch("-846450042", new Object[]{this, str});
        } else {
            this.clkType = str;
        }
    }

    public final void setSelected(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027766173")) {
            iSurgeon.surgeon$dispatch("1027766173", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isSelected = z10;
        }
    }

    public final void setUnSelect(@Nullable a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1295001316")) {
            iSurgeon.surgeon$dispatch("1295001316", new Object[]{this, aVar});
        } else {
            this.unSelect = aVar;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236211498")) {
            return (String) iSurgeon.surgeon$dispatch("-1236211498", new Object[]{this});
        }
        return this.clkType + ':' + this.algoParams;
    }
}
