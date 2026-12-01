package com.taobao.tao.powermsg.converters;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.base.network.NetworkManager;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Command;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.Utils;
import com.taobao.tao.powermsg.common.PowerMessage;
import com.taobao.tao.powermsg.common.protocol.sysData.nano.SysBizV1;
import com.taobao.tao.powermsg.model.Count;
import com.taobao.tao.powermsg.model.Message;
import com.taobao.tao.powermsg.model.P2P;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.r;
import java.util.ArrayList;
import java.util.List;
import uu1.l;
import yu1.g;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ParseKit {
    static final String TAG = "ParseKit";

    /* JADX WARN: Code duplicated, block: B:31:0x0079 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:81:0x0186  */
    /* JADX WARN: Code duplicated, block: B:82:0x0188  */
    /* JADX WARN: Code duplicated, block: B:84:0x018e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0191  */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0076. Please report as an issue. */
    @Nullable
    public static Package<BaseMessage> toPackage(@NonNull DataProtocol dataProtocol, String str, int i, String str2, long j) {
        byte b;
        BaseMessage ack;
        String str3;
        int i2;
        BaseConnection connection;
        byte b2 = dataProtocol.mqttMsgType;
        byte b3 = dataProtocol.type;
        String str4 = null;
        try {
            if (b2 == 4 || b2 == 9 || b2 == 11) {
                try {
                    ack = new Ack();
                } catch (InvalidProtocolBufferNanoException e) {
                    e = e;
                    b = 1;
                    MsgLog.e(TAG, e, "Protocol parse error");
                    e.printStackTrace();
                    ack = null;
                }
            } else if (b3 == 3) {
                ack = new Command();
            } else if (b3 == 1) {
                ack = new Message();
            } else if (b3 == 2) {
                ack = new Count();
            } else if (b3 == 5) {
                ack = new P2P();
            } else {
                Utils.record(str, 1, Constant.ReportCode.UNKNOWN_MESSAGE_TYPE, i, MonitorManager.getMonitorTaskId(str2, j));
                MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_CONSUME_OTHERS, 1.0d);
                ack = null;
            }
            if (ack != null) {
                ack.fromProtocol(dataProtocol);
                if (ack instanceof Ack) {
                    final Ack ack2 = (Ack) ack;
                    if (b2 != 9 && b2 != 11) {
                        switch (ack2.header.subType) {
                            case 402:
                                byte[] bArr = ack2.reContent;
                                if (bArr != null) {
                                    ack2.data = SysBizV1.TopicStat.parseFrom(bArr);
                                }
                                break;
                            case 403:
                                byte[] bArr2 = ack2.reContent;
                                if (bArr2 != null) {
                                    ack2.data = SysBizV1.TopicUser.parseFrom(bArr2);
                                }
                                break;
                            case 404:
                                new r(l.f(new BaseConnection.Received(MonitorManager.generateMonitorId(null, null), 3, "", ack2.reContent)).b(new ReceivedConverter()), new h<List<Package>, List<PowerMessage>>() { // from class: com.taobao.tao.powermsg.converters.ParseKit.2
                                    @Override // yu1.h
                                    public List<PowerMessage> apply(List<Package> list) throws Exception {
                                        ArrayList arrayList = new ArrayList();
                                        for (Package r1 : list) {
                                            if (r1.msg.type() == 1) {
                                                arrayList.add(Utils.fromBaseMessage((BaseMessage) r1.msg));
                                            }
                                        }
                                        return arrayList;
                                    }
                                }).i(new g<List<PowerMessage>>() { // from class: com.taobao.tao.powermsg.converters.ParseKit.1
                                    @Override // yu1.g
                                    public void accept(List<PowerMessage> list) throws Exception {
                                        MsgLog.d(ParseKit.TAG, "pullHistory >", Integer.valueOf(list.size()));
                                        ack2.data = list;
                                    }
                                }, Functions.e, Functions.c);
                                break;
                            case MsgSubType.reqMsg /* 405 */:
                                byte[] bArr3 = ack2.reContent;
                                if (bArr3 != null) {
                                    SysBizV1.PullMsgInfo from = SysBizV1.PullMsgInfo.parseFrom(bArr3);
                                    int i3 = 0;
                                    while (true) {
                                        SysBizV1.PullMsgInfo.PullMsg[] pullMsgArr = from.pullMsg;
                                        if (i3 >= pullMsgArr.length) {
                                            ack2.data = from;
                                        } else {
                                            SysBizV1.PullMsgInfo.PullMsg pullMsg = pullMsgArr[i3];
                                            byte[] bArr4 = pullMsg.messages;
                                            long j2 = pullMsg.offset;
                                            if (bArr4 != null && (connection = NetworkManager.getConnection(0)) != null) {
                                                connection.onReceive(new BaseConnection.Received(MonitorManager.generateMonitorId(str4, str4), 2, "" + j2, bArr4));
                                            }
                                            i3++;
                                            str4 = null;
                                        }
                                        break;
                                    }
                                }
                            default:
                                break;
                        }
                        if (ack == null && b == ack.version && b == ack.serializeType && b == ack.typeVersion && ((TextUtils.isEmpty(ack.header.sdkVersion) || Constant.VERSION.SDK.equalsIgnoreCase(ack.header.sdkVersion)) && !TextUtils.isEmpty(ack.header.messageId))) {
                            Package<BaseMessage> r0 = new Package<>(ack);
                            r0.dataId = str;
                            r0.dataSourceType = i;
                            r0.tag = str2;
                            r0.offset = j;
                            return r0;
                        }
                        MsgLog.e(TAG, "verification result is no");
                        if (ack == null) {
                            str3 = str;
                        } else {
                            str3 = ack.header.messageId;
                        }
                        if (ack == null) {
                            i2 = Constant.ReportCode.MESSAGE_PARSE_ERROR;
                        } else {
                            i2 = Constant.ReportCode.VERIFY_ERROR;
                        }
                        Utils.record(str3, 1, i2, i, MonitorManager.getMonitorTaskId(str2, j));
                        MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_CONSUME_OTHERS, 1.0d);
                        return null;
                    }
                    byte[] bArr5 = ack2.reContent;
                    if (bArr5 != null) {
                        ack2.data = BodyV1.Subscribe.parseFrom(bArr5);
                    }
                }
            }
            b = 1;
        } catch (InvalidProtocolBufferNanoException e2) {
            e = e2;
        }
        if (ack == null) {
        }
        MsgLog.e(TAG, "verification result is no");
        if (ack == null) {
            str3 = str;
        } else {
            str3 = ack.header.messageId;
        }
        if (ack == null) {
            i2 = Constant.ReportCode.MESSAGE_PARSE_ERROR;
        } else {
            i2 = Constant.ReportCode.VERIFY_ERROR;
        }
        Utils.record(str3, 1, i2, i, MonitorManager.getMonitorTaskId(str2, j));
        MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_CONSUME_OTHERS, 1.0d);
        return null;
    }
}
