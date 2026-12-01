package com.aliexpress.module.myorder.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000eJJ\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006%"}, d2 = {"Lcom/aliexpress/module/myorder/pojo/ValueOptionItem;", "Ljava/io/Serializable;", "labelValueId", "", "labelValueName", "displayOption", FirebaseAnalytics.Param.SCORE, "isSelected", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDisplayOption", "()Ljava/lang/String;", "setDisplayOption", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getLabelValueId", "setLabelValueId", "getLabelValueName", "setLabelValueName", "getScore", "setScore", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/aliexpress/module/myorder/pojo/ValueOptionItem;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hashCode", "", "toString", "module-myorder_release"}, k = 1, mv = {1, 4, 1})
public final /* data */ class ValueOptionItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String displayOption;

    @Nullable
    private Boolean isSelected;

    @Nullable
    private String labelValueId;

    @Nullable
    private String labelValueName;

    @Nullable
    private String score;

    public ValueOptionItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool) {
        this.labelValueId = str;
        this.labelValueName = str2;
        this.displayOption = str3;
        this.score = str4;
        this.isSelected = bool;
    }

    public static /* synthetic */ ValueOptionItem copy$default(ValueOptionItem valueOptionItem, String str, String str2, String str3, String str4, Boolean bool, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = valueOptionItem.labelValueId;
        }
        if ((i12 & 2) != 0) {
            str2 = valueOptionItem.labelValueName;
        }
        if ((i12 & 4) != 0) {
            str3 = valueOptionItem.displayOption;
        }
        if ((i12 & 8) != 0) {
            str4 = valueOptionItem.score;
        }
        if ((i12 & 16) != 0) {
            bool = valueOptionItem.isSelected;
        }
        Boolean bool2 = bool;
        String str5 = str3;
        return valueOptionItem.copy(str, str2, str5, str4, bool2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1434829506") ? (String) iSurgeon.surgeon$dispatch("-1434829506", new Object[]{this}) : this.labelValueId;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1223478593") ? (String) iSurgeon.surgeon$dispatch("-1223478593", new Object[]{this}) : this.labelValueName;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1012127680") ? (String) iSurgeon.surgeon$dispatch("-1012127680", new Object[]{this}) : this.displayOption;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-800776767") ? (String) iSurgeon.surgeon$dispatch("-800776767", new Object[]{this}) : this.score;
    }

    @Nullable
    public final Boolean component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-881277157") ? (Boolean) iSurgeon.surgeon$dispatch("-881277157", new Object[]{this}) : this.isSelected;
    }

    @NotNull
    public final ValueOptionItem copy(@Nullable String labelValueId, @Nullable String labelValueName, @Nullable String displayOption, @Nullable String score, @Nullable Boolean isSelected) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097976494") ? (ValueOptionItem) iSurgeon.surgeon$dispatch("-2097976494", new Object[]{this, labelValueId, labelValueName, displayOption, score, isSelected}) : new ValueOptionItem(labelValueId, labelValueName, displayOption, score, isSelected);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813600119")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1813600119", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof ValueOptionItem) {
                ValueOptionItem valueOptionItem = (ValueOptionItem) other;
                if (!i.a(this.labelValueId, valueOptionItem.labelValueId) || !i.a(this.labelValueName, valueOptionItem.labelValueName) || !i.a(this.displayOption, valueOptionItem.displayOption) || !i.a(this.score, valueOptionItem.score) || !i.a(this.isSelected, valueOptionItem.isSelected)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String getDisplayOption() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-195195189") ? (String) iSurgeon.surgeon$dispatch("-195195189", new Object[]{this}) : this.displayOption;
    }

    @Nullable
    public final String getLabelValueId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1748730586") ? (String) iSurgeon.surgeon$dispatch("1748730586", new Object[]{this}) : this.labelValueId;
    }

    @Nullable
    public final String getLabelValueName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1268763466") ? (String) iSurgeon.surgeon$dispatch("1268763466", new Object[]{this}) : this.labelValueName;
    }

    @Nullable
    public final String getScore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "239953670") ? (String) iSurgeon.surgeon$dispatch("239953670", new Object[]{this}) : this.score;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499915986")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1499915986", new Object[]{this})).intValue();
        }
        String str = this.labelValueId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.labelValueName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.displayOption;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.score;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Boolean bool = this.isSelected;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1027508782") ? (Boolean) iSurgeon.surgeon$dispatch("1027508782", new Object[]{this}) : this.isSelected;
    }

    public final void setDisplayOption(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670220043")) {
            iSurgeon.surgeon$dispatch("670220043", new Object[]{this, str});
        } else {
            this.displayOption = str;
        }
    }

    public final void setLabelValueId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1226045628")) {
            iSurgeon.surgeon$dispatch("-1226045628", new Object[]{this, str});
        } else {
            this.labelValueId = str;
        }
    }

    public final void setLabelValueName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559855060")) {
            iSurgeon.surgeon$dispatch("1559855060", new Object[]{this, str});
        } else {
            this.labelValueName = str;
        }
    }

    public final void setScore(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339996720")) {
            iSurgeon.surgeon$dispatch("1339996720", new Object[]{this, str});
        } else {
            this.score = str;
        }
    }

    public final void setSelected(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696081942")) {
            iSurgeon.surgeon$dispatch("1696081942", new Object[]{this, bool});
        } else {
            this.isSelected = bool;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498705046")) {
            return (String) iSurgeon.surgeon$dispatch("1498705046", new Object[]{this});
        }
        return "ValueOptionItem(labelValueId=" + this.labelValueId + ", labelValueName=" + this.labelValueName + ", displayOption=" + this.displayOption + ", score=" + this.score + ", isSelected=" + this.isSelected + ")";
    }

    public /* synthetic */ ValueOptionItem(String str, String str2, String str3, String str4, Boolean bool, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i12 & 16) != 0 ? Boolean.FALSE : bool);
    }
}
