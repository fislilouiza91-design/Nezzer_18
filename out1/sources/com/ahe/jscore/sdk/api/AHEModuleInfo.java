package com.ahe.jscore.sdk.api;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.appmonitor.offline.TempEvent;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/ahe/jscore/sdk/api/AHEModuleInfo;", CodeInputView.EMPTY_TEXT, WVPluginManager.KEY_NAME, CodeInputView.EMPTY_TEXT, TempEvent.TAG_MODULE, "Lcom/ahe/jscore/sdk/module/BaseProperty;", "classInfo", "Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;", "(Ljava/lang/String;Lcom/ahe/jscore/sdk/module/BaseProperty;Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;)V", "getClassInfo", "()Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;", "getModule", "()Lcom/ahe/jscore/sdk/module/BaseProperty;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", CodeInputView.EMPTY_TEXT, "other", "hashCode", CodeInputView.EMPTY_TEXT, "toString", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AHEModuleInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final AHEModuleClassInfo classInfo;

    @NotNull
    private final BaseProperty module;

    @NotNull
    private final String name;

    public AHEModuleInfo(@NotNull String str, @NotNull BaseProperty baseProperty, @NotNull AHEModuleClassInfo aHEModuleClassInfo) {
        i.f(str, WVPluginManager.KEY_NAME);
        i.f(baseProperty, TempEvent.TAG_MODULE);
        i.f(aHEModuleClassInfo, "classInfo");
        this.name = str;
        this.module = baseProperty;
        this.classInfo = aHEModuleClassInfo;
    }

    public static /* synthetic */ AHEModuleInfo copy$default(AHEModuleInfo aHEModuleInfo, String str, BaseProperty baseProperty, AHEModuleClassInfo aHEModuleClassInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aHEModuleInfo.name;
        }
        if ((i10 & 2) != 0) {
            baseProperty = aHEModuleInfo.module;
        }
        if ((i10 & 4) != 0) {
            aHEModuleClassInfo = aHEModuleInfo.classInfo;
        }
        return aHEModuleInfo.copy(str, baseProperty, aHEModuleClassInfo);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1243654263") ? (String) iSurgeon.surgeon$dispatch("1243654263", new Object[]{this}) : this.name;
    }

    @NotNull
    public final BaseProperty component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1597287761") ? (BaseProperty) iSurgeon.surgeon$dispatch("1597287761", new Object[]{this}) : this.module;
    }

    @NotNull
    public final AHEModuleClassInfo component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-760865142") ? (AHEModuleClassInfo) iSurgeon.surgeon$dispatch("-760865142", new Object[]{this}) : this.classInfo;
    }

    @NotNull
    public final AHEModuleInfo copy(@NotNull String name, @NotNull BaseProperty module, @NotNull AHEModuleClassInfo classInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065924929")) {
            return (AHEModuleInfo) iSurgeon.surgeon$dispatch("2065924929", new Object[]{this, name, module, classInfo});
        }
        i.f(name, WVPluginManager.KEY_NAME);
        i.f(module, TempEvent.TAG_MODULE);
        i.f(classInfo, "classInfo");
        return new AHEModuleInfo(name, module, classInfo);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550868190")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1550868190", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AHEModuleInfo)) {
            return false;
        }
        AHEModuleInfo aHEModuleInfo = (AHEModuleInfo) other;
        return i.a(this.name, aHEModuleInfo.name) && i.a(this.module, aHEModuleInfo.module) && i.a(this.classInfo, aHEModuleInfo.classInfo);
    }

    @NotNull
    public final AHEModuleClassInfo getClassInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "798287376") ? (AHEModuleClassInfo) iSurgeon.surgeon$dispatch("798287376", new Object[]{this}) : this.classInfo;
    }

    @NotNull
    public final BaseProperty getModule() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "817033454") ? (BaseProperty) iSurgeon.surgeon$dispatch("817033454", new Object[]{this}) : this.module;
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "942027636") ? (String) iSurgeon.surgeon$dispatch("942027636", new Object[]{this}) : this.name;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "413257365") ? ((Integer) iSurgeon.surgeon$dispatch("413257365", new Object[]{this})).intValue() : this.classInfo.hashCode() + ((this.module.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943949839")) {
            return (String) iSurgeon.surgeon$dispatch("1943949839", new Object[]{this});
        }
        return "AHEModuleInfo(name=" + this.name + ", module=" + this.module + ", classInfo=" + this.classInfo + ')';
    }
}
