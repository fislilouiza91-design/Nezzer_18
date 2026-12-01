package com.aliexpress.android.aeaicart.types.summary;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.Checkbox;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001$B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010 ¨\u0006%"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/summary/SummarySelectAll;", "Ljava/io/Serializable;", "Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;", "checkbox", InitSecurityBridge.BLANK_STRING, "title", "operationType", "<init>", "(Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/android/aeaicart/types/summary/SummarySelectAll;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;", "getCheckbox", "setCheckbox", "(Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;)V", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getOperationType", "setOperationType", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SummarySelectAll implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private Checkbox checkbox;

    @Nullable
    private String operationType;

    @Nullable
    private String title;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.summary.SummarySelectAll$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final SummarySelectAll a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1713810577")) {
                return (SummarySelectAll) iSurgeon.surgeon$dispatch("-1713810577", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            SummarySelectAll summarySelectAll = new SummarySelectAll(null, null, null, 7, null);
            if (jSONObject.containsKey("checkbox")) {
                summarySelectAll.setCheckbox(Checkbox.INSTANCE.a(jSONObject.getJSONObject("checkbox")));
            }
            summarySelectAll.setTitle(jSONObject.getString("title"));
            return summarySelectAll;
        }
    }

    public SummarySelectAll() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SummarySelectAll copy$default(SummarySelectAll summarySelectAll, Checkbox checkbox, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            checkbox = summarySelectAll.checkbox;
        }
        if ((i & 2) != 0) {
            str = summarySelectAll.title;
        }
        if ((i & 4) != 0) {
            str2 = summarySelectAll.operationType;
        }
        return summarySelectAll.copy(checkbox, str, str2);
    }

    @Nullable
    public final Checkbox component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1092179572") ? (Checkbox) iSurgeon.surgeon$dispatch("-1092179572", new Object[]{this}) : this.checkbox;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1318789823") ? (String) iSurgeon.surgeon$dispatch("-1318789823", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1107438910") ? (String) iSurgeon.surgeon$dispatch("-1107438910", new Object[]{this}) : this.operationType;
    }

    @NotNull
    public final SummarySelectAll copy(@JSONField(name = "checkbox") @Nullable Checkbox checkbox, @JSONField(name = "title") @Nullable String title, @JSONField(name = "operationType") @Nullable String operationType) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1765917334") ? (SummarySelectAll) iSurgeon.surgeon$dispatch("-1765917334", new Object[]{this, checkbox, title, operationType}) : new SummarySelectAll(checkbox, title, operationType);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757514805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1757514805", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummarySelectAll)) {
            return false;
        }
        SummarySelectAll summarySelectAll = (SummarySelectAll) other;
        return i.a(this.checkbox, summarySelectAll.checkbox) && i.a(this.title, summarySelectAll.title) && i.a(this.operationType, summarySelectAll.operationType);
    }

    @Nullable
    public final Checkbox getCheckbox() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "612536271") ? (Checkbox) iSurgeon.surgeon$dispatch("612536271", new Object[]{this}) : this.checkbox;
    }

    @Nullable
    public final String getOperationType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-616476617") ? (String) iSurgeon.surgeon$dispatch("-616476617", new Object[]{this}) : this.operationType;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1589317326") ? (String) iSurgeon.surgeon$dispatch("1589317326", new Object[]{this}) : this.title;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32601620")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-32601620", new Object[]{this})).intValue();
        }
        Checkbox checkbox = this.checkbox;
        int iHashCode = (checkbox == null ? 0 : checkbox.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.operationType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCheckbox(@Nullable Checkbox checkbox) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898499975")) {
            iSurgeon.surgeon$dispatch("898499975", new Object[]{this, checkbox});
        } else {
            this.checkbox = checkbox;
        }
    }

    public final void setOperationType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495397663")) {
            iSurgeon.surgeon$dispatch("495397663", new Object[]{this, str});
        } else {
            this.operationType = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220597096")) {
            iSurgeon.surgeon$dispatch("220597096", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239939688")) {
            return (String) iSurgeon.surgeon$dispatch("-239939688", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SummarySelectAll(checkbox=");
        sb.append(this.checkbox);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", operationType=");
        return z0.b(sb, this.operationType, ')');
    }

    public SummarySelectAll(@JSONField(name = "checkbox") @Nullable Checkbox checkbox, @JSONField(name = "title") @Nullable String str, @JSONField(name = "operationType") @Nullable String str2) {
        this.checkbox = checkbox;
        this.title = str;
        this.operationType = str2;
    }

    public /* synthetic */ SummarySelectAll(Checkbox checkbox, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : checkbox, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }
}
