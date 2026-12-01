package com.ahe.jscore.sdk.api;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.ahe.jscore.sdk.module.Destroyable;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\nR \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/ahe/jscore/sdk/api/AHEModuleEntry;", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;", "allModuleClassInfo", "<init>", "(Ljava/util/Map;)V", "Lcom/ahe/jscore/sdk/api/AHEModuleInfo;", "getAllAHEModules", "()Ljava/util/Map;", WVPluginManager.KEY_NAME, "findModule", "(Ljava/lang/String;)Lcom/ahe/jscore/sdk/api/AHEModuleInfo;", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "context", "Lkotlin/l;", "release", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;)V", "aheModuleClassInfo", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "createAHEModule", "(Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;)Lcom/ahe/jscore/sdk/module/BaseProperty;", "onDestroy", "Ljava/util/Map;", "getAllModuleClassInfo", CodeInputView.EMPTY_TEXT, "aheModules", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEModuleEntry {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final Map<String, AHEModuleInfo> aheModules;

    @NotNull
    private final Map<String, AHEModuleClassInfo> allModuleClassInfo;

    public AHEModuleEntry(@NotNull Map<String, AHEModuleClassInfo> map) {
        i.f(map, "allModuleClassInfo");
        this.allModuleClassInfo = map;
        this.aheModules = new LinkedHashMap();
    }

    @Nullable
    public final BaseProperty createAHEModule(@NotNull AHEModuleClassInfo aheModuleClassInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189509065")) {
            return (BaseProperty) iSurgeon.surgeon$dispatch("-1189509065", new Object[]{this, aheModuleClassInfo});
        }
        i.f(aheModuleClassInfo, "aheModuleClassInfo");
        try {
            AHEModuleInfo aHEModuleInfo = this.aheModules.get(aheModuleClassInfo.getName());
            BaseProperty module = aHEModuleInfo == null ? null : aHEModuleInfo.getModule();
            if (module != null) {
                return module;
            }
            BaseProperty basePropertyNewInstance = aheModuleClassInfo.getClazz().newInstance();
            Map<String, AHEModuleInfo> map = this.aheModules;
            String name = aheModuleClassInfo.getName();
            String name2 = aheModuleClassInfo.getName();
            i.e(basePropertyNewInstance, "property");
            map.put(name, new AHEModuleInfo(name2, basePropertyNewInstance, aheModuleClassInfo));
            return basePropertyNewInstance;
        } catch (Exception unused) {
            DebugUtil.isDebuggable();
            return null;
        }
    }

    @Nullable
    public final AHEModuleInfo findModule(@Nullable String name) {
        AHEModuleClassInfo aHEModuleClassInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-216174225")) {
            return (AHEModuleInfo) iSurgeon.surgeon$dispatch("-216174225", new Object[]{this, name});
        }
        if (name == null || (aHEModuleClassInfo = this.allModuleClassInfo.get(name)) == null) {
            return null;
        }
        AHEModuleInfo aHEModuleInfo = this.aheModules.get(name);
        if (aHEModuleInfo != null) {
            return aHEModuleInfo;
        }
        createAHEModule(aHEModuleClassInfo);
        return this.aheModules.get(aHEModuleClassInfo.getName());
    }

    @NotNull
    public final Map<String, AHEModuleInfo> getAllAHEModules() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1578104948") ? (Map) iSurgeon.surgeon$dispatch("-1578104948", new Object[]{this}) : this.aheModules;
    }

    @NotNull
    public final Map<String, AHEModuleClassInfo> getAllModuleClassInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "269990341") ? (Map) iSurgeon.surgeon$dispatch("269990341", new Object[]{this}) : this.allModuleClassInfo;
    }

    public final void onDestroy(@NotNull AHEJSContext context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "162383512")) {
            iSurgeon.surgeon$dispatch("162383512", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        Iterator<Map.Entry<String, AHEModuleInfo>> it = this.aheModules.entrySet().iterator();
        while (it.hasNext()) {
            AHEModuleInfo value = it.next().getValue();
            if (value.getModule() instanceof Destroyable) {
                ((Destroyable) value.getModule()).onContextDestroy(context);
            }
        }
        this.aheModules.clear();
    }

    public final void release(@NotNull AHEJSContext context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115097340")) {
            iSurgeon.surgeon$dispatch("-115097340", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        for (Map.Entry<String, AHEModuleInfo> entry : this.aheModules.entrySet()) {
            if (entry.getValue().getModule() instanceof Destroyable) {
                Object module = entry.getValue().getModule();
                Destroyable destroyable = module instanceof Destroyable ? (Destroyable) module : null;
                if (destroyable != null) {
                    destroyable.onContextDestroy(context);
                }
            }
        }
    }
}
