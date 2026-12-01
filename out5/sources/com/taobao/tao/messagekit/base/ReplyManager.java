package com.taobao.tao.messagekit.base;

import androidx.annotation.NonNull;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import uu1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReplyManager {
    private static final String TAG = "ReplyManager";

    public static boolean send(@NonNull Package r5) {
        if (r5.msg.type() != 5 || !r5.msg.needACK()) {
            return false;
        }
        Package r2 = new Package(r5);
        r2.msg = new Ack(r5.msg);
        MsgLog.i(TAG, "reply ack >", r5.msg.routerId());
        MsgLog.d(TAG, r2);
        l.f(r2).subscribe(MsgRouter.getInstance().getUpStream());
        return true;
    }
}
