package com.aliexpress.adc.cache.upr.pojo;

import android.taobao.windvane.extra.uc.m;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.c;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.utils.g;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.d;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&Bc\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u0019\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0003HÆ\u0003Jo\u0010\u0014\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0004J4\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001f2\u0006\u0010!\u001a\u00020\u0016J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001fJ\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006'"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/UprConfig;", "Ljava/io/Serializable;", "cssConfigs", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/adc/cache/upr/pojo/ModuleConfig;", "moduleConfigs", "pageConfigs", "templateConfigs", "Lcom/aliexpress/adc/cache/upr/pojo/PageConfig;", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getCssConfigs", "()Ljava/util/Map;", "getModuleConfigs", "getPageConfigs", "getTemplateConfigs", "component1", "component2", "component3", "component4", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "getPageCssConfig", "Lcom/aliexpress/adc/cache/upr/pojo/PageCSSConfig;", "pageId", "getPageModulesByPageId", "Lcom/aliexpress/adc/cache/upr/pojo/PageConfigResult;", "jsModulePaths", InitSecurityBridge.BLANK_STRING, "jsModuleNames", "needContent", "getPages", "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "Companion", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUprConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UprConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/UprConfig\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n215#2,2:167\n1855#3:169\n1856#3:171\n1855#3,2:172\n1#4:170\n*S KotlinDebug\n*F\n+ 1 UprConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/UprConfig\n*L\n31#1:167,2\n47#1:169\n47#1:171\n120#1:172,2\n*E\n"})
public final /* data */ class UprConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String ESSENTIAL_MODULE = "feloader";

    @Nullable
    private final Map<String, ModuleConfig> cssConfigs;

    @Nullable
    private final Map<String, ModuleConfig> moduleConfigs;

    @Nullable
    private final Map<String, String> pageConfigs;

    @Nullable
    private final Map<String, PageConfig> templateConfigs;

    public UprConfig(@Nullable Map<String, ModuleConfig> map, @Nullable Map<String, ModuleConfig> map2, @Nullable Map<String, String> map3, @Nullable Map<String, PageConfig> map4) {
        this.cssConfigs = map;
        this.moduleConfigs = map2;
        this.pageConfigs = map3;
        this.templateConfigs = map4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UprConfig copy$default(UprConfig uprConfig, Map map, Map map2, Map map3, Map map4, int i, Object obj) {
        if ((i & 1) != 0) {
            map = uprConfig.cssConfigs;
        }
        if ((i & 2) != 0) {
            map2 = uprConfig.moduleConfigs;
        }
        if ((i & 4) != 0) {
            map3 = uprConfig.pageConfigs;
        }
        if ((i & 8) != 0) {
            map4 = uprConfig.templateConfigs;
        }
        return uprConfig.copy(map, map2, map3, map4);
    }

    @Nullable
    public final Map<String, ModuleConfig> component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-734550186") ? (Map) iSurgeon.surgeon$dispatch("-734550186", new Object[]{this}) : this.cssConfigs;
    }

    @Nullable
    public final Map<String, ModuleConfig> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1731622539") ? (Map) iSurgeon.surgeon$dispatch("-1731622539", new Object[]{this}) : this.moduleConfigs;
    }

    @Nullable
    public final Map<String, String> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1566272404") ? (Map) iSurgeon.surgeon$dispatch("1566272404", new Object[]{this}) : this.pageConfigs;
    }

    @Nullable
    public final Map<String, PageConfig> component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "569200051") ? (Map) iSurgeon.surgeon$dispatch("569200051", new Object[]{this}) : this.templateConfigs;
    }

    @NotNull
    public final UprConfig copy(@Nullable Map<String, ModuleConfig> cssConfigs, @Nullable Map<String, ModuleConfig> moduleConfigs, @Nullable Map<String, String> pageConfigs, @Nullable Map<String, PageConfig> templateConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-569349152") ? (UprConfig) iSurgeon.surgeon$dispatch("-569349152", new Object[]{this, cssConfigs, moduleConfigs, pageConfigs, templateConfigs}) : new UprConfig(cssConfigs, moduleConfigs, pageConfigs, templateConfigs);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369049718")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("369049718", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof UprConfig)) {
            return false;
        }
        UprConfig uprConfig = (UprConfig) other;
        return i.a(this.cssConfigs, uprConfig.cssConfigs) && i.a(this.moduleConfigs, uprConfig.moduleConfigs) && i.a(this.pageConfigs, uprConfig.pageConfigs) && i.a(this.templateConfigs, uprConfig.templateConfigs);
    }

    @Nullable
    public final Map<String, ModuleConfig> getCssConfigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1438849850") ? (Map) iSurgeon.surgeon$dispatch("-1438849850", new Object[]{this}) : this.cssConfigs;
    }

    @Nullable
    public final Map<String, ModuleConfig> getModuleConfigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-909407781") ? (Map) iSurgeon.surgeon$dispatch("-909407781", new Object[]{this}) : this.moduleConfigs;
    }

    @Nullable
    public final Map<String, String> getPageConfigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2141044098") ? (Map) iSurgeon.surgeon$dispatch("-2141044098", new Object[]{this}) : this.pageConfigs;
    }

    @Nullable
    public final PageCSSConfig getPageCssConfig(@NotNull String pageId) {
        List<String> cssList;
        String url;
        String name;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393888190")) {
            return (PageCSSConfig) iSurgeon.surgeon$dispatch("-393888190", new Object[]{this, pageId});
        }
        i.f(pageId, "pageId");
        Map<String, String> map = this.pageConfigs;
        String str = map != null ? map.get(pageId) : null;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            Map<String, PageConfig> map2 = this.templateConfigs;
            PageConfig pageConfig = map2 != null ? map2.get(str) : null;
            if (pageConfig != null && (cssList = pageConfig.getCssList()) != null) {
                for (String str2 : cssList) {
                    Map<String, ModuleConfig> map3 = this.cssConfigs;
                    ModuleConfig moduleConfig = map3 != null ? map3.get(str2) : null;
                    if (moduleConfig != null && !moduleConfig.getNecessary() && (url = moduleConfig.getUrl()) != null && (name = moduleConfig.getName()) != null) {
                        c cVarI = UprManager.a.i();
                        if (cVarI.c(url)) {
                            String strC = g.c(url);
                            byte[] bArrA = cVarI.a(url);
                            if (bArrA != null) {
                                arrayList.add(new PageCSSConfig.ModuleConfigResult(name, url, strC, new String(bArrA, d.b)));
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            com.aliexpress.adc.utils.d.z("[inject css]: isFullCssModule = " + z);
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("isFull", String.valueOf(z));
                ke.i.v("ADCCssPreloadReport", "container_pha", linkedHashMap);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        PageCSSConfig pageCSSConfig = new PageCSSConfig();
        pageCSSConfig.getModules().addAll(arrayList);
        return pageCSSConfig;
    }

    @Nullable
    public final PageConfigResult getPageModulesByPageId(@NotNull String pageId, @NotNull List<String> jsModulePaths, @NotNull List<String> jsModuleNames, boolean needContent) {
        List<String> moduleList;
        Object obj;
        Object next;
        Object next2;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173732455")) {
            return (PageConfigResult) iSurgeon.surgeon$dispatch("-1173732455", new Object[]{this, pageId, jsModulePaths, jsModuleNames, Boolean.valueOf(needContent)});
        }
        i.f(pageId, "pageId");
        i.f(jsModulePaths, "jsModulePaths");
        i.f(jsModuleNames, "jsModuleNames");
        Map<String, String> map = this.pageConfigs;
        String str = map != null ? map.get(pageId) : null;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        c cVarI = UprManager.a.i();
        if (str != null) {
            Map<String, PageConfig> map2 = this.templateConfigs;
            PageConfig pageConfig = map2 != null ? map2.get(str) : null;
            if (pageConfig != null && (moduleList = pageConfig.getModuleList()) != null) {
                for (String str2 : moduleList) {
                    Map<String, ModuleConfig> map3 = this.moduleConfigs;
                    ModuleConfig moduleConfig = map3 != null ? map3.get(str2) : null;
                    if (moduleConfig == null) {
                        z = false;
                    } else {
                        String url = moduleConfig.getUrl();
                        if (url != null) {
                            String name = moduleConfig.getName();
                            if (name == null) {
                                name = InitSecurityBridge.BLANK_STRING;
                            }
                            boolean zC = cVarI.c(url);
                            String strC = g.c(url);
                            Iterator<T> it = jsModuleNames.iterator();
                            do {
                                if (!it.hasNext()) {
                                    obj = null;
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                obj = null;
                            } while (!w.u((String) next, name, false));
                            if (next != null) {
                                Iterator<T> it2 = jsModulePaths.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next2 = obj;
                                        break;
                                    }
                                    next2 = it2.next();
                                } while (!w.u(url, (String) next2, false));
                                if (next2 == null) {
                                    com.aliexpress.adc.utils.d.m("getPageModulesByPageId", "same name not same path: " + strC);
                                    z = false;
                                }
                            } else {
                                if (zC) {
                                    if (needContent) {
                                        byte[] bArrA = cVarI.a(url);
                                        if (bArrA != null) {
                                            String str3 = new String(bArrA, d.b);
                                            if (!TextUtils.isEmpty(str3)) {
                                                PageConfigResult.ModuleConfigResult moduleConfigResult = new PageConfigResult.ModuleConfigResult(name, url, strC);
                                                sb.append(str3);
                                                arrayList.add(moduleConfigResult);
                                            }
                                        }
                                    } else {
                                        PageConfigResult.ModuleConfigResult moduleConfigResult2 = new PageConfigResult.ModuleConfigResult(name, url, strC);
                                        sb.append(" ");
                                        arrayList.add(moduleConfigResult2);
                                    }
                                }
                                z = false;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        PageConfigResult pageConfigResult = new PageConfigResult();
        pageConfigResult.getModules().addAll(arrayList);
        String string = sb.toString();
        i.e(string, "contentBuilder.toString()");
        pageConfigResult.setJsContent(string);
        pageConfigResult.setFullJsModules(z);
        return pageConfigResult;
    }

    @NotNull
    public final List<String> getPages() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954960896")) {
            return (List) iSurgeon.surgeon$dispatch("-1954960896", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Map<String, String> map = this.pageConfigs;
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey());
            }
        }
        return arrayList;
    }

    @Nullable
    public final Map<String, PageConfig> getTemplateConfigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1538469783") ? (Map) iSurgeon.surgeon$dispatch("-1538469783", new Object[]{this}) : this.templateConfigs;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798416941")) {
            return ((Integer) iSurgeon.surgeon$dispatch("798416941", new Object[]{this})).intValue();
        }
        Map<String, ModuleConfig> map = this.cssConfigs;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, ModuleConfig> map2 = this.moduleConfigs;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.pageConfigs;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, PageConfig> map4 = this.templateConfigs;
        return iHashCode3 + (map4 != null ? map4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-332684425")) {
            return (String) iSurgeon.surgeon$dispatch("-332684425", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("UprConfig(cssConfigs=");
        sb.append(this.cssConfigs);
        sb.append(", moduleConfigs=");
        sb.append(this.moduleConfigs);
        sb.append(", pageConfigs=");
        sb.append(this.pageConfigs);
        sb.append(", templateConfigs=");
        return m.b(sb, this.templateConfigs, ')');
    }
}
