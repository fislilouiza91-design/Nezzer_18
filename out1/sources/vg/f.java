package vg;

import aj1.j;
import android.app.PendingIntent;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.v;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.push.pojo.NotificationCustomResult;
import com.alibaba.aliexpresshd.receiver.NotificationReceiver;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.framework.api.pojo.PushMessage;
import dh.p;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f16673a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final AtomicInteger f16674b = new AtomicInteger(0);

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f16675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ScheduledExecutorService f16676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RemoteViews f16677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ qg.a f16678d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f16679e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f16680f;

        public a(long j10, ScheduledExecutorService scheduledExecutorService, RemoteViews remoteViews, qg.a aVar, long j11, long j12) {
            this.f16676b = scheduledExecutorService;
            this.f16677c = remoteViews;
            this.f16678d = aVar;
            this.f16679e = j11;
            this.f16680f = j12;
            this.f16675a = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2033946950")) {
                iSurgeon.surgeon$dispatch("2033946950", new Object[]{this});
                return;
            }
            long j10 = this.f16675a;
            if (j10 > 0) {
                this.f16675a = j10 - ((long) 1000);
                return;
            }
            this.f16676b.shutdownNow();
            this.f16677c.setViewVisibility(2131362768, 8);
            this.f16678d.b();
            StringBuilder sb2 = new StringBuilder();
            long j11 = this.f16679e;
            sb2.append(j11);
            sb2.append(" countdown end ");
            sf.a.a("UIHelper", sb2.toString());
            HashMap map = new HashMap();
            map.put("targetTimestampSecond", String.valueOf(j11));
            map.put("countdownSecond", String.valueOf(this.f16680f));
            p.a("Push_Custom_UI_CountDownEnd", map);
            j.d("Page_Push", "Push_Custom_UI_CountDownEnd", map);
        }
    }

    @JvmStatic
    @RequiresApi(api = 23)
    @NotNull
    public static final RemoteViews c(boolean z10, @NotNull NotificationCustomResult notificationCustomResult, @NotNull PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044447976")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("-1044447976", new Object[]{Boolean.valueOf(z10), notificationCustomResult, pushMessageExt, Integer.valueOf(i10)});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i10), "generate328TypeCollapseContentViews,notificationId:"));
        Context context = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), 2131560570);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent(context, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), z10 ? 2131560568 : 2131560566);
        d.a(remoteViews2, 2131363524);
        f fVar = f16673a;
        fVar.v(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.w(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.s(notificationCustomResult, remoteViews2, z10, context);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        if (q(aEApp)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        remoteViews.addView(2131365226, remoteViews2);
        fVar.a(context, notificationCustomResult.getGifValue(), remoteViews, i10);
        return remoteViews;
    }

    @JvmStatic
    @RequiresApi(api = 23)
    @NotNull
    public static final RemoteViews d(boolean z10, @NotNull NotificationCustomResult notificationCustomResult, @NotNull PushMessageExt pushMessageExt, int i10, @NotNull ConcurrentHashMap<String, Object> concurrentHashMap, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982989745")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("982989745", new Object[]{Boolean.valueOf(z10), notificationCustomResult, pushMessageExt, Integer.valueOf(i10), concurrentHashMap, str});
        }
        sf.a.a("UIHelper", "generate328TypeExpandContentViews,isStatic:" + z10 + ",notificationId:" + i10 + ",finalBgExpUrl:" + ((Object) str));
        Context context = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), 2131560570);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent(context, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), z10 ? 2131560569 : 2131560567);
        d.a(remoteViews2, 2131363524);
        f fVar = f16673a;
        fVar.v(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.w(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.s(notificationCustomResult, remoteViews2, z10, context);
        if (!TextUtils.isEmpty(str) && (concurrentHashMap.get(str) instanceof Bitmap)) {
            remoteViews2.setImageViewBitmap(2131364064, (Bitmap) concurrentHashMap.get(str));
        }
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        if (q(aEApp)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        remoteViews.addView(2131365226, remoteViews2);
        return remoteViews;
    }

    @JvmStatic
    @NotNull
    public static final RemoteViews e(@NotNull NotificationCustomResult notificationCustomResult, @NotNull PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "655874673")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("655874673", new Object[]{notificationCustomResult, pushMessageExt, Integer.valueOf(i10)});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i10), "generate618ShanLiangTypeCollapseContentViews,notificationId:"));
        Context context = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), 2131560570);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent(context, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), 2131560571);
        d.a(remoteViews2, 2131363524);
        f fVar = f16673a;
        fVar.v(notificationCustomResult, remoteViews2, pushMessageExt);
        if (i.a(Locale.getDefault().getLanguage(), "ar")) {
            remoteViews2.setTextViewTextSize(2131368062, 2, 14.0f);
        } else {
            remoteViews2.setTextViewTextSize(2131368062, 2, 15.0f);
        }
        fVar.w(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.s(notificationCustomResult, remoteViews2, false, context);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        if (q(aEApp)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        remoteViews.addView(2131365226, remoteViews2);
        fVar.a(context, notificationCustomResult.getGifValue(), remoteViews, i10);
        return remoteViews;
    }

    @JvmStatic
    @NotNull
    public static final RemoteViews f(@NotNull NotificationCustomResult notificationCustomResult, @NotNull PushMessageExt pushMessageExt, int i10, @NotNull ConcurrentHashMap<String, Object> concurrentHashMap, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087221052")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("-2087221052", new Object[]{notificationCustomResult, pushMessageExt, Integer.valueOf(i10), concurrentHashMap, str});
        }
        sf.a.a("UIHelper", "generate618ShanLiangTypeExpandContentViews,notificationId:" + i10 + ",finalBgExpUrl:" + ((Object) str));
        Context context = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), 2131560570);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent(context, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), 2131560572);
        d.a(remoteViews2, 2131363524);
        f fVar = f16673a;
        fVar.v(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.w(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.s(notificationCustomResult, remoteViews2, false, context);
        if (!TextUtils.isEmpty(str) && (concurrentHashMap.get(str) instanceof Bitmap)) {
            remoteViews2.setImageViewBitmap(2131364064, (Bitmap) concurrentHashMap.get(str));
        }
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        if (q(aEApp)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        remoteViews.addView(2131365226, remoteViews2);
        return remoteViews;
    }

    @JvmStatic
    @NotNull
    public static final RemoteViews g(@NotNull NotificationCustomResult notificationCustomResult, @NotNull PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546935764")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("546935764", new Object[]{notificationCustomResult, pushMessageExt, Integer.valueOf(i10)});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i10), "generate618TypeCollapseContentViews,notificationId:"));
        Context context = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), 2131560570);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent(context, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), 2131560573);
        d.a(remoteViews2, 2131363524);
        f fVar = f16673a;
        fVar.v(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.w(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.s(notificationCustomResult, remoteViews2, false, context);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        if (q(aEApp)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        remoteViews.addView(2131365226, remoteViews2);
        fVar.a(context, notificationCustomResult.getGifValue(), remoteViews, i10);
        return remoteViews;
    }

    @JvmStatic
    @NotNull
    public static final RemoteViews h(@NotNull NotificationCustomResult notificationCustomResult, @NotNull PushMessageExt pushMessageExt, int i10, @NotNull ConcurrentHashMap<String, Object> concurrentHashMap, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998996185")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("-1998996185", new Object[]{notificationCustomResult, pushMessageExt, Integer.valueOf(i10), concurrentHashMap, str});
        }
        sf.a.a("UIHelper", "generate618TypeExpandContentViews,notificationId:" + i10 + ",finalBgExpUrl:" + ((Object) str));
        Context context = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), 2131560570);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent(context, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), 2131560574);
        d.a(remoteViews2, 2131363524);
        f fVar = f16673a;
        fVar.v(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.w(notificationCustomResult, remoteViews2, pushMessageExt);
        fVar.s(notificationCustomResult, remoteViews2, false, context);
        if (!TextUtils.isEmpty(str) && (concurrentHashMap.get(str) instanceof Bitmap)) {
            remoteViews2.setImageViewBitmap(2131364064, (Bitmap) concurrentHashMap.get(str));
        }
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        if (q(aEApp)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        remoteViews.addView(2131365226, remoteViews2);
        return remoteViews;
    }

    @JvmStatic
    @RequiresApi(api = 23)
    @NotNull
    public static final RemoteViews i(@NotNull v vVar, @NotNull qg.a aVar, @NotNull NotificationCustomResult notificationCustomResult, int i10, @NotNull ConcurrentHashMap<String, Object> concurrentHashMap, @Nullable String str, @Nullable String str2) {
        NotificationCustomResult notificationCustomResult2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815996297")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("-815996297", new Object[]{vVar, aVar, notificationCustomResult, Integer.valueOf(i10), concurrentHashMap, str, str2});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i10), "generateCollapseContentViewsWithCountdown,notificationId:"));
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(aEApp.getPackageName(), 2131560583);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent((Context) aEApp, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(aEApp, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(aEApp.getPackageName(), 2131560579);
        d.a(remoteViews2, 2131363524);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        f fVar = f16673a;
        fVar.u(2131364116, str, concurrentHashMap, remoteViews2, 48);
        fVar.u(2131364425, str2, concurrentHashMap, remoteViews2, 48);
        AEApp aEApp2 = com.aidc.immortal.a.f6247a;
        i.e(aEApp2, "getContext()");
        if (q(aEApp2)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        if (notificationCustomResult.getMainTitle() == null || TextUtils.isEmpty(notificationCustomResult.getMainTitle().getValue())) {
            notificationCustomResult2 = notificationCustomResult;
            fVar.y(notificationCustomResult2);
        } else {
            if (notificationCustomResult.getSubTitle() == null) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle = notificationCustomResult.getMainTitle();
                i.e(mainTitle, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle);
            } else if (TextUtils.isEmpty(notificationCustomResult.getSubTitle().getValue())) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle2 = notificationCustomResult.getMainTitle();
                i.e(mainTitle2, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle2);
            } else {
                remoteViews2.setViewVisibility(2131367574, 8);
                NotificationCustomResult.TitleResult mainTitle3 = notificationCustomResult.getMainTitle();
                i.e(mainTitle3, "customResult.mainTitle");
                x(remoteViews2, 2131367573, mainTitle3);
                NotificationCustomResult.TitleResult subTitle = notificationCustomResult.getSubTitle();
                i.e(subTitle, "customResult.subTitle");
                x(remoteViews2, 2131368018, subTitle);
            }
            NotificationCustomResult.TitleResult countDownTitle = notificationCustomResult.getCountDownTitle();
            if (countDownTitle == null) {
                notificationCustomResult2 = notificationCustomResult;
            } else {
                notificationCustomResult2 = notificationCustomResult;
                fVar.t(notificationCustomResult2, remoteViews2, vVar, aVar, countDownTitle);
            }
        }
        remoteViews.addView(2131365226, remoteViews2);
        fVar.a(aEApp, notificationCustomResult2.getGifValue(), remoteViews, i10);
        return remoteViews;
    }

    @JvmStatic
    @RequiresApi(api = 23)
    @NotNull
    public static final RemoteViews j(@NotNull NotificationCustomResult notificationCustomResult, int i10, @NotNull ConcurrentHashMap concurrentHashMap, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821400034")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("-821400034", new Object[]{notificationCustomResult, Integer.valueOf(i10), 2131560578, concurrentHashMap, str, str2});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i10), "generateCollapseContentViewsWithoutCountdown,notificationId:"));
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(aEApp.getPackageName(), 2131560583);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent((Context) aEApp, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(aEApp, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(aEApp.getPackageName(), 2131560578);
        d.a(remoteViews2, 2131363524);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        f fVar = f16673a;
        fVar.u(2131364116, str, concurrentHashMap, remoteViews2, 48);
        fVar.u(2131364425, str2, concurrentHashMap, remoteViews2, 48);
        AEApp aEApp2 = com.aidc.immortal.a.f6247a;
        i.e(aEApp2, "getContext()");
        if (q(aEApp2)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        if (notificationCustomResult.getMainTitle() == null || TextUtils.isEmpty(notificationCustomResult.getMainTitle().getValue())) {
            fVar.y(notificationCustomResult);
        } else {
            if (notificationCustomResult.getSubTitle() == null) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle = notificationCustomResult.getMainTitle();
                i.e(mainTitle, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle);
            } else if (TextUtils.isEmpty(notificationCustomResult.getSubTitle().getValue())) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle2 = notificationCustomResult.getMainTitle();
                i.e(mainTitle2, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle2);
            } else {
                remoteViews2.setViewVisibility(2131367574, 8);
                NotificationCustomResult.TitleResult mainTitle3 = notificationCustomResult.getMainTitle();
                i.e(mainTitle3, "customResult.mainTitle");
                x(remoteViews2, 2131367573, mainTitle3);
                NotificationCustomResult.TitleResult subTitle = notificationCustomResult.getSubTitle();
                i.e(subTitle, "customResult.subTitle");
                x(remoteViews2, 2131368018, subTitle);
            }
            NotificationCustomResult.TitleResult actionTitle = notificationCustomResult.getActionTitle();
            if (actionTitle != null) {
                if (!TextUtils.isEmpty(actionTitle.getValue())) {
                    x(remoteViews2, 2131362470, actionTitle);
                    String value = actionTitle.getValue();
                    i.e(value, "it.value");
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "887866590")) {
                        iSurgeon2.surgeon$dispatch("887866590", new Object[]{fVar, remoteViews2, 2131362470, value});
                    }
                }
                try {
                    if (!TextUtils.isEmpty(actionTitle.getGbColor())) {
                        String gbColor = actionTitle.getGbColor();
                        i.e(gbColor, "it.gbColor");
                        fVar.r(2131362470, remoteViews2, gbColor);
                    }
                } catch (Exception e10) {
                    rg.a.a("setBtnColorError", e10);
                }
            }
        }
        remoteViews.addView(2131365226, remoteViews2);
        fVar.a(aEApp, notificationCustomResult.getGifValue(), remoteViews, i10);
        return remoteViews;
    }

    @JvmStatic
    @RequiresApi(api = 23)
    @NotNull
    public static final RemoteViews k(@NotNull v vVar, @NotNull qg.a aVar, @NotNull NotificationCustomResult notificationCustomResult, int i10, @NotNull ConcurrentHashMap<String, Object> concurrentHashMap, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659187671")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("659187671", new Object[]{vVar, aVar, notificationCustomResult, Integer.valueOf(i10), concurrentHashMap, str, str2, str3, str4});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i10), "generateExpandedContentViewsWithCountdown,notificationId:"));
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(aEApp.getPackageName(), 2131560583);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent((Context) aEApp, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(aEApp, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(aEApp.getPackageName(), 2131560581);
        d.a(remoteViews2, 2131363524);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        f fVar = f16673a;
        if (str != null) {
            fVar.u(2131364177, str, concurrentHashMap, remoteViews2, 48);
        }
        if (str2 != null) {
            fVar.u(2131364180, str2, concurrentHashMap, remoteViews2, 48);
        }
        if (str3 != null) {
            fVar.u(2131364116, str3, concurrentHashMap, remoteViews2, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        if (str4 != null) {
            fVar.u(2131364425, str4, concurrentHashMap, remoteViews2, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        AEApp aEApp2 = com.aidc.immortal.a.f6247a;
        i.e(aEApp2, "getContext()");
        if (q(aEApp2)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        if (notificationCustomResult.getMainTitle() == null || TextUtils.isEmpty(notificationCustomResult.getMainTitle().getValue())) {
            fVar.y(notificationCustomResult);
        } else {
            if (notificationCustomResult.getSubTitle() == null) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle = notificationCustomResult.getMainTitle();
                i.e(mainTitle, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle);
            } else if (TextUtils.isEmpty(notificationCustomResult.getSubTitle().getValue())) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle2 = notificationCustomResult.getMainTitle();
                i.e(mainTitle2, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle2);
            } else {
                remoteViews2.setViewVisibility(2131367574, 8);
                NotificationCustomResult.TitleResult mainTitle3 = notificationCustomResult.getMainTitle();
                i.e(mainTitle3, "customResult.mainTitle");
                x(remoteViews2, 2131367573, mainTitle3);
                NotificationCustomResult.TitleResult subTitle = notificationCustomResult.getSubTitle();
                i.e(subTitle, "customResult.subTitle");
                x(remoteViews2, 2131368018, subTitle);
            }
            NotificationCustomResult.TitleResult countDownTitle = notificationCustomResult.getCountDownTitle();
            if (countDownTitle != null) {
                fVar.t(notificationCustomResult, remoteViews2, vVar, aVar, countDownTitle);
                remoteViews2 = remoteViews2;
            }
        }
        remoteViews.addView(2131365226, remoteViews2);
        return remoteViews;
    }

    @JvmStatic
    @NotNull
    public static final RemoteViews l(@NotNull NotificationCustomResult notificationCustomResult, int i10, @NotNull ConcurrentHashMap<String, Object> concurrentHashMap, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978464929")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("-978464929", new Object[]{notificationCustomResult, Integer.valueOf(i10), concurrentHashMap, str, str2, str3, str4});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i10), "generateExpandedContentViewsWithoutCountdown,notificationId:"));
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(aEApp.getPackageName(), 2131560583);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent((Context) aEApp, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i10);
        PendingIntent broadcast = PendingIntent.getBroadcast(aEApp, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(aEApp.getPackageName(), 2131560580);
        d.a(remoteViews2, 2131363524);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        f fVar = f16673a;
        if (str != null) {
            fVar.u(2131364177, str, concurrentHashMap, remoteViews2, 48);
        }
        if (str2 != null) {
            fVar.u(2131364180, str2, concurrentHashMap, remoteViews2, 48);
        }
        if (str3 != null) {
            fVar.u(2131364116, str3, concurrentHashMap, remoteViews2, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        if (str4 != null) {
            fVar.u(2131364425, str4, concurrentHashMap, remoteViews2, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        AEApp aEApp2 = com.aidc.immortal.a.f6247a;
        i.e(aEApp2, "getContext()");
        if (q(aEApp2)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        if (notificationCustomResult.getMainTitle() == null || TextUtils.isEmpty(notificationCustomResult.getMainTitle().getValue())) {
            fVar.y(notificationCustomResult);
        } else {
            if (notificationCustomResult.getSubTitle() == null) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle = notificationCustomResult.getMainTitle();
                i.e(mainTitle, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle);
            } else if (TextUtils.isEmpty(notificationCustomResult.getSubTitle().getValue())) {
                remoteViews2.setViewVisibility(2131367573, 8);
                remoteViews2.setViewVisibility(2131368018, 8);
                NotificationCustomResult.TitleResult mainTitle2 = notificationCustomResult.getMainTitle();
                i.e(mainTitle2, "customResult.mainTitle");
                x(remoteViews2, 2131367574, mainTitle2);
            } else {
                remoteViews2.setViewVisibility(2131367574, 8);
                NotificationCustomResult.TitleResult mainTitle3 = notificationCustomResult.getMainTitle();
                i.e(mainTitle3, "customResult.mainTitle");
                x(remoteViews2, 2131367573, mainTitle3);
                NotificationCustomResult.TitleResult subTitle = notificationCustomResult.getSubTitle();
                i.e(subTitle, "customResult.subTitle");
                x(remoteViews2, 2131368018, subTitle);
            }
            NotificationCustomResult.TitleResult actionTitle = notificationCustomResult.getActionTitle();
            if (actionTitle != null) {
                if (!TextUtils.isEmpty(actionTitle.getValue())) {
                    x(remoteViews2, 2131362470, actionTitle);
                    String value = actionTitle.getValue();
                    i.e(value, "it.value");
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "887866590")) {
                        iSurgeon2.surgeon$dispatch("887866590", new Object[]{fVar, remoteViews2, 2131362470, value});
                    }
                }
                try {
                    if (!TextUtils.isEmpty(actionTitle.getGbColor())) {
                        String gbColor = actionTitle.getGbColor();
                        i.e(gbColor, "it.gbColor");
                        fVar.r(2131362470, remoteViews2, gbColor);
                    }
                } catch (Exception e10) {
                    rg.a.a("setBtnColorError", e10);
                }
            }
        }
        remoteViews.addView(2131365226, remoteViews2);
        return remoteViews;
    }

    @JvmStatic
    @RequiresApi(api = 23)
    @NotNull
    public static final RemoteViews m(@NotNull NotificationCustomResult notificationCustomResult, int i10, int i11, @NotNull ConcurrentHashMap<String, Object> concurrentHashMap, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259679653")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("259679653", new Object[]{notificationCustomResult, Integer.valueOf(i10), Integer.valueOf(i11), concurrentHashMap, str, str2});
        }
        sf.a.a("UIHelper", i.l(Integer.valueOf(i11), "generateSystemContentViews,notificationId:"));
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        RemoteViews remoteViews = new RemoteViews(aEApp.getPackageName(), 2131560583);
        d.a(remoteViews, 2131365226);
        Intent intent = new Intent((Context) aEApp, (Class<?>) NotificationReceiver.class);
        intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
        intent.putExtra("agoo_notify_id", i11);
        PendingIntent broadcast = PendingIntent.getBroadcast(aEApp, f16674b.incrementAndGet(), intent, 201326592);
        RemoteViews remoteViews2 = new RemoteViews(aEApp.getPackageName(), 2131560582);
        d.a(remoteViews2, 2131363524);
        remoteViews2.setOnClickPendingIntent(2131364161, broadcast);
        f fVar = f16673a;
        fVar.u(2131364116, str, concurrentHashMap, remoteViews2, i10);
        fVar.u(2131364425, str2, concurrentHashMap, remoteViews2, i10);
        AEApp aEApp2 = com.aidc.immortal.a.f6247a;
        i.e(aEApp2, "getContext()");
        if (q(aEApp2)) {
            remoteViews2.setImageViewResource(2131364161, 2131232397);
        } else {
            remoteViews2.setImageViewResource(2131364161, 2131232398);
        }
        remoteViews.addView(2131365226, remoteViews2);
        fVar.a(aEApp, notificationCustomResult.getGifValue(), remoteViews, i11);
        return remoteViews;
    }

    @JvmStatic
    public static final boolean q(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842474397")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-842474397", new Object[]{context})).booleanValue();
        }
        i.f(context, "context");
        Object systemService = context.getSystemService("uimode");
        if (systemService != null) {
            return ((UiModeManager) systemService).getNightMode() == 2;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.UiModeManager");
    }

    public static void x(RemoteViews remoteViews, int i10, NotificationCustomResult.TitleResult titleResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165248230")) {
            iSurgeon.surgeon$dispatch("165248230", new Object[]{f16673a, remoteViews, Integer.valueOf(i10), titleResult, null, null});
            return;
        }
        try {
            if (!TextUtils.isEmpty(titleResult.getValue())) {
                remoteViews.setViewVisibility(i10, 0);
                remoteViews.setTextViewText(i10, titleResult.getValue());
            }
            if (TextUtils.isEmpty(titleResult.getColor())) {
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                i.e(aEApp, "getContext()");
                if (q(aEApp)) {
                    if (!TextUtils.isEmpty(null)) {
                        try {
                            remoteViews.setInt(i10, "setTextColor", Color.parseColor(null));
                        } catch (Exception e10) {
                            rg.a.a("setTitleColorError", e10);
                        }
                    }
                } else if (!TextUtils.isEmpty(null)) {
                    try {
                        remoteViews.setInt(i10, "setTextColor", Color.parseColor(null));
                    } catch (Exception e11) {
                        rg.a.a("setTitleColorError", e11);
                    }
                }
            } else {
                try {
                    remoteViews.setInt(i10, "setTextColor", Color.parseColor(titleResult.getColor()));
                } catch (Exception e12) {
                    rg.a.a("setTitleColorError", e12);
                }
            }
            if (TextUtils.isEmpty(titleResult.getSize())) {
                return;
            }
            try {
                String size = titleResult.getSize();
                i.e(size, "titleResult.size");
                remoteViews.setTextViewTextSize(i10, 2, Float.parseFloat(size));
            } catch (Exception e13) {
                rg.a.a("setTitleSizeError", e13);
            }
        } catch (Exception e14) {
            rg.a.a("setTextContent_Error", e14);
        }
    }

    public final void a(AEApp aEApp, String str, RemoteViews remoteViews, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2100201279")) {
            iSurgeon.surgeon$dispatch("2100201279", new Object[]{this, aEApp, str, remoteViews, Integer.valueOf(i10)});
            return;
        }
        if (aEApp == null) {
            return;
        }
        try {
            if (ug.a.g().o() && ug.a.g().p(str)) {
                lf.b bVar = lf.b.f14604a;
                if (lf.b.b()) {
                    remoteViews.addView(2131365226, new RemoteViews(aEApp.getPackageName(), 2131560575));
                    lf.a aVarA = bVar.a();
                    if (aVarA != null) {
                        aVarA.setRemoteViewLocalGifResource(2131364242, remoteViews, str);
                    }
                    Intent intent = new Intent((Context) aEApp, (Class<?>) NotificationReceiver.class);
                    intent.setAction("CANCEL_DESIGNATED_NOTIFICATION");
                    intent.putExtra("agoo_notify_id", i10);
                    remoteViews.setOnClickPendingIntent(2131364243, PendingIntent.getBroadcast(aEApp, f16674b.incrementAndGet(), intent, 201326592));
                    AEApp aEApp2 = com.aidc.immortal.a.f6247a;
                    i.e(aEApp2, "getContext()");
                    if (q(aEApp2)) {
                        remoteViews.setImageViewResource(2131364243, 2131232397);
                    } else {
                        remoteViews.setImageViewResource(2131364243, 2131232398);
                    }
                    remoteViews.setViewVisibility(2131364161, 8);
                    HashMap map = new HashMap();
                    map.put("gifValue", i.l(CodeInputView.EMPTY_TEXT, str));
                    j.d("Page_Push", "Show_Push_Gif", map);
                }
            }
        } catch (Exception e10) {
            HashMap map2 = new HashMap();
            map2.put(AHESnapshotModel.KEY_ERROR_MSG, i.l(CodeInputView.EMPTY_TEXT, e10.getMessage()));
            j.f("Page_Push", "UIHelper_addGifViewByGifValue_Error", map2);
        }
    }

    public final void b(RemoteViews remoteViews, int i10, CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051198949")) {
            iSurgeon.surgeon$dispatch("-1051198949", new Object[]{this, remoteViews, Integer.valueOf(i10), charSequence});
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        Paint paint = new Paint();
        paint.setTextSize(12 * com.aidc.immortal.a.f6247a.getResources().getDisplayMetrics().scaledDensity);
        if (charSequence == null) {
            return;
        }
        if ((2 * 9 * com.aidc.immortal.a.f6247a.getResources().getDisplayMetrics().density) + paint.measureText(charSequence.toString()) <= 88 * com.aidc.immortal.a.f6247a.getResources().getDisplayMetrics().density) {
            remoteViews.setTextViewTextSize(i10, 2, 12.0f);
        } else {
            remoteViews.setTextViewTextSize(i10, 2, 10.0f);
        }
    }

    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975183343")) {
            return (String) iSurgeon.surgeon$dispatch("-975183343", new Object[]{this});
        }
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        return q(aEApp) ? "#DDE4E1" : "#444444";
    }

    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869141522")) {
            return (String) iSurgeon.surgeon$dispatch("-1869141522", new Object[]{this});
        }
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        return q(aEApp) ? "#E1E1E1" : "#444444";
    }

    public final void p(RemoteViews remoteViews, int i10, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969501833")) {
            iSurgeon.surgeon$dispatch("-969501833", new Object[]{this, remoteViews, Integer.valueOf(i10), str, str2});
            return;
        }
        try {
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            i.e(aEApp, "getContext()");
            if (q(aEApp)) {
                remoteViews.setTextColor(i10, Color.parseColor(str2));
            } else {
                remoteViews.setTextColor(i10, Color.parseColor(str));
            }
        } catch (Exception e10) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, i.l(CodeInputView.EMPTY_TEXT, e10.getMessage()));
            j.f("Page_Push", "handleDefaultTextColorByAppMode_Error", map);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void r(int i10, RemoteViews remoteViews, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428784325")) {
            iSurgeon.surgeon$dispatch("-1428784325", new Object[]{this, remoteViews, Integer.valueOf(i10), str});
        }
        switch (str.hashCode()) {
            case -1876833493:
                if (str.equals("#00923B")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233798);
                    break;
                }
                break;
            case -1840124325:
                if (str.equals("#191919")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233799);
                    break;
                }
                break;
            case -1645145445:
                if (str.equals("#8355EB")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233802);
                    break;
                }
                break;
            case -1456478589:
                if (str.equals("#99FFFFFF")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233803);
                    break;
                }
                break;
            case -1301747129:
                if (str.equals("#D3031C")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233805);
                    break;
                }
                break;
            case -1259220942:
                if (str.equals("#EB1B23")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233806);
                    break;
                }
                break;
            case -1229084757:
                if (str.equals("#FCE583")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233807);
                    break;
                }
                break;
            case -1227284882:
                if (str.equals("#FECB5B")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233808);
                    break;
                }
                break;
            case -1226878396:
                if (str.equals("#FF2751")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233809);
                    break;
                }
                break;
            case -1226389766:
                if (str.equals("#FFBCC9")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233810);
                    break;
                }
                break;
            case -1226375866:
                if (str.equals("#FFC32E")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233811);
                    break;
                }
                break;
            case -1226288822:
                if (str.equals("#FFF0DA")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233812);
                    break;
                }
                break;
            case -1226267613:
                if (str.equals("#FFFFFF")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233813);
                    break;
                }
                break;
            case -923142205:
                if (str.equals("#CCFFFFFF")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233804);
                    break;
                }
                break;
            case -771249046:
                if (str.equals("#29FFFFFF")) {
                    remoteViews.setInt(i10, "setBackgroundResource", 2131233800);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x019b  */
    /* JADX WARN: Code duplicated, block: B:112:0x019e  */
    public final void s(@NotNull NotificationCustomResult notificationCustomResult, @NotNull RemoteViews remoteViews, boolean z10, @NotNull Context context) {
        CharSequence value;
        String gbColor;
        String str;
        String size;
        Float fG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997814450")) {
            iSurgeon.surgeon$dispatch("-1997814450", new Object[]{this, notificationCustomResult, remoteViews, Boolean.valueOf(z10), context});
            return;
        }
        i.f(context, "context");
        int i10 = z10 ? 2131362470 : 2131362477;
        try {
            remoteViews.setViewVisibility(i10, 0);
            NotificationCustomResult.TitleResult actionTitle = notificationCustomResult.getActionTitle();
            String str2 = null;
            if (TextUtils.isEmpty(actionTitle == null ? null : actionTitle.getValue())) {
                value = context.getText(2131889287);
            } else {
                NotificationCustomResult.TitleResult actionTitle2 = notificationCustomResult.getActionTitle();
                value = actionTitle2 == null ? null : actionTitle2.getValue();
            }
            remoteViews.setTextViewText(i10, value);
            b(remoteViews, i10, value);
            if ("618dynamic_crowd".equals(notificationCustomResult.getType())) {
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                i.e(aEApp, "getContext()");
                if (q(aEApp)) {
                    NotificationCustomResult.TitleResult actionTitle3 = notificationCustomResult.getActionTitle();
                    if (TextUtils.isEmpty(actionTitle3 == null ? null : actionTitle3.getColorDark())) {
                        p(remoteViews, i10, "#000000", "#FFFFFF");
                    } else {
                        try {
                            remoteViews.setTextColor(i10, Color.parseColor(notificationCustomResult.getActionTitle().getColorDark()));
                        } catch (Exception e10) {
                            rg.a.a("generate618TypeCollapseContentViews_setButtonColorDark_Error", e10);
                            p(remoteViews, i10, "#000000", "#FFFFFF");
                        }
                    }
                } else {
                    NotificationCustomResult.TitleResult actionTitle4 = notificationCustomResult.getActionTitle();
                    if (TextUtils.isEmpty(actionTitle4 == null ? null : actionTitle4.getColor())) {
                        p(remoteViews, i10, "#000000", "#FFFFFF");
                    } else {
                        try {
                            NotificationCustomResult.TitleResult actionTitle5 = notificationCustomResult.getActionTitle();
                            remoteViews.setTextColor(i10, Color.parseColor(actionTitle5 == null ? null : actionTitle5.getColor()));
                        } catch (Exception e11) {
                            rg.a.a("generate618TypeCollapseContentViews_setButtonColor_Error", e11);
                            p(remoteViews, i10, "#000000", "#FFFFFF");
                        }
                    }
                }
            } else {
                NotificationCustomResult.TitleResult actionTitle6 = notificationCustomResult.getActionTitle();
                if (TextUtils.isEmpty(actionTitle6 == null ? null : actionTitle6.getColor())) {
                    p(remoteViews, i10, "#1B1B1B", "#FFFFFF");
                } else {
                    try {
                        NotificationCustomResult.TitleResult actionTitle7 = notificationCustomResult.getActionTitle();
                        remoteViews.setTextColor(i10, Color.parseColor(actionTitle7 == null ? null : actionTitle7.getColor()));
                    } catch (Exception e12) {
                        rg.a.a("generate328TypeCollapseContentViews_setButtonColor_Error", e12);
                        p(remoteViews, i10, "#1B1B1B", "#FFFFFF");
                    }
                }
            }
            try {
                NotificationCustomResult.TitleResult actionTitle8 = notificationCustomResult.getActionTitle();
                if (actionTitle8 != null && (size = actionTitle8.getSize()) != null && (fG = s.g(size)) != null) {
                    try {
                        remoteViews.setTextViewTextSize(i10, 2, fG.floatValue());
                    } catch (NumberFormatException e13) {
                        rg.a.a("generate328TypeCollapseContentViews_setActionTitleSizeError", e13);
                    }
                }
            } catch (Exception e14) {
                rg.a.a("generate328TypeCollapseContentViews_setActionTitleSizeError", e14);
            }
            NotificationCustomResult.TitleResult actionTitle9 = notificationCustomResult.getActionTitle();
            if (actionTitle9 != null && (gbColor = actionTitle9.getGbColor()) != null && !TextUtils.isEmpty(gbColor)) {
                str2 = gbColor;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "652921459")) {
                iSurgeon2.surgeon$dispatch("652921459", new Object[]{this, remoteViews, Integer.valueOf(i10), str2, context});
                return;
            }
            if (str2 != null) {
                try {
                    if (str2.length() == 0) {
                        if (q(context)) {
                            str = "#29FFFFFF";
                        } else {
                            str = "#99FFFFFF";
                        }
                        r(i10, remoteViews, str);
                    } else {
                        r(i10, remoteViews, str2);
                    }
                } catch (Exception e15) {
                    rg.a.a("generate328TypeCollapseContentViews_setBtnColorError", e15);
                }
            } else {
                if (q(context)) {
                    str = "#29FFFFFF";
                } else {
                    str = "#99FFFFFF";
                }
                r(i10, remoteViews, str);
            }
        } catch (Exception e16) {
            rg.a.a("setButton_Error", e16);
        }
    }

    public final void t(NotificationCustomResult notificationCustomResult, RemoteViews remoteViews, v vVar, qg.a aVar, NotificationCustomResult.TitleResult titleResult) {
        RemoteViews remoteViews2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593051713")) {
            iSurgeon.surgeon$dispatch("-1593051713", new Object[]{this, notificationCustomResult, remoteViews, vVar, aVar, titleResult});
            return;
        }
        if (TextUtils.isEmpty(titleResult.getValue())) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            remoteViews.setChronometerCountDown(2131362768, true);
        }
        try {
            String value = titleResult.getValue();
            i.e(value, "titleResult.value");
            long j10 = Long.parseLong(value);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = 1000;
            try {
                remoteViews.setChronometer(2131362768, ((j10 * j11) - jCurrentTimeMillis) + SystemClock.elapsedRealtime(), null, true);
                long j12 = j10 - (jCurrentTimeMillis / j11);
                sf.a.a("UIHelper", "setCountDownContent targetTimestampSecond:" + j10 + ",countdownSecond:" + j12);
                if (j12 > 0) {
                    long j13 = j12 * j11;
                    remoteViews.setViewVisibility(2131362768, 0);
                    if ("Y".equals(notificationCustomResult.getDismiss())) {
                        vVar.f1757x = j13;
                    }
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                    i.e(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
                    try {
                        remoteViews2 = remoteViews;
                        try {
                            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new a(j13, scheduledExecutorServiceNewSingleThreadScheduledExecutor, remoteViews, aVar, j10, j12), 0L, 1000L, TimeUnit.MILLISECONDS);
                        } catch (Exception e10) {
                            e = e10;
                            rg.a.a("Push_Custom_UI_CountDownTitle_Parse_Error", e);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        remoteViews2 = remoteViews;
                    }
                } else {
                    remoteViews2 = remoteViews;
                }
            } catch (Exception e12) {
                e = e12;
                remoteViews2 = remoteViews;
            }
        } catch (Exception e13) {
            e = e13;
            remoteViews2 = remoteViews;
        }
        try {
            if (TextUtils.isEmpty(titleResult.getGbColor())) {
                return;
            }
            String gbColor = titleResult.getGbColor();
            i.e(gbColor, "titleResult.gbColor");
            r(2131362768, remoteViews2, gbColor);
        } catch (Exception e14) {
            rg.a.a("setCountDownContent_Error", e14);
        }
    }

    public final void u(int i10, String str, ConcurrentHashMap<String, Object> concurrentHashMap, RemoteViews remoteViews, int i11) {
        Bitmap bitmapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861357587")) {
            iSurgeon.surgeon$dispatch("1861357587", new Object[]{this, Integer.valueOf(i10), str, concurrentHashMap, remoteViews, Integer.valueOf(i11)});
            return;
        }
        if (TextUtils.isEmpty(str) || !(concurrentHashMap.get(str) instanceof Bitmap)) {
            return;
        }
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Bitmap");
        }
        Bitmap bitmap = (Bitmap) obj;
        float f10 = (int) ((i11 * com.aidc.immortal.a.f6247a.getResources().getDisplayMetrics().density) + 0.5f);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1881513748")) {
            bitmapB = (Bitmap) iSurgeon2.surgeon$dispatch("1881513748", new Object[]{this, bitmap, Float.valueOf(f10)});
        } else {
            bitmapB = vg.a.b(bitmap, (bitmap.getWidth() * f10) / bitmap.getHeight(), f10);
            i.e(bitmapB, "zoomImage(bitmap, width, height)");
        }
        sf.a.a("UIHelper", "setImageViewBitmap, url:" + ((Object) str) + ",height:" + i11);
        remoteViews.setImageViewBitmap(i10, bitmapB);
    }

    public final void v(@NotNull NotificationCustomResult notificationCustomResult, @NotNull RemoteViews remoteViews, @NotNull PushMessageExt pushMessageExt) {
        String value;
        String size;
        Float fG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-625178708")) {
            iSurgeon.surgeon$dispatch("-625178708", new Object[]{this, notificationCustomResult, remoteViews, pushMessageExt});
            return;
        }
        try {
            remoteViews.setViewVisibility(2131368062, 0);
            NotificationCustomResult.TitleResult mainTitle = notificationCustomResult.getMainTitle();
            String size2 = null;
            if (TextUtils.isEmpty(mainTitle == null ? null : mainTitle.getValue())) {
                value = ((PushMessage) pushMessageExt).subject;
            } else {
                NotificationCustomResult.TitleResult mainTitle2 = notificationCustomResult.getMainTitle();
                value = mainTitle2 == null ? null : mainTitle2.getValue();
            }
            remoteViews.setTextViewText(2131368062, value);
            try {
                if ("618dynamic_crowd".equals(notificationCustomResult.getType())) {
                    AEApp aEApp = com.aidc.immortal.a.f6247a;
                    i.e(aEApp, "getContext()");
                    if (q(aEApp)) {
                        NotificationCustomResult.TitleResult mainTitle3 = notificationCustomResult.getMainTitle();
                        if (TextUtils.isEmpty(mainTitle3 == null ? null : mainTitle3.getColorDark())) {
                            p(remoteViews, 2131368062, "#000000", "#FFFFFF");
                        } else {
                            try {
                                NotificationCustomResult.TitleResult mainTitle4 = notificationCustomResult.getMainTitle();
                                remoteViews.setTextColor(2131368062, Color.parseColor(mainTitle4 == null ? null : mainTitle4.getColorDark()));
                            } catch (Exception e10) {
                                rg.a.a("generate618TypeCollapseContentViews_setMainTitleColorDarkError", e10);
                                p(remoteViews, 2131368062, "#000000", "#FFFFFF");
                            }
                        }
                    } else {
                        NotificationCustomResult.TitleResult mainTitle5 = notificationCustomResult.getMainTitle();
                        if (TextUtils.isEmpty(mainTitle5 == null ? null : mainTitle5.getColor())) {
                            p(remoteViews, 2131368062, "#000000", "#FFFFFF");
                        } else {
                            try {
                                NotificationCustomResult.TitleResult mainTitle6 = notificationCustomResult.getMainTitle();
                                remoteViews.setTextColor(2131368062, Color.parseColor(mainTitle6 == null ? null : mainTitle6.getColor()));
                            } catch (Exception e11) {
                                rg.a.a("generate618TypeCollapseContentViews_setMainTitleColorError", e11);
                                p(remoteViews, 2131368062, "#000000", "#FFFFFF");
                            }
                        }
                    }
                } else if ("618shanliang".equals(notificationCustomResult.getType())) {
                    NotificationCustomResult.TitleResult mainTitle7 = notificationCustomResult.getMainTitle();
                    if (TextUtils.isEmpty(mainTitle7 == null ? null : mainTitle7.getColor())) {
                        p(remoteViews, 2131368062, "#FFFFFF", "#FFFFFF");
                    } else {
                        try {
                            NotificationCustomResult.TitleResult mainTitle8 = notificationCustomResult.getMainTitle();
                            remoteViews.setTextColor(2131368062, Color.parseColor(mainTitle8 == null ? null : mainTitle8.getColor()));
                        } catch (Exception e12) {
                            rg.a.a("generate618shanliangTypeCollapseContentViews_setMainTitleColorError", e12);
                            p(remoteViews, 2131368062, "#FF2751", "#FF2751");
                        }
                    }
                } else {
                    NotificationCustomResult.TitleResult mainTitle9 = notificationCustomResult.getMainTitle();
                    if (TextUtils.isEmpty(mainTitle9 == null ? null : mainTitle9.getColor())) {
                        p(remoteViews, 2131368062, "#FF2751", "#FF2751");
                    } else {
                        try {
                            NotificationCustomResult.TitleResult mainTitle10 = notificationCustomResult.getMainTitle();
                            remoteViews.setTextColor(2131368062, Color.parseColor(mainTitle10 == null ? null : mainTitle10.getColor()));
                        } catch (Exception e13) {
                            rg.a.a("generate328TypeCollapseContentViews_setMainTitleColorError", e13);
                            p(remoteViews, 2131368062, "#FF2751", "#FF2751");
                        }
                    }
                }
            } catch (Exception e14) {
                rg.a.a("UIHelper_setMainTitleColorError", e14);
            }
            NotificationCustomResult.TitleResult mainTitle11 = notificationCustomResult.getMainTitle();
            if (mainTitle11 != null) {
                size2 = mainTitle11.getSize();
            }
            if (TextUtils.isEmpty(size2)) {
                return;
            }
            try {
                NotificationCustomResult.TitleResult mainTitle12 = notificationCustomResult.getMainTitle();
                if (mainTitle12 != null && (size = mainTitle12.getSize()) != null && (fG = s.g(size)) != null) {
                    try {
                        remoteViews.setTextViewTextSize(2131368062, 2, fG.floatValue());
                    } catch (Exception e15) {
                        rg.a.a("generate328TypeCollapseContentViews_setTitleSizeError", e15);
                    }
                }
            } catch (Exception e16) {
                rg.a.a("generate328TypeCollapseContentViews_setTitleSizeError", e16);
            }
        } catch (Exception e17) {
            rg.a.a("setMainTitle_Error", e17);
        }
    }

    public final void w(@NotNull NotificationCustomResult notificationCustomResult, @NotNull RemoteViews remoteViews, @NotNull PushMessageExt pushMessageExt) {
        String value;
        String size;
        Float fG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566607639")) {
            iSurgeon.surgeon$dispatch("1566607639", new Object[]{this, notificationCustomResult, remoteViews, pushMessageExt});
            return;
        }
        try {
            NotificationCustomResult.TitleResult subTitle = notificationCustomResult.getSubTitle();
            String size2 = null;
            if (TextUtils.isEmpty(subTitle == null ? null : subTitle.getValue())) {
                value = ((PushMessage) pushMessageExt).detail;
            } else {
                value = subTitle == null ? null : subTitle.getValue();
            }
            remoteViews.setViewVisibility(2131368018, 0);
            remoteViews.setTextViewText(2131368018, value);
            if ("618dynamic_crowd".equals(notificationCustomResult.getType())) {
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                i.e(aEApp, "getContext()");
                if (q(aEApp)) {
                    if (TextUtils.isEmpty(subTitle == null ? null : subTitle.getColorDark())) {
                        remoteViews.setTextColor(2131368018, Color.parseColor(n()));
                    } else {
                        try {
                            remoteViews.setTextColor(2131368018, Color.parseColor(subTitle.getColorDark()));
                        } catch (Exception e10) {
                            rg.a.a("generate618TypeCollapseContentViews_setSubTitleColorDark_Error", e10);
                            remoteViews.setTextColor(2131368018, Color.parseColor(n()));
                        }
                    }
                } else {
                    if (TextUtils.isEmpty(subTitle == null ? null : subTitle.getColor())) {
                        remoteViews.setTextColor(2131368018, Color.parseColor(n()));
                    } else {
                        try {
                            remoteViews.setTextColor(2131368018, Color.parseColor(subTitle.getColor()));
                        } catch (Exception e11) {
                            rg.a.a("generate618TypeCollapseContentViews_setSubTitleColor_Error", e11);
                            remoteViews.setTextColor(2131368018, Color.parseColor(n()));
                        }
                    }
                }
            } else {
                if (TextUtils.isEmpty(subTitle == null ? null : subTitle.getColor())) {
                    try {
                        remoteViews.setTextColor(2131368018, Color.parseColor(o()));
                    } catch (Exception e12) {
                        rg.a.a("generate328TypeCollapseContentViews_setSubTitleColor_Error", e12);
                    }
                } else {
                    try {
                        remoteViews.setTextColor(2131368018, Color.parseColor(subTitle.getColor()));
                    } catch (Exception e13) {
                        rg.a.a("generate328TypeCollapseContentViews_setSubTitleColor_Error", e13);
                        remoteViews.setTextColor(2131368018, Color.parseColor(o()));
                    }
                }
            }
            if (subTitle != null) {
                try {
                    size2 = subTitle.getSize();
                } catch (Exception e14) {
                    rg.a.a("generate328TypeCollapseContentViews_setSubTitleSizeError", e14);
                    return;
                }
            }
            if (!TextUtils.isEmpty(size2) && subTitle != null && (size = subTitle.getSize()) != null && (fG = s.g(size)) != null) {
                try {
                    remoteViews.setTextViewTextSize(2131368018, 2, fG.floatValue());
                } catch (Exception e15) {
                    rg.a.a("generate328TypeCollapseContentViews_setSubTitleSizeError", e15);
                }
            }
        } catch (Exception e16) {
            rg.a.a("setSubTitle_Error", e16);
        }
    }

    public final void y(NotificationCustomResult notificationCustomResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012924045")) {
            iSurgeon.surgeon$dispatch("-2012924045", new Object[]{this, notificationCustomResult});
            return;
        }
        sf.a.b("UIHelper", "trackMainTitleIsEmptyCase，type:" + ((Object) notificationCustomResult.getType()) + ",mainTitle is Empty");
        HashMap map = new HashMap();
        String type = notificationCustomResult.getType();
        i.e(type, "customResult.type");
        map.put("customUiType", type);
        j.f("Page_Push", "Push_Custom_UI_Non_System_Type_MainTitle_is_Empty", map);
    }
}
