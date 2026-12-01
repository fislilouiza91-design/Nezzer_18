package com.alibaba.aliexpress.android.search.core.ahe;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010!R$\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010!R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\"\u0010-\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010'\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*¨\u00061"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/BaseSearchListBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", CodeInputView.EMPTY_TEXT, "pageNo", "I", "getPageNo", "()I", "setPageNo", "(I)V", "pagePos", "getPagePos", "setPagePos", "pageSize", "getPageSize", "setPageSize", "cardType", "Ljava/lang/String;", "getCardType", "setCardType", "(Ljava/lang/String;)V", "itemId", "getItemId", "setItemId", CodeInputView.EMPTY_TEXT, "isSection", "Z", "()Z", "setSection", "(Z)V", "isFullspan", "setFullspan", "isExposed", "setExposed", "isNewExposed", "setNewExposed", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class BaseSearchListBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String cardType;
    private boolean isExposed;
    private boolean isFullspan;
    private boolean isNewExposed;
    private boolean isSection;

    @Nullable
    private String itemId;
    private int pageNo;
    private int pagePos;
    private int pageSize;

    @Nullable
    public final String getCardType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1955229598") ? (String) iSurgeon.surgeon$dispatch("1955229598", new Object[]{this}) : this.cardType;
    }

    @Nullable
    public final String getItemId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-60550910") ? (String) iSurgeon.surgeon$dispatch("-60550910", new Object[]{this}) : this.itemId;
    }

    public final int getPageNo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "83896047") ? ((Integer) iSurgeon.surgeon$dispatch("83896047", new Object[]{this})).intValue() : this.pageNo;
    }

    public final int getPagePos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1634699092") ? ((Integer) iSurgeon.surgeon$dispatch("-1634699092", new Object[]{this})).intValue() : this.pagePos;
    }

    public final int getPageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-932015441") ? ((Integer) iSurgeon.surgeon$dispatch("-932015441", new Object[]{this})).intValue() : this.pageSize;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-498975079") ? (String) iSurgeon.surgeon$dispatch("-498975079", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    public final boolean isExposed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1621179408") ? ((Boolean) iSurgeon.surgeon$dispatch("1621179408", new Object[]{this})).booleanValue() : this.isExposed;
    }

    public final boolean isFullspan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-174836823") ? ((Boolean) iSurgeon.surgeon$dispatch("-174836823", new Object[]{this})).booleanValue() : this.isFullspan;
    }

    public final boolean isNewExposed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-555575550") ? ((Boolean) iSurgeon.surgeon$dispatch("-555575550", new Object[]{this})).booleanValue() : this.isNewExposed;
    }

    public final boolean isSection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1830948907") ? ((Boolean) iSurgeon.surgeon$dispatch("1830948907", new Object[]{this})).booleanValue() : this.isSection;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1996909221")) {
            return (a) iSurgeon.surgeon$dispatch("-1996909221", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        return new t8.b();
    }

    public final void setCardType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600247552")) {
            iSurgeon.surgeon$dispatch("600247552", new Object[]{this, str});
        } else {
            this.cardType = str;
        }
    }

    public final void setExposed(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982242550")) {
            iSurgeon.surgeon$dispatch("-982242550", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isExposed = z10;
        }
    }

    public final void setFullspan(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391374515")) {
            iSurgeon.surgeon$dispatch("-391374515", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isFullspan = z10;
        }
    }

    public final void setItemId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022797084")) {
            iSurgeon.surgeon$dispatch("1022797084", new Object[]{this, str});
        } else {
            this.itemId = str;
        }
    }

    public final void setNewExposed(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527874452")) {
            iSurgeon.surgeon$dispatch("527874452", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isNewExposed = z10;
        }
    }

    public final void setPageNo(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920028781")) {
            iSurgeon.surgeon$dispatch("-920028781", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.pageNo = i10;
        }
    }

    public final void setPagePos(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907770658")) {
            iSurgeon.surgeon$dispatch("-907770658", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.pagePos = i10;
        }
    }

    public final void setPageSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083074771")) {
            iSurgeon.surgeon$dispatch("2083074771", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.pageSize = i10;
        }
    }

    public final void setSection(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225644623")) {
            iSurgeon.surgeon$dispatch("1225644623", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isSection = z10;
        }
    }
}
