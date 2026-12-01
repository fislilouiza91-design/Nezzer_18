package com.aliexpress.android.aesearch.category.module.ahe;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.handler.AHEAeSearchDispatchEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/ahe/CategoryAheDispatchEventHandler;", "Lcom/aliexpress/android/aesearch/common/ahe/handler/AHEAeSearchDispatchEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryAheDispatchEventHandler extends AHEAeSearchDispatchEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final a Companion = new a();

    @Deprecated
    @NotNull
    public static final String KEY_EVENT_NAME = "eventName";

    @Deprecated
    @NotNull
    public static final String KEY_EVENT_PARAMS = "eventParams";

    public static final class a {
    }

    @Override // com.aliexpress.android.aesearch.common.ahe.handler.AHEAeSearchDispatchEventHandler
    public void handleEvent(@NotNull c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        boolean zA = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22378244")) {
            iSurgeon.surgeon$dispatch("-22378244", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(runtimeContext, "runtimeContext");
        Object objP = args != null ? o.p(0, args) : null;
        JSONObject jSONObject = objP instanceof JSONObject ? (JSONObject) objP : null;
        r0 r0VarA0 = runtimeContext.a0();
        yw.a aVar = r0VarA0 instanceof yw.a ? (yw.a) r0VarA0 : null;
        if (jSONObject != null && aVar != null) {
            zA = aVar.T().a(jSONObject.getJSONObject(KEY_EVENT_PARAMS), jSONObject.getString(KEY_EVENT_NAME));
        }
        if (zA) {
            return;
        }
        super.handleEvent(event, args, runtimeContext);
    }
}
