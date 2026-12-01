package ch;

import android.app.NotificationManager;
import androidx.annotation.NonNull;
import androidx.core.app.z;
import com.alibaba.aliexpresshd.statusbar.NotifyId;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch.a f4729a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4730a = new b();
    }

    public static b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1995172884") ? (b) iSurgeon.surgeon$dispatch("-1995172884", new Object[0]) : a.f4730a;
    }

    public final void a(@NonNull NotifyId notifyId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065496577")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1065496577", new Object[]{this, notifyId})).getClass();
            return;
        }
        sf.a.a("push_flow_StatusBarManager", "addNotification [" + notifyId + "]");
        if (!kg.a.c()) {
            sf.a.a("push_flow_StatusBarManager", "addNotification failed: notify disable.");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1733780555")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("-1733780555", new Object[]{this, notifyId, null})).getClass();
            return;
        }
        sf.a.a("push_flow_StatusBarManager", "addNotification: " + notifyId);
        try {
            if (c().a(notifyId)) {
                return;
            }
            sf.a.a("push_flow_StatusBarManager", "addNotification failed with id:" + notifyId + "notification:null");
        } catch (Exception e10) {
            i.a("StatusBarManager_addNotification", e10);
            e10.printStackTrace();
            sf.a.a("push_flow_StatusBarManager", "addNotification exception with id:" + notifyId + ", exception = " + e10.getMessage());
        }
    }

    public final ch.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003684307")) {
            return (ch.a) iSurgeon.surgeon$dispatch("1003684307", new Object[]{this});
        }
        if (this.f4729a == null) {
            this.f4729a = new ch.a((NotificationManager) com.aidc.immortal.a.f6247a.getSystemService("notification"));
        }
        return this.f4729a;
    }

    public final void d(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015586341")) {
        } else {
            new z(aEApp.getApplicationContext());
            c();
        }
    }

    public final void e(@NonNull NotifyId notifyId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1382965183")) {
            iSurgeon.surgeon$dispatch("-1382965183", new Object[]{this, notifyId});
            return;
        }
        sf.a.a("push_flow_StatusBarManager", "deleteNotification: " + notifyId);
        if (c().b(notifyId)) {
            return;
        }
        sf.a.a("push_flow_StatusBarManager", "deleteNotification failed with id:" + notifyId);
    }

    public final void f(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817544503")) {
            iSurgeon.surgeon$dispatch("-817544503", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            c().c(z10);
        }
    }
}
