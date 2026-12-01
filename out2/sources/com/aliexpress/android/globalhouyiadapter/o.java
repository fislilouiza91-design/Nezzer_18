package com.aliexpress.android.globalhouyiadapter;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.sky.auth.user.pojo.SkyBindPhoneVerifyCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.HouyiEventConstants;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.AddOnGridAdapter;
import com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.AddOnRecommendListPage;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final AtomicBoolean a = new AtomicBoolean(true);
    public final /* synthetic */ BaseApplication b;
    public final /* synthetic */ AEHouyiProcessor c;

    public class a implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Activity a;

        /* JADX INFO: renamed from: com.aliexpress.android.globalhouyiadapter.o$a$a, reason: collision with other inner class name */
        public class C0055a implements b61.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void onBusinessResult(BusinessResult businessResult) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-138676320")) {
                    iSurgeon.surgeon$dispatch("-138676320", new Object[]{this, businessResult});
                } else if (businessResult.isSuccessful() && (businessResult.getData() instanceof PopxListResult)) {
                    EventCenter.b().d(EventBean.build(EventType.build(HouyiEventConstants.ON_FIRST_TIME_GET_POPX_DATA_EVENT, HouyiEventConstants.ON_FIRST_TIME_GET_POPX_DATA_EVENT_ID)));
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ C0055a a;

            public b(C0055a c0055a) {
                this.a = c0055a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1194650487")) {
                    iSurgeon.surgeon$dispatch("-1194650487", new Object[]{this});
                } else {
                    AEHouyiProcessor.s().c0(this.a, true, null);
                }
            }
        }

        public a(Activity activity) {
            this.a = activity;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1383008468")) {
                return iSurgeon.surgeon$dispatch("1383008468", new Object[]{this, bVar});
            }
            o oVar = o.this;
            if (oVar.a.compareAndSet(true, false)) {
                C0055a c0055a = new C0055a();
                if (o.a(oVar, this.a)) {
                    oVar.c.a.postDelayed(new b(c0055a), 1000L);
                    return null;
                }
                AEHouyiProcessor.s().c0(c0055a, true, null);
            }
            return null;
        }
    }

    public o(AEHouyiProcessor aEHouyiProcessor, BaseApplication baseApplication) {
        this.c = aEHouyiProcessor;
        this.b = baseApplication;
    }

    public static boolean a(o oVar, Activity activity) {
        oVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504305977")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1504305977", new Object[]{oVar, activity})).booleanValue();
        }
        String name = activity.getClass().getName();
        return "com.aliexpress.module.navigation.DispatcherActivity".equals(name) || "com.aliexpress.module.navigation.HttpDispatcherActivity".equals(name);
    }

    public final void b(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320016867")) {
            iSurgeon.surgeon$dispatch("1320016867", new Object[]{this, activity});
        } else {
            d61.e.b().b(new a(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(final Activity activity, Bundle bundle) {
        boolean zBooleanValue = true;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703752765")) {
            iSurgeon.surgeon$dispatch("-1703752765", new Object[]{this, activity, bundle});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-782102650")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-782102650", new Object[]{this, activity})).booleanValue();
        } else {
            String name = activity.getClass().getName();
            if (!"com.aliexpress.app.FirstActivity".equals(name) && !"com.aliexpress.component.countrypicker.SelectCountryActivity".equals(name)) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            LogUtil.w("AEHouyiProcessor", "onActivityCreated, needSkipRequestActivity true, activity: " + activity, new Object[0]);
        } else {
            if (com.aliexpress.service.utils.t.n) {
                dh0.o.b.a(new Runnable() { // from class: com.aliexpress.android.globalhouyiadapter.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                ((o) this).b((Activity) activity);
                                break;
                            case 1:
                                AddOnRecommendListPage.d((AddOnRecommendListPage) this, (AddOnGridAdapter.a) activity);
                                break;
                            default:
                                com.aliexpress.sky.user.manager.r.o((SkyBindPhoneVerifyCodeResult) this, (m61.k) activity);
                                break;
                        }
                    }
                });
            } else {
                b(activity);
            }
            this.b.unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658702048")) {
            iSurgeon.surgeon$dispatch("658702048", new Object[]{this, activity});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101484295")) {
            iSurgeon.surgeon$dispatch("2101484295", new Object[]{this, activity});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333002082")) {
            iSurgeon.surgeon$dispatch("333002082", new Object[]{this, activity});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763974822")) {
            iSurgeon.surgeon$dispatch("-763974822", new Object[]{this, activity, bundle});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-481253896")) {
            iSurgeon.surgeon$dispatch("-481253896", new Object[]{this, activity});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690085332")) {
            iSurgeon.surgeon$dispatch("-690085332", new Object[]{this, activity});
        }
    }
}
