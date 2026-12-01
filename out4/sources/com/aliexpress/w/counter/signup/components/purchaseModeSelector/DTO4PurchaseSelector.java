package com.aliexpress.w.counter.signup.components.purchaseModeSelector;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.counter.signup.ui.DTO4PurchaseSelectorItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/w/counter/signup/components/purchaseModeSelector/DTO4PurchaseSelector;", "Ljava/io/Serializable;", "()V", FirebaseAnalytics.Param.ITEMS, "", "Lcom/aliexpress/w/counter/signup/ui/DTO4PurchaseSelectorItem;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "selectedMode", "", "getSelectedMode", "()Ljava/lang/String;", "setSelectedMode", "(Ljava/lang/String;)V", "selectedPlan", "getSelectedPlan", "setSelectedPlan", "ut", "Lcom/alibaba/fastjson/JSONObject;", "getUt", "()Lcom/alibaba/fastjson/JSONObject;", "setUt", "(Lcom/alibaba/fastjson/JSONObject;)V", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DTO4PurchaseSelector implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<DTO4PurchaseSelectorItem> items;

    @Nullable
    private String selectedMode;

    @Nullable
    private String selectedPlan;

    @Nullable
    private JSONObject ut;

    @Nullable
    public final List<DTO4PurchaseSelectorItem> getItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-979370573") ? (List) iSurgeon.surgeon$dispatch("-979370573", new Object[]{this}) : this.items;
    }

    @Nullable
    public final String getSelectedMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1619833608") ? (String) iSurgeon.surgeon$dispatch("1619833608", new Object[]{this}) : this.selectedMode;
    }

    @Nullable
    public final String getSelectedPlan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1405879694") ? (String) iSurgeon.surgeon$dispatch("1405879694", new Object[]{this}) : this.selectedPlan;
    }

    @Nullable
    public final JSONObject getUt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1556515223") ? (JSONObject) iSurgeon.surgeon$dispatch("1556515223", new Object[]{this}) : this.ut;
    }

    public final void setItems(@Nullable List<DTO4PurchaseSelectorItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028378129")) {
            iSurgeon.surgeon$dispatch("2028378129", new Object[]{this, list});
        } else {
            this.items = list;
        }
    }

    public final void setSelectedMode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-926884650")) {
            iSurgeon.surgeon$dispatch("-926884650", new Object[]{this, str});
        } else {
            this.selectedMode = str;
        }
    }

    public final void setSelectedPlan(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030478608")) {
            iSurgeon.surgeon$dispatch("1030478608", new Object[]{this, str});
        } else {
            this.selectedPlan = str;
        }
    }

    public final void setUt(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849620837")) {
            iSurgeon.surgeon$dispatch("849620837", new Object[]{this, jSONObject});
        } else {
            this.ut = jSONObject;
        }
    }
}
