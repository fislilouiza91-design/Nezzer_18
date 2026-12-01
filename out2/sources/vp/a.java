package vp;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.api.ABTestApi;
import com.aliexpress.adc.bridge.api.DataPrefetchApi;
import com.aliexpress.adc.bridge.api.DevToolsApi;
import com.aliexpress.adc.bridge.api.GlobalEventApi;
import com.aliexpress.adc.bridge.api.NavigatorApi;
import com.aliexpress.adc.bridge.api.PageMonitorApi;
import com.aliexpress.adc.bridge.api.PageStatusApi;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.bridge.api.PullRefreshApi;
import com.aliexpress.adc.bridge.api.SecurityApi;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.bridge.api.StatusBarApi;
import com.aliexpress.adc.bridge.api.StorageApi;
import com.aliexpress.adc.bridge.api.StreamSsrKeyApi;
import com.aliexpress.adc.bridge.api.UserTrackApi;
import com.aliexpress.adc.bridge.api.WhiteScreenApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcBridgeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcBridgeManager.kt\ncom/aliexpress/adc/bridge/AdcBridgeManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,214:1\n1855#2,2:215\n1855#2,2:220\n1855#2,2:223\n3792#3:217\n4307#3,2:218\n215#4:222\n216#4:225\n*S KotlinDebug\n*F\n+ 1 AdcBridgeManager.kt\ncom/aliexpress/adc/bridge/AdcBridgeManager\n*L\n68#1:215,2\n173#1:220,2\n192#1:223,2\n172#1:217\n172#1:218,2\n189#1:222\n189#1:225\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a;

    @NotNull
    public static final ConcurrentHashMap<String, b> b;

    @NotNull
    public static final HandlerThread c;

    @Nullable
    public static Handler d;

    /* JADX INFO: renamed from: vp.a$a, reason: collision with other inner class name */
    public static final class C0222a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final Method b;
        public final boolean c;

        public C0222a(@NotNull String str, @NotNull Method method, boolean z) {
            i.f(str, "name");
            this.a = str;
            this.b = method;
            this.c = z;
        }

        @NotNull
        public final Method a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "197893822") ? (Method) iSurgeon.surgeon$dispatch("197893822", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1845744266") ? (String) iSurgeon.surgeon$dispatch("1845744266", new Object[]{this}) : this.a;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1518661727") ? ((Boolean) iSurgeon.surgeon$dispatch("1518661727", new Object[]{this})).booleanValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1840382476")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1840382476", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0222a)) {
                return false;
            }
            C0222a c0222a = (C0222a) obj;
            return i.a(this.a, c0222a.a) && i.a(this.b, c0222a.b) && this.c == c0222a.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r2v5, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-665036373")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-665036373", new Object[]{this})).intValue();
            }
            int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
            boolean z = this.c;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-105605703")) {
                return (String) iSurgeon.surgeon$dispatch("-105605703", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("APIMethodInfo(name=");
            sb.append(this.a);
            sb.append(", method=");
            sb.append(this.b);
            sb.append(", runMainThread=");
            return androidx.recyclerview.widget.c.c(sb, this.c, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final LinkedHashMap b;

        @NotNull
        public final Class<? extends com.aliexpress.adc.bridge.handlers.c> c;

        public b(@NotNull String str, @NotNull LinkedHashMap linkedHashMap, @NotNull Class cls) {
            this.a = str;
            this.b = linkedHashMap;
            this.c = cls;
        }

        @NotNull
        public final Class<? extends com.aliexpress.adc.bridge.handlers.c> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2027865983") ? (Class) iSurgeon.surgeon$dispatch("-2027865983", new Object[]{this}) : this.c;
        }

        @NotNull
        public final Map<String, C0222a> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-518814504") ? (Map) iSurgeon.surgeon$dispatch("-518814504", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1936080439")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1936080439", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (this.a.equals(bVar.a) && this.b.equals(bVar.b) && this.c.equals(bVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1963747200") ? ((Integer) iSurgeon.surgeon$dispatch("1963747200", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1222724740")) {
                return (String) iSurgeon.surgeon$dispatch("1222724740", new Object[]{this});
            }
            return "ApiModuleInfo(name=" + this.a + ", methodMap=" + this.b + ", cls=" + this.c + ')';
        }
    }

    public static final class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final gh1.b a;

        public c(@NotNull gh1.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1347795613")) {
                iSurgeon.surgeon$dispatch("1347795613", new Object[]{this});
                return;
            }
            try {
                this.a.run();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.adc.utils.d.j("SafeRunnable", th2);
            }
        }
    }

    static {
        a aVar = new a();
        a = aVar;
        b = new ConcurrentHashMap<>();
        HandlerThread handlerThread = new HandlerThread("AdcBridgeThread");
        c = handlerThread;
        handlerThread.start();
        aVar.d(NavigatorApi.class, NavigatorApi.NAME);
        aVar.d(PullRefreshApi.class, PullRefreshApi.NAME);
        aVar.d(PerformanceApi.class, PerformanceApi.NAME);
        aVar.d(DataPrefetchApi.class, DataPrefetchApi.NAME);
        aVar.d(StatusBarApi.class, StatusBarApi.NAME);
        aVar.d(UserTrackApi.class, UserTrackApi.NAME);
        aVar.d(StorageApi.class, StorageApi.NAME);
        aVar.d(DevToolsApi.class, DevToolsApi.NAME);
        aVar.d(StreamSsrKeyApi.class, StreamSsrKeyApi.NAME);
        aVar.d(ABTestApi.class, ABTestApi.NAME);
        aVar.d(GlobalEventApi.class, GlobalEventApi.NAME);
        aVar.d(SnapshotApi.class, SnapshotApi.NAME);
        aVar.d(PageMonitorApi.class, PageMonitorApi.NAME);
        aVar.d(PageStatusApi.class, PageStatusApi.NAME);
        aVar.d(WhiteScreenApi.class, WhiteScreenApi.NAME);
        aVar.d(SecurityApi.class, SecurityApi.NAME);
    }

    public static void a(jq.c cVar, com.aliexpress.adc.bridge.handlers.b.a aVar, Ref.ObjectRef objectRef, C0222a c0222a, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787212999")) {
            iSurgeon.surgeon$dispatch("-1787212999", new Object[]{cVar, aVar, objectRef, c0222a, gVar});
            return;
        }
        i.f(cVar, "$appController");
        if (cVar.isDisposed()) {
            aVar.a(ADCErrorType.REFERENCE_ERROR, "page is disposed");
            return;
        }
        com.aliexpress.adc.bridge.handlers.c cVar2 = (com.aliexpress.adc.bridge.handlers.c) objectRef.element;
        JSONObject jSONObject = gVar.d;
        i.e(jSONObject, "jsBridgeContext.options");
        cVar2.handle(c0222a, jSONObject, aVar);
    }

    @NotNull
    public final String b() {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749709328")) {
            return (String) iSurgeon.surgeon$dispatch("-1749709328", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("__pha_APIList__=");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1776215975")) {
            jSONArray = (JSONArray) iSurgeon2.surgeon$dispatch("-1776215975", new Object[]{this});
        } else {
            jSONArray = new JSONArray();
            for (Map.Entry<String, b> entry : b.entrySet()) {
                String key = entry.getKey();
                Iterator<T> it = entry.getValue().b().keySet().iterator();
                while (it.hasNext()) {
                    jSONArray.add(key + '.' + ((String) it.next()));
                }
            }
        }
        sb.append(jSONArray.toJSONString());
        sb.append(';');
        return sb.toString();
    }

    public final void c(@NotNull com.aliexpress.adc.bridge.handlers.b.a aVar, @NotNull jq.c cVar, @NotNull g gVar) {
        Handler handler;
        Looper looper;
        com.aliexpress.adc.bridge.handlers.c cVarNewInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100224615")) {
            iSurgeon.surgeon$dispatch("-1100224615", new Object[]{this, gVar, cVar, aVar});
            return;
        }
        i.f(cVar, "appController");
        if (cVar.isDisposed()) {
            aVar.a(ADCErrorType.REFERENCE_ERROR, "page is disposed");
            return;
        }
        String str = gVar.b;
        String str2 = gVar.c;
        vp.c bridgeHolder = gVar.a.getBridgeHolder();
        ConcurrentHashMap<String, b> concurrentHashMap = b;
        b bVar = concurrentHashMap.get(str);
        if (bVar == null) {
            aVar.a(ADCErrorType.REFERENCE_ERROR, "module " + str + " not found");
            return;
        }
        C0222a c0222a = bVar.b().get(str2);
        if (c0222a == null) {
            aVar.a(ADCErrorType.REFERENCE_ERROR, "method " + str2 + " not found");
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        i.e(str, AHEWrapperView.MODULE_NAME);
        com.aliexpress.adc.bridge.handlers.c cVarB = bridgeHolder.b(str);
        objectRef.element = cVarB;
        if (cVarB == null) {
            synchronized (this) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1377854520")) {
                    cVarNewInstance = (com.aliexpress.adc.bridge.handlers.c) iSurgeon2.surgeon$dispatch("-1377854520", new Object[]{this, str});
                } else {
                    b bVar2 = concurrentHashMap.get(str);
                    cVarNewInstance = bVar2 != null ? bVar2.a().newInstance() : null;
                }
            }
            objectRef.element = cVarNewInstance;
            if (cVarNewInstance != null) {
                cVarNewInstance.init(gVar.a, null, cVar, str);
                bridgeHolder.c(str, (com.aliexpress.adc.bridge.handlers.c) objectRef.element);
            }
        }
        if (objectRef.element == null) {
            aVar.a(ADCErrorType.REFERENCE_ERROR, "handler is null");
            return;
        }
        c cVar2 = new c(new gh1.b(cVar, aVar, objectRef, c0222a, gVar));
        boolean zC = c0222a.c();
        Handler handler2 = cVar.getHandler();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "966697901")) {
            iSurgeon3.surgeon$dispatch("966697901", new Object[]{this, cVar2, Boolean.valueOf(zC), handler2});
            return;
        }
        if (zC) {
            if (i.a(Looper.myLooper(), Looper.getMainLooper())) {
                cVar2.run();
                return;
            } else {
                handler2.post(cVar2);
                return;
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "782140586")) {
            handler = (Handler) iSurgeon4.surgeon$dispatch("782140586", new Object[]{this});
        } else {
            try {
                if (d == null && (looper = c.getLooper()) != null) {
                    d = new Handler(looper);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            handler = d;
        }
        if (handler != null) {
            handler.post(cVar2);
        } else {
            cVar2.run();
        }
    }

    public final void d(@NotNull Class cls, @NotNull String str) {
        List<C0222a> list;
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638295458")) {
            iSurgeon.surgeon$dispatch("-1638295458", new Object[]{this, str, cls});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2136957961")) {
            bVar = (b) iSurgeon2.surgeon$dispatch("2136957961", new Object[]{this, str, cls});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1282918192")) {
                list = (List) iSurgeon3.surgeon$dispatch("-1282918192", new Object[]{this, cls});
            } else {
                ArrayList arrayList = new ArrayList();
                try {
                    Method[] declaredMethods = cls.getDeclaredMethods();
                    i.e(declaredMethods, "cls.declaredMethods");
                    ArrayList<Method> arrayList2 = new ArrayList();
                    for (Method method : declaredMethods) {
                        if (method.isAnnotationPresent(AdcApi.class)) {
                            arrayList2.add(method);
                        }
                    }
                    for (Method method2 : arrayList2) {
                        AdcApi adcApi = (AdcApi) method2.getAnnotation(AdcApi.class);
                        arrayList.add(new C0222a(adcApi.name(), method2, adcApi.mainThread()));
                    }
                    Result.constructor-impl(l.a);
                    list = arrayList;
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    list = arrayList;
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (C0222a c0222a : list) {
                linkedHashMap.put(c0222a.b(), c0222a);
            }
            bVar = new b(str, linkedHashMap, cls);
        }
        b.put(str, bVar);
    }
}
