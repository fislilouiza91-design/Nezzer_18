package com.ahe.jscore.sdk.api;

import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.recyclerview.widget.c;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/ahe/jscore/sdk/api/AHEApiInfo;", CodeInputView.EMPTY_TEXT, WVPluginManager.KEY_NAME, CodeInputView.EMPTY_TEXT, WVPluginManager.KEY_METHOD, "Ljava/lang/reflect/Method;", "mainThread", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;Ljava/lang/reflect/Method;Z)V", "getMainThread", "()Z", "getMethod", "()Ljava/lang/reflect/Method;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", CodeInputView.EMPTY_TEXT, "toString", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AHEApiInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final boolean mainThread;

    @NotNull
    private final Method method;

    @NotNull
    private final String name;

    public AHEApiInfo(@NotNull String str, @NotNull Method method, boolean z10) {
        i.f(str, WVPluginManager.KEY_NAME);
        i.f(method, WVPluginManager.KEY_METHOD);
        this.name = str;
        this.method = method;
        this.mainThread = z10;
    }

    public static /* synthetic */ AHEApiInfo copy$default(AHEApiInfo aHEApiInfo, String str, Method method, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aHEApiInfo.name;
        }
        if ((i10 & 2) != 0) {
            method = aHEApiInfo.method;
        }
        if ((i10 & 4) != 0) {
            z10 = aHEApiInfo.mainThread;
        }
        return aHEApiInfo.copy(str, method, z10);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-832344341") ? (String) iSurgeon.surgeon$dispatch("-832344341", new Object[]{this}) : this.name;
    }

    @NotNull
    public final Method component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1706315190") ? (Method) iSurgeon.surgeon$dispatch("-1706315190", new Object[]{this}) : this.method;
    }

    public final boolean component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1837710569") ? ((Boolean) iSurgeon.surgeon$dispatch("-1837710569", new Object[]{this})).booleanValue() : this.mainThread;
    }

    @NotNull
    public final AHEApiInfo copy(@NotNull String name, @NotNull Method method, boolean mainThread) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766580963")) {
            return (AHEApiInfo) iSurgeon.surgeon$dispatch("1766580963", new Object[]{this, name, method, Boolean.valueOf(mainThread)});
        }
        i.f(name, WVPluginManager.KEY_NAME);
        i.f(method, WVPluginManager.KEY_METHOD);
        return new AHEApiInfo(name, method, mainThread);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126110954")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("126110954", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AHEApiInfo)) {
            return false;
        }
        AHEApiInfo aHEApiInfo = (AHEApiInfo) other;
        return i.a(this.name, aHEApiInfo.name) && i.a(this.method, aHEApiInfo.method) && this.mainThread == aHEApiInfo.mainThread;
    }

    public final boolean getMainThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2079043316") ? ((Boolean) iSurgeon.surgeon$dispatch("-2079043316", new Object[]{this})).booleanValue() : this.mainThread;
    }

    @NotNull
    public final Method getMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1212403148") ? (Method) iSurgeon.surgeon$dispatch("-1212403148", new Object[]{this}) : this.method;
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-482729600") ? (String) iSurgeon.surgeon$dispatch("-482729600", new Object[]{this}) : this.name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59462817")) {
            return ((Integer) iSurgeon.surgeon$dispatch("59462817", new Object[]{this})).intValue();
        }
        int iHashCode = (this.method.hashCode() + (this.name.hashCode() * 31)) * 31;
        boolean z10 = this.mainThread;
        return iHashCode + (z10 ? 1 : z10);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726148483")) {
            return (String) iSurgeon.surgeon$dispatch("726148483", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AHEApiInfo(name=");
        sb2.append(this.name);
        sb2.append(", method=");
        sb2.append(this.method);
        sb2.append(", mainThread=");
        return c.c(sb2, this.mainThread, ')');
    }
}
