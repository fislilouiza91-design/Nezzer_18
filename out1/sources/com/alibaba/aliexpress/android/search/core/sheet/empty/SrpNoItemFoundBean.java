package com.alibaba.aliexpress.android.search.core.sheet.empty;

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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/sheet/empty/SrpNoItemFoundBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "Lcom/alibaba/aliexpress/android/search/core/sheet/empty/ItemsEmptyComp;", "itemsEmptyComp", "Lcom/alibaba/aliexpress/android/search/core/sheet/empty/ItemsEmptyComp;", "getItemsEmptyComp", "()Lcom/alibaba/aliexpress/android/search/core/sheet/empty/ItemsEmptyComp;", "setItemsEmptyComp", "(Lcom/alibaba/aliexpress/android/search/core/sheet/empty/ItemsEmptyComp;)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SrpNoItemFoundBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ITEM_TYPE_NAME = "noItemFound";

    @NotNull
    public static final String TYPE_NAME = "nt_listempty";

    @Nullable
    private ItemsEmptyComp itemsEmptyComp;

    @Nullable
    public final ItemsEmptyComp getItemsEmptyComp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-644496716") ? (ItemsEmptyComp) iSurgeon.surgeon$dispatch("-644496716", new Object[]{this}) : this.itemsEmptyComp;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1951201683") ? (String) iSurgeon.surgeon$dispatch("1951201683", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121279777")) {
            return (a) iSurgeon.surgeon$dispatch("2121279777", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        sa.a aVar = new sa.a();
        aVar.O0(this);
        SrpNoItemFoundBean srpNoItemFoundBeanN0 = aVar.N0();
        if (srpNoItemFoundBeanN0 != null) {
            srpNoItemFoundBeanN0.itemsEmptyComp = (ItemsEmptyComp) data.toJavaObject(ItemsEmptyComp.class);
        }
        aVar.setOriginData(originData);
        return aVar;
    }

    public final void setItemsEmptyComp(@Nullable ItemsEmptyComp itemsEmptyComp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422783716")) {
            iSurgeon.surgeon$dispatch("1422783716", new Object[]{this, itemsEmptyComp});
        } else {
            this.itemsEmptyComp = itemsEmptyComp;
        }
    }
}
