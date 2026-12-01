package ah;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.z;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f122a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f123b;

    public static kotlin.l a(Application application, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175733669")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-175733669", new Object[]{application, eVar});
        }
        kotlin.jvm.internal.i.f(application, "$context");
        try {
            if (dh.k.q()) {
                int iA = dh.c.a(application);
                int iB = dh.c.b(application);
                String strC = dh.c.c(application);
                HashMap map = new HashMap();
                map.put("batteryLevel", String.valueOf(iA));
                map.put("batteryStatus", String.valueOf(iB));
                map.put("dockStatus", strC.toString());
                String name = Thread.currentThread().getName();
                kotlin.jvm.internal.i.e(name, "currentThread().name");
                map.put("threadName", name);
                aj1.j.d("Page_Push", "AEUGBatteryState", map);
            }
        } catch (Exception e10) {
            eu0.i.a("TrackNotificationSettingHelper_trackDeviceEvents", e10);
        }
        return kotlin.l.a;
    }

    public static final void b(Application application) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038778747")) {
            iSurgeon.surgeon$dispatch("2038778747", new Object[]{f122a, application});
        } else {
            d61.e.b().b(new w(application, i10));
        }
    }

    public static final void c(Application application) {
        y yVar = f122a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929836632")) {
            iSurgeon.surgeon$dispatch("929836632", new Object[]{yVar, application});
            return;
        }
        if (f123b) {
            return;
        }
        f123b = true;
        HashMap map = new HashMap();
        if (!kg.c.a()) {
            z zVar = new z(application);
            map.put("isPushOpen", String.valueOf(zVar.a()));
            map.put("pushImportance", String.valueOf(Build.VERSION.SDK_INT >= 24 ? z.a.b(zVar.f1778b) : AgooPushMessageRecallInfo.STATUS_BAR_CLICK));
            aj1.j.e("PushSetting", map);
            return;
        }
        NotificationManager notificationManager = (NotificationManager) ContextCompat.d(application, NotificationManager.class);
        if (notificationManager != null) {
            map.put("isPushOpen", String.valueOf(notificationManager.areNotificationsEnabled()));
            map.put("isFloatWindowOpen", String.valueOf(Settings.canDrawOverlays(application)));
            if (Build.VERSION.SDK_INT >= 34) {
                map.put("isFullScreenIntentOpen", String.valueOf(notificationManager.canUseFullScreenIntent()));
            }
            map.put("isReadCalendarOpen", String.valueOf(ContextCompat.a(application, "android.permission.READ_CALENDAR") == 0));
            map.put("isWriteCalendarOpen", String.valueOf(ContextCompat.a(application, "android.permission.WRITE_CALENDAR") == 0));
            List notificationChannels = notificationManager.getNotificationChannels();
            if (notificationChannels == null || notificationChannels.size() <= 0) {
                return;
            }
            Iterator it = notificationChannels.iterator();
            while (it.hasNext()) {
                NotificationChannel notificationChannelB = d.b(it.next());
                HashMap map2 = new HashMap();
                map2.putAll(map);
                String id = notificationChannelB.getId();
                kotlin.jvm.internal.i.e(id, "channel.id");
                map2.put("notificationChannel", id);
                map2.put("channelImportance", String.valueOf(notificationChannelB.getImportance()));
                aj1.j.e("PushSetting", map2);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1967295530")) {
                iSurgeon2.surgeon$dispatch("1967295530", new Object[]{yVar, notificationChannels});
                return;
            }
            try {
                HashMap map3 = new HashMap();
                map3.put("isPushOpen", String.valueOf(new z(com.aidc.immortal.a.f6247a).a()));
                Iterator it2 = notificationChannels.iterator();
                while (it2.hasNext()) {
                    NotificationChannel notificationChannelB2 = d.b(it2.next());
                    map3.put(kotlin.jvm.internal.i.l("_badgeSetting", notificationChannelB2.getId()), String.valueOf(notificationChannelB2.canShowBadge()));
                    map3.put(kotlin.jvm.internal.i.l("_soundSetting", notificationChannelB2.getId()), String.valueOf(notificationChannelB2.getSound() != null));
                    map3.put(kotlin.jvm.internal.i.l("_vibrationSetting", notificationChannelB2.getId()), String.valueOf(notificationChannelB2.shouldVibrate()));
                    map3.put(kotlin.jvm.internal.i.l("_lockScreenSetting", notificationChannelB2.getId()), String.valueOf(notificationChannelB2.getLockscreenVisibility() == 0));
                    if (Build.VERSION.SDK_INT >= 29) {
                        map3.put(kotlin.jvm.internal.i.l("_bubbleSetting", notificationChannelB2.getId()), String.valueOf(notificationChannelB2.canBubble()));
                    }
                }
                aj1.j.e("PUSH_STATUS", map3);
            } catch (Exception e10) {
                eu0.i.a("TrackNotificationSettingHelper_trackPushSettingDetailInfo", e10);
                HashMap map4 = new HashMap();
                map4.put(AHESnapshotModel.KEY_ERROR_MSG, kotlin.jvm.internal.i.l(e10, "trackPushDetailInfo error:"));
                aj1.j.e("PUSH_STATUS ERROR", map4);
            }
        }
    }

    public final void d(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711647002")) {
            iSurgeon.surgeon$dispatch("1711647002", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "context");
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        if (g0.b(aEApp)) {
            if (aEApp == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
            }
            aEApp.registerApplicationCallbacks(new x(application));
        }
    }
}
