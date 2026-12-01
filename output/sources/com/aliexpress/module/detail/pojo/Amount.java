package com.aliexpress.module.detail.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/module/detail/pojo/Amount;", "", FirebaseAnalytics.Param.CURRENCY, "", "formatedAmount", "value", "", "(Ljava/lang/String;Ljava/lang/String;D)V", "getCurrency", "()Ljava/lang/String;", "getFormatedAmount", "getValue", "()D", "component1", "component2", "component3", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "", "toString", "module-detail_release"}, k = 1, mv = {1, 4, 1})
public final /* data */ class Amount {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String currency;

    @Nullable
    private final String formatedAmount;
    private final double value;

    public Amount() {
        this(null, null, 0.0d, 7, null);
    }

    public static /* synthetic */ Amount copy$default(Amount amount, String str, String str2, double d12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = amount.currency;
        }
        if ((i12 & 2) != 0) {
            str2 = amount.formatedAmount;
        }
        if ((i12 & 4) != 0) {
            d12 = amount.value;
        }
        return amount.copy(str, str2, d12);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "633312456") ? (String) iSurgeon.surgeon$dispatch("633312456", new Object[]{this}) : this.currency;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "844663369") ? (String) iSurgeon.surgeon$dispatch("844663369", new Object[]{this}) : this.formatedAmount;
    }

    public final double component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "410211204") ? ((Double) iSurgeon.surgeon$dispatch("410211204", new Object[]{this})).doubleValue() : this.value;
    }

    @NotNull
    public final Amount copy(@JSONField(name = FirebaseAnalytics.Param.CURRENCY) @Nullable String currency, @JSONField(name = "formatedAmount") @Nullable String formatedAmount, @JSONField(name = "value") double value) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "111195161") ? (Amount) iSurgeon.surgeon$dispatch("111195161", new Object[]{this, currency, formatedAmount, Double.valueOf(value)}) : new Amount(currency, formatedAmount, value);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880002003")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-880002003", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof Amount) {
                Amount amount = (Amount) other;
                if (!i.a(this.currency, amount.currency) || !i.a(this.formatedAmount, amount.formatedAmount) || Double.compare(this.value, amount.value) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String getCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-801716023") ? (String) iSurgeon.surgeon$dispatch("-801716023", new Object[]{this}) : this.currency;
    }

    @Nullable
    public final String getFormatedAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1051805370") ? (String) iSurgeon.surgeon$dispatch("-1051805370", new Object[]{this}) : this.formatedAmount;
    }

    public final double getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1055160895") ? ((Double) iSurgeon.surgeon$dispatch("1055160895", new Object[]{this})).doubleValue() : this.value;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922553372")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1922553372", new Object[]{this})).intValue();
        }
        String str = this.currency;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.formatedAmount;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        long jDoubleToLongBits = Double.doubleToLongBits(this.value);
        return ((iHashCode + iHashCode2) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398582112")) {
            return (String) iSurgeon.surgeon$dispatch("-398582112", new Object[]{this});
        }
        return "Amount(currency=" + this.currency + ", formatedAmount=" + this.formatedAmount + ", value=" + this.value + ")";
    }

    public Amount(@JSONField(name = FirebaseAnalytics.Param.CURRENCY) @Nullable String str, @JSONField(name = "formatedAmount") @Nullable String str2, @JSONField(name = "value") double d12) {
        this.currency = str;
        this.formatedAmount = str2;
        this.value = d12;
    }

    public /* synthetic */ Amount(String str, String str2, double d12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? 0.0d : d12);
    }
}
