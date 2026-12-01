package com.alibaba.aliexpresshd.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.z;
import com.alibaba.aliexpresshd.NotificationDispatcherActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;
import java.util.Objects;
import org.android.agoo.intent.IntentUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a extends AsyncTask<Object, Void, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Object[] objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "973623138")) {
                return (Void) iSurgeon.surgeon$dispatch("973623138", new Object[]{this, objArr});
            }
            NotificationReceiver.access$000(NotificationReceiver.this, (Context) objArr[0], (Intent) objArr[1]);
            return null;
        }
    }

    public static void access$000(NotificationReceiver notificationReceiver, Context context, Intent intent) {
        notificationReceiver.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328853136")) {
            iSurgeon.surgeon$dispatch("-1328853136", new Object[]{notificationReceiver, context, intent});
            return;
        }
        String stringExtra = intent.getStringExtra("command");
        if ((TextUtils.equals(stringExtra, "message_readed") || TextUtils.equals(stringExtra, "message_deleted")) && TextUtils.equals(stringExtra, "message_readed")) {
            Bundle extras = intent.getExtras();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "868211939")) {
                iSurgeon2.surgeon$dispatch("868211939", new Object[]{notificationReceiver, context, extras});
            } else {
                if (extras == null) {
                    try {
                        extras = new Bundle();
                    } catch (Throwable th2) {
                        i.b("NotificationReceiver_handleActionPrams", th2);
                        sf.a.b("NotificationReceiver", "handleActionPrams Error " + th2.getMessage());
                    }
                }
                Intent intent2 = new Intent((Context) com.aidc.immortal.a.f6247a, (Class<?>) NotificationDispatcherActivity.class);
                intent2.putExtra("agoo_notify_id", 1);
                intent2.putExtra("NotificationDispatcherActivity_intent_key_data_type", "TaobaoIntentService");
                intent2.putExtra("key_message_id", extras.getString("id"));
                intent2.putExtra("is_recall_message", "1");
                intent2.putExtra("type", extras.getString("type"));
                intent2.putExtra("from", "push");
                intent2.putExtra("url", extras.getString("notifyContentTargetUrl"));
                intent2.putExtra("command", "message_readed");
                intent2.addFlags(335544320);
                com.aidc.immortal.a.f6247a.startActivity(intent2);
            }
            String stringExtra2 = intent.getStringExtra("id");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1266837773")) {
                iSurgeon3.surgeon$dispatch("-1266837773", new Object[]{notificationReceiver, context, stringExtra2});
            } else {
                if (TextUtils.isEmpty(stringExtra2)) {
                    return;
                }
                Intent intent3 = new Intent(AppBroadcastReceiver.ACTION_CONSUME_MESSAGE);
                intent3.setClass(context, AppBroadcastReceiver.class);
                intent3.putExtra("key_message_id", stringExtra2);
                context.sendBroadcast(intent3);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169316629")) {
            iSurgeon.surgeon$dispatch("-169316629", new Object[]{this, context, intent});
            return;
        }
        Objects.toString(intent);
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (TextUtils.equals(action, IntentUtil.getAgooCommand(context))) {
            try {
                new a().execute(context, intent);
            } catch (Throwable th2) {
                i.b("NotificationReceiver_onReceive", th2);
                sf.a.b("NotificationReceiver", "onUserCommand is error,e=" + th2.toString());
                sf.a.b("NotificationReceiver", Log.getStackTraceString(th2));
            }
        }
        if ("CANCEL_DESIGNATED_NOTIFICATION".equals(action)) {
            z zVar = new z(context);
            int intExtra = intent.getIntExtra("agoo_notify_id", 0);
            sf.a.a("NotificationReceiver", "cancel notificationId:" + intExtra);
            zVar.b(intExtra);
        }
    }
}
