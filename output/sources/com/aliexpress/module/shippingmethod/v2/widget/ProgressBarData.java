package com.aliexpress.module.shippingmethod.v2.widget;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/module/shippingmethod/v2/widget/ProgressBarData;", "Ljava/io/Serializable;", "leftText", "", "rightText", "progress", "", "(Ljava/lang/String;Ljava/lang/String;F)V", "getLeftText", "()Ljava/lang/String;", "getProgress", "()F", "getRightText", "component1", "component2", "component3", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hashCode", "", "toString", "module-shipping-method_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ProgressBarData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String leftText;
    private final float progress;

    @NotNull
    private final String rightText;

    public ProgressBarData(@NotNull String leftText, @NotNull String rightText, float f12) {
        i.f(leftText, "leftText");
        i.f(rightText, "rightText");
        this.leftText = leftText;
        this.rightText = rightText;
        this.progress = f12;
    }

    public static /* synthetic */ ProgressBarData copy$default(ProgressBarData progressBarData, String str, String str2, float f12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = progressBarData.leftText;
        }
        if ((i12 & 2) != 0) {
            str2 = progressBarData.rightText;
        }
        if ((i12 & 4) != 0) {
            f12 = progressBarData.progress;
        }
        return progressBarData.copy(str, str2, f12);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1670835900") ? (String) iSurgeon.surgeon$dispatch("1670835900", new Object[]{this}) : this.leftText;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1882186813") ? (String) iSurgeon.surgeon$dispatch("1882186813", new Object[]{this}) : this.rightText;
    }

    public final float component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1452834030") ? ((Float) iSurgeon.surgeon$dispatch("-1452834030", new Object[]{this})).floatValue() : this.progress;
    }

    @NotNull
    public final ProgressBarData copy(@NotNull String leftText, @NotNull String rightText, float progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2106824400")) {
            return (ProgressBarData) iSurgeon.surgeon$dispatch("-2106824400", new Object[]{this, leftText, rightText, Float.valueOf(progress)});
        }
        i.f(leftText, "leftText");
        i.f(rightText, "rightText");
        return new ProgressBarData(leftText, rightText, progress);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234899129")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("234899129", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressBarData)) {
            return false;
        }
        ProgressBarData progressBarData = (ProgressBarData) other;
        return i.a(this.leftText, progressBarData.leftText) && i.a(this.rightText, progressBarData.rightText) && Float.compare(this.progress, progressBarData.progress) == 0;
    }

    @NotNull
    public final String getLeftText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1813628008") ? (String) iSurgeon.surgeon$dispatch("-1813628008", new Object[]{this}) : this.leftText;
    }

    public final float getProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1370635007") ? ((Float) iSurgeon.surgeon$dispatch("1370635007", new Object[]{this})).floatValue() : this.progress;
    }

    @NotNull
    public final String getRightText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284026843") ? (String) iSurgeon.surgeon$dispatch("1284026843", new Object[]{this}) : this.rightText;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1736782736") ? ((Integer) iSurgeon.surgeon$dispatch("-1736782736", new Object[]{this})).intValue() : Float.floatToIntBits(this.progress) + d1.a(this.leftText.hashCode() * 31, 31, this.rightText);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196385388")) {
            return (String) iSurgeon.surgeon$dispatch("-196385388", new Object[]{this});
        }
        return "ProgressBarData(leftText=" + this.leftText + ", rightText=" + this.rightText + ", progress=" + this.progress + ')';
    }
}
