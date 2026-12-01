package com.aliexpress.aepageflash;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.fragment.app.g0;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.cache.CacheItem;
import com.aliexpress.aepageflash.cache.CacheLevelType;
import com.aliexpress.aepageflash.cache.e;
import com.aliexpress.aepageflash.model.CustomLocalPageFlashProcessor;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import com.aliexpress.aepageflash.service.BatchHandlerThread;
import com.aliexpress.aepageflash.track.PageFlashTrackUtil;
import com.aliexpress.aepageflash.utils.CallbackErrorCode;
import com.aliexpress.android.aeflash.health.HealthWatcher;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.orange.util.MD5Util;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PageFlashCenter extends eb0.a implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean d;

    @NotNull
    public static final a j = new a();

    @NotNull
    public static final Object i = f.a(LazyThreadSafetyMode.SYNCHRONIZED, new kv1.a<PageFlashCenter>() { // from class: com.aliexpress.aepageflash.PageFlashCenter$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final PageFlashCenter m59invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1534384563") ? (PageFlashCenter) iSurgeon.surgeon$dispatch("-1534384563", new Object[]{this}) : new PageFlashCenter();
        }
    });
    public final HashMap<String, IPageFlash> a = new HashMap<>();
    public final ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> b = new ConcurrentHashMap<>();
    public final com.aliexpress.service.task.task.async.a c = new com.aliexpress.service.task.task.async.a();
    public final LinkedHashSet e = new LinkedHashSet();
    public final Set<String> f = Collections.synchronizedSet(new HashSet());
    public final LinkedHashSet g = new LinkedHashSet();
    public final PageFlashCenter$broadcastReceiver$1 h = new BroadcastReceiver() { // from class: com.aliexpress.aepageflash.PageFlashCenter$broadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-310275724")) {
                iSurgeon.surgeon$dispatch("-310275724", new Object[]{this, context, intent});
                return;
            }
            i.f(context, "context");
            i.f(intent, "intent");
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            int iHashCode = action.hashCode();
            if (iHashCode != -658027549) {
                if (iHashCode != 247089706) {
                    if (iHashCode != 447067240 || !action.equals("country_changed_broadcast_event")) {
                        return;
                    }
                } else if (!action.equals("language_changed_broadcast_event")) {
                    return;
                }
            } else if (!action.equals("currency_changed_broadcast_event")) {
                return;
            }
            PageFlashCenter pageFlashCenter = this.this$0;
            Object obj = PageFlashCenter.i;
            pageFlashCenter.c();
        }
    };

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @NotNull
        public final PageFlashCenter a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1076530025") ? (PageFlashCenter) iSurgeon.surgeon$dispatch("-1076530025", new Object[]{this}) : (PageFlashCenter) PageFlashCenter.i.getValue();
        }
    }

    public static final class b<T> implements d61.f.a<Result<? extends l>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ PageFlashCenter$writeCache$writeCacheAction$1 a;

        public b(PageFlashCenter$writeCache$writeCacheAction$1 pageFlashCenter$writeCache$writeCacheAction$1) {
            this.a = pageFlashCenter$writeCache$writeCacheAction$1;
        }

        public final Object run(d61.f.b bVar) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2038186590")) {
                return (Result) iSurgeon.surgeon$dispatch("-2038186590", new Object[]{this, bVar});
            }
            try {
                invoke();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            return Result.box-impl(obj);
        }
    }

    public static final class c<T> implements d61.f.a<Result<? extends l>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Ref.ObjectRef a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Object c;

        public c(Ref.ObjectRef objectRef, String str, Object obj) {
            this.a = objectRef;
            this.b = str;
            this.c = obj;
        }

        public final Object run(d61.f.b bVar) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "670023589")) {
                return (Result) iSurgeon.surgeon$dispatch("670023589", new Object[]{this, bVar});
            }
            try {
                ((com.aliexpress.aepageflash.cache.d) this.a.element).d(this.b, new CacheItem(this.c, System.currentTimeMillis()));
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            return Result.box-impl(obj);
        }
    }

    public static final void a(PageFlashCenter pageFlashCenter) {
        pageFlashCenter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1128672632")) {
            iSurgeon.surgeon$dispatch("-1128672632", new Object[]{pageFlashCenter});
        } else {
            l2.a.b(com.aidc.immortal.a.a).e(pageFlashCenter.h);
            EventCenter.b().f(pageFlashCenter);
        }
    }

    public static final void b(PageFlashCenter pageFlashCenter, String str, IPageFlash iPageFlash, String str2, Object obj) {
        String str3;
        pageFlashCenter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6844005")) {
            iSurgeon.surgeon$dispatch("-6844005", new Object[]{pageFlashCenter, str, iPageFlash, str2, obj});
            return;
        }
        Object systemService = com.aidc.immortal.a.a.getSystemService("activity");
        if (!(systemService instanceof ActivityManager)) {
            systemService = null;
        }
        ActivityManager activityManager = (ActivityManager) systemService;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        boolean z = memoryInfo.lowMemory;
        ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> concurrentHashMap = pageFlashCenter.b;
        boolean z2 = pageFlashCenter.n(concurrentHashMap) > ((long) (is.a.m.m() * 1048576));
        ms.a.C0165a c0165a = ms.a.a;
        if (z || z2) {
            Set<Map.Entry<String, com.aliexpress.aepageflash.cache.d>> setEntrySet = concurrentHashMap.entrySet();
            i.e(setEntrySet, "pageCaches.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                com.aliexpress.aepageflash.cache.d dVar = (com.aliexpress.aepageflash.cache.d) entry.getValue();
                if (dVar != null) {
                    dVar.c(c0165a.a(pageFlashCenter.n(concurrentHashMap)));
                }
                if (z) {
                    com.aliexpress.aepageflash.cache.d dVar2 = (com.aliexpress.aepageflash.cache.d) entry.getValue();
                    if (dVar2 != null) {
                        dVar2.b(PageFlashTrackUtil.DeleteCacheReason.DELETE_LOW_MEM);
                    }
                } else {
                    com.aliexpress.aepageflash.cache.d dVar3 = (com.aliexpress.aepageflash.cache.d) entry.getValue();
                    if (dVar3 != null) {
                        dVar3.b(PageFlashTrackUtil.DeleteCacheReason.DELETE_TOTAL_EXC);
                    }
                }
            }
        }
        com.aliexpress.aepageflash.cache.d dVar4 = concurrentHashMap.get(str);
        if (dVar4 == null) {
            Integer numE = iPageFlash.getCacheConfig().e();
            e eVar = new e((numE != null ? numE.intValue() : 10) * 1048576, str);
            concurrentHashMap.put(str, eVar);
            dVar4 = eVar;
        }
        if (is.a.m.s()) {
            dVar4.c(c0165a.a(pageFlashCenter.n(concurrentHashMap)));
        }
        dVar4.d(str2, new CacheItem(obj, System.currentTimeMillis()));
        if (iPageFlash.getCacheConfig().b() == CacheLevelType.ALL) {
            Integer numD = iPageFlash.getCacheConfig().d();
            int iIntValue = numD != null ? numD.intValue() : 30;
            com.aliexpress.aepageflash.cache.c cVar = com.aliexpress.aepageflash.cache.c.b;
            AEApp aEApp = com.aidc.immortal.a.a;
            i.e(aEApp, "ApplicationContext.getContext()");
            str3 = str;
            cVar.d(aEApp, str3, str2, new CacheItem(obj, System.currentTimeMillis()), iIntValue);
        } else {
            str3 = str;
        }
        PageFlashTrackUtil.b.i(str3);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0165  */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.aliexpress.aepageflash.PageFlashCenter$writeCache$writeCacheAction$1, kv1.a] */
    public final void A(final String str, final IPageFlash iPageFlash, final String str2, final Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1322611975")) {
            iSurgeon.surgeon$dispatch("-1322611975", new Object[]{this, str, iPageFlash, str2, obj});
            return;
        }
        is.a aVar = is.a.m;
        if (aVar.f()) {
            ?? r0 = new kv1.a<l>() { // from class: com.aliexpress.aepageflash.PageFlashCenter$writeCache$writeCacheAction$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m61invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m61invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2053745485")) {
                        iSurgeon2.surgeon$dispatch("-2053745485", new Object[]{this});
                    } else {
                        PageFlashCenter.b(this.this$0, str, iPageFlash, str2, obj);
                    }
                }
            };
            if (aVar.i()) {
                Thread threadCurrentThread = Thread.currentThread();
                i.e(threadCurrentThread, "Thread.currentThread()");
                if (i.a(threadCurrentThread.getName(), "main")) {
                    d61.e.b().b(new b(r0));
                    return;
                }
            }
            try {
                r0.invoke();
                Result.constructor-impl(l.a);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        Object systemService = com.aidc.immortal.a.a.getSystemService("activity");
        if (!(systemService instanceof ActivityManager)) {
            systemService = null;
        }
        ActivityManager activityManager = (ActivityManager) systemService;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        boolean z = memoryInfo.lowMemory;
        ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> concurrentHashMap = this.b;
        boolean z2 = n(concurrentHashMap) > ((long) (aVar.m() * 1048576));
        ms.a.C0165a c0165a = ms.a.a;
        if (z || z2) {
            Set<Map.Entry<String, com.aliexpress.aepageflash.cache.d>> setEntrySet = concurrentHashMap.entrySet();
            i.e(setEntrySet, "pageCaches.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                com.aliexpress.aepageflash.cache.d dVar = (com.aliexpress.aepageflash.cache.d) entry.getValue();
                if (dVar != null) {
                    dVar.c(c0165a.a(n(concurrentHashMap)));
                }
                if (z) {
                    com.aliexpress.aepageflash.cache.d dVar2 = (com.aliexpress.aepageflash.cache.d) entry.getValue();
                    if (dVar2 != null) {
                        dVar2.b(PageFlashTrackUtil.DeleteCacheReason.DELETE_LOW_MEM);
                    }
                } else {
                    com.aliexpress.aepageflash.cache.d dVar3 = (com.aliexpress.aepageflash.cache.d) entry.getValue();
                    if (dVar3 != null) {
                        dVar3.b(PageFlashTrackUtil.DeleteCacheReason.DELETE_TOTAL_EXC);
                    }
                }
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        com.aliexpress.aepageflash.cache.d dVar4 = concurrentHashMap.get(str);
        objectRef.element = dVar4;
        if (dVar4 == null) {
            Integer numE = iPageFlash.getCacheConfig().e();
            e eVar = new e((numE != null ? numE.intValue() : 10) * 1048576, str);
            objectRef.element = eVar;
            concurrentHashMap.put(str, eVar);
        }
        is.a aVar2 = is.a.m;
        if (aVar2.s()) {
            ((com.aliexpress.aepageflash.cache.d) objectRef.element).c(c0165a.a(n(concurrentHashMap)));
        }
        if (aVar2.i()) {
            Thread threadCurrentThread2 = Thread.currentThread();
            i.e(threadCurrentThread2, "Thread.currentThread()");
            if (i.a(threadCurrentThread2.getName(), "main")) {
                d61.e.b().b(new c(objectRef, str2, obj));
            } else {
                ((com.aliexpress.aepageflash.cache.d) objectRef.element).d(str2, new CacheItem(obj, System.currentTimeMillis()));
            }
        } else {
            ((com.aliexpress.aepageflash.cache.d) objectRef.element).d(str2, new CacheItem(obj, System.currentTimeMillis()));
        }
        if (iPageFlash.getCacheConfig().b() == CacheLevelType.ALL) {
            Integer numD = iPageFlash.getCacheConfig().d();
            int iIntValue = numD != null ? numD.intValue() : 30;
            AEApp aEApp = com.aidc.immortal.a.a;
            i.e(aEApp, "ApplicationContext.getContext()");
            com.aliexpress.aepageflash.cache.c.b.d(aEApp, str, str2, new CacheItem(obj, System.currentTimeMillis()), iIntValue);
        }
        PageFlashTrackUtil.b.i(str);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "995689902")) {
            iSurgeon.surgeon$dispatch("995689902", new Object[]{this});
            return;
        }
        ms.a.C0165a c0165a = ms.a.a;
        ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> concurrentHashMap = this.b;
        double dA = c0165a.a(n(concurrentHashMap));
        if (dA > 0) {
            concurrentHashMap.clear();
            PageFlashTrackUtil.b.d("ALL", PageFlashTrackUtil.DeleteCacheReason.DELETE_CONFIG_CHANGED, String.valueOf(is.a.m.m()), InitSecurityBridge.BLANK_STRING, String.valueOf(dA), InitSecurityBridge.BLANK_STRING);
        }
    }

    public final <T extends IDMComponent> List<T> d(Object obj, IPageFlash iPageFlash, PageFlashExtParam pageFlashExtParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185196145")) {
            return (List) iSurgeon.surgeon$dispatch("-1185196145", new Object[]{this, obj, iPageFlash, pageFlashExtParam});
        }
        if (iPageFlash == null) {
            return null;
        }
        CustomLocalPageFlashProcessor<T> customLocalDataProcessor = iPageFlash.getCustomLocalDataProcessor();
        if (customLocalDataProcessor != null) {
            return customLocalDataProcessor.processLocalData(obj, pageFlashExtParam);
        }
        List<T> listProcessLocalData = iPageFlash.processLocalData(obj);
        if (listProcessLocalData instanceof List) {
            return listProcessLocalData;
        }
        return null;
    }

    public final boolean e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202922156")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1202922156", new Object[]{this, str})).booleanValue();
        }
        IPageFlash iPageFlash = this.a.get(str);
        return iPageFlash != null && iPageFlash.enableFlash();
    }

    @NotNull
    public final String f(@Nullable String str, @Nullable Map map) {
        List<String> listExcludeParamsForGenerateCacheKey;
        Map<String, String> mapAdditionalParamsForGenerateCacheKey;
        Map<String, String> mapAdditionalParamsForGenerateCacheKey2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1295812461")) {
            return (String) iSurgeon.surgeon$dispatch("1295812461", new Object[]{this, map, str});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (str != null) {
            IPageFlash iPageFlash = this.a.get(str);
            if (iPageFlash != null && (mapAdditionalParamsForGenerateCacheKey = iPageFlash.additionalParamsForGenerateCacheKey()) != null && (!mapAdditionalParamsForGenerateCacheKey.isEmpty()) && !linkedHashMap.isEmpty() && (mapAdditionalParamsForGenerateCacheKey2 = iPageFlash.additionalParamsForGenerateCacheKey()) != null) {
                linkedHashMap.putAll(mapAdditionalParamsForGenerateCacheKey2);
            }
            if (iPageFlash != null && (listExcludeParamsForGenerateCacheKey = iPageFlash.excludeParamsForGenerateCacheKey()) != null && (!listExcludeParamsForGenerateCacheKey.isEmpty()) && !linkedHashMap.isEmpty()) {
                List<String> listExcludeParamsForGenerateCacheKey2 = iPageFlash.excludeParamsForGenerateCacheKey();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (listExcludeParamsForGenerateCacheKey2 == null || !listExcludeParamsForGenerateCacheKey2.contains(str2)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!p.h(linkedHashMap2)) {
                    linkedHashMap2 = null;
                }
                if (linkedHashMap2 != null) {
                    linkedHashMap = linkedHashMap2;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = new TreeMap(linkedHashMap).entrySet().iterator();
        while (it.hasNext()) {
            y(sb, (Map.Entry) it.next());
        }
        String string = sb.toString();
        i.e(string, "keyBuilder.toString()");
        com.aliexpress.service.utils.l.a("FlashCacheOriKey", string, new Object[0]);
        String strMd5 = MD5Util.md5(string);
        com.aliexpress.service.utils.l.a("FlashCacheKey", strMd5, new Object[0]);
        i.e(strMd5, "res");
        return strMd5;
    }

    public final void g(String str, StringBuilder sb) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245694522")) {
            iSurgeon.surgeon$dispatch("1245694522", new Object[]{this, str, sb});
            return;
        }
        try {
            Object obj = JSON.parse(str);
            if (!(obj instanceof JSONObject)) {
                if (!(obj instanceof JSONArray)) {
                    sb.append("|" + obj);
                    return;
                }
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    g(it.next().toString(), sb);
                }
                return;
            }
            Map map = (Map) obj;
            i.f(map, "<this>");
            TreeMap treeMap = new TreeMap(map);
            LinkedHashMap linkedHashMap = new LinkedHashMap(h0.a(treeMap.size()));
            for (Object obj2 : treeMap.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj2).getKey(), ((Map.Entry) obj2).getValue().toString());
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                y(sb, (Map.Entry) it2.next());
            }
        } catch (Throwable unused) {
            sb.append("|" + str);
        }
    }

    @Nullable
    public final CacheItem h(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023714712")) {
            return (CacheItem) iSurgeon.surgeon$dispatch("-2023714712", new Object[]{this, str, str2});
        }
        i.f(str, "key");
        IPageFlash iPageFlash = this.a.get(str2);
        if (iPageFlash != null) {
            is.a aVar = is.a.m;
            if (aVar.k() && !aVar.p(iPageFlash.getExactMinus()) && iPageFlash.enableFlash()) {
                ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> concurrentHashMap = this.b;
                com.aliexpress.aepageflash.cache.d dVar = concurrentHashMap.get(str2);
                CacheItem cacheItem = dVar != null ? dVar.get(str) : null;
                if (cacheItem != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - cacheItem.getUpdatedTime();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    Long lA = iPageFlash.getCacheConfig().a();
                    if (jCurrentTimeMillis < timeUnit.toMillis(lA != null ? lA.longValue() : 15L)) {
                        PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str2, true, null, null, 12);
                        return cacheItem;
                    }
                    dVar.c(ms.a.a.a(n(concurrentHashMap)));
                    dVar.e(str, PageFlashTrackUtil.DeleteCacheReason.DELETE_EXPIRED);
                    this.g.remove(str);
                    PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str2, false, PageFlashTrackUtil.ReadCacheFailReason.READ_FAIL_EXPIRED, null, 8);
                    return null;
                }
                PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str2, false, PageFlashTrackUtil.ReadCacheFailReason.READ_FAIL_EMPTY, null, 8);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012a, code lost:
    
        if (r3 == r10) goto L61;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(@org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.NotNull java.lang.String r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aepageflash.PageFlashCenter.i(java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final CacheItem j(String str, String str2, IPageFlash iPageFlash) {
        Object obj;
        List<String> shareCacheBizCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1246925246")) {
            return (CacheItem) iSurgeon.surgeon$dispatch("1246925246", new Object[]{this, str, str2, iPageFlash});
        }
        ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> concurrentHashMap = this.b;
        try {
            com.aliexpress.aepageflash.cache.d dVar = concurrentHashMap.get(str);
            CacheItem cacheItem = dVar != null ? dVar.get(str2) : null;
            if (cacheItem == null && iPageFlash.enableShareCache(IPageFlash.ShareCacheLevel.MEMORY) && (shareCacheBizCode = iPageFlash.getShareCacheBizCode()) != null) {
                Iterator<String> it = shareCacheBizCode.iterator();
                while (it.hasNext()) {
                    com.aliexpress.aepageflash.cache.d dVar2 = concurrentHashMap.get(it.next());
                    CacheItem cacheItem2 = dVar2 != null ? dVar2.get(str2) : null;
                    if (cacheItem2 != null) {
                        cacheItem = cacheItem2;
                        break;
                    }
                }
            }
            obj = Result.constructor-impl(cacheItem);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (CacheItem) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final Object k(@NotNull String str, @NotNull String str2) {
        IPageFlash iPageFlash;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445382080")) {
            return iSurgeon.surgeon$dispatch("-1445382080", new Object[]{this, str, str2});
        }
        i.f(str2, "key");
        try {
            if (is.a.m.k() && (iPageFlash = this.a.get(str)) != null && iPageFlash.enableFlash()) {
                CacheItem cacheItemJ = j(str, str2, iPageFlash);
                if (cacheItemJ != null) {
                    PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str, true, null, "memory", 4);
                }
                if (cacheItemJ != null) {
                    return cacheItemJ.getData();
                }
            }
            return null;
        } catch (Throwable th) {
            Object obj = Result.constructor-impl(g.a(th));
            if (Result.isFailure-impl(obj)) {
                return null;
            }
            return obj;
        }
    }

    public final <T extends IDMComponent> void l(@NotNull String str, @NotNull String str2, @Nullable com.aliexpress.aepageflash.a<T> aVar, @Nullable PageFlashExtParam pageFlashExtParam) {
        Object obj;
        List<T> listProcessLocalData;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        String str3 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1580066490")) {
            iSurgeon.surgeon$dispatch("1580066490", new Object[]{this, str3, str2, aVar, pageFlashExtParam});
            return;
        }
        i.f(str2, "key");
        try {
            is.a aVar2 = is.a.m;
            if (!aVar2.k()) {
                aVar.b("not enablePageFlash", pageFlashExtParam);
                return;
            }
            IPageFlash iPageFlash = this.a.get(str3);
            if (iPageFlash != null && iPageFlash.enableFlash()) {
                Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                booleanRef3.element = false;
                Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
                booleanRef4.element = false;
                boolean zQ = aVar2.q();
                CacheItem cacheItemJ = j(str3, str2, iPageFlash);
                if (aVar2.c()) {
                    listProcessLocalData = d(cacheItemJ != null ? cacheItemJ.getData() : null, iPageFlash, pageFlashExtParam);
                } else {
                    listProcessLocalData = iPageFlash.processLocalData(cacheItemJ != null ? cacheItemJ.getData() : null);
                }
                boolean z = listProcessLocalData != null;
                booleanRef3.element = z;
                if (z) {
                    aVar.c(true, listProcessLocalData, pageFlashExtParam);
                } else {
                    aVar.c(false, null, pageFlashExtParam);
                }
                if (booleanRef3.element || iPageFlash.getCacheConfig().b() != CacheLevelType.ALL) {
                    booleanRef = booleanRef3;
                    booleanRef2 = booleanRef4;
                    if (zQ) {
                        x(str3, booleanRef.element, booleanRef2.element);
                        if (!booleanRef.element && !booleanRef2.element) {
                            aVar.b("not Found", pageFlashExtParam);
                        }
                    }
                } else {
                    ax1.b bVar = q0.a;
                    booleanRef = booleanRef3;
                    booleanRef2 = booleanRef4;
                    str3 = str;
                    kotlinx.coroutines.f.a(f0.a(u.a), (z) null, (CoroutineStart) null, new PageFlashCenter$getLocalViewModelFromMemoryOrDisk$$inlined$runCatching$lambda$1(iPageFlash, booleanRef2, zQ, booleanRef, null, this, aVar, pageFlashExtParam, str, str2), 3);
                }
                if (!zQ) {
                    boolean z2 = booleanRef.element;
                    if (z2 || booleanRef2.element) {
                        PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str, true, null, z2 ? "memory" : "disk", 4);
                    } else {
                        PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str3, false, PageFlashTrackUtil.ReadCacheFailReason.READ_FAIL_EMPTY, null, 8);
                        aVar.b("not Found", pageFlashExtParam);
                    }
                }
                obj = Result.constructor-impl(l.a);
                if (Result.exceptionOrNull-impl(obj) != null) {
                    aVar.b("error", pageFlashExtParam);
                    return;
                }
                return;
            }
            aVar.b("not enablePageFlash or pageFlash is empty", pageFlashExtParam);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
    }

    public final long m() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491575629")) {
            return ((Long) iSurgeon.surgeon$dispatch("-491575629", new Object[]{this})).longValue();
        }
        try {
            obj = Result.constructor-impl(Long.valueOf(n(this.b)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Long l = (Long) obj;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final long n(ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> concurrentHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42814589")) {
            return ((Long) iSurgeon.surgeon$dispatch("-42814589", new Object[]{this, concurrentHashMap})).longValue();
        }
        Set<Map.Entry<String, com.aliexpress.aepageflash.cache.d>> setEntrySet = concurrentHashMap.entrySet();
        i.e(setEntrySet, "pageCaches.entries");
        Iterator<T> it = setEntrySet.iterator();
        long currentSize = 0;
        while (it.hasNext()) {
            com.aliexpress.aepageflash.cache.d dVar = (com.aliexpress.aepageflash.cache.d) ((Map.Entry) it.next()).getValue();
            currentSize += dVar != null ? dVar.getCurrentSize() : 0L;
        }
        return currentSize;
    }

    @Nullable
    public final IPageFlash o(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1580929541")) {
            return (IPageFlash) iSurgeon.surgeon$dispatch("1580929541", new Object[]{this, str});
        }
        i.f(str, PhotoPickerActivity.BIZ_CODE);
        return this.a.get(str);
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        com.aliexpress.aepageflash.cache.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296625293")) {
            iSurgeon.surgeon$dispatch("296625293", new Object[]{this, eventBean});
            return;
        }
        if (i.a(eventBean != null ? eventBean.getEventName() : null, "AccountEvent") && ((eventBean != null && eventBean.getEventId() == 100) || (eventBean != null && eventBean.getEventId() == 102))) {
            c();
        }
        for (Map.Entry<String, IPageFlash> entry : this.a.entrySet()) {
            IPageFlash value = entry.getValue();
            List<EventType> listEvents4clearCache = value != null ? value.events4clearCache() : null;
            if (listEvents4clearCache != null && (!listEvents4clearCache.isEmpty())) {
                for (EventType eventType : listEvents4clearCache) {
                    if (i.a(eventType.name, eventBean != null ? eventBean.getEventName() : null)) {
                        int i2 = eventType.id;
                        if (eventBean != null && i2 == eventBean.getEventId() && entry.getKey().length() > 0 && (dVar = this.b.get(entry.getKey())) != null) {
                            dVar.a(PageFlashTrackUtil.DeleteCacheReason.DELETE_BIZ_NOTIFICATION);
                        }
                    }
                }
            }
        }
    }

    public final void p(gx0.a aVar, CallbackErrorCode callbackErrorCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181082337")) {
            iSurgeon.surgeon$dispatch("-1181082337", new Object[]{this, aVar, callbackErrorCode});
        } else if (aVar != null) {
            BusinessResult businessResult = new BusinessResult(0);
            businessResult.mResultCode = 1;
            businessResult.setResultMsg(callbackErrorCode.getErrorMsg());
            aVar.onBusinessResult(businessResult);
        }
    }

    public final void q(@Nullable Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047986215")) {
            iSurgeon.surgeon$dispatch("-1047986215", new Object[]{this, obj, str});
        } else {
            r(obj, str, null);
        }
    }

    public final void r(@Nullable Object obj, @NotNull String str, @Nullable gx0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624736998")) {
            iSurgeon.surgeon$dispatch("-1624736998", new Object[]{this, obj, str, aVar});
            return;
        }
        is.a aVar2 = is.a.m;
        if (!aVar2.k()) {
            p(aVar, CallbackErrorCode.PAGE_FLASH_DISABLE);
            return;
        }
        if (!aVar2.j() && !i.a(dh0.u.a(com.aidc.immortal.a.a), "wifi")) {
            p(aVar, CallbackErrorCode.NOT_WIFI_DISABLE);
            return;
        }
        IPageFlash iPageFlash = this.a.get(str);
        if (iPageFlash == null || !iPageFlash.enableFlash()) {
            p(aVar, CallbackErrorCode.BIZ_NOT_READY);
            return;
        }
        if (aVar2.p(iPageFlash.getExactMinus())) {
            p(aVar, CallbackErrorCode.EXACTLY_HOUR);
            return;
        }
        js.c requestInfo = iPageFlash.getRequestInfo();
        if (requestInfo == null) {
            p(aVar, CallbackErrorCode.REQUEST_INFO_IS_NULL);
            return;
        }
        Map<String, String> params = iPageFlash.parseParams(obj);
        if (requestInfo.e()) {
            j61.a aVarB = j61.a.b();
            i.e(aVarB, "Sky.getInstance()");
            if (!aVarB.k()) {
                p(aVar, CallbackErrorCode.REQUEST_NEED_LOGIN);
                return;
            }
        }
        String strF = f(str, params);
        PageFlashTrackUtil.a aVar3 = PageFlashTrackUtil.b;
        aVar3.h(str);
        com.aliexpress.aepageflash.cache.d dVar = this.b.get(str);
        CacheItem cacheItem = dVar != null ? dVar.get(strF) : null;
        if (cacheItem != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - cacheItem.getUpdatedTime();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Long lA = iPageFlash.getCacheConfig().a();
            if (jCurrentTimeMillis < timeUnit.toMillis(lA != null ? lA.longValue() : 15L)) {
                Object data = cacheItem.getData();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-929201704")) {
                    iSurgeon2.surgeon$dispatch("-929201704", new Object[]{this, aVar, data});
                    return;
                } else {
                    if (aVar != null) {
                        BusinessResult businessResult = new BusinessResult(0);
                        businessResult.mResultCode = 0;
                        businessResult.setData(data);
                        aVar.onBusinessResult(businessResult);
                        return;
                    }
                    return;
                }
            }
        }
        LinkedHashSet linkedHashSet = this.e;
        if (linkedHashSet.contains(strF)) {
            p(aVar, CallbackErrorCode.REQUEST_IS_RUNNING);
            return;
        }
        eb0.b bVar = new eb0.b(0, this.c, new js.a(requestInfo, params), new com.aliexpress.aepageflash.c(this, iPageFlash, obj, str, requestInfo, strF, aVar), true);
        linkedHashSet.add(strF);
        bVar.d(this);
        iPageFlash.onStartRequest(obj);
        aVar3.f(str, requestInfo.b());
    }

    public final void s(@Nullable Object obj, @NotNull String str) {
        IPageFlash iPageFlash;
        js.c requestInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461615231")) {
            iSurgeon.surgeon$dispatch("461615231", new Object[]{this, obj, str});
            return;
        }
        i.f(str, PhotoPickerActivity.BIZ_CODE);
        is.a aVar = is.a.m;
        if (aVar.k()) {
            if ((!aVar.j() && !i.a(dh0.u.a(com.aidc.immortal.a.a), "wifi")) || (iPageFlash = this.a.get(str)) == null || !iPageFlash.enableFlash() || aVar.p(iPageFlash.getExactMinus()) || (requestInfo = iPageFlash.getRequestInfo()) == null) {
                return;
            }
            Map<String, String> params = iPageFlash.parseParams(obj);
            if (requestInfo.e()) {
                j61.a aVarB = j61.a.b();
                i.e(aVarB, "Sky.getInstance()");
                if (!aVarB.k()) {
                    return;
                }
            }
            if (iPageFlash.interceptRequest(requestInfo, params)) {
                return;
            }
            String strF = f(str, params);
            PageFlashTrackUtil.a aVar2 = PageFlashTrackUtil.b;
            aVar2.h(str);
            Set<String> set = this.f;
            if (set.contains(strF)) {
                return;
            }
            js.b bVar = new js.b(requestInfo, params);
            Thread threadCurrentThread = Thread.currentThread();
            i.e(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            BatchHandlerThread.a aVar3 = BatchHandlerThread.c;
            if (i.a(name, aVar3.a())) {
                bVar.setEnableThreadSwitchOpt(true);
                bVar.setStreamCallbackThreadType(GdmOceanNetScene.MtopStreamCallbackThreadType.CUSTOM_ASYNC_HANDLER_THREAD);
                bVar.setHandlerForMtop(aVar3.b().a());
            }
            bVar.asyncStreamModeRequest(new PageFlashCenter$preLoadByStreamMode$1(this, str, requestInfo, iPageFlash, params, strF));
            set.add(strF);
            aVar2.f(str, requestInfo.b());
        }
    }

    public final void t(@NotNull IPageFlash iPageFlash) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006094453")) {
            iSurgeon.surgeon$dispatch("-2006094453", new Object[]{this, iPageFlash});
            return;
        }
        HashMap<String, IPageFlash> map = this.a;
        if (map == null) {
            return;
        }
        map.put(iPageFlash.getBizCode(), iPageFlash);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1889990607")) {
            iSurgeon2.surgeon$dispatch("1889990607", new Object[]{this});
            return;
        }
        if (this.d) {
            return;
        }
        u();
        HealthWatcher.a.z(new ls.a());
        BaseApplication baseApplication = com.aidc.immortal.a.a;
        if (!g0.b(baseApplication)) {
            baseApplication = null;
        }
        if (baseApplication != null) {
            baseApplication.registerApplicationCallbacks(new com.aliexpress.aepageflash.b(this));
        }
        this.d = true;
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585541935")) {
            iSurgeon.surgeon$dispatch("585541935", new Object[]{this});
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("country_changed_broadcast_event");
            intentFilter.addAction("language_changed_broadcast_event");
            intentFilter.addAction("currency_changed_broadcast_event");
            l2.a.b(com.aidc.immortal.a.a).c(this.h, intentFilter);
            EventCenter.b().e(this, new EventType[]{EventType.build("AccountEvent", 100)});
            EventCenter.b().e(this, new EventType[]{EventType.build("AccountEvent", 102)});
            Iterator<Map.Entry<String, IPageFlash>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                IPageFlash value = it.next().getValue();
                List<EventType> listEvents4clearCache = value != null ? value.events4clearCache() : null;
                if (listEvents4clearCache != null && (!listEvents4clearCache.isEmpty())) {
                    Iterator<T> it2 = listEvents4clearCache.iterator();
                    while (it2.hasNext()) {
                        EventCenter.b().e(this, new EventType[]{(EventType) it2.next()});
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.aliexpress.aepageflash.IPageFlash] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.aliexpress.aepageflash.cache.c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v(@Nullable Serializable serializable, @NotNull String str, boolean z) {
        IPageFlash iPageFlash;
        Object obj;
        Object objConvertData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552680170")) {
            iSurgeon.surgeon$dispatch("552680170", new Object[]{this, serializable, str, Boolean.valueOf(z)});
            return;
        }
        i.f(str, PhotoPickerActivity.BIZ_CODE);
        if (is.a.m.k() && (iPageFlash = this.a.get(str)) != 0 && iPageFlash.enableFlash()) {
            try {
                if (!iPageFlash.enableConvertData() || (objConvertData = iPageFlash.convertData(serializable)) == null) {
                    objConvertData = serializable;
                }
                obj = Result.constructor-impl(objConvertData);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            if (obj != null) {
                serializable = obj;
            }
            String localDataKey = iPageFlash.getLocalDataKey(serializable);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ConcurrentHashMap<String, com.aliexpress.aepageflash.cache.d> concurrentHashMap = this.b;
            objectRef.element = concurrentHashMap.get(str);
            if (localDataKey == null || localDataKey.length() <= 0) {
                return;
            }
            if (((com.aliexpress.aepageflash.cache.d) objectRef.element) == null) {
                Integer numE = iPageFlash.getCacheConfig().e();
                e eVar = new e((numE != null ? numE.intValue() : 10) * 1048576, str);
                objectRef.element = eVar;
                concurrentHashMap.put(str, eVar);
            }
            is.a aVar = is.a.m;
            if (aVar.s()) {
                ((com.aliexpress.aepageflash.cache.d) objectRef.element).c(ms.a.a.a(n(concurrentHashMap)));
            }
            if (z || !aVar.h()) {
                ((com.aliexpress.aepageflash.cache.d) objectRef.element).d(localDataKey, new CacheItem(serializable, System.currentTimeMillis()));
            } else {
                d61.e.b().b(new d(objectRef, localDataKey, serializable));
            }
            if (iPageFlash.getCacheConfig().b() == CacheLevelType.ALL) {
                ?? r12 = com.aliexpress.aepageflash.cache.c.b;
                AEApp aEApp = com.aidc.immortal.a.a;
                i.e(aEApp, "ApplicationContext.getContext()");
                r12.e(aEApp, localDataKey, new CacheItem(serializable, System.currentTimeMillis()), iPageFlash);
            }
            PageFlashTrackUtil.b.i(str);
        }
    }

    public final void w(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921835734")) {
            iSurgeon.surgeon$dispatch("-1921835734", new Object[]{this, jSONObject, "L-Detail-local"});
        } else {
            v(jSONObject, "L-Detail-local", false);
        }
    }

    public final void x(String str, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543187390")) {
            iSurgeon.surgeon$dispatch("1543187390", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), str});
        } else if (z || z2) {
            PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str, true, null, z ? "memory" : "disk", 4);
        } else {
            PageFlashTrackUtil.a.e(PageFlashTrackUtil.b, str, false, PageFlashTrackUtil.ReadCacheFailReason.READ_FAIL_EMPTY, null, 8);
        }
    }

    public final void y(StringBuilder sb, Map.Entry<String, String> entry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342450084")) {
            iSurgeon.surgeon$dispatch("-1342450084", new Object[]{this, sb, entry});
            return;
        }
        sb.append("|" + entry.getKey());
        g(entry.getValue(), sb);
    }

    public final void z(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        IPageFlash iPageFlash;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "766812883")) {
            iSurgeon.surgeon$dispatch("766812883", new Object[]{this, str, str2, str3});
            return;
        }
        i.f(str2, "cacheKey");
        if (is.a.m.k() && (iPageFlash = this.a.get(str)) != null) {
            A(str, iPageFlash, str2, str3);
        }
    }
}
