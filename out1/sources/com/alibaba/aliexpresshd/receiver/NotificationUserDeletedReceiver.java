package com.alibaba.aliexpresshd.receiver;

import aj1.j;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.q;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh.p;
import java.util.HashMap;
import xg.a;
import xg.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationUserDeletedReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1700404049")) {
            iSurgeon.surgeon$dispatch("-1700404049", new Object[]{this, context, intent});
            return;
        }
        try {
            if (!"com.alibaba.aliexpresshd.notification.delete.action".equals(intent.getAction())) {
                return;
            }
            String stringExtra = intent.getStringExtra("task_uuid");
            String stringExtra2 = intent.getStringExtra("url");
            String stringExtra3 = intent.getStringExtra("title");
            String stringExtra4 = intent.getStringExtra("seid");
            String stringExtra5 = intent.getStringExtra("AliAgooMsgID");
            try {
                int intExtra = intent.getIntExtra("agoo_notify_id", -1);
                boolean booleanExtra = intent.getBooleanExtra("isFullScreenNotify", false);
                a.a("NotificationUserDeletedReceiver", "Notification was deleted,taskUuid:" + stringExtra + ",url:" + stringExtra2 + ",title:" + stringExtra3 + ",seid:" + stringExtra4 + ",messageId:" + stringExtra5 + ",notifyId:" + intExtra + ",isFullScreenNotify:" + booleanExtra);
                HashMap map = new HashMap();
                map.put("taskUuid", stringExtra);
                map.put("url", stringExtra2);
                map.put("title", stringExtra3);
                map.put("seid", stringExtra4);
                map.put("messageId", stringExtra5);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(booleanExtra);
                sb2.append(CodeInputView.EMPTY_TEXT);
                map.put("isFullScreenNotify", sb2.toString());
                p.a("Push_Delete_By_Drag", map);
                str = "Page_Push";
                try {
                    j.d(str, "Push_Delete_By_Drag", map);
                    g.j(context, Integer.valueOf(intExtra), booleanExtra, null);
                    return;
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Exception e11) {
                e = e11;
                str = "Page_Push";
            }
        } catch (Exception e12) {
            e = e12;
            str = "Page_Push";
        }
        sf.a.b("NotificationUserDeletedReceiver", "handleDeleteNotificationEvent error:" + e.getMessage());
        HashMap map2 = new HashMap();
        q.d(e, new StringBuilder(), CodeInputView.EMPTY_TEXT, map2, "error");
        j.f(str, "Push_Delete_By_Drag_Error", map2);
    }
}
