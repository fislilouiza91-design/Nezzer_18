package com.aliexpress.anc.adapter.base;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/anc/adapter/base/DivideInfo;", "Ljava/io/Serializable;", "()V", "bgColor", InitSecurityBridge.BLANK_STRING, "getBgColor", "()Ljava/lang/String;", "setBgColor", "(Ljava/lang/String;)V", "height", InitSecurityBridge.BLANK_STRING, "getHeight", "()F", "setHeight", "(F)V", "leftPadding", "getLeftPadding", "setLeftPadding", "rightPadding", "getRightPadding", "setRightPadding", "toString", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DivideInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String bgColor = InitSecurityBridge.BLANK_STRING;
    private float height;
    private float leftPadding;
    private float rightPadding;

    @NotNull
    public final String getBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1377007038") ? (String) iSurgeon.surgeon$dispatch("-1377007038", new Object[]{this}) : this.bgColor;
    }

    public final float getHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1859622519") ? ((Float) iSurgeon.surgeon$dispatch("1859622519", new Object[]{this})).floatValue() : this.height;
    }

    public final float getLeftPadding() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-446914782") ? ((Float) iSurgeon.surgeon$dispatch("-446914782", new Object[]{this})).floatValue() : this.leftPadding;
    }

    public final float getRightPadding() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-453681207") ? ((Float) iSurgeon.surgeon$dispatch("-453681207", new Object[]{this})).floatValue() : this.rightPadding;
    }

    public final void setBgColor(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353798796")) {
            iSurgeon.surgeon$dispatch("-1353798796", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.bgColor = str;
        }
    }

    public final void setHeight(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707085787")) {
            iSurgeon.surgeon$dispatch("-1707085787", new Object[]{this, Float.valueOf(f)});
        } else {
            this.height = f;
        }
    }

    public final void setLeftPadding(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49395646")) {
            iSurgeon.surgeon$dispatch("-49395646", new Object[]{this, Float.valueOf(f)});
        } else {
            this.leftPadding = f;
        }
    }

    public final void setRightPadding(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572050963")) {
            iSurgeon.surgeon$dispatch("1572050963", new Object[]{this, Float.valueOf(f)});
        } else {
            this.rightPadding = f;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "438401158")) {
            return (String) iSurgeon.surgeon$dispatch("438401158", new Object[]{this});
        }
        return "bgColor = " + this.bgColor + ", height = " + this.height + ", leftPadding = " + this.leftPadding + ", rightPadding = " + this.rightPadding;
    }
}
