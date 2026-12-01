package sf;

import ah.y;
import aj1.j;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.p;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.PushPullUpWorker;
import com.alibaba.aliexpresshd.receiver.NotificationUserDeletedReceiver;
import com.alibaba.aliexpresshd.util.sensitivity.UserSensitivityManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.service.utils.a;
import com.aliexpress.service.utils.u;
import dh.k;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.honor.HonorRegister;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sf.g;
import vg.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f15816b = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f15819e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f15815a = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Handler f15817c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final NotificationUserDeletedReceiver f15818d = new NotificationUserDeletedReceiver();

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681182748")) {
            iSurgeon.surgeon$dispatch("-1681182748", new Object[0]);
        } else {
            if (f15819e) {
                return;
            }
            UserSensitivityManager.f8845b.a().b();
            dh.a.b("enter");
            f15819e = true;
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963609014")) {
            iSurgeon.surgeon$dispatch("-963609014", new Object[0]);
        } else {
            wf.b.f();
        }
    }

    public static final void c(AEApp aEApp) {
        boolean zBooleanValue = true;
        i iVar = f15815a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962235577")) {
            iSurgeon.surgeon$dispatch("-962235577", new Object[]{iVar, aEApp});
            return;
        }
        HashMap map = new HashMap();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1623416570")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1623416570", new Object[]{iVar, aEApp})).booleanValue();
        } else {
            boolean z10 = (aEApp.getResources().getConfiguration().screenLayout & 15) == 4;
            boolean z11 = (aEApp.getResources().getConfiguration().screenLayout & 15) == 3;
            if (!z10 && !z11) {
                zBooleanValue = false;
            }
        }
        map.put("isTablet", zBooleanValue ? "true" : "false");
        j.e("Track_Tablet_Device", map);
    }

    public final void d(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294604970")) {
            iSurgeon.surgeon$dispatch("-1294604970", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "context");
        wf.f.a().c(new k61.c(1));
        boolean zA = ib0.a.c().a("push_safe_switch", false);
        boolean zA2 = kg.a.a();
        a.a("push_flow_", "init push manager switch = " + zA + ", isChannelProcess = " + zA2);
        if (zA2 && zA) {
            a.a("push_flow_", "init push inner");
            TimeTracer.TimeRecord timeRecordA = TimeTracer.a("PushInitManager inner channel cost");
            com.alibaba.aliexpresshd.notification.headsup.scene.c.b().a();
            com.alibaba.aliexpresshd.notification.headsup.scene.c.b().d(application);
            wf.c.d(application);
            wf.e.j(application);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1931225970")) {
                iSurgeon2.surgeon$dispatch("-1931225970", new Object[]{this, application});
            } else {
                try {
                    IntentFilter intentFilter = new IntentFilter("com.alibaba.aliexpresshd.notification.delete.action");
                    int i10 = Build.VERSION.SDK_INT;
                    NotificationUserDeletedReceiver notificationUserDeletedReceiver = f15818d;
                    if (i10 >= 33) {
                        application.registerReceiver(notificationUserDeletedReceiver, intentFilter, 4);
                    } else {
                        application.registerReceiver(notificationUserDeletedReceiver, intentFilter);
                    }
                } catch (Throwable th2) {
                    HashMap map = new HashMap();
                    map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
                    j.f("Page_Push", "registerNotificationDeleteReceiver_Error", map);
                }
            }
            PushPullUpWorker.f8129a.b();
            TimeTracer.b(timeRecordA);
            a.a("push_flow_", kotlin.jvm.internal.i.l(Long.valueOf(timeRecordA.getTime()), "init push inner cost "));
        }
        HonorRegister.register(application);
        k.j();
        dh.g.b();
        y.f122a.d(application);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1476135507")) {
            iSurgeon3.surgeon$dispatch("1476135507", new Object[]{this, application});
        } else {
            l2.a.b(application).c(new BroadcastReceiver() { // from class: com.alibaba.aliexpresshd.PushInitManager$listenMainProcessLanguageChanged$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-78667513")) {
                        iSurgeon4.surgeon$dispatch("-78667513", new Object[]{this, context2, intent});
                        return;
                    }
                    if ("language_changed_broadcast_event".equals(intent == null ? null : intent.getAction())) {
                        boolean zP = a.p(context2);
                        StringBuilder sbA = g.a("language_changed_broadcast_event isRtl:", ",process:", zP);
                        sbA.append((Object) u.c(context2));
                        sf.a.a("PushInitManager", sbA.toString());
                        d.b(zP);
                    }
                }
            }, p.a("language_changed_broadcast_event"));
        }
        ug.a.g().k();
        vf.a.f().h();
        xg.g.l();
        if (u.a(application)) {
            vg.d.b(com.aliexpress.service.utils.a.p(application));
            dh.e.f12923a.f();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1817621604")) {
                iSurgeon4.surgeon$dispatch("1817621604", new Object[]{this, application});
            } else {
                lf.b bVar = lf.b.f14604a;
                if (lf.b.b()) {
                    a.a("PushInitManager", "push module has installed");
                    j.d("Page_Push", "Push_Module_Installed", (Map) null);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a.a("PushInitManager", kotlin.jvm.internal.i.l(Long.valueOf(jCurrentTimeMillis), "listenPushModuleDownloadStatus start:"));
                    com.alibaba.aliexpress.featuremanager.p.a aVar = com.alibaba.aliexpress.featuremanager.p.f7672n;
                    AEApp aEApp = com.aidc.immortal.a.f6247a;
                    kotlin.jvm.internal.i.e(aEApp, "getContext()");
                    aVar.a(aEApp).a(new h(application, jCurrentTimeMillis));
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-601843945")) {
                iSurgeon5.surgeon$dispatch("-601843945", new Object[]{this});
            } else {
                f15817c.postDelayed(new c(), 3000L);
            }
            application.registerActivityLifecycleCallbacks(new f(application));
        }
        HashMap map2 = new HashMap();
        map2.put("bizCode", "launchTask");
        map2.put("sceneCode", "pushTask");
        j.e("AEUGBizTriggerEvent", map2);
    }
}
