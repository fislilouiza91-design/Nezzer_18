package com.aliexpress.android.tracking.ui.ahe.jscall;

import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/tracking/ui/ahe/jscall/AHETrackingListJSCall;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "<init>", "()V", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "context", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "callBackContext", "Lkotlin/l;", "trackingListChange", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/jscore/sdk/api/AHECallBackContext;)V", "Companion", "a", "b", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "shippingTrackingAHEModule")
public final class AHETrackingListJSCall extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final List<b> expandListeners = new ArrayList();

    /* JADX INFO: renamed from: com.aliexpress.android.tracking.ui.ahe.jscall.AHETrackingListJSCall$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@NotNull b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1200506664")) {
                iSurgeon.surgeon$dispatch("-1200506664", new Object[]{this, bVar});
                return;
            }
            i.f(bVar, "listener");
            synchronized (AHETrackingListJSCall.expandListeners) {
                AHETrackingListJSCall.expandListeners.add(bVar);
            }
        }

        @JvmStatic
        public final void b(@NotNull b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2034446377")) {
                iSurgeon.surgeon$dispatch("-2034446377", new Object[]{this, bVar});
                return;
            }
            i.f(bVar, "listener");
            synchronized (AHETrackingListJSCall.expandListeners) {
                AHETrackingListJSCall.expandListeners.remove(bVar);
            }
        }
    }

    public interface b {
        void a(@Nullable JSONObject jSONObject);
    }

    @JvmStatic
    public static final void registerListener(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712062944")) {
            iSurgeon.surgeon$dispatch("-712062944", new Object[]{bVar});
        } else {
            INSTANCE.a(bVar);
        }
    }

    @JvmStatic
    public static final void removeListener(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931144929")) {
            iSurgeon.surgeon$dispatch("-1931144929", new Object[]{bVar});
        } else {
            INSTANCE.b(bVar);
        }
    }

    @JSExport
    public final void trackingListChange(@Nullable AHEJSContext context, @Nullable JSONObject params, @Nullable AHECallBackContext callBackContext) {
        List listI0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543756380")) {
            iSurgeon.surgeon$dispatch("-1543756380", new Object[]{this, context, params, callBackContext});
            return;
        }
        List<b> list = expandListeners;
        synchronized (list) {
            listI0 = y.i0(list);
        }
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            try {
                ((b) it.next()).a(params);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }
}
