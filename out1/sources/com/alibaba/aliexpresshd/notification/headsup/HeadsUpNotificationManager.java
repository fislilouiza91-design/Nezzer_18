package com.alibaba.aliexpresshd.notification.headsup;

import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.aliexpresshd.notification.headsup.view.HeadsUpSwipeContainer;
import com.alibaba.aliexpresshd.notification.headsup.view.HeadsUpViewPresenter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.uflo.windowmanager.d;
import com.uflo.windowmanager.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class HeadsUpNotificationManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public WeakReference<HeadsUpViewPresenter> f8570a;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DismissType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
    }

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HeadsUpNotificationManager f8571a = new HeadsUpNotificationManager();
    }

    public static void a(HeadsUpNotificationManager headsUpNotificationManager, AEApp aEApp) {
        headsUpNotificationManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042509101")) {
            iSurgeon.surgeon$dispatch("-1042509101", new Object[]{headsUpNotificationManager, aEApp});
            return;
        }
        View view = new View(aEApp);
        view.setBackgroundColor(0);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 552;
        layoutParams.type = headsUpNotificationManager.d(aEApp);
        layoutParams.width = 1;
        layoutParams.height = 1;
        layoutParams.gravity = 51;
        f.a(view, layoutParams, "addTempTransparentViewOnClick");
        view.postDelayed(new lg.b(view), 5000L);
    }

    public static void b(HeadsUpNotificationManager headsUpNotificationManager) {
        headsUpNotificationManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832459537")) {
            iSurgeon.surgeon$dispatch("-1832459537", new Object[]{headsUpNotificationManager});
            return;
        }
        WeakReference<HeadsUpViewPresenter> weakReference = headsUpNotificationManager.f8570a;
        if (weakReference != null) {
            weakReference.clear();
            headsUpNotificationManager.f8570a = null;
        }
    }

    public static HeadsUpNotificationManager c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1656570309") ? (HeadsUpNotificationManager) iSurgeon.surgeon$dispatch("-1656570309", new Object[0]) : b.f8571a;
    }

    public final int d(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2128368708")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2128368708", new Object[]{this, aEApp})).intValue();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return Settings.canDrawOverlays(aEApp) ? 2038 : 2037;
        }
        return 2003;
    }

    public final void e(AEApp aEApp, AgooPushMessage agooPushMessage, a aVar) {
        HeadsUpViewPresenter headsUpViewPresenter;
        WindowManager.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234000003")) {
            iSurgeon.surgeon$dispatch("234000003", new Object[]{this, aEApp, agooPushMessage, aVar});
            return;
        }
        HeadsUpViewPresenter headsUpViewPresenter2 = new HeadsUpViewPresenter(aEApp);
        headsUpViewPresenter2.j(new com.alibaba.aliexpresshd.notification.headsup.a(this, aEApp, aVar, agooPushMessage, headsUpViewPresenter2));
        headsUpViewPresenter2.l(new com.alibaba.aliexpresshd.notification.headsup.b(aVar, agooPushMessage));
        headsUpViewPresenter2.k(new c(this, aVar, agooPushMessage));
        headsUpViewPresenter2.b(agooPushMessage);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1228799933")) {
            iSurgeon2.surgeon$dispatch("-1228799933", new Object[]{this});
        } else {
            WeakReference<HeadsUpViewPresenter> weakReference = this.f8570a;
            if (weakReference != null && (headsUpViewPresenter = weakReference.get()) != null) {
                headsUpViewPresenter.e(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_CONFLICT, false);
            }
        }
        HeadsUpSwipeContainer headsUpSwipeContainerC = headsUpViewPresenter2.c();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2062768193")) {
            layoutParams = (WindowManager.LayoutParams) iSurgeon3.surgeon$dispatch("-2062768193", new Object[]{this, aEApp});
        } else {
            layoutParams = new WindowManager.LayoutParams();
            layoutParams.flags = 552;
            layoutParams.type = d(aEApp);
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.format = 1;
            layoutParams.gravity = 49;
            layoutParams.alpha = 1.0f;
        }
        d dVarA = f.a(headsUpSwipeContainerC, layoutParams, "headsUp.show");
        if (dVarA.a != 0) {
            sf.a.a("push_flow_headsUp", "addView status = fail");
            if (aVar != null) {
                ((og.a) aVar).f(agooPushMessage, dVarA);
                return;
            }
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1905559835")) {
            iSurgeon4.surgeon$dispatch("-1905559835", new Object[]{this, headsUpViewPresenter2});
        } else {
            this.f8570a = new WeakReference<>(headsUpViewPresenter2);
        }
        headsUpViewPresenter2.p(wf.c.b(5000, "xfw_show_duration"));
        sf.a.a("push_flow_headsUp", "addView status = success");
    }
}
