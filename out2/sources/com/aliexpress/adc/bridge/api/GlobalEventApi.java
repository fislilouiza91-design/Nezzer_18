package com.aliexpress.adc.bridge.api;

import com.alibaba.aliexpress.featuremanager.o;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import vm.b;
import vm.d;
import vm.e;
import xm.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0003R<\u0010\u0013\u001a*\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000ej\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/adc/bridge/api/GlobalEventApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "addEventListener", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "removeEventListener", "postEvent", "onDestroy", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lvm/b;", "Lkotlin/collections/HashMap;", "subscriberMap", "Ljava/util/HashMap;", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlobalEventApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlobalEventApi.kt\ncom/aliexpress/adc/bridge/api/GlobalEventApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1855#2,2:115\n1855#2:117\n1855#2,2:118\n1856#2:120\n*S KotlinDebug\n*F\n+ 1 GlobalEventApi.kt\ncom/aliexpress/adc/bridge/api/GlobalEventApi\n*L\n67#1:115,2\n105#1:117\n106#1:118,2\n105#1:120\n*E\n"})
public final class GlobalEventApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String ERROR_MSG = "errorMsg";

    @NotNull
    private static final String EVENT = "event";

    @NotNull
    private static final String EVENT_NAME = "eventName";

    @NotNull
    private static final String EXT = "ext";

    @NotNull
    private static final String IS_SUCCESS = "isSuccess";

    @NotNull
    public static final String NAME = "globalEvent";

    @NotNull
    private final HashMap<String, List<b>> subscriberMap = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventStatus addEventListener$lambda$3$lambda$1(com.aliexpress.adc.bridge.handlers.b.a aVar, String str, a aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012593196")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("2012593196", new Object[]{aVar, str, aVar2});
        }
        i.f(aVar, "$callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", str);
        jSONObject.put("ext", aVar2 != null ? aVar2.a() : InitSecurityBridge.BLANK_STRING);
        aVar.onSuccess(jSONObject);
        return EventStatus.SUCCESS;
    }

    @AdcApi(mainThread = true, name = "addEventListener")
    public final void addEventListener(@NotNull JSONObject options, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873370097")) {
            iSurgeon.surgeon$dispatch("-1873370097", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            String string = options.getString(EVENT);
            if (x.f(string)) {
                b bVar = new b(string, new o(callback, string));
                List<b> list = this.subscriberMap.get(string);
                if (list == null) {
                    ArrayList arrayListI = r.i(new b[]{bVar});
                    HashMap<String, List<b>> map = this.subscriberMap;
                    i.e(string, "eventName");
                    map.put(string, arrayListI);
                } else {
                    p.b(list).add(bVar);
                }
                e.a().b(bVar);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IS_SUCCESS, "false");
                jSONObject.put(ERROR_MSG, "eventName is invalid");
                callback.onSuccess(jSONObject);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689102954")) {
            iSurgeon.surgeon$dispatch("1689102954", new Object[]{this});
            return;
        }
        super.onDestroy();
        try {
            Collection<List<b>> collectionValues = this.subscriberMap.values();
            i.e(collectionValues, "subscriberMap.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                i.e(list, "subscriberList");
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    e.a().g((b) it2.next());
                }
            }
            this.subscriberMap.clear();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @AdcApi(mainThread = true, name = "postEvent")
    public final void postEvent(@NotNull JSONObject options, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602579780")) {
            iSurgeon.surgeon$dispatch("-602579780", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            String string = options.getString(EVENT);
            if (x.f(string)) {
                d dVarA = e.a();
                a aVar = new a();
                aVar.a = string;
                aVar.b = options.getJSONObject(InitSecurityBridge.BLANK_STRING);
                dVarA.d(aVar);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IS_SUCCESS, "false");
                jSONObject.put(ERROR_MSG, "eventName is invalid");
                callback.onSuccess(jSONObject);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @AdcApi(mainThread = true, name = "removeEventListener")
    public final void removeEventListener(@NotNull JSONObject options, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748152276")) {
            iSurgeon.surgeon$dispatch("-748152276", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            String string = options.getString(EVENT);
            if (x.f(string)) {
                List<b> list = this.subscriberMap.get(string);
                List<b> list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        e.a().g((b) it.next());
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IS_SUCCESS, "true");
                    jSONObject.put(ERROR_MSG, "succeed");
                    callback.onSuccess(jSONObject);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(IS_SUCCESS, "false");
                jSONObject2.put(ERROR_MSG, "eventName is invalid");
                callback.onSuccess(jSONObject2);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
