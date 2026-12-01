package com.taobao.tao.powermsg.managers.command;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.Command;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.powermsg.Utils;
import com.taobao.tao.powermsg.managers.StateManager;
import com.taobao.tao.powermsg.model.ICmdProcessor;
import com.taobao.tao.powermsg.model.Report;
import java.util.List;
import uu1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConnectionCmdProcessor implements ICmdProcessor {
    private static final String TAG = "ConnectionCmdProcessor";

    @Override // com.taobao.tao.powermsg.model.ICmdProcessor
    @Nullable
    public Ack OnCommand(@NonNull Command command) {
        List<StateManager.SubscribeItem> allSubItems = StateManager.getAllSubItems();
        if (command.header.statusCode != 1000) {
            for (StateManager.SubscribeItem subscribeItem : allSubItems) {
                if (StateManager.isSubscribed(subscribeItem.topic, subscribeItem.bizTag) && subscribeItem.role == 5) {
                    MsgLog.i(TAG, "pushFlag ", subscribeItem.topic);
                    Utils.powerMsgRouter().getPullManager().pushFlag(subscribeItem.topic, subscribeItem.bizTag, 0);
                }
            }
            return null;
        }
        for (StateManager.SubscribeItem subscribeItem2 : allSubItems) {
            if (StateManager.isSubscribed(subscribeItem2.topic, subscribeItem2.bizTag) && subscribeItem2.role == 5) {
                Package r7 = new Package(Report.create());
                Report report = (Report) r7.msg;
                HeaderV1.Header header = report.header;
                header.statusCode = 1000;
                header.subType = MsgSubType.connectReport;
                header.topic = subscribeItem2.topic;
                report.setBizTag(subscribeItem2.bizTag);
                MsgLog.i(TAG, "report ", subscribeItem2.topic);
                MsgLog.d(TAG, r7);
                l.f(r7).subscribe(MsgRouter.getInstance().getUpStream());
            }
        }
        return null;
    }
}
