package cp1;

import android.app.Notification;
import android.app.NotificationManager;
import androidx.core.app.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Random d = new Random();
    public NotificationManager a;
    public String b;
    public v c;

    @Override // cp1.b
    public final void a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451192136")) {
            iSurgeon.surgeon$dispatch("-1451192136", new Object[]{this, message});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "2084923918");
        v vVar = this.c;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("2084923918", new Object[]{this});
        } else {
            xo1.b.d().e().a(vVar);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-247984529")) {
            iSurgeon3.surgeon$dispatch("-247984529", new Object[]{this});
        } else {
            vVar.c(true);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-170212893")) {
            iSurgeon4.surgeon$dispatch("-170212893", new Object[]{this});
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1016941181")) {
            iSurgeon5.surgeon$dispatch("-1016941181", new Object[]{this});
        }
        c();
        b();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1167376414")) {
            iSurgeon6.surgeon$dispatch("1167376414", new Object[]{this});
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1394260596")) {
            iSurgeon7.surgeon$dispatch("1394260596", new Object[]{this});
            return;
        }
        int iD = d();
        try {
            Notification notificationA = vVar.a();
            xo1.b.d().e().b(notificationA);
            this.a.notify(iD, notificationA);
            SessionIdDiagnostics.detail("notification_show", "SUBMITTED", "已调用系统通知展示；是否顶部弹出还取决于通知权限和渠道设置", new Object[]{RemoteMessageConst.Notification.NOTIFY_ID, Integer.valueOf(iD)});
        } catch (Exception e) {
            SessionIdDiagnostics.exception("notification_show", e, false);
            MessageLog.e("MsgCenterNotification", e, new Object[]{"msgNotifyError:"});
        }
    }

    public abstract void b();

    public void c() {
        v vVar = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140999948")) {
            iSurgeon.surgeon$dispatch("2140999948", new Object[]{this});
            return;
        }
        try {
            String string = Env.getApplication().getApplicationInfo().loadLabel(Env.getApplication().getPackageManager()).toString();
            String string2 = Env.getApplication().getString(2131888744);
            vVar.k(string2);
            vVar.d(string2);
            vVar.e(string);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public abstract int d();
}
