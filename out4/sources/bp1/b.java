package bp1;

import android.app.Notification;
import android.app.NotificationManager;
import androidx.core.app.v;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Random c = new Random();
    public NotificationManager a;
    public v b;

    @Override // bp1.c
    public final void a(AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906398302")) {
            iSurgeon.surgeon$dispatch("-1906398302", new Object[]{this, accsMessage});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "213405137");
        v vVar = this.b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("213405137", new Object[]{this});
        } else {
            zo1.a aVarB = zo1.b.a().b();
            if (aVarB != null) {
                aVarB.a(vVar);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "658149388")) {
            iSurgeon3.surgeon$dispatch("658149388", new Object[]{this});
        } else {
            vVar.c(true);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1971318118")) {
            iSurgeon4.surgeon$dispatch("1971318118", new Object[]{this});
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1045620166")) {
            iSurgeon5.surgeon$dispatch("1045620166", new Object[]{this});
        }
        c();
        b();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1164638981")) {
            iSurgeon6.surgeon$dispatch("-1164638981", new Object[]{this});
        }
        d(accsMessage);
    }

    public abstract void b();

    public void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556607721")) {
            iSurgeon.surgeon$dispatch("556607721", new Object[]{this});
            return;
        }
        v vVar = this.b;
        vVar.k("message");
        vVar.d("message");
        vVar.e("message");
    }

    public void d(AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15584212")) {
            iSurgeon.surgeon$dispatch("15584212", new Object[]{this, accsMessage});
            return;
        }
        int iE = e();
        try {
            Notification notificationA = this.b.a();
            zo1.a aVarB = zo1.b.a().b();
            if (aVarB != null) {
                aVarB.b(notificationA);
            }
            this.a.notify(iE, notificationA);
            zo1.b.a().d(accsMessage);
        } catch (Exception e) {
            MessageLog.e("MsgCenterNotification", e, new Object[]{"msgNotifyError:"});
            zo1.b.a().c(accsMessage, "popNotifyError", e.toString());
        }
    }

    public abstract int e();
}
