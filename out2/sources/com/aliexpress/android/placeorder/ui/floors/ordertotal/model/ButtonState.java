package com.aliexpress.android.placeorder.ui.floors.ordertotal.model;

import androidx.credentials.d1;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/ordertotal/model/ButtonState;", InitSecurityBridge.BLANK_STRING, "buttonText", InitSecurityBridge.BLANK_STRING, "payAvailable", InitSecurityBridge.BLANK_STRING, "payButtonColor", "loading", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "getButtonText", "()Ljava/lang/String;", "getLoading", "()Z", "getPayAvailable", "getPayButtonColor", "component1", "component2", "component3", "component4", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ButtonState {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String buttonText;
    private final boolean loading;
    private final boolean payAvailable;

    @NotNull
    private final String payButtonColor;

    public ButtonState(@NotNull String str, boolean z, @NotNull String str2, boolean z2) {
        i.f(str, "buttonText");
        i.f(str2, "payButtonColor");
        this.buttonText = str;
        this.payAvailable = z;
        this.payButtonColor = str2;
        this.loading = z2;
    }

    public static /* synthetic */ ButtonState copy$default(ButtonState buttonState, String str, boolean z, String str2, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = buttonState.buttonText;
        }
        if ((i & 2) != 0) {
            z = buttonState.payAvailable;
        }
        if ((i & 4) != 0) {
            str2 = buttonState.payButtonColor;
        }
        if ((i & 8) != 0) {
            z2 = buttonState.loading;
        }
        return buttonState.copy(str, z, str2, z2);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1682182040") ? (String) iSurgeon.surgeon$dispatch("1682182040", new Object[]{this}) : this.buttonText;
    }

    public final boolean component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1826084245") ? ((Boolean) iSurgeon.surgeon$dispatch("-1826084245", new Object[]{this})).booleanValue() : this.payAvailable;
    }

    @NotNull
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2104883866") ? (String) iSurgeon.surgeon$dispatch("2104883866", new Object[]{this}) : this.payButtonColor;
    }

    public final boolean component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1826024663") ? ((Boolean) iSurgeon.surgeon$dispatch("-1826024663", new Object[]{this})).booleanValue() : this.loading;
    }

    @NotNull
    public final ButtonState copy(@NotNull String buttonText, boolean payAvailable, @NotNull String payButtonColor, boolean loading) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406961848")) {
            return (ButtonState) iSurgeon.surgeon$dispatch("1406961848", new Object[]{this, buttonText, Boolean.valueOf(payAvailable), payButtonColor, Boolean.valueOf(loading)});
        }
        i.f(buttonText, "buttonText");
        i.f(payButtonColor, "payButtonColor");
        return new ButtonState(buttonText, payAvailable, payButtonColor, loading);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113652573")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("113652573", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonState)) {
            return false;
        }
        ButtonState buttonState = (ButtonState) other;
        return i.a(this.buttonText, buttonState.buttonText) && this.payAvailable == buttonState.payAvailable && i.a(this.payButtonColor, buttonState.payButtonColor) && this.loading == buttonState.loading;
    }

    @NotNull
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "705755431") ? (String) iSurgeon.surgeon$dispatch("705755431", new Object[]{this}) : this.buttonText;
    }

    public final boolean getLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "873895578") ? ((Boolean) iSurgeon.surgeon$dispatch("873895578", new Object[]{this})).booleanValue() : this.loading;
    }

    public final boolean getPayAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-770939621") ? ((Boolean) iSurgeon.surgeon$dispatch("-770939621", new Object[]{this})).booleanValue() : this.payAvailable;
    }

    @NotNull
    public final String getPayButtonColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1767892913") ? (String) iSurgeon.surgeon$dispatch("1767892913", new Object[]{this}) : this.payButtonColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974042348")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1974042348", new Object[]{this})).intValue();
        }
        int iHashCode = this.buttonText.hashCode() * 31;
        boolean z = this.payAvailable;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int iA = d1.a((iHashCode + r3) * 31, 31, this.payButtonColor);
        boolean z2 = this.loading;
        return iA + (z2 ? 1 : z2);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339938672")) {
            return (String) iSurgeon.surgeon$dispatch("339938672", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ButtonState(buttonText=");
        sb.append(this.buttonText);
        sb.append(", payAvailable=");
        sb.append(this.payAvailable);
        sb.append(", payButtonColor=");
        sb.append(this.payButtonColor);
        sb.append(", loading=");
        return c.c(sb, this.loading, ')');
    }

    public /* synthetic */ ButtonState(String str, boolean z, String str2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, (i & 8) != 0 ? false : z2);
    }
}
