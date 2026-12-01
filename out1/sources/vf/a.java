package vf;

import aj1.j;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.q;
import androidx.core.app.v;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.u;
import dh.k;
import dh.p;
import eu0.i;
import java.util.HashMap;
import xf.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f16671a = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: vf.a$a, reason: collision with other inner class name */
    public static class C0217a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16672a = new a();
    }

    public static a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-472747796") ? (a) iSurgeon.surgeon$dispatch("-472747796", new Object[0]) : C0217a.f16672a;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039493327")) {
            iSurgeon.surgeon$dispatch("1039493327", new Object[]{this});
        } else if (i()) {
            sf.a.a("BadgeManager", "clearBadgeNumber");
            l(0, null);
        }
    }

    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1608497855") ? (Context) iSurgeon.surgeon$dispatch("1608497855", new Object[]{this}) : com.aidc.immortal.a.f6247a;
    }

    public final Pair<Integer, Integer> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471910538")) {
            return (Pair) iSurgeon.surgeon$dispatch("-471910538", new Object[]{this});
        }
        try {
            return new Pair<>(Integer.valueOf(b.b(-1, "badge_number")), Integer.valueOf(b.b(-1, "badge_max_number")));
        } catch (Exception e10) {
            j("getBadgeInfoFromSp_Error", e10);
            sf.a.b("BadgeManager", "getBadgeInfoFromSp return 0,0");
            return new Pair<>(0, 0);
        }
    }

    public final int d() {
        StatusBarNotification[] activeNotifications;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240615502")) {
            return ((Integer) iSurgeon.surgeon$dispatch("240615502", new Object[]{this})).intValue();
        }
        try {
            NotificationManager notificationManager = (NotificationManager) com.aidc.immortal.a.f6247a.getSystemService("notification");
            if (Build.VERSION.SDK_INT < 23 || (activeNotifications = notificationManager.getActiveNotifications()) == null) {
                return 0;
            }
            int i10 = 0;
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (statusBarNotification.getId() != Integer.MAX_VALUE) {
                    i10++;
                }
            }
            return i10;
        } catch (Exception e10) {
            j("getCurrentNotificationCount", e10);
            return 0;
        }
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686758547")) {
            return (String) iSurgeon.surgeon$dispatch("-686758547", new Object[]{this});
        }
        return "process:" + u.c(b()) + ",thread:" + Thread.currentThread().getName();
    }

    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359723167")) {
            return (String) iSurgeon.surgeon$dispatch("359723167", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.f16671a)) {
            return this.f16671a;
        }
        try {
            PackageManager packageManager = b().getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setPackage(b().getPackageName());
            intent.addCategory("android.intent.category.LAUNCHER");
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
            if (resolveInfoResolveActivity == null) {
                resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            }
            if (resolveInfoResolveActivity == null) {
                return "com.aliexpress.app.FirstActivity";
            }
            this.f16671a = resolveInfoResolveActivity.activityInfo.name;
            return this.f16671a;
        } catch (Exception e10) {
            j("getLauncherClassName", e10);
            return "com.aliexpress.app.FirstActivity";
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1802570398")) {
            iSurgeon.surgeon$dispatch("1802570398", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        sf.a.a("BadgeManager", "BadgeManager initialize,thread:" + e());
        try {
            int iD = d();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2124243751")) {
                iSurgeon2.surgeon$dispatch("2124243751", new Object[]{this, Integer.valueOf(iD), 9});
            } else {
                try {
                    b.g("badge_number", iD);
                    b.g("badge_max_number", 9);
                } catch (Exception e10) {
                    j("setBadgeInfoToSp", e10);
                }
            }
            HashMap map = new HashMap();
            map.put("enableBadge", k.m() + CodeInputView.EMPTY_TEXT);
            map.put("thread", e());
            map.put("userGrowthSingleOS", "Android_Badge");
            map.put("gabParams", "desktop_corner_mark_v2");
            p.a("AndroidBadge", map);
            j.d("Page_Badge", "AndroidBadge", map);
            sf.a.a("BadgeManager", "maxBadgeNumber:9");
        } catch (Exception e11) {
            i.a("BadgeManager_initialize", e11);
            sf.a.a("BadgeManager", "get maxBadgeNumber error:" + e11.getMessage());
        }
        sf.a.a("BadgeManager", "BadgeManager initialize cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524204621")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-524204621", new Object[]{this})).booleanValue();
        }
        return k.m() && "samsung".equals(Build.MANUFACTURER);
    }

    public final void j(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513472094")) {
            iSurgeon.surgeon$dispatch("-513472094", new Object[]{this, str, exc});
            return;
        }
        HashMap map = new HashMap();
        sf.a.b("BadgeManager", "reportTryCatch error:" + exc.getMessage());
        q.d(exc, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
        j.f("Page_Badge", str, map);
    }

    public final void k(v vVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663486270")) {
            iSurgeon.surgeon$dispatch("663486270", new Object[]{this, vVar});
        } else if (i()) {
            sf.a.a("BadgeManager", "setBadgeConfig，thread:" + e());
            vVar.f1743j = Math.min(d() + 1, ((Integer) c().second).intValue());
        }
    }

    public final void l(int i10, Notification notification) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350964940")) {
            iSurgeon.surgeon$dispatch("-1350964940", new Object[]{this, notification, Integer.valueOf(i10)});
            return;
        }
        sf.a.a("BadgeManager", "updateBadgeNumber thread " + e() + ",notification," + notification + ",badgeNumber:" + i10);
        if (!i()) {
            sf.a.a("BadgeManager", "disable badge");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1366835532")) {
            iSurgeon2.surgeon$dispatch("-1366835532", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
            intent.putExtra("badge_count", i10);
            intent.putExtra("badge_count_package_name", b().getPackageName());
            intent.putExtra("badge_count_class_name", g());
            b().sendBroadcast(intent);
        } catch (Exception e10) {
            j("SetDefaultBadgeNumber_Error", e10);
        }
    }

    public final void m(Notification notification) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151959121")) {
            iSurgeon.surgeon$dispatch("-1151959121", new Object[]{this, notification});
            return;
        }
        sf.a.a("BadgeManager", "updateBadgeNumber thread:" + e() + ",notification:" + notification);
        if (i()) {
            l(Math.min(d(), ((Integer) c().second).intValue()), notification);
        }
    }
}
