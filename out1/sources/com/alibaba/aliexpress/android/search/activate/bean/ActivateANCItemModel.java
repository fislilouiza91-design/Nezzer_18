package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u000fR\u001a\u0010\u001b\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u001d\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001d\u0010\nR\u001a\u0010\u001e\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/bean/ActivateANCItemModel;", "Lcom/aliexpress/anc/core/container/vm/n;", "Lcom/alibaba/fastjson/JSONObject;", AHEScrollableLayout.MSG_PROPERTY_data, CodeInputView.EMPTY_TEXT, "floorName", "<init>", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;)V", CodeInputView.EMPTY_TEXT, "isSticky", "()Z", CodeInputView.EMPTY_TEXT, "getData", "()Ljava/lang/Object;", "getUiTokenId", "()Ljava/lang/String;", "Lcom/alibaba/fastjson/JSONObject;", "()Lcom/alibaba/fastjson/JSONObject;", "Ljava/lang/String;", "getFloorName", "setFloorName", "(Ljava/lang/String;)V", "floorType", "getFloorType", "setFloorType", "floorVersion", "getFloorVersion", "isFloating", "Z", "isScrollable", "isSnapShot", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivateANCItemModel extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final JSONObject data;

    @NotNull
    private String floorName;

    @NotNull
    private String floorType;

    @NotNull
    private final String floorVersion;
    private final boolean isFloating;
    private final boolean isScrollable;
    private final boolean isSnapShot;

    public ActivateANCItemModel(@NotNull JSONObject jSONObject, @NotNull String str) {
        i.f(jSONObject, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(str, "floorName");
        this.data = jSONObject;
        this.floorName = str;
        this.floorType = AHEJSConstants.MODULE_AHE;
        this.floorVersion = CodeInputView.EMPTY_TEXT;
    }

    @NotNull
    public JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1229149318") ? (JSONObject) iSurgeon.surgeon$dispatch("1229149318", new Object[]{this}) : this.data;
    }

    @NotNull
    public String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1689404573") ? (String) iSurgeon.surgeon$dispatch("1689404573", new Object[]{this}) : this.floorName;
    }

    @NotNull
    public String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-722261044") ? (String) iSurgeon.surgeon$dispatch("-722261044", new Object[]{this}) : this.floorType;
    }

    @NotNull
    public String getFloorVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "640187772") ? (String) iSurgeon.surgeon$dispatch("640187772", new Object[]{this}) : this.floorVersion;
    }

    @NotNull
    public String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-967828186") ? (String) iSurgeon.surgeon$dispatch("-967828186", new Object[]{this}) : getFloorName();
    }

    public boolean isFloating() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2008248952") ? ((Boolean) iSurgeon.surgeon$dispatch("2008248952", new Object[]{this})).booleanValue() : this.isFloating;
    }

    public boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "735780855") ? ((Boolean) iSurgeon.surgeon$dispatch("735780855", new Object[]{this})).booleanValue() : this.isScrollable;
    }

    public boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "386431962") ? ((Boolean) iSurgeon.surgeon$dispatch("386431962", new Object[]{this})).booleanValue() : this.isSnapShot;
    }

    public boolean isSticky() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681475317")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1681475317", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void setFloorName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133270663")) {
            iSurgeon.surgeon$dispatch("-1133270663", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorName = str;
        }
    }

    public void setFloorType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414506538")) {
            iSurgeon.surgeon$dispatch("1414506538", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorType = str;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getData, reason: collision with other method in class */
    public Object m104getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-534933876") ? iSurgeon.surgeon$dispatch("-534933876", new Object[]{this}) : getData();
    }
}
