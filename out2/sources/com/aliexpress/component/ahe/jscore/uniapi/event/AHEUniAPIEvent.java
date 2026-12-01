package com.aliexpress.component.ahe.jscore.uniapi.event;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import l2.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J&\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J&\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007R9\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/event/AHEUniAPIEvent;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "broadcastReceiverMap", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Ljava/lang/ref/SoftReference;", "Landroid/content/BroadcastReceiver;", "Lkotlin/collections/HashMap;", "getBroadcastReceiverMap", "()Ljava/util/HashMap;", "fireEvent", InitSecurityBridge.BLANK_STRING, "jsContext", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "params", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "registerEvent", "unregisterEvent", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "event", priority = 99)
public final class AHEUniAPIEvent extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final HashMap<String, SoftReference<BroadcastReceiver>> broadcastReceiverMap = new HashMap<>();

    @JSExport
    @Nullable
    public final Object fireEvent(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781424199")) {
            return iSurgeon.surgeon$dispatch("-781424199", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        Serializable jSONObject = params == null ? null : params.getJSONObject("param");
        if (string != null) {
            Intent intent = new Intent(string);
            if (jSONObject != null) {
                intent.putExtra("param", jSONObject);
            }
            a.b(jsContext).d(intent);
        }
        return null;
    }

    @NotNull
    public final HashMap<String, SoftReference<BroadcastReceiver>> getBroadcastReceiverMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-838185509") ? (HashMap) iSurgeon.surgeon$dispatch("-838185509", new Object[]{this}) : this.broadcastReceiverMap;
    }

    @JSExport
    @Nullable
    public final Object registerEvent(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable final AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538315546")) {
            return iSurgeon.surgeon$dispatch("-538315546", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        if (string != null) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.aliexpress.component.ahe.jscore.uniapi.event.AHEUniAPIEvent$registerEvent$1$broadcastReceiver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-389090378")) {
                        iSurgeon2.surgeon$dispatch("-389090378", new Object[]{this, context, intent});
                        return;
                    }
                    Serializable serializableExtra = intent == null ? null : intent.getSerializableExtra("param");
                    AHECallBackContext aHECallBackContext = callback;
                    if (aHECallBackContext == null) {
                        return;
                    }
                    AHECallBackContext.onResult$default(aHECallBackContext, serializableExtra, (Integer) null, (String) null, 6, (Object) null);
                }
            };
            a.b(jsContext).c(broadcastReceiver, new IntentFilter(string));
            getBroadcastReceiverMap().put(string, new SoftReference<>(broadcastReceiver));
        }
        return null;
    }

    @JSExport
    @Nullable
    public final Object unregisterEvent(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910601087")) {
            return iSurgeon.surgeon$dispatch("1910601087", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        SoftReference<BroadcastReceiver> softReference = this.broadcastReceiverMap.get(params == null ? null : params.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME));
        BroadcastReceiver broadcastReceiver = softReference == null ? null : softReference.get();
        if (broadcastReceiver == null) {
            return null;
        }
        a.b(jsContext).e(broadcastReceiver);
        return null;
    }
}
