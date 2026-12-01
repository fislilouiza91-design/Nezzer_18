package com.taobao.tao.powermsg.managers.pull;

import com.taobao.tao.messagekit.base.ConfigManager;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.core.model.ErrorMessage;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.Constant;
import com.taobao.tao.powermsg.common.protocol.sysData.nano.SysBizV1;
import com.taobao.tao.powermsg.managers.StateManager;
import com.taobao.tao.powermsg.model.ReportInfo;
import cv1.a;
import io.reactivex.internal.functions.Functions;
import java.util.HashMap;
import java.util.Map;
import uu1.l;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PullMsgListener implements IResultCallback {
    private static final String TAG = "PullManager";
    private final int errorLine = ConfigManager.getRemoteInt(Constant.PULL_RETRY_ERROR, 5);
    private PullConf pullConf;

    public PullMsgListener(PullConf pullConf) {
        this.pullConf = pullConf;
    }

    @Override // com.taobao.tao.messagekit.core.model.IResultCallback
    public void onResult(final int i, Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        Object obj = map.get("context");
        if (!(obj instanceof Long) || obj.equals(this.pullConf.reqContext)) {
            l.f(map).k(a.a).i(new g<Map<String, Object>>() { // from class: com.taobao.tao.powermsg.managers.pull.PullMsgListener.1
                /* JADX WARN: Code duplicated, block: B:13:0x006d  */
                /* JADX WARN: Code duplicated, block: B:16:0x0082  */
                /* JADX WARN: Code duplicated, block: B:18:0x0102  */
                /* JADX WARN: Code duplicated, block: B:21:0x012c  */
                /* JADX WARN: Code duplicated, block: B:28:0x0160  */
                /* JADX WARN: Code duplicated, block: B:32:0x01ee  */
                /* JADX WARN: Code duplicated, block: B:33:0x01f5  */
                /* JADX WARN: Code duplicated, block: B:36:0x0218  */
                /* JADX WARN: Code duplicated, block: B:37:0x0274  */
                /* JADX WARN: Code duplicated, block: B:39:0x0278  */
                /* JADX WARN: Code duplicated, block: B:41:0x0287 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:42:0x0288  */
                /* JADX WARN: Code duplicated, block: B:44:0x02f9  */
                /* JADX WARN: Code duplicated, block: B:46:0x030c  */
                /* JADX WARN: Code duplicated, block: B:49:0x03a0  */
                /* JADX WARN: Code duplicated, block: B:51:0x03aa  */
                /* JADX WARN: Instruction removed from duplicated block: B:51:0x03aa, please report this as an issue */
                @Override // yu1.g
                public void accept(Map<String, Object> map2) throws Exception {
                    char c;
                    char c2;
                    char c3;
                    int i2;
                    long j;
                    int i3;
                    int i4;
                    Object obj2;
                    char c4;
                    Object obj3;
                    String str;
                    int i5;
                    int remoteInt;
                    PullMsgListener.this.pullConf.pull_ing.set(0);
                    if (map2 != null) {
                        c = 5;
                        if (map2.get("data") instanceof SysBizV1.PullMsgInfo) {
                            SysBizV1.PullMsgInfo pullMsgInfo = (SysBizV1.PullMsgInfo) map2.get("data");
                            i3 = pullMsgInfo.role;
                            c2 = 4;
                            c3 = 3;
                            j = pullMsgInfo.offset;
                            i2 = pullMsgInfo.period;
                        }
                        MsgMonitor.commitStat(Constant.MONITOR_MODULE, Constant.MONITOR_PULL_DURATION, new androidx.collection.a<String, String>() { // from class: com.taobao.tao.powermsg.managers.pull.PullMsgListener.1.1
                            {
                                put(Constant.D_BIZ, "" + PullMsgListener.this.pullConf.bizCode);
                                put(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.D_TOPIC, PullMsgListener.this.pullConf.topic);
                                put("code", "" + i);
                                put("mode", "" + PullMsgListener.this.pullConf.pullType);
                                put("time", "" + PullMsgListener.this.pullConf.currentDuration);
                            }
                        }, new androidx.collection.a<String, Double>() { // from class: com.taobao.tao.powermsg.managers.pull.PullMsgListener.1.2
                            {
                                put(Constant.M_DURATION, Double.valueOf((System.nanoTime() - PullMsgListener.this.pullConf.reqContext.longValue()) / 1000.0d));
                            }
                        });
                        if (j > 0) {
                            PullMsgListener.this.pullConf.index = j;
                        }
                        if (i == 1000) {
                            PullMsgListener.this.pullConf.error = 0;
                            StateManager.setRoleAPeriod(PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i3, i2);
                            Integer numValueOf = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                            Integer numValueOf2 = Integer.valueOf(i3);
                            Integer numValueOf3 = Integer.valueOf(i2);
                            Long lValueOf = Long.valueOf(PullMsgListener.this.pullConf.index);
                            String str2 = PullMsgListener.this.pullConf.topic;
                            String str3 = PullMsgListener.this.pullConf.currentBizTag;
                            Object[] objArr = new Object[12];
                            objArr[0] = "receivePullMsg >";
                            objArr[1] = numValueOf;
                            objArr[2] = "role:";
                            objArr[c3] = numValueOf2;
                            objArr[c2] = "period";
                            objArr[c] = numValueOf3;
                            objArr[6] = "offset:";
                            objArr[7] = lValueOf;
                            objArr[8] = "topic:";
                            objArr[9] = str2;
                            objArr[10] = ReportInfo.COL_BTAG;
                            objArr[11] = str3;
                            MsgLog.i(PullMsgListener.TAG, objArr);
                            if (-2 == PullMsgListener.this.pullConf.pull_status.get()) {
                                StateManager.setRoleAPeriod(PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i3, i2);
                            }
                            PullMsgListener.this.pullConf.pull_status.set(1);
                            MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.C_PULL_CNT_SUCCESS, 1.0d);
                            MsgMonitor.commitSuccess(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.PULL_RATE);
                            return;
                        }
                        PullConf pullConf = PullMsgListener.this.pullConf;
                        i4 = pullConf.error + 1;
                        pullConf.error = i4;
                        if (i4 % PullMsgListener.this.errorLine == 0 || (PullMsgListener.this.pullConf.pullType != 2 && 1 == PullMsgListener.this.pullConf.flagPull.get())) {
                            obj2 = "type";
                            c4 = '\f';
                        } else {
                            ErrorMessage errorMessageCreate = ErrorMessage.create();
                            errorMessageCreate.bizCode = PullMsgListener.this.pullConf.bizCode;
                            errorMessageCreate.header.topic = PullMsgListener.this.pullConf.topic;
                            errorMessageCreate.header.statusCode = -3006;
                            errorMessageCreate.sysCode = 1;
                            Integer numValueOf4 = Integer.valueOf(i);
                            Integer numValueOf5 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                            String str4 = PullMsgListener.this.pullConf.topic;
                            c4 = '\f';
                            String str5 = PullMsgListener.this.pullConf.currentBizTag;
                            obj2 = "type";
                            Object[] objArr2 = new Object[8];
                            objArr2[0] = "notify pull Error >";
                            objArr2[1] = numValueOf4;
                            objArr2[2] = obj2;
                            objArr2[c3] = numValueOf5;
                            objArr2[c2] = "topic:";
                            objArr2[c] = str4;
                            objArr2[6] = ReportInfo.COL_BTAG;
                            objArr2[7] = str5;
                            MsgLog.d(PullMsgListener.TAG, objArr2);
                            l.f(new Package(errorMessageCreate)).subscribe(MsgRouter.getInstance().getDownStream());
                        }
                        PullMsgListener.this.pullConf.flagPull.set(0);
                        if (map2 != null) {
                            obj3 = map2.get(com.taobao.tao.messagekit.core.Contants.Constant.KEY_RE_MSG);
                        } else {
                            obj3 = null;
                        }
                        str = (String) obj3;
                        MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.C_PULL_CNT_FAILD, 1.0d);
                        MsgMonitor.commitFail(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.PULL_RATE, "" + i, str);
                        i5 = i;
                        if (i5 == -3001) {
                            PullMsgListener.this.pullConf.pull_status.set(2);
                            MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.C_PULL_CNT_FAILD_TIMEOUT, 1.0d);
                            Integer numValueOf6 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                            Long lValueOf2 = Long.valueOf(PullMsgListener.this.pullConf.index);
                            String str6 = PullMsgListener.this.pullConf.topic;
                            String str7 = PullMsgListener.this.pullConf.currentBizTag;
                            Object[] objArr3 = new Object[8];
                            objArr3[0] = "PullMsg Timeout >";
                            objArr3[1] = numValueOf6;
                            objArr3[2] = "offset:";
                            objArr3[c3] = lValueOf2;
                            objArr3[c2] = "topic:";
                            objArr3[c] = str6;
                            objArr3[6] = ReportInfo.COL_BTAG;
                            objArr3[7] = str7;
                            MsgLog.e(PullMsgListener.TAG, objArr3);
                        } else if (i5 == 4001) {
                            PullMsgListener.this.pullConf.pull_status.set(1);
                            Integer numValueOf7 = Integer.valueOf(i);
                            Integer numValueOf8 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                            Long lValueOf3 = Long.valueOf(PullMsgListener.this.pullConf.index);
                            Integer numValueOf9 = Integer.valueOf(PullMsgListener.this.pullConf.currentDuration);
                            String str8 = PullMsgListener.this.pullConf.topic;
                            String str9 = PullMsgListener.this.pullConf.currentBizTag;
                            Object[] objArr4 = new Object[13];
                            objArr4[0] = "pullMsg Mtop Error >";
                            objArr4[1] = numValueOf7;
                            objArr4[2] = str;
                            objArr4[c3] = obj2;
                            objArr4[c2] = numValueOf8;
                            objArr4[c] = "offset:";
                            objArr4[6] = lValueOf3;
                            objArr4[7] = "duration:";
                            objArr4[8] = numValueOf9;
                            objArr4[9] = "topic:";
                            objArr4[10] = str8;
                            objArr4[11] = ReportInfo.COL_BTAG;
                            objArr4[c4] = str9;
                            MsgLog.e(PullMsgListener.TAG, objArr4);
                            StateManager.setRoleAPeriod(PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i3, i2);
                        } else {
                            if (-2 == PullMsgListener.this.pullConf.pull_status.get()) {
                                return;
                            }
                            PullMsgListener.this.pullConf.pull_status.set(-2);
                            Integer numValueOf10 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                            Long lValueOf4 = Long.valueOf(PullMsgListener.this.pullConf.index);
                            String str10 = PullMsgListener.this.pullConf.topic;
                            Object[] objArr5 = new Object[6];
                            objArr5[0] = "PullMsg flow limit >";
                            objArr5[1] = numValueOf10;
                            objArr5[2] = "offset:";
                            objArr5[c3] = lValueOf4;
                            objArr5[c2] = "pullConf.topic:";
                            objArr5[c] = str10;
                            MsgLog.e(PullMsgListener.TAG, objArr5);
                            remoteInt = ConfigManager.getRemoteInt(Constant.PULL_TIME_LIMIT, 20);
                            String str11 = PullMsgListener.this.pullConf.topic;
                            String str12 = PullMsgListener.this.pullConf.currentBizTag;
                            int i6 = PullMsgListener.this.pullConf.pullType;
                            if (PullMsgListener.this.pullConf.currentDuration > remoteInt) {
                                remoteInt = (int) (((double) PullMsgListener.this.pullConf.currentDuration) * 1.5d);
                            }
                            StateManager.setRoleAPeriod(str11, str12, i6, remoteInt);
                        }
                        if (PullMsgListener.this.pullConf.error > 600) {
                            PullMsgListener.this.pullConf.error = 0;
                            return;
                        }
                        ReportInfo reportInfo = new ReportInfo(MonitorManager.generateMonitorId(null, null), 2, PullMsgListener.this.pullConf.bizCode, PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i, PullMsgListener.this.pullConf.pullType);
                        reportInfo.source = 2;
                        reportInfo.taskId = "" + PullMsgListener.this.pullConf.index;
                        MonitorManager.record(reportInfo);
                    }
                    c = 5;
                    c2 = 4;
                    c3 = 3;
                    i2 = -1;
                    j = -1;
                    i3 = 0;
                    MsgMonitor.commitStat(Constant.MONITOR_MODULE, Constant.MONITOR_PULL_DURATION, new androidx.collection.a<String, String>() { // from class: com.taobao.tao.powermsg.managers.pull.PullMsgListener.1.1
                        {
                            put(Constant.D_BIZ, "" + PullMsgListener.this.pullConf.bizCode);
                            put(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.D_TOPIC, PullMsgListener.this.pullConf.topic);
                            put("code", "" + i);
                            put("mode", "" + PullMsgListener.this.pullConf.pullType);
                            put("time", "" + PullMsgListener.this.pullConf.currentDuration);
                        }
                    }, new androidx.collection.a<String, Double>() { // from class: com.taobao.tao.powermsg.managers.pull.PullMsgListener.1.2
                        {
                            put(Constant.M_DURATION, Double.valueOf((System.nanoTime() - PullMsgListener.this.pullConf.reqContext.longValue()) / 1000.0d));
                        }
                    });
                    if (j > 0) {
                        PullMsgListener.this.pullConf.index = j;
                    }
                    if (i == 1000) {
                        PullMsgListener.this.pullConf.error = 0;
                        StateManager.setRoleAPeriod(PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i3, i2);
                        Integer numValueOf11 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                        Integer numValueOf12 = Integer.valueOf(i3);
                        Integer numValueOf13 = Integer.valueOf(i2);
                        Long lValueOf5 = Long.valueOf(PullMsgListener.this.pullConf.index);
                        String str13 = PullMsgListener.this.pullConf.topic;
                        String str14 = PullMsgListener.this.pullConf.currentBizTag;
                        Object[] objArr6 = new Object[12];
                        objArr6[0] = "receivePullMsg >";
                        objArr6[1] = numValueOf11;
                        objArr6[2] = "role:";
                        objArr6[c3] = numValueOf12;
                        objArr6[c2] = "period";
                        objArr6[c] = numValueOf13;
                        objArr6[6] = "offset:";
                        objArr6[7] = lValueOf5;
                        objArr6[8] = "topic:";
                        objArr6[9] = str13;
                        objArr6[10] = ReportInfo.COL_BTAG;
                        objArr6[11] = str14;
                        MsgLog.i(PullMsgListener.TAG, objArr6);
                        if (-2 == PullMsgListener.this.pullConf.pull_status.get()) {
                            StateManager.setRoleAPeriod(PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i3, i2);
                        }
                        PullMsgListener.this.pullConf.pull_status.set(1);
                        MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.C_PULL_CNT_SUCCESS, 1.0d);
                        MsgMonitor.commitSuccess(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.PULL_RATE);
                        return;
                    }
                    PullConf pullConf2 = PullMsgListener.this.pullConf;
                    i4 = pullConf2.error + 1;
                    pullConf2.error = i4;
                    if (i4 % PullMsgListener.this.errorLine == 0) {
                        obj2 = "type";
                        c4 = '\f';
                    } else {
                        obj2 = "type";
                        c4 = '\f';
                    }
                    PullMsgListener.this.pullConf.flagPull.set(0);
                    if (map2 != null) {
                        obj3 = map2.get(com.taobao.tao.messagekit.core.Contants.Constant.KEY_RE_MSG);
                    } else {
                        obj3 = null;
                    }
                    str = (String) obj3;
                    MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.C_PULL_CNT_FAILD, 1.0d);
                    MsgMonitor.commitFail(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.PULL_RATE, "" + i, str);
                    i5 = i;
                    if (i5 == -3001) {
                        PullMsgListener.this.pullConf.pull_status.set(2);
                        MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, com.taobao.tao.messagekit.core.Contants.Constant.Monitor.C_PULL_CNT_FAILD_TIMEOUT, 1.0d);
                        Integer numValueOf14 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                        Long lValueOf6 = Long.valueOf(PullMsgListener.this.pullConf.index);
                        String str15 = PullMsgListener.this.pullConf.topic;
                        String str16 = PullMsgListener.this.pullConf.currentBizTag;
                        Object[] objArr7 = new Object[8];
                        objArr7[0] = "PullMsg Timeout >";
                        objArr7[1] = numValueOf14;
                        objArr7[2] = "offset:";
                        objArr7[c3] = lValueOf6;
                        objArr7[c2] = "topic:";
                        objArr7[c] = str15;
                        objArr7[6] = ReportInfo.COL_BTAG;
                        objArr7[7] = str16;
                        MsgLog.e(PullMsgListener.TAG, objArr7);
                    } else if (i5 == 4001) {
                        PullMsgListener.this.pullConf.pull_status.set(1);
                        Integer numValueOf15 = Integer.valueOf(i);
                        Integer numValueOf16 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                        Long lValueOf7 = Long.valueOf(PullMsgListener.this.pullConf.index);
                        Integer numValueOf17 = Integer.valueOf(PullMsgListener.this.pullConf.currentDuration);
                        String str17 = PullMsgListener.this.pullConf.topic;
                        String str18 = PullMsgListener.this.pullConf.currentBizTag;
                        Object[] objArr8 = new Object[13];
                        objArr8[0] = "pullMsg Mtop Error >";
                        objArr8[1] = numValueOf15;
                        objArr8[2] = str;
                        objArr8[c3] = obj2;
                        objArr8[c2] = numValueOf16;
                        objArr8[c] = "offset:";
                        objArr8[6] = lValueOf7;
                        objArr8[7] = "duration:";
                        objArr8[8] = numValueOf17;
                        objArr8[9] = "topic:";
                        objArr8[10] = str17;
                        objArr8[11] = ReportInfo.COL_BTAG;
                        objArr8[c4] = str18;
                        MsgLog.e(PullMsgListener.TAG, objArr8);
                        StateManager.setRoleAPeriod(PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i3, i2);
                    } else {
                        if (-2 == PullMsgListener.this.pullConf.pull_status.get()) {
                            return;
                        }
                        PullMsgListener.this.pullConf.pull_status.set(-2);
                        Integer numValueOf18 = Integer.valueOf(PullMsgListener.this.pullConf.pullType);
                        Long lValueOf8 = Long.valueOf(PullMsgListener.this.pullConf.index);
                        String str19 = PullMsgListener.this.pullConf.topic;
                        Object[] objArr9 = new Object[6];
                        objArr9[0] = "PullMsg flow limit >";
                        objArr9[1] = numValueOf18;
                        objArr9[2] = "offset:";
                        objArr9[c3] = lValueOf8;
                        objArr9[c2] = "pullConf.topic:";
                        objArr9[c] = str19;
                        MsgLog.e(PullMsgListener.TAG, objArr9);
                        remoteInt = ConfigManager.getRemoteInt(Constant.PULL_TIME_LIMIT, 20);
                        String str110 = PullMsgListener.this.pullConf.topic;
                        String str111 = PullMsgListener.this.pullConf.currentBizTag;
                        int i7 = PullMsgListener.this.pullConf.pullType;
                        if (PullMsgListener.this.pullConf.currentDuration > remoteInt) {
                            remoteInt = (int) (((double) PullMsgListener.this.pullConf.currentDuration) * 1.5d);
                        }
                        StateManager.setRoleAPeriod(str110, str111, i7, remoteInt);
                    }
                    if (PullMsgListener.this.pullConf.error > 600) {
                        PullMsgListener.this.pullConf.error = 0;
                        return;
                    }
                    ReportInfo reportInfo2 = new ReportInfo(MonitorManager.generateMonitorId(null, null), 2, PullMsgListener.this.pullConf.bizCode, PullMsgListener.this.pullConf.topic, PullMsgListener.this.pullConf.currentBizTag, i, PullMsgListener.this.pullConf.pullType);
                    reportInfo2.source = 2;
                    reportInfo2.taskId = "" + PullMsgListener.this.pullConf.index;
                    MonitorManager.record(reportInfo2);
                }
            }, Functions.e, Functions.c);
        }
    }
}
