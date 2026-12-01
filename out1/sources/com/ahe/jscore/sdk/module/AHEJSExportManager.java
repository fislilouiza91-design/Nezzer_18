package com.ahe.jscore.sdk.module;

import com.ahe.jscore.jni.JSCache;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.jni.JSFunctionHandler;
import com.ahe.jscore.sdk.api.AHEApiInfo;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.AHEModuleClassInfo;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContextConfig;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ%\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\tJ\u001d\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0010¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0010¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00040\u0010¢\u0006\u0004\b\u0015\u0010\u0012J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0003J\r\u0010%\u001a\u00020\u001f¢\u0006\u0004\b%\u0010&R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R(\u0010*\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R(\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R(\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u00101\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/ahe/jscore/sdk/module/AHEJSExportManager;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "Ljava/lang/Class;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "clazz", "Lkotlin/l;", "collectClassInfo", "(Ljava/lang/Class;)V", "loadJSClass", CodeInputView.EMPTY_TEXT, "key", "registerClass", "(Ljava/lang/String;Ljava/lang/Class;)V", "setProperty", "Ljava/util/concurrent/ConcurrentHashMap;", "getExportClazzMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "getExportPropertyMap", "Lcom/ahe/jscore/jni/JSFunctionHandler;", "getExportJSFunctionHandler", "moduleClass", "Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;", "collectAHEModuleClassInfo", "(Ljava/lang/Class;)Lcom/ahe/jscore/sdk/api/AHEModuleClassInfo;", "Lcom/ahe/jscore/sdk/context/AHEJSContextConfig;", "contextConfig", CodeInputView.EMPTY_TEXT, "collectAllAHEModule", "(Lcom/ahe/jscore/sdk/context/AHEJSContextConfig;)Ljava/util/Map;", CodeInputView.EMPTY_TEXT, "enableDelayed", "abParams", "setEnableDelayLoad", "(ZLjava/lang/String;)V", "collectAllAHEModuleClassInfo", "isEnableDelayed", "()Z", "exportClazzMap", "Ljava/util/concurrent/ConcurrentHashMap;", "exportPropertyClazzMap", "exportJSFunctionHandlerMap", "exportJSClassInfos", "exportJSClass", "Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "allClassAlreadyLoad", "Ljava/util/concurrent/atomic/AtomicBoolean;", "<set-?>", "Ljava/lang/String;", "getAbParams", "()Ljava/lang/String;", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEJSExportManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private static String abParams;
    private static boolean enableDelayed;

    @NotNull
    public static final AHEJSExportManager INSTANCE = new AHEJSExportManager();

    @NotNull
    private static final ConcurrentHashMap<String, Class<?>> exportClazzMap = new ConcurrentHashMap<>();

    @NotNull
    private static final ConcurrentHashMap<String, Class<? extends BaseProperty>> exportPropertyClazzMap = new ConcurrentHashMap<>();

    @NotNull
    private static final ConcurrentHashMap<String, Class<? extends JSFunctionHandler>> exportJSFunctionHandlerMap = new ConcurrentHashMap<>();

    @NotNull
    private static final ConcurrentHashMap<String, AHEModuleClassInfo> exportJSClassInfos = new ConcurrentHashMap<>();

    @NotNull
    private static final ConcurrentHashMap<String, Class<? extends BaseProperty>> exportJSClass = new ConcurrentHashMap<>();

    @NotNull
    private static final AtomicBoolean allClassAlreadyLoad = new AtomicBoolean(false);

    private AHEJSExportManager() {
    }

    private final void collectClassInfo(Class<? extends BaseProperty> clazz) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980374004")) {
            iSurgeon.surgeon$dispatch("-1980374004", new Object[]{this, clazz});
            return;
        }
        AHEModuleClassInfo aHEModuleClassInfoCollectAHEModuleClassInfo = collectAHEModuleClassInfo(clazz);
        if (aHEModuleClassInfoCollectAHEModuleClassInfo == null) {
            return;
        }
        ConcurrentHashMap<String, AHEModuleClassInfo> concurrentHashMap = exportJSClassInfos;
        AHEModuleClassInfo aHEModuleClassInfo = concurrentHashMap.get(aHEModuleClassInfoCollectAHEModuleClassInfo.getName());
        if (aHEModuleClassInfo == null) {
            concurrentHashMap.put(aHEModuleClassInfoCollectAHEModuleClassInfo.getName(), aHEModuleClassInfoCollectAHEModuleClassInfo);
            loadJSClass(clazz);
        } else if (aHEModuleClassInfo.getPriority() < aHEModuleClassInfoCollectAHEModuleClassInfo.getPriority()) {
            concurrentHashMap.put(aHEModuleClassInfoCollectAHEModuleClassInfo.getName(), aHEModuleClassInfoCollectAHEModuleClassInfo);
            loadJSClass(clazz);
        }
    }

    private final void loadJSClass(Class<?> clazz) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983532937")) {
            iSurgeon.surgeon$dispatch("983532937", new Object[]{this, clazz});
            return;
        }
        try {
            obj = Result.constructor-impl(JSCache.getInstance().fetchJSClass(clazz));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 == null || !DebugUtil.isDebuggable()) {
            return;
        }
        LogUtil.e(th3.getMessage());
    }

    @Nullable
    public final AHEModuleClassInfo collectAHEModuleClassInfo(@NotNull Class<? extends BaseProperty> moduleClass) {
        AHEModule aHEModule;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83231799")) {
            return (AHEModuleClassInfo) iSurgeon.surgeon$dispatch("-83231799", new Object[]{this, moduleClass});
        }
        i.f(moduleClass, "moduleClass");
        try {
            if (!moduleClass.isAnnotationPresent(AHEModule.class) || (aHEModule = (AHEModule) moduleClass.getAnnotation(AHEModule.class)) == null) {
                Result.constructor-impl(l.a);
                return null;
            }
            String strName = aHEModule.name();
            ModuleType moduleType = aHEModule.moduleType();
            int iPriority = aHEModule.priority();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Method[] declaredMethods = moduleClass.getDeclaredMethods();
            i.e(declaredMethods, "moduleClass.declaredMethods");
            ArrayList<Method> arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                if (method.isAnnotationPresent(JSExport.class)) {
                    arrayList.add(method);
                }
            }
            for (Method method2 : arrayList) {
                JSExport jSExport = (JSExport) method2.getAnnotation(JSExport.class);
                if (jSExport != null) {
                    String name = method2.getName();
                    boolean zUIThread = jSExport.UIThread();
                    i.e(name, "apiName");
                    linkedHashMap.put(name, new AHEApiInfo(name, method2, zUIThread));
                }
            }
            return new AHEModuleClassInfo(moduleType, moduleClass, strName, iPriority, linkedHashMap);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return null;
        }
    }

    @NotNull
    public final Map<String, AHEModuleClassInfo> collectAllAHEModule(@Nullable AHEJSContextConfig contextConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391193723")) {
            return (Map) iSurgeon.surgeon$dispatch("-391193723", new Object[]{this, contextConfig});
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(exportJSClassInfos);
        Set<Class<? extends BaseProperty>> bizModules = contextConfig == null ? null : contextConfig.getBizModules();
        if (bizModules != null) {
            for (Class<? extends BaseProperty> cls : bizModules) {
                AHEJSExportManager aHEJSExportManager = INSTANCE;
                i.e(cls, "entity");
                AHEModuleClassInfo aHEModuleClassInfoCollectAHEModuleClassInfo = aHEJSExportManager.collectAHEModuleClassInfo(cls);
                if (aHEModuleClassInfoCollectAHEModuleClassInfo != null) {
                    AHEModuleClassInfo aHEModuleClassInfo = (AHEModuleClassInfo) concurrentHashMap.get(aHEModuleClassInfoCollectAHEModuleClassInfo.getName());
                    if (aHEModuleClassInfo == null) {
                        concurrentHashMap.put(aHEModuleClassInfoCollectAHEModuleClassInfo.getName(), aHEModuleClassInfoCollectAHEModuleClassInfo);
                    } else if (aHEModuleClassInfo.getPriority() < aHEModuleClassInfoCollectAHEModuleClassInfo.getPriority()) {
                        concurrentHashMap.put(aHEModuleClassInfoCollectAHEModuleClassInfo.getName(), aHEModuleClassInfoCollectAHEModuleClassInfo);
                    }
                }
            }
        }
        return concurrentHashMap;
    }

    public final void collectAllAHEModuleClassInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727117958")) {
            iSurgeon.surgeon$dispatch("-727117958", new Object[]{this});
            return;
        }
        if (allClassAlreadyLoad.compareAndSet(false, true)) {
            ConcurrentHashMap<String, Class<? extends BaseProperty>> concurrentHashMap = exportJSClass;
            if (concurrentHashMap.isEmpty()) {
                return;
            }
            Iterator<Map.Entry<String, Class<? extends BaseProperty>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                INSTANCE.collectClassInfo(it.next().getValue());
            }
        }
    }

    @Nullable
    public final String getAbParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "390664544") ? (String) iSurgeon.surgeon$dispatch("390664544", new Object[]{this}) : abParams;
    }

    @NotNull
    public final ConcurrentHashMap<String, Class<?>> getExportClazzMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1925685353") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("-1925685353", new Object[]{this}) : exportClazzMap;
    }

    @NotNull
    public final ConcurrentHashMap<String, Class<? extends JSFunctionHandler>> getExportJSFunctionHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-778767400") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("-778767400", new Object[]{this}) : exportJSFunctionHandlerMap;
    }

    @NotNull
    public final ConcurrentHashMap<String, Class<? extends BaseProperty>> getExportPropertyMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1895199798") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("1895199798", new Object[]{this}) : exportPropertyClazzMap;
    }

    public final boolean isEnableDelayed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1482585748") ? ((Boolean) iSurgeon.surgeon$dispatch("-1482585748", new Object[]{this})).booleanValue() : enableDelayed;
    }

    public final void registerClass(@Nullable String key, @Nullable Class<?> clazz) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530757003")) {
            iSurgeon.surgeon$dispatch("530757003", new Object[]{this, key, clazz});
            return;
        }
        if (key == null || clazz == null) {
            return;
        }
        ConcurrentHashMap<String, Class<?>> concurrentHashMap = exportClazzMap;
        if (i.a(concurrentHashMap.get(key), clazz)) {
            return;
        }
        if (DebugUtil.isDebuggable() && concurrentHashMap.contains(key)) {
            throw new RuntimeException(i.l(key, "Can't override ahe class: "));
        }
        loadJSClass(clazz);
        concurrentHashMap.put(key, clazz);
    }

    public final void setEnableDelayLoad(boolean enableDelayed2, @Nullable String abParams2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110624373")) {
            iSurgeon.surgeon$dispatch("2110624373", new Object[]{this, Boolean.valueOf(enableDelayed2), abParams2});
        } else {
            enableDelayed = enableDelayed2;
            abParams = abParams2;
        }
    }

    public final void setProperty(@Nullable Class<? extends BaseProperty> clazz) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193323735")) {
            iSurgeon.surgeon$dispatch("1193323735", new Object[]{this, clazz});
        } else {
            if (clazz == null) {
                return;
            }
            if (enableDelayed) {
                exportJSClass.put(clazz.getName(), clazz);
            } else {
                collectClassInfo(clazz);
            }
        }
    }
}
