package com.taobao.tao.powermsg.managers.command;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.b;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Command;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.powermsg.model.ICmdProcessor;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BlockCmdProcessor implements ICmdProcessor {
    private static final String TAG = "CMDBlock";
    private ConcurrentHashMap<String, Long> blocks = new ConcurrentHashMap<>();

    private String keyBlock(int i, int i2, String str, String str2) {
        return b.a(str, "+", str2, androidx.recyclerview.widget.b.b(i, "", i2, "+", "+"));
    }

    @Override // com.taobao.tao.powermsg.model.ICmdProcessor
    @Nullable
    public Ack OnCommand(@NonNull Command command) {
        if (TextUtils.isEmpty(command.header.topic) && !command.header.userId.equals(MsgEnvironment.getUserId())) {
            return null;
        }
        HeaderV1.Header header = command.header;
        int i = header.subType;
        if (i == 301) {
            this.blocks.put(keyBlock(command.sysCode, command.bizCode, header.topic, header.userId), Long.valueOf(System.currentTimeMillis() + ((long) (command.body.periodTime * 1000))));
            Integer numValueOf = Integer.valueOf(command.bizCode);
            HeaderV1.Header header2 = command.header;
            MsgLog.d(TAG, "cmd block:", numValueOf, header2.topic, header2.userId, Integer.valueOf(command.body.periodTime));
        } else if (i == 302) {
            this.blocks.remove(keyBlock(command.sysCode, command.bizCode, header.topic, header.userId));
            Integer numValueOf2 = Integer.valueOf(command.bizCode);
            HeaderV1.Header header3 = command.header;
            MsgLog.d(TAG, "cmd unBlock:", numValueOf2, header3.topic, header3.userId, Integer.valueOf(command.body.periodTime));
        }
        return null;
    }

    public Ack executeCmd(Package<BaseMessage> r4) {
        M m = r4.msg;
        if (((BaseMessage) m).type != 1 || !isBlocked(r4.sysCode, ((BaseMessage) m).bizCode, ((BaseMessage) m).header.topic)) {
            return null;
        }
        Ack ack = new Ack((BaseMessage) r4.msg);
        ack.setStatus(-3002);
        r4.msg = ack;
        r4.sysCode = ack.sysCode;
        return ack;
    }

    public boolean isBlocked(int i, int i2, String str) {
        String strKeyBlock = keyBlock(i, i2, str, MsgEnvironment.getUserId());
        Long l = this.blocks.get(strKeyBlock);
        if (l == null || System.currentTimeMillis() > l.longValue()) {
            this.blocks.remove(strKeyBlock);
            return false;
        }
        MsgLog.d(TAG, "block:", strKeyBlock);
        return true;
    }
}
