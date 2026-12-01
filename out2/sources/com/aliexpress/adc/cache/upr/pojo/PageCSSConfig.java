package com.aliexpress.adc.cache.upr.pojo;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u000f\u001a\u00020\u0010R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/PageCSSConfig;", InitSecurityBridge.BLANK_STRING, "()V", "modules", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/adc/cache/upr/pojo/PageCSSConfig$ModuleConfigResult;", "getModules", "()Ljava/util/List;", "setModules", "(Ljava/util/List;)V", "getModuleArray", "Lcom/alibaba/fastjson/JSONArray;", "getModuleUrlPaths", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "isValid", InitSecurityBridge.BLANK_STRING, "ModuleConfigResult", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageCSSConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageCSSConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/PageCSSConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n1855#2,2:33\n*S KotlinDebug\n*F\n+ 1 PageCSSConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/PageCSSConfig\n*L\n17#1:33,2\n*E\n"})
public final class PageCSSConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private List<ModuleConfigResult> modules = new ArrayList();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/PageCSSConfig$ModuleConfigResult;", InitSecurityBridge.BLANK_STRING, "name", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "modulePath", "content", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getModulePath", "getName", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ModuleConfigResult {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String content;

        @NotNull
        private final String modulePath;

        @NotNull
        private final String name;

        @NotNull
        private final String url;

        public ModuleConfigResult(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            i.f(str, "name");
            i.f(str2, DialogData.ActionBtn.ACTION_URL);
            i.f(str3, "modulePath");
            i.f(str4, "content");
            this.name = str;
            this.url = str2;
            this.modulePath = str3;
            this.content = str4;
        }

        public static /* synthetic */ ModuleConfigResult copy$default(ModuleConfigResult moduleConfigResult, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = moduleConfigResult.name;
            }
            if ((i & 2) != 0) {
                str2 = moduleConfigResult.url;
            }
            if ((i & 4) != 0) {
                str3 = moduleConfigResult.modulePath;
            }
            if ((i & 8) != 0) {
                str4 = moduleConfigResult.content;
            }
            return moduleConfigResult.copy(str, str2, str3, str4);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-527182701") ? (String) iSurgeon.surgeon$dispatch("-527182701", new Object[]{this}) : this.name;
        }

        @NotNull
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-315831788") ? (String) iSurgeon.surgeon$dispatch("-315831788", new Object[]{this}) : this.url;
        }

        @NotNull
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-104480875") ? (String) iSurgeon.surgeon$dispatch("-104480875", new Object[]{this}) : this.modulePath;
        }

        @NotNull
        public final String component4() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "106870038") ? (String) iSurgeon.surgeon$dispatch("106870038", new Object[]{this}) : this.content;
        }

        @NotNull
        public final ModuleConfigResult copy(@NotNull String name, @NotNull String url, @NotNull String modulePath, @NotNull String content) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1848914256")) {
                return (ModuleConfigResult) iSurgeon.surgeon$dispatch("1848914256", new Object[]{this, name, url, modulePath, content});
            }
            i.f(name, "name");
            i.f(url, DialogData.ActionBtn.ACTION_URL);
            i.f(modulePath, "modulePath");
            i.f(content, "content");
            return new ModuleConfigResult(name, url, modulePath, content);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1075967934")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1075967934", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModuleConfigResult)) {
                return false;
            }
            ModuleConfigResult moduleConfigResult = (ModuleConfigResult) other;
            return i.a(this.name, moduleConfigResult.name) && i.a(this.url, moduleConfigResult.url) && i.a(this.modulePath, moduleConfigResult.modulePath) && i.a(this.content, moduleConfigResult.content);
        }

        @NotNull
        public final String getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "366851202") ? (String) iSurgeon.surgeon$dispatch("366851202", new Object[]{this}) : this.content;
        }

        @NotNull
        public final String getModulePath() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "929804926") ? (String) iSurgeon.surgeon$dispatch("929804926", new Object[]{this}) : this.modulePath;
        }

        @NotNull
        public final String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1684808488") ? (String) iSurgeon.surgeon$dispatch("-1684808488", new Object[]{this}) : this.name;
        }

        @NotNull
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1454914936") ? (String) iSurgeon.surgeon$dispatch("1454914936", new Object[]{this}) : this.url;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1212760071") ? ((Integer) iSurgeon.surgeon$dispatch("-1212760071", new Object[]{this})).intValue() : this.content.hashCode() + d1.a(d1.a(this.name.hashCode() * 31, 31, this.url), 31, this.modulePath);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2116408619")) {
                return (String) iSurgeon.surgeon$dispatch("2116408619", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ModuleConfigResult(name=");
            sb.append(this.name);
            sb.append(", url=");
            sb.append(this.url);
            sb.append(", modulePath=");
            sb.append(this.modulePath);
            sb.append(", content=");
            return z0.b(sb, this.content, ')');
        }
    }

    @NotNull
    public final JSONArray getModuleArray() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392642179")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-1392642179", new Object[]{this});
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.addAll(getModuleUrlPaths());
        return jSONArray;
    }

    @NotNull
    public final List<String> getModuleUrlPaths() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-432802282")) {
            return (List) iSurgeon.surgeon$dispatch("-432802282", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "-174909760") ? (List) iSurgeon.surgeon$dispatch("-174909760", new Object[]{this}) : this.modules;
    }

    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1583022588") ? ((Boolean) iSurgeon.surgeon$dispatch("-1583022588", new Object[]{this})).booleanValue() : true ^ this.modules.isEmpty();
    }

    public final void setModules(@NotNull List<ModuleConfigResult> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025288284")) {
            iSurgeon.surgeon$dispatch("-2025288284", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.modules = list;
        }
    }
}
