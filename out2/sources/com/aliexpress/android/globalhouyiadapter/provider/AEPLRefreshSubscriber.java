package com.aliexpress.android.globalhouyiadapter.provider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.a;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s30.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/provider/AEPLRefreshSubscriber;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "subscribe", InitSecurityBridge.BLANK_STRING, "TAG", "Ljava/lang/String;", "global-houyi-adapter_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AEPLRefreshSubscriber implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final AEPLRefreshSubscriber INSTANCE = new AEPLRefreshSubscriber();

    @NotNull
    private static final String TAG = "AEPLRefreshSubscriber";

    private AEPLRefreshSubscriber() {
    }

    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1781978737")) {
            iSurgeon.surgeon$dispatch("1781978737", new Object[]{this, event});
            return;
        }
        LogUtil.d(TAG, "onEventHandler, eventName: %s, eventId: %d", event == null ? null : event.getEventName(), event == null ? null : Integer.valueOf(event.getEventId()));
        boolean zEquals = "true".equals(OrangeConfig.getInstance().getConfig(InitSecurityBridge.ORANGE_APP_CONFIG_GROUP, "should_clear_pop_when_login_changed", "true"));
        if (i.a(event == null ? null : event.getEventName(), "AccountEvent") && zEquals) {
            c.c().a().clear();
            AEHouyiProcessor.s().d0(InitSecurityBridge.BLANK_STRING, new HashMap(), true);
        }
        IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
        if (iGlobalHouyiService == null) {
            return;
        }
        iGlobalHouyiService.syncPopLayerRule(null);
    }

    public final void subscribe() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408362290")) {
            iSurgeon.surgeon$dispatch("-408362290", new Object[]{this});
            return;
        }
        EventCenter.b().e(this, new EventType[]{EventType.build("AccountEvent", 100)});
        EventCenter.b().e(this, new EventType[]{EventType.build("AccountEvent", 102)});
        EventCenter.b().e(this, new EventType[]{EventType.build("APP_SETTING_CHANGE", SecExceptionCode.SEC_ERROR_DYN_ENC)});
        EventCenter.b().e(this, new EventType[]{EventType.build("APP_SETTING_CHANGE", SecExceptionCode.SEC_ERROR_DYN_STORE)});
    }
}
