package com.aliexpress.adc.cache.upr.pojo;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0017J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0019J\u0006\u0010\u001a\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/PageConfigResult;", InitSecurityBridge.BLANK_STRING, "()V", "fullJsModules", InitSecurityBridge.BLANK_STRING, "getFullJsModules", "()Z", "setFullJsModules", "(Z)V", "jsContent", InitSecurityBridge.BLANK_STRING, "getJsContent", "()Ljava/lang/String;", "setJsContent", "(Ljava/lang/String;)V", "modules", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/adc/cache/upr/pojo/PageConfigResult$ModuleConfigResult;", "getModules", "()Ljava/util/List;", "setModules", "(Ljava/util/List;)V", "getDefineJsModulesMap", InitSecurityBridge.BLANK_STRING, "getModuleUrlPaths", InitSecurityBridge.BLANK_STRING, "isValid", "ModuleConfigResult", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageConfigResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageConfigResult.kt\ncom/aliexpress/adc/cache/upr/pojo/PageConfigResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1855#2,2:39\n1855#2,2:41\n*S KotlinDebug\n*F\n+ 1 PageConfigResult.kt\ncom/aliexpress/adc/cache/upr/pojo/PageConfigResult\n*L\n20#1:39,2\n32#1:41,2\n*E\n"})
public final class PageConfigResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean fullJsModules = true;

    @NotNull
    private List<ModuleConfigResult> modules = new ArrayList();

    @NotNull
    private String jsContent = InitSecurityBridge.BLANK_STRING;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/PageConfigResult$ModuleConfigResult;", InitSecurityBridge.BLANK_STRING, "name", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "modulePath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModulePath", "()Ljava/lang/String;", "getName", "getUrl", "component1", "component2", "component3", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ModuleConfigResult {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String modulePath;

        @NotNull
        private final String name;

        @NotNull
        private final String url;

        public ModuleConfigResult(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            i.f(str, "name");
            i.f(str2, DialogData.ActionBtn.ACTION_URL);
            i.f(str3, "modulePath");
            this.name = str;
            this.url = str2;
            this.modulePath = str3;
        }

        public static /* synthetic */ ModuleConfigResult copy$default(ModuleConfigResult moduleConfigResult, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = moduleConfigResult.name;
            }
            if ((i & 2) != 0) {
                str2 = moduleConfigResult.url;
            }
            if ((i & 4) != 0) {
                str3 = moduleConfigResult.modulePath;
            }
            return moduleConfigResult.copy(str, str2, str3);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-725947929") ? (String) iSurgeon.surgeon$dispatch("-725947929", new Object[]{this}) : this.name;
        }

        @NotNull
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-514597016") ? (String) iSurgeon.surgeon$dispatch("-514597016", new Object[]{this}) : this.url;
        }

        @NotNull
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-303246103") ? (String) iSurgeon.surgeon$dispatch("-303246103", new Object[]{this}) : this.modulePath;
        }

        @NotNull
        public final ModuleConfigResult copy(@NotNull String name, @NotNull String url, @NotNull String modulePath) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "188450158")) {
                return (ModuleConfigResult) iSurgeon.surgeon$dispatch("188450158", new Object[]{this, name, url, modulePath});
            }
            i.f(name, "name");
            i.f(url, DialogData.ActionBtn.ACTION_URL);
            i.f(modulePath, "modulePath");
            return new ModuleConfigResult(name, url, modulePath);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1638601582")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1638601582", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModuleConfigResult)) {
                return false;
            }
            ModuleConfigResult moduleConfigResult = (ModuleConfigResult) other;
            return i.a(this.name, moduleConfigResult.name) && i.a(this.url, moduleConfigResult.url) && i.a(this.modulePath, moduleConfigResult.modulePath);
        }

        @NotNull
        public final String getModulePath() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2020168534") ? (String) iSurgeon.surgeon$dispatch("-2020168534", new Object[]{this}) : this.modulePath;
        }

        @NotNull
        public final String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1029761028") ? (String) iSurgeon.surgeon$dispatch("1029761028", new Object[]{this}) : this.name;
        }

        @NotNull
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1228464948") ? (String) iSurgeon.surgeon$dispatch("-1228464948", new Object[]{this}) : this.url;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1551344421") ? ((Integer) iSurgeon.surgeon$dispatch("1551344421", new Object[]{this})).intValue() : this.modulePath.hashCode() + d1.a(this.name.hashCode() * 31, 31, this.url);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "368717695")) {
                return (String) iSurgeon.surgeon$dispatch("368717695", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ModuleConfigResult(name=");
            sb.append(this.name);
            sb.append(", url=");
            sb.append(this.url);
            sb.append(", modulePath=");
            return z0.b(sb, this.modulePath, ')');
        }
    }

    @NotNull
    public final Map<String, String> getDefineJsModulesMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015151460")) {
            return (Map) iSurgeon.surgeon$dispatch("2015151460", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ModuleConfigResult moduleConfigResult : this.modules) {
            linkedHashMap.put(moduleConfigResult.getName(), moduleConfigResult.getModulePath());
        }
        return linkedHashMap;
    }

    public final boolean getFullJsModules() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248652649") ? ((Boolean) iSurgeon.surgeon$dispatch("-248652649", new Object[]{this})).booleanValue() : this.fullJsModules;
    }

    @NotNull
    public final String getJsContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1457919534") ? (String) iSurgeon.surgeon$dispatch("1457919534", new Object[]{this}) : this.jsContent;
    }

    @NotNull
    public final List<String> getModuleUrlPaths() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526504342")) {
            return (List) iSurgeon.surgeon$dispatch("-526504342", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.modules.iterator();
        while (it.hasNext()) {
            arrayList.add(((ModuleConfigResult) it.next()).getModulePath());
        }
        return arrayList;
    }

    @NotNull
    public final List<ModuleConfigResult> getModules() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1454713620") ? (List) iSurgeon.surgeon$dispatch("-1454713620", new Object[]{this}) : this.modules;
    }

    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952567504")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1952567504", new Object[]{this})).booleanValue();
        }
        return !this.modules.isEmpty() && this.jsContent.length() > 0;
    }

    public final void setFullJsModules(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270824725")) {
            iSurgeon.surgeon$dispatch("270824725", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.fullJsModules = z;
        }
    }

    public final void setJsContent(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280627720")) {
            iSurgeon.surgeon$dispatch("280627720", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.jsContent = str;
        }
    }

    public final void setModules(@NotNull List<ModuleConfigResult> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250465016")) {
            iSurgeon.surgeon$dispatch("1250465016", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.modules = list;
        }
    }
}
