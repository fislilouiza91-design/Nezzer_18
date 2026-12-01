package com.aliexpress.module.cart.biz.components.beans;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001$B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\u001c¨\u0006%"}, d2 = {"Lcom/aliexpress/module/cart/biz/components/beans/Action;", "Ljava/io/Serializable;", "", "text", "icon", "action", "operate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/module/cart/biz/components/beans/Action;", "toString", "", "hashCode", "()I", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "setText", "(Ljava/lang/String;)V", "getIcon", "setIcon", "getAction", "setAction", "getOperate", "setOperate", "Companion", "a", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Action implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String action;

    @Nullable
    private String icon;

    @Nullable
    private String operate;

    @Nullable
    private String text;

    /* JADX INFO: renamed from: com.aliexpress.module.cart.biz.components.beans.Action$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Action a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "714491385")) {
                return (Action) iSurgeon.surgeon$dispatch("714491385", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            Action action = new Action(null, null, null, null, 15, null);
            action.setText(jSONObject.getString("text"));
            action.setIcon(jSONObject.getString("icon"));
            action.setAction(jSONObject.getString("action"));
            action.setOperate(jSONObject.getString("operate"));
            return action;
        }
    }

    public Action() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ Action copy$default(Action action, String str, String str2, String str3, String str4, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = action.text;
        }
        if ((i12 & 2) != 0) {
            str2 = action.icon;
        }
        if ((i12 & 4) != 0) {
            str3 = action.action;
        }
        if ((i12 & 8) != 0) {
            str4 = action.operate;
        }
        return action.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2022153619") ? (String) iSurgeon.surgeon$dispatch("2022153619", new Object[]{this}) : this.text;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2061462764") ? (String) iSurgeon.surgeon$dispatch("-2061462764", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1850111851") ? (String) iSurgeon.surgeon$dispatch("-1850111851", new Object[]{this}) : this.action;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1638760938") ? (String) iSurgeon.surgeon$dispatch("-1638760938", new Object[]{this}) : this.operate;
    }

    @NotNull
    public final Action copy(@JSONField(name = "text") @Nullable String text, @JSONField(name = "icon") @Nullable String icon, @JSONField(name = "action") @Nullable String action, @JSONField(name = "operate") @Nullable String operate) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "609954381") ? (Action) iSurgeon.surgeon$dispatch("609954381", new Object[]{this, text, icon, action, operate}) : new Action(text, icon, action, operate);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190390462")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-190390462", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return i.a(this.text, action.text) && i.a(this.icon, action.icon) && i.a(this.action, action.action) && i.a(this.operate, action.operate);
    }

    @Nullable
    public final String getAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1638237309") ? (String) iSurgeon.surgeon$dispatch("-1638237309", new Object[]{this}) : this.action;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-148622650") ? (String) iSurgeon.surgeon$dispatch("-148622650", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getOperate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "52911885") ? (String) iSurgeon.surgeon$dispatch("52911885", new Object[]{this}) : this.operate;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1709300090") ? (String) iSurgeon.surgeon$dispatch("1709300090", new Object[]{this}) : this.text;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358063879")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1358063879", new Object[]{this})).intValue();
        }
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.action;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.operate;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setAction(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-640841029")) {
            iSurgeon.surgeon$dispatch("-640841029", new Object[]{this, str});
        } else {
            this.action = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605091624")) {
            iSurgeon.surgeon$dispatch("-605091624", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setOperate(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24014857")) {
            iSurgeon.surgeon$dispatch("24014857", new Object[]{this, str});
        } else {
            this.operate = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155938468")) {
            iSurgeon.surgeon$dispatch("1155938468", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495460821")) {
            return (String) iSurgeon.surgeon$dispatch("-495460821", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Action(text=");
        sb2.append(this.text);
        sb2.append(", icon=");
        sb2.append(this.icon);
        sb2.append(", action=");
        sb2.append(this.action);
        sb2.append(", operate=");
        return z0.b(sb2, this.operate, ')');
    }

    public Action(@JSONField(name = "text") @Nullable String str, @JSONField(name = "icon") @Nullable String str2, @JSONField(name = "action") @Nullable String str3, @JSONField(name = "operate") @Nullable String str4) {
        this.text = str;
        this.icon = str2;
        this.action = str3;
        this.operate = str4;
    }

    public /* synthetic */ Action(String str, String str2, String str3, String str4, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4);
    }
}
