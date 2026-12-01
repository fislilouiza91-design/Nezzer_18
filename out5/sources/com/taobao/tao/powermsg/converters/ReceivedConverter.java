package com.taobao.tao.powermsg.converters;

import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.tao.messagekit.base.ConfigManager;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.Utils;
import io.reactivex.internal.operators.observable.r;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import uu1.l;
import uu1.o;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReceivedConverter implements BaseConnection.Converter2Msg<BaseConnection.Received<byte[]>, List<Package>> {
    public static List<Package> parseReceive(String str, int i, String str2, byte[] bArr) {
        long j;
        long serverTime;
        String str3;
        String str4;
        String str5;
        long j2;
        char c;
        char c2;
        int i2;
        char c3;
        String str6;
        long size;
        ArrayList arrayList = new ArrayList(50);
        String str7 = Constant.Monitor.MODULE;
        if (bArr == null || bArr.length <= 0) {
            if (i == 1) {
                Utils.record(MonitorManager.generateMonitorId(null, null), 1, Constant.ReportCode.ACCS_EMPTY_DATA, i, str2);
                MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_ACCS_ERROR_CNT, 1.0d);
            }
            return arrayList;
        }
        if (i == 2) {
            try {
                j = Long.parseLong(str2);
            } catch (Exception unused) {
                j = 0;
            }
            serverTime = j;
            str3 = null;
        } else {
            serverTime = ConfigManager.getServerTime();
            str3 = str2;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<DataProtocol> list = DataProtocol.parse(bArr);
            if (list.size() < 1) {
                size = 0;
                c = 4;
                c2 = 3;
            } else {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                c = 4;
                c2 = 3;
                try {
                    size = jCurrentTimeMillis2 / ((long) list.size());
                } catch (Exception e) {
                    e = e;
                    str4 = str7;
                    str5 = str3;
                    j2 = serverTime;
                    i2 = 0;
                    c3 = 2;
                    str6 = str;
                    Utils.record(MonitorManager.generateMonitorId(str6, null), 1, Constant.ReportCode.PROTOCOL_PARSE_ERROR, i, MonitorManager.getMonitorTaskId(str5, j2));
                    MsgMonitor.commitCount(str4, Constant.Monitor.C_CONSUME_OTHERS, 1.0d);
                    Integer numValueOf = Integer.valueOf(i2);
                    Integer numValueOf2 = Integer.valueOf(bArr.length);
                    Object[] objArr = new Object[6];
                    objArr[i2] = "protocolList parse error >> connection:";
                    objArr[1] = numValueOf;
                    objArr[c3] = "dataId:";
                    objArr[c2] = str6;
                    objArr[c] = "data size:";
                    objArr[5] = numValueOf2;
                    MsgLog.e("ParseKit", e, objArr);
                    e.printStackTrace();
                    Integer numValueOf3 = Integer.valueOf(i);
                    Integer numValueOf4 = Integer.valueOf(arrayList.size());
                    Object[] objArr2 = new Object[6];
                    objArr2[i2] = "receiving data >> connection:";
                    objArr2[1] = numValueOf3;
                    objArr2[c3] = "dataId:";
                    objArr2[c2] = str6;
                    objArr2[c] = "msgs size:";
                    objArr2[5] = numValueOf4;
                    MsgLog.i("ParseKit", objArr2);
                    return arrayList;
                }
            }
            for (DataProtocol dataProtocol : list) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                str4 = str7;
                str5 = str3;
                j2 = serverTime;
                i2 = 0;
                c3 = 2;
                str6 = str;
                try {
                    Package<BaseMessage> r0 = ParseKit.toPackage(dataProtocol, str6, i, str5, j2);
                    if (r0 != null) {
                        r0.packTime = (System.currentTimeMillis() - jCurrentTimeMillis3) + size;
                        arrayList.add(r0);
                    }
                    str3 = str5;
                    serverTime = j2;
                    str7 = str4;
                } catch (Exception e2) {
                    e = e2;
                    Utils.record(MonitorManager.generateMonitorId(str6, null), 1, Constant.ReportCode.PROTOCOL_PARSE_ERROR, i, MonitorManager.getMonitorTaskId(str5, j2));
                    MsgMonitor.commitCount(str4, Constant.Monitor.C_CONSUME_OTHERS, 1.0d);
                    Integer numValueOf5 = Integer.valueOf(i2);
                    Integer numValueOf6 = Integer.valueOf(bArr.length);
                    Object[] objArr3 = new Object[6];
                    objArr3[i2] = "protocolList parse error >> connection:";
                    objArr3[1] = numValueOf5;
                    objArr3[c3] = "dataId:";
                    objArr3[c2] = str6;
                    objArr3[c] = "data size:";
                    objArr3[5] = numValueOf6;
                    MsgLog.e("ParseKit", e, objArr3);
                    e.printStackTrace();
                    Integer numValueOf7 = Integer.valueOf(i);
                    Integer numValueOf8 = Integer.valueOf(arrayList.size());
                    Object[] objArr4 = new Object[6];
                    objArr4[i2] = "receiving data >> connection:";
                    objArr4[1] = numValueOf7;
                    objArr4[c3] = "dataId:";
                    objArr4[c2] = str6;
                    objArr4[c] = "msgs size:";
                    objArr4[5] = numValueOf8;
                    MsgLog.i("ParseKit", objArr4);
                    return arrayList;
                }
            }
            i2 = 0;
            c3 = 2;
            str6 = str;
        } catch (Exception e3) {
            e = e3;
            str4 = Constant.Monitor.MODULE;
            str5 = str3;
            j2 = serverTime;
            c = 4;
            c2 = 3;
        }
        Integer numValueOf9 = Integer.valueOf(i);
        Integer numValueOf10 = Integer.valueOf(arrayList.size());
        Object[] objArr5 = new Object[6];
        objArr5[i2] = "receiving data >> connection:";
        objArr5[1] = numValueOf9;
        objArr5[c3] = "dataId:";
        objArr5[c2] = str6;
        objArr5[c] = "msgs size:";
        objArr5[5] = numValueOf10;
        MsgLog.i("ParseKit", objArr5);
        return arrayList;
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Msg, uu1.p
    public /* bridge */ /* synthetic */ o apply(l lVar) {
        return apply((l<BaseConnection.Received<byte[]>>) lVar);
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Msg
    public Ack convertResponse(int i, Map<String, Object> map) {
        return null;
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Msg, uu1.p
    public l<List<Package>> apply(l<BaseConnection.Received<byte[]>> lVar) {
        h<BaseConnection.Received<byte[]>, List<Package>> hVar = new h<BaseConnection.Received<byte[]>, List<Package>>() { // from class: com.taobao.tao.powermsg.converters.ReceivedConverter.1
            @Override // yu1.h
            public List<Package> apply(BaseConnection.Received<byte[]> received) throws Exception {
                return ReceivedConverter.parseReceive(received.dataId, received.source, received.tag, received.data);
            }
        };
        lVar.getClass();
        return new r(lVar, hVar);
    }
}
