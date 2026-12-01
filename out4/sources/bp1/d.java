package bp1;

import ah.f;
import ah.q;
import ah.t;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.util.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static NotificationManager a;

    public static c a(AccsMessage accsMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038905953")) {
            return (c) iSurgeon.surgeon$dispatch("-1038905953", new Object[]{accsMessage, str});
        }
        return !TextUtils.isEmpty(accsMessage.imageUrl) ? new a(accsMessage, b(n.a())) : new e(accsMessage, b(n.a()));
    }

    public static synchronized NotificationManager b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96766445")) {
            return (NotificationManager) iSurgeon.surgeon$dispatch("96766445", new Object[]{context});
        }
        if (a == null) {
            a = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            if (Build.VERSION.SDK_INT >= 26) {
                tu0.b.a();
                NotificationChannel notificationChannelA = t.a(context.getPackageName(), context.getResources().getString(2131889469));
                f.c(notificationChannelA, context.getResources().getString(2131889468));
                q.d(a, notificationChannelA);
            }
        }
        return a;
    }
}
