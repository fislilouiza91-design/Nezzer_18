package com.alibaba.aliexpresshd.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.android.PushAppLifeCycleManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ph.e;
import zf.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AppBroadcastReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ACTION_APP_SWITCH_TO_BACKGROUND = "com.aliexpress.android.AppBroadcastReceiver.ACTION_APP_SWITCH_TO_BACKGROUND";
    public static final String ACTION_APP_SWITCH_TO_EXIT = "com.aliexpress.android.AppBroadcastReceiver.ACTION_APP_SWITCH_TO_EXIT";
    public static final String ACTION_APP_SWITCH_TO_FOREGROUND = "com.aliexpress.android.AppBroadcastReceiver.ACTION_APP_SWITCH_TO_FOREGROUND";
    public static final String ACTION_CONSUME_MESSAGE = "com.aliexpress.android.AppBroadcastReceiver.ACTION_CONSUME_MESSAGE";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        byte b12 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372754794")) {
            iSurgeon.surgeon$dispatch("-372754794", new Object[]{this, context, intent});
        }
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        e.j("push_flow_app broadcast", a.c("receive action: ", action));
        action.getClass();
        switch (action.hashCode()) {
            case -643737940:
                if (!action.equals(ACTION_CONSUME_MESSAGE)) {
                    b12 = -1;
                } else {
                    b12 = 0;
                }
                break;
            case -487410670:
                if (!action.equals(ACTION_APP_SWITCH_TO_FOREGROUND)) {
                    b12 = -1;
                } else {
                    b12 = 1;
                }
                break;
            case 490905597:
                if (!action.equals(ACTION_APP_SWITCH_TO_BACKGROUND)) {
                    b12 = -1;
                } else {
                    b12 = 2;
                }
                break;
            case 1141380909:
                if (!action.equals(ACTION_APP_SWITCH_TO_EXIT)) {
                    b12 = -1;
                }
                break;
            default:
                b12 = -1;
                break;
        }
        switch (b12) {
            case 0:
                i.f(intent.getStringExtra("key_message_id"));
                break;
            case 1:
                PushAppLifeCycleManager.a().f(1);
                vf.a.f().a();
                break;
            case 2:
                PushAppLifeCycleManager.a().f(2);
                break;
            case 3:
                PushAppLifeCycleManager.a().f(0);
                break;
        }
    }
}
