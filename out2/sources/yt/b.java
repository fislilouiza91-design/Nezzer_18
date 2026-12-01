package yt;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.data.NewUserDataModel;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.orange.OrangeConfig;
import i20.f;
import i20.g;
import i20.h;
import i20.k;
import java.util.HashMap;
import yt.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;
    public static Activity b = null;
    public static Application c = null;
    public static int d = 1;
    public static final f e = new f();

    public static class a implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public void onEventHandler(EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1699205524")) {
                iSurgeon.surgeon$dispatch("1699205524", new Object[]{this, eventBean});
                return;
            }
            if (eventBean == null || !"AccountEvent".equals(eventBean.getEventName())) {
                return;
            }
            int eventId = eventBean.getEventId();
            if (eventId == 100) {
                b.g();
                b.h();
            } else if (eventId == 102 || eventId == 103) {
                d20.a.a.e(null);
            }
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zBooleanValue = false;
        if (InstrumentAPI.support(iSurgeon, "-105833029")) {
            iSurgeon.surgeon$dispatch("-105833029", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1061183520")) {
            iSurgeon2.surgeon$dispatch("-1061183520", new Object[0]);
            return;
        }
        int shopCartCache = com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class).getShopCartCache();
        if ("true".equals(OrangeConfig.getInstance().getConfig("sog", "push_for_newuser", "true"))) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-916979637")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-916979637", new Object[0])).booleanValue();
            } else {
                NewUserDataModel newUserDataModel = (NewUserDataModel) e.d;
                if (newUserDataModel != null) {
                    zBooleanValue = newUserDataModel.isNewUser;
                }
            }
            if (!zBooleanValue || shopCartCache <= 0) {
                return;
            }
            HashMap<String, String> mapA = android.taobao.windvane.jsbridge.c.a("userEvent", "136702_Node_228101_in_1", PhotoPickerActivity.BIZ_CODE, "bizCode_136702");
            mapA.put("tenantId", "aliexpress_intervene");
            mapA.put("channel", "poplayer");
            new i20.a().a(mapA);
        }
    }

    public static int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1426354983") ? ((Integer) iSurgeon.surgeon$dispatch("-1426354983", new Object[0])).intValue() : e.a;
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1337873399") ? (String) iSurgeon.surgeon$dispatch("1337873399", new Object[0]) : e.b;
    }

    public static Activity d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "687167480") ? (Activity) iSurgeon.surgeon$dispatch("687167480", new Object[0]) : b;
    }

    public static void e(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098683917")) {
            iSurgeon.surgeon$dispatch("2098683917", new Object[]{application});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "634737767")) {
            iSurgeon2.surgeon$dispatch("634737767", new Object[]{application, Boolean.TRUE});
            return;
        }
        if (application == null || a) {
            return;
        }
        c = application;
        f();
        g();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "420473025")) {
            iSurgeon3.surgeon$dispatch("420473025", new Object[0]);
        } else {
            EventCenter.b().e(new a(), new EventType[]{EventType.build("AccountEvent", 100)});
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1328583091")) {
            iSurgeon4.surgeon$dispatch("1328583091", new Object[]{c});
        } else {
            c.registerActivityLifecycleCallbacks(new yt.a());
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "2134183866")) {
            iSurgeon5.surgeon$dispatch("2134183866", new Object[0]);
        } else {
            boolean z = System.currentTimeMillis() - ib0.a.c().i("LastTimeUserProfile", 0L) > 17280000;
            if (j61.a.b().k() && z) {
                h();
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1486403470")) {
            iSurgeon6.surgeon$dispatch("1486403470", new Object[0]);
        } else {
            l2.a.b(com.aidc.immortal.a.a).c(new BroadcastReceiver() { // from class: com.aliexpress.android.AEUserPortraitSDK$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-1269650444")) {
                        iSurgeon7.surgeon$dispatch("-1269650444", new Object[]{this, context, intent});
                    } else {
                        b.g();
                    }
                }
            }, p.a("country_changed_broadcast_event"));
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-579766890")) {
            iSurgeon7.surgeon$dispatch("-579766890", new Object[0]);
        } else {
            l2.a.b(com.aidc.immortal.a.a).c(new BroadcastReceiver() { // from class: com.aliexpress.android.AEUserPortraitSDK$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "850636755")) {
                        iSurgeon8.surgeon$dispatch("850636755", new Object[]{this, context, intent});
                    } else {
                        b.g();
                    }
                }
            }, p.a("language_changed_broadcast_event"));
        }
        a = true;
    }

    public static void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168283165")) {
            iSurgeon.surgeon$dispatch("-168283165", new Object[0]);
        } else {
            new i20.c().d();
        }
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282908047")) {
            iSurgeon.surgeon$dispatch("282908047", new Object[0]);
        } else if ("false".equals(OrangeConfig.getInstance().getConfig("placeorder_config", "newRequestEnable", "true"))) {
            new g().b();
        } else {
            new h().b();
        }
    }

    public static void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188861132")) {
            iSurgeon.surgeon$dispatch("1188861132", new Object[0]);
        } else {
            new k().b();
        }
    }

    public static void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74366236")) {
            iSurgeon.surgeon$dispatch("-74366236", new Object[]{Boolean.TRUE});
            return;
        }
        f fVar = e;
        fVar.a = 1;
        fVar.b = null;
    }
}
