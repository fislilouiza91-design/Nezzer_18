package kg;

import androidx.core.app.q;
import androidx.core.app.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f14451a = new z(com.aidc.immortal.a.f6247a);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14452a = new b();
    }

    public static b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-507040204") ? (b) iSurgeon.surgeon$dispatch("-507040204", new Object[0]) : a.f14452a;
    }

    public final void a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027842491")) {
            iSurgeon.surgeon$dispatch("-1027842491", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        StringBuilder sbA = q.a(i10, "cancelNotify NotifyId=", ", mNotifyManager=");
        sbA.append(this.f14451a);
        sf.a.a("push_flow_NotificationManger", sbA.toString());
        if (this.f14451a == null) {
            this.f14451a = new z(com.aidc.immortal.a.f6247a);
        }
        try {
            if (i10 == 0) {
                this.f14451a.f1778b.cancelAll();
            } else {
                this.f14451a.b(i10);
            }
        } catch (Exception e10) {
            i.a("MsgNotificationManager_cancelNotify", e10);
            sf.a.b("push_flow_NotificationManger", "cacelNotify;" + e10.getMessage());
        }
    }
}
