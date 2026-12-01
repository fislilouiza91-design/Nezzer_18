package com.aliexpress.android.aeaicart.viewmodel.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0003\u0017\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0014\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/ahe/AHECartAddOnTrackEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lcom/aliexpress/android/aeaicart/viewmodel/ahe/AHECartAddOnTrackEventHandler$c;", "type", InitSecurityBridge.BLANK_STRING, CategoryAheDispatchEventHandler.KEY_EVENT_NAME, "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Lkotlin/l;", "fireTrackEvent", "(Lcom/aliexpress/android/aeaicart/viewmodel/ahe/AHECartAddOnTrackEventHandler$c;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "b", "c", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHECartAddOnTrackEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ADD_ON_JS_TRACK_EVENT_ID = 2;

    @NotNull
    public static final String ADD_ON_JS_TRACK_EVENT_NAME = "add_on_card_click_event";
    public static final long AHE_EVENT_CART_ADDON_TRACK = -8796382398537500045L;
    private static final int MIN_ARGS_COUNT = 3;

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final c a;

        @NotNull
        public final String b;

        @Nullable
        public final JSONObject c;

        public b(@NotNull c cVar, @NotNull String str, @Nullable JSONObject jSONObject) {
            i.f(cVar, "type");
            this.a = cVar;
            this.b = str;
            this.c = jSONObject;
        }

        @Nullable
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "645213592") ? (JSONObject) iSurgeon.surgeon$dispatch("645213592", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1091694781") ? (String) iSurgeon.surgeon$dispatch("1091694781", new Object[]{this}) : this.b;
        }

        @NotNull
        public final c c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2028369105") ? (c) iSurgeon.surgeon$dispatch("-2028369105", new Object[]{this}) : this.a;
        }
    }

    public static abstract class c {

        public static final class a extends c {

            @NotNull
            public static final a a = new a();
        }

        public static final class b extends c {

            @NotNull
            public static final b a = new b();
        }

        /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartAddOnTrackEventHandler$c$c, reason: collision with other inner class name */
        public static final class C0034c extends c {

            @NotNull
            public static final C0034c a = new C0034c();
        }
    }

    private final void fireTrackEvent(c type, String eventName, JSONObject data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309283229")) {
            iSurgeon.surgeon$dispatch("-1309283229", new Object[]{this, type, eventName, data});
        } else {
            if (eventName == null) {
                return;
            }
            EventCenter eventCenterB = EventCenter.b();
            EventBean eventBeanBuild = EventBean.build(EventType.build(ADD_ON_JS_TRACK_EVENT_NAME, 2));
            eventBeanBuild.object = new b(type, eventName, data);
            eventCenterB.d(eventBeanBuild);
        }
    }

    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698352325")) {
            iSurgeon.surgeon$dispatch("698352325", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (event == null || runtimeContext == null || args == null || args.length < 3) {
            return;
        }
        Object obj = args[0];
        String str = obj instanceof String ? (String) obj : null;
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        Object obj2 = args[1];
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (str3 != null) {
            str2 = str3;
        }
        Object obj3 = args[2];
        JSONObject jSONObject = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
        int iHashCode = str.hashCode();
        if (iHashCode == -1926005497) {
            if (str.equals("exposure")) {
                fireTrackEvent(c.C0034c.a, str2, jSONObject);
            }
        } else if (iHashCode == -1349088399) {
            if (str.equals("custom")) {
                fireTrackEvent(c.b.a, str2, jSONObject);
            }
        } else if (iHashCode == 94750088 && str.equals("click")) {
            fireTrackEvent(c.a.a, str2, jSONObject);
        }
    }
}
