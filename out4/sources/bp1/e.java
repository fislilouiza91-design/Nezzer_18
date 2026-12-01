package bp1;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.v;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.data.model.CardType;
import com.lazada.msg.ui.notification.msgbox.receiver.MessageBoxPushClickReceiver;
import com.lazada.msg.ui.notification.msgbox.receiver.MessageBoxPushDeleteReceiver;
import com.lazada.msg.ui.util.h0;
import com.lazada.msg.ui.util.n;
import com.lazada.msg.ui.util.s;
import com.taobao.message.kit.util.MessageLog;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final AccsMessage d;

    public e(AccsMessage accsMessage, NotificationManager notificationManager) {
        this.a = notificationManager;
        this.b = new v(n.a(), n.a().getPackageName());
        this.d = accsMessage;
    }

    @Override // bp1.b
    public final void b() {
        Serializable serializable = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-265257468")) {
            iSurgeon.surgeon$dispatch("-265257468", new Object[]{this});
            return;
        }
        Context contextA = n.a();
        int iNextInt = b.c.nextInt(CardType.OFFICIAL_MESSAGE_SYSTEM_TEXT);
        int i = 999900 + iNextInt;
        Intent intentCreateIntent = MessageBoxPushClickReceiver.createIntent(contextA);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-728367514")) {
            iSurgeon2.surgeon$dispatch("-728367514", new Object[]{this, intentCreateIntent});
        } else {
            intentCreateIntent.putExtra("message", serializable);
        }
        PendingIntent activity = s.a() ? PendingIntent.getActivity(contextA, i, s.b(intentCreateIntent), h0.a()) : PendingIntent.getBroadcast(contextA, i, intentCreateIntent, h0.a());
        v vVar = this.b;
        vVar.g = activity;
        Intent intentCreateIntent2 = MessageBoxPushDeleteReceiver.createIntent(contextA);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-728367514")) {
            iSurgeon3.surgeon$dispatch("-728367514", new Object[]{this, intentCreateIntent2});
        } else {
            intentCreateIntent2.putExtra("message", serializable);
        }
        vVar.z.deleteIntent = PendingIntent.getBroadcast(contextA, iNextInt + 999901, intentCreateIntent2, h0.a());
    }

    @Override // bp1.b
    public void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042948347")) {
            iSurgeon.surgeon$dispatch("-2042948347", new Object[]{this});
            return;
        }
        super.c();
        StringBuilder sb = new StringBuilder("assembleTickerAndContent, message = ");
        AccsMessage accsMessage = this.d;
        sb.append(accsMessage);
        MessageLog.d("PushClickDelegateNotification", sb.toString());
        boolean zIsEmpty = TextUtils.isEmpty(accsMessage.content);
        v vVar = this.b;
        if (zIsEmpty) {
            MessageLog.w("PushClickDelegateNotification", "message.getSummary is empty");
        } else {
            vVar.k(accsMessage.content);
            vVar.d(accsMessage.content);
        }
        vVar.e(accsMessage.title);
    }

    @Override // bp1.b
    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801587331")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1801587331", new Object[]{this})).intValue();
        }
        AccsMessage accsMessage = this.d;
        return TextUtils.isEmpty(accsMessage.messageId) ? accsMessage.hashCode() : accsMessage.messageId.hashCode();
    }
}
