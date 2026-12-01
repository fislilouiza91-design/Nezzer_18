package rg;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.NotificationDispatcherActivity;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.aliexpresshd.receiver.AppBroadcastReceiver;
import com.alibaba.aliexpresshd.statusbar.NotifyId;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Intent a(Context context, Intent intent, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114312485")) {
            return (Intent) iSurgeon.surgeon$dispatch("1114312485", new Object[]{context, intent, Integer.valueOf(i10)});
        }
        Intent intent2 = new Intent(context, (Class<?>) NotificationDispatcherActivity.class);
        intent2.putExtra("NotificationDispatcherActivity_intent_key_data_type", "TaobaoIntentService");
        intent2.putExtra("key_message_id", intent.getStringExtra("id"));
        intent2.putExtra("isFullScreenNotify", intent.getBooleanExtra("isFullScreenNotify", false));
        intent2.putExtra("agoo_notify_id", i10);
        intent2.putExtra("command", "message_readed");
        return intent2;
    }

    public static void b(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1552248056")) {
            iSurgeon.surgeon$dispatch("1552248056", new Object[]{intent});
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("command");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            int intExtra = intent.getIntExtra("agoo_notify_id", -1);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1010177819")) {
                iSurgeon2.surgeon$dispatch("-1010177819", new Object[]{Integer.valueOf(intExtra), stringExtra});
            } else if (TextUtils.equals(stringExtra, "message_readed") || TextUtils.equals(stringExtra, "message_deleted")) {
                ch.b.b().e(new NotifyId(intExtra));
            }
            d(intent, stringExtra);
            sf.a.a("push_flow_AgooNotifyReporter", "onUserCommand,command=" + stringExtra + ",intent=" + intent.toString());
        } catch (Throwable th2) {
            i.b("handleMessageConsumed_exception", th2);
            AppMonitor.Counter.commit("AgooNotifyReporter", "handleMessageConsumed_exception", CodeInputView.EMPTY_TEXT, 0.0d);
            sf.a.b("push_flow_AgooNotifyReporter", "handleUserCommand_exception" + th2.toString());
        }
    }

    public static void c(NotificationDispatcherActivity notificationDispatcherActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684958986")) {
            iSurgeon.surgeon$dispatch("-1684958986", new Object[]{notificationDispatcherActivity, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent(AppBroadcastReceiver.ACTION_CONSUME_MESSAGE);
            intent.setClass(notificationDispatcherActivity, AppBroadcastReceiver.class);
            intent.putExtra("key_message_id", str);
            notificationDispatcherActivity.sendBroadcast(intent);
        }
    }

    public static void d(Intent intent, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952322453")) {
            iSurgeon.surgeon$dispatch("-952322453", new Object[]{intent, str});
            return;
        }
        String stringExtra = intent.getStringExtra("id");
        if (TextUtils.isEmpty(intent.getStringExtra("is_recall_message"))) {
            if (TextUtils.equals(str, "message_readed")) {
                zf.i.g(AgooPushMessageRecallInfo.STATUS_BAR_CLICK, stringExtra);
            } else {
                TextUtils.equals(str, "message_deleted");
            }
        }
    }

    public static void e(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333066681")) {
            iSurgeon.surgeon$dispatch("1333066681", new Object[]{str, Integer.valueOf(i10)});
        } else {
            if (i10 == 0 || TextUtils.isEmpty(str)) {
                return;
            }
            zf.i.j(i10, str);
            zf.i.g(-1, str);
        }
    }
}
