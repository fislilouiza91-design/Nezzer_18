package uw;

import android.taobao.windvane.jsbridge.api.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.share.service.IShareService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import o40.h;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();
    public static boolean b;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968588869")) {
            iSurgeon.surgeon$dispatch("968588869", new Object[]{this});
        } else {
            EventCenter.b().e(this, new EventType[]{EventType.build("home_event_ui_render_callback_delay_5000ms", SecExceptionCode.SEC_ERROR_ATLAS_ENC)});
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880121364")) {
            iSurgeon.surgeon$dispatch("880121364", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null) {
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) d.b(strC0, ": receive interactive delay 5000ms"));
                if (hVar.d()) {
                    hVar.a().add("receive interactive delay 5000ms");
                }
            }
            if ("home_event_ui_render_callback_delay_5000ms".equals(eventBean.getEventName())) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-863254031")) {
                    iSurgeon2.surgeon$dispatch("-863254031", new Object[]{this});
                    return;
                }
                if (av0.b.a() || !b) {
                    com.alibaba.droid.ripper.c.getServiceInstance(IShareService.class).getShareChannelList();
                    DeviceEvaluateManager.a.k();
                    a.a.b();
                    b = true;
                }
            }
        }
    }
}
