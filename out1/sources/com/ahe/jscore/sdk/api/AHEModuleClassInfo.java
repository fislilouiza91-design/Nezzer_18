package com.ahe.jscore.sdk.api;

import android.taobao.windvane.extra.uc.m;
import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.credentials.d1;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;", CodeInputView.EMPTY_TEXT, "moduleType", "Lcom/ahe/jscore/sdk/api/ModuleType;", "clazz", "Ljava/lang/Class;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", WVPluginManager.KEY_NAME, CodeInputView.EMPTY_TEXT, Log.FIELD_NAME_PRIORITY, CodeInputView.EMPTY_TEXT, "methods", CodeInputView.EMPTY_TEXT, "Lcom/ahe/jscore/sdk/api/AHEApiInfo;", "(Lcom/ahe/jscore/sdk/api/ModuleType;Ljava/lang/Class;Ljava/lang/String;ILjava/util/Map;)V", "getClazz", "()Ljava/lang/Class;", "getMethods", "()Ljava/util/Map;", "getModuleType", "()Lcom/ahe/jscore/sdk/api/ModuleType;", "getName", "()Ljava/lang/String;", "getPriority", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", CodeInputView.EMPTY_TEXT, "other", "hashCode", "toString", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AHEModuleClassInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final Class<? extends BaseProperty> clazz;

    @NotNull
    private final Map<String, AHEApiInfo> methods;

    @NotNull
    private final ModuleType moduleType;

    @NotNull
    private final String name;
    private final int priority;

    public AHEModuleClassInfo(@NotNull ModuleType moduleType, @NotNull Class<? extends BaseProperty> cls, @NotNull String str, int i10, @NotNull Map<String, AHEApiInfo> map) {
        i.f(moduleType, "moduleType");
        i.f(cls, "clazz");
        i.f(str, WVPluginManager.KEY_NAME);
        i.f(map, "methods");
        this.moduleType = moduleType;
        this.clazz = cls;
        this.name = str;
        this.priority = i10;
        this.methods = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AHEModuleClassInfo copy$default(AHEModuleClassInfo aHEModuleClassInfo, ModuleType moduleType, Class cls, String str, int i10, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            moduleType = aHEModuleClassInfo.moduleType;
        }
        if ((i11 & 2) != 0) {
            cls = aHEModuleClassInfo.clazz;
        }
        if ((i11 & 4) != 0) {
            str = aHEModuleClassInfo.name;
        }
        if ((i11 & 8) != 0) {
            i10 = aHEModuleClassInfo.priority;
        }
        if ((i11 & 16) != 0) {
            map = aHEModuleClassInfo.methods;
        }
        Map map2 = map;
        String str2 = str;
        return aHEModuleClassInfo.copy(moduleType, cls, str2, i10, map2);
    }

    @NotNull
    public final ModuleType component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-472735748") ? (ModuleType) iSurgeon.surgeon$dispatch("-472735748", new Object[]{this}) : this.moduleType;
    }

    @NotNull
    public final Class<? extends BaseProperty> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-420197169") ? (Class) iSurgeon.surgeon$dispatch("-420197169", new Object[]{this}) : this.clazz;
    }

    @NotNull
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1629729343") ? (String) iSurgeon.surgeon$dispatch("1629729343", new Object[]{this}) : this.name;
    }

    public final int component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1165502675") ? ((Integer) iSurgeon.surgeon$dispatch("1165502675", new Object[]{this})).intValue() : this.priority;
    }

    @NotNull
    public final Map<String, AHEApiInfo> component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1985156404") ? (Map) iSurgeon.surgeon$dispatch("1985156404", new Object[]{this}) : this.methods;
    }

    @NotNull
    public final AHEModuleClassInfo copy(@NotNull ModuleType moduleType, @NotNull Class<? extends BaseProperty> clazz, @NotNull String name, int priority, @NotNull Map<String, AHEApiInfo> methods) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118787013")) {
            return (AHEModuleClassInfo) iSurgeon.surgeon$dispatch("2118787013", new Object[]{this, moduleType, clazz, name, Integer.valueOf(priority), methods});
        }
        i.f(moduleType, "moduleType");
        i.f(clazz, "clazz");
        i.f(name, WVPluginManager.KEY_NAME);
        i.f(methods, "methods");
        return new AHEModuleClassInfo(moduleType, clazz, name, priority, methods);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512888872")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1512888872", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AHEModuleClassInfo)) {
            return false;
        }
        AHEModuleClassInfo aHEModuleClassInfo = (AHEModuleClassInfo) other;
        return this.moduleType == aHEModuleClassInfo.moduleType && i.a(this.clazz, aHEModuleClassInfo.clazz) && i.a(this.name, aHEModuleClassInfo.name) && this.priority == aHEModuleClassInfo.priority && i.a(this.methods, aHEModuleClassInfo.methods);
    }

    @NotNull
    public final Class<? extends BaseProperty> getClazz() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2142014050") ? (Class) iSurgeon.surgeon$dispatch("2142014050", new Object[]{this}) : this.clazz;
    }

    @NotNull
    public final Map<String, AHEApiInfo> getMethods() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2122093296") ? (Map) iSurgeon.surgeon$dispatch("-2122093296", new Object[]{this}) : this.methods;
    }

    @NotNull
    public final ModuleType getModuleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427241328") ? (ModuleType) iSurgeon.surgeon$dispatch("-1427241328", new Object[]{this}) : this.moduleType;
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2121729426") ? (String) iSurgeon.surgeon$dispatch("-2121729426", new Object[]{this}) : this.name;
    }

    public final int getPriority() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "66795180") ? ((Integer) iSurgeon.surgeon$dispatch("66795180", new Object[]{this})).intValue() : this.priority;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2136328591") ? ((Integer) iSurgeon.surgeon$dispatch("2136328591", new Object[]{this})).intValue() : this.methods.hashCode() + ((d1.a((this.clazz.hashCode() + (this.moduleType.hashCode() * 31)) * 31, 31, this.name) + this.priority) * 31);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456761429")) {
            return (String) iSurgeon.surgeon$dispatch("1456761429", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AHEModuleClassInfo(moduleType=");
        sb2.append(this.moduleType);
        sb2.append(", clazz=");
        sb2.append(this.clazz);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", priority=");
        sb2.append(this.priority);
        sb2.append(", methods=");
        return m.b(sb2, this.methods, ')');
    }
}
