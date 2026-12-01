package com.taobao.tao.powermsg;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.base.ConfigManager;
import com.taobao.tao.messagekit.base.monitor.IMonitorInfo;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.powermsg.common.CountPowerMessage;
import com.taobao.tao.powermsg.common.JoinPowerMessage;
import com.taobao.tao.powermsg.common.PowerMessage;
import com.taobao.tao.powermsg.common.PowerMsgService;
import com.taobao.tao.powermsg.common.TextPowerMessage;
import com.taobao.tao.powermsg.managers.StateManager;
import com.taobao.tao.powermsg.model.Message;
import com.taobao.tao.powermsg.model.P2P;
import com.taobao.tao.powermsg.model.ReportInfo;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Utils {
    private static final String TAG = "Utils";

    public static void Logd(String str, @NonNull PowerMessage powerMessage) {
        Integer numValueOf = Integer.valueOf(powerMessage.bizCode);
        String str2 = powerMessage.topic;
        Integer numValueOf2 = Integer.valueOf(powerMessage.type);
        Boolean boolValueOf = Boolean.valueOf(powerMessage.needAck);
        String str3 = powerMessage.from;
        String str4 = powerMessage.to;
        Long lValueOf = Long.valueOf(powerMessage.timestamp);
        String str5 = powerMessage.userId;
        Integer numValueOf3 = Integer.valueOf(powerMessage.qosLevel);
        Boolean boolValueOf2 = Boolean.valueOf(powerMessage.sendFullTags);
        String string = Arrays.toString(powerMessage.tags);
        byte[] bArr = powerMessage.data;
        MsgLog.d(str, null, "msg:", numValueOf, "topic:", str2, "type:", numValueOf2, "ack:", boolValueOf, "from:", str3, "to:", str4, "timestamp:", lValueOf, "usr", str5, "qos", numValueOf3, "sendFullTags", boolValueOf2, "tags", string, "data", Integer.valueOf(bArr != null ? bArr.length : 0));
    }

    @NonNull
    public static PowerMessage fromBaseMessage(BaseMessage baseMessage) {
        PowerMessage powerMessage = new PowerMessage();
        if (baseMessage instanceof Message) {
            int i = baseMessage.header.subType;
            if (i == 101) {
                powerMessage = new TextPowerMessage();
            } else if (i == 102) {
                powerMessage = new CountPowerMessage();
            } else if (i == 103) {
                powerMessage = new JoinPowerMessage();
            }
            Message message = (Message) baseMessage;
            BodyV1.Msg msg = message.body;
            powerMessage.from = msg.from;
            powerMessage.to = msg.to;
            powerMessage.timestamp = msg.timestamp;
            powerMessage.tags = msg.sendTags;
            powerMessage.sendFullTags = msg.sendFullTags;
            powerMessage.data = message.content;
        } else if (baseMessage instanceof P2P) {
            powerMessage.data = ((P2P) baseMessage).content;
        }
        HeaderV1.Header header = baseMessage.header;
        powerMessage.type = header.subType;
        powerMessage.bizCode = baseMessage.bizCode;
        powerMessage.topic = header.topic;
        powerMessage.userId = header.userId;
        powerMessage.qosLevel = baseMessage.qosLevel;
        powerMessage.needAck = baseMessage.needACK;
        powerMessage.priority = header.priority;
        powerMessage.messageId = header.messageId;
        powerMessage.fromData();
        return powerMessage;
    }

    @Nullable
    public static String getBizTag(@NonNull BaseMessage baseMessage) {
        String[] strArr;
        if (!(baseMessage instanceof Message) || (strArr = ((Message) baseMessage).body.sendTags) == null || strArr.length <= 0) {
            return null;
        }
        return strArr[0];
    }

    public static long getMonitorReportDefaultTime() {
        int remoteInt = ConfigManager.getRemoteInt(MonitorManager.CONF_DEFAULT_TIME, 2);
        if (remoteInt < 0) {
            return -1L;
        }
        return remoteInt * 1000;
    }

    public static PowerMsgRouter powerMsgRouter() {
        return (PowerMsgRouter) PowerMsgService.getImpl();
    }

    public static void record(@NonNull Package<BaseMessage> r3, int i) {
        int i2 = ((BaseMessage) r3.msg).header.monitorTag;
        if (i2 == -2) {
            return;
        }
        if (i2 == 0) {
            record(r3, i, getMonitorReportDefaultTime(), false);
        } else {
            record(r3, i, i2 < 0 ? -1L : i2 * 1000, true);
        }
    }

    @NonNull
    public static String safeBizTag(@Nullable String str) {
        return "_default";
    }

    public static boolean shouldReport(IMonitorInfo iMonitorInfo, long j) {
        if (ConfigManager.getRemoteInt(com.taobao.tao.messagekit.core.Contants.Constant.CONF_MONITOR_RANGE_OPEN, 1) != 0) {
            long remoteLong = ConfigManager.getRemoteLong(com.taobao.tao.messagekit.core.Contants.Constant.CONF_MONITOR_RANGE_MOD, 10000L);
            long j2 = MsgEnvironment.deviceNO;
            long j3 = j2 % remoteLong;
            MsgLog.d(TAG, Long.valueOf(j2), " report condition >>", Long.valueOf(j3));
            if (ConfigManager.getRemoteLong(com.taobao.tao.messagekit.core.Contants.Constant.CONF_MONITOR_RANGE_LEFT, -10000L) <= j3 && j3 <= ConfigManager.getRemoteLong(com.taobao.tao.messagekit.core.Contants.Constant.CONF_MONITOR_RANGE_RIGHT, 10000L)) {
                return true;
            }
        }
        return false;
    }

    public static BaseMessage toMessage(PowerMessage powerMessage) {
        powerMessage.toData();
        Message messageCreate = Message.create();
        messageCreate.bizCode = powerMessage.bizCode;
        messageCreate.content = powerMessage.data;
        messageCreate.sysCode = 1;
        messageCreate.needACK = powerMessage.needAck;
        if (!TextUtils.isEmpty(powerMessage.topic)) {
            messageCreate.header.topic = powerMessage.topic;
        }
        messageCreate.header.subType = powerMessage.type;
        if (!TextUtils.isEmpty(powerMessage.from)) {
            messageCreate.body.from = powerMessage.from;
        }
        if (!TextUtils.isEmpty(powerMessage.to)) {
            messageCreate.body.to = powerMessage.to;
        }
        BodyV1.Msg msg = messageCreate.body;
        msg.timestamp = powerMessage.timestamp;
        messageCreate.qosLevel = (byte) powerMessage.qosLevel;
        msg.sendFullTags = powerMessage.sendFullTags;
        String[] strArr = powerMessage.tags;
        if (strArr != null) {
            msg.sendTags = strArr;
        }
        messageCreate.content = powerMessage.data;
        return messageCreate;
    }

    @Nullable
    public static String getBizTag(@NonNull PowerMessage powerMessage) {
        String[] strArr = powerMessage.tags;
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        return strArr[0];
    }

    public static void record(@NonNull Package<BaseMessage> r8, int i, long j, boolean z) {
        String strGenerateMonitorId = MonitorManager.generateMonitorId(r8.dataId, ((BaseMessage) r8.msg).header.messageId);
        M m = r8.msg;
        int i2 = ((BaseMessage) m).bizCode;
        String str = ((BaseMessage) m).header.topic;
        String bizTag = getBizTag((BaseMessage) m);
        M m2 = r8.msg;
        ReportInfo reportInfo = new ReportInfo(strGenerateMonitorId, 1, i2, str, bizTag, i, ((Integer) StateManager.getRoleAPeriod(((BaseMessage) m2).header.topic, getBizTag((BaseMessage) m2)).a).intValue());
        reportInfo.source = r8.dataSourceType;
        reportInfo.taskId = MonitorManager.getMonitorTaskId(r8.tag, r8.offset);
        M m3 = r8.msg;
        if (m3 instanceof Message) {
            reportInfo.serverTime = ((Message) m3).body.timestamp;
        }
        if (z) {
            reportInfo.mark = 1;
        }
        MonitorManager.record(reportInfo, j, z);
    }

    public static void record(String str, int i, int i2, int i3, String str2) {
        record(str, i, i2, i3, str2, getMonitorReportDefaultTime());
    }

    public static void record(String str, int i, int i2, int i3, String str2, long j) {
        ReportInfo reportInfo = new ReportInfo(str, i, 0, null, null, i2, 0);
        reportInfo.source = i3;
        reportInfo.taskId = str2;
        MonitorManager.record(reportInfo, j, false);
    }
}
