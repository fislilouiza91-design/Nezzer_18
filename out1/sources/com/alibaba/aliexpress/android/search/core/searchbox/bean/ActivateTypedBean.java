package com.alibaba.aliexpress.android.search.core.searchbox.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/ActivateTypedBean;", CodeInputView.EMPTY_TEXT, "()V", "suggestRn", CodeInputView.EMPTY_TEXT, "getSuggestRn", "()Ljava/lang/String;", "setSuggestRn", "(Ljava/lang/String;)V", "tab", "getTab", "setTab", "traceBizType", "getTraceBizType", "setTraceBizType", "traceTmplType", "getTraceTmplType", "setTraceTmplType", "type", "getType", "setType", "xsearchIsDowngrade", CodeInputView.EMPTY_TEXT, "getXsearchIsDowngrade", "()Z", "setXsearchIsDowngrade", "(Z)V", "isMuise", "isWeex", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ActivateTypedBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String suggestRn;

    @Nullable
    private String tab;

    @Nullable
    private String traceBizType;

    @Nullable
    private String traceTmplType;

    @JSONField(name = "tItemType")
    @Nullable
    private String type;
    private boolean xsearchIsDowngrade;

    @Nullable
    public final String getSuggestRn() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62446175") ? (String) iSurgeon.surgeon$dispatch("62446175", new Object[]{this}) : this.suggestRn;
    }

    @Nullable
    public final String getTab() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24796052") ? (String) iSurgeon.surgeon$dispatch("24796052", new Object[]{this}) : this.tab;
    }

    @Nullable
    public final String getTraceBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1366462335") ? (String) iSurgeon.surgeon$dispatch("1366462335", new Object[]{this}) : this.traceBizType;
    }

    @Nullable
    public final String getTraceTmplType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1614326003") ? (String) iSurgeon.surgeon$dispatch("1614326003", new Object[]{this}) : this.traceTmplType;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-472092719") ? (String) iSurgeon.surgeon$dispatch("-472092719", new Object[]{this}) : this.type;
    }

    public final boolean getXsearchIsDowngrade() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1189417250") ? ((Boolean) iSurgeon.surgeon$dispatch("1189417250", new Object[]{this})).booleanValue() : this.xsearchIsDowngrade;
    }

    public final boolean isMuise(@NotNull String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555560772")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("555560772", new Object[]{this, type})).booleanValue();
        }
        i.f(type, "type");
        if (TextUtils.isEmpty(type)) {
            return false;
        }
        return t.t(type, "ms_", false);
    }

    public final boolean isWeex(@NotNull String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637763346")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-637763346", new Object[]{this, type})).booleanValue();
        }
        i.f(type, "type");
        return !TextUtils.isEmpty(type) && (t.t(type, "nx_", false) || t.t(type, "wx_", false) || t.t(type, "lt_", false));
    }

    public final void setSuggestRn(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29373449")) {
            iSurgeon.surgeon$dispatch("-29373449", new Object[]{this, str});
        } else {
            this.suggestRn = str;
        }
    }

    public final void setTab(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107741598")) {
            iSurgeon.surgeon$dispatch("-2107741598", new Object[]{this, str});
        } else {
            this.tab = str;
        }
    }

    public final void setTraceBizType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191459521")) {
            iSurgeon.surgeon$dispatch("-191459521", new Object[]{this, str});
        } else {
            this.traceBizType = str;
        }
    }

    public final void setTraceTmplType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930802147")) {
            iSurgeon.surgeon$dispatch("930802147", new Object[]{this, str});
        } else {
            this.traceTmplType = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042729171")) {
            iSurgeon.surgeon$dispatch("-2042729171", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public final void setXsearchIsDowngrade(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939433598")) {
            iSurgeon.surgeon$dispatch("-939433598", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.xsearchIsDowngrade = z10;
        }
    }
}
