package com.taobao.tao.messagekit.core.utils;

import androidx.collection.a;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.Package;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MsgMonitor {
    private static IMonitor monitor;

    public interface IMonitor {
        void commitCount(String str, String str2, double d12);

        void commitCount(String str, String str2, String str3, double d12);

        void commitFail(String str, String str2, String str3, String str4);

        void commitStat(String str, String str2, Map<String, String> map, Map<String, Double> map2);

        void commitSuccess(String str, String str2);

        void register(String str, String str2, List<String> list, List<String> list2);
    }

    public static void commitCount(String str, String str2, double d12) {
        IMonitor iMonitor = monitor;
        if (iMonitor == null) {
            return;
        }
        iMonitor.commitCount(str, str2, d12);
    }

    public static void commitFail(String str, String str2, String str3, String str4) {
        IMonitor iMonitor = monitor;
        if (iMonitor == null) {
            return;
        }
        iMonitor.commitFail(str, str2, str3, str4);
    }

    public static void commitMonitor(Package r6) {
        IMonitor iMonitor = monitor;
        if (iMonitor == null) {
            return;
        }
        iMonitor.commitStat(Constant.Monitor.MODULE, Constant.Monitor.MSG_DURATION, new a<String, String>() { // from class: com.taobao.tao.messagekit.core.utils.MsgMonitor.1
            {
                put(Constant.Monitor.D_BIZ, "" + this.val$p.msg.bizCode());
                put(Constant.Monitor.D_DUP, "" + this.val$p.msg.needACK());
                put(Constant.Monitor.D_MQTT, "" + this.val$p.msg.msgType());
                put(Constant.Monitor.D_TYPE, "" + this.val$p.msg.type());
                put(Constant.Monitor.D_SUB, "" + this.val$p.msg.subType());
                put(Constant.Monitor.D_TOPIC, this.val$p.msg.topic());
            }
        }, new a<String, Double>() { // from class: com.taobao.tao.messagekit.core.utils.MsgMonitor.2
            {
                put(Constant.Monitor.M_FLOW, Double.valueOf(this.val$p.alongTime));
                put(Constant.Monitor.M_NET, Double.valueOf(this.val$p.netTime));
                put(Constant.Monitor.M_PACK, Double.valueOf(this.val$p.packTime));
            }
        });
    }

    public static void commitStat(String str, String str2, Map<String, String> map, Map<String, Double> map2) {
        IMonitor iMonitor = monitor;
        if (iMonitor == null) {
            return;
        }
        iMonitor.commitStat(str, str2, map, map2);
    }

    public static void commitSuccess(String str, String str2) {
        IMonitor iMonitor = monitor;
        if (iMonitor == null) {
            return;
        }
        iMonitor.commitSuccess(str, str2);
    }

    public static void register(String str, String str2, List<String> list, List<String> list2) {
        IMonitor iMonitor = monitor;
        if (iMonitor == null) {
            return;
        }
        iMonitor.register(str, str2, list, list2);
    }

    public static void setMonitor(IMonitor iMonitor) {
        monitor = iMonitor;
    }

    public static void commitCount(String str, String str2, String str3, double d12) {
        IMonitor iMonitor = monitor;
        if (iMonitor == null) {
            return;
        }
        iMonitor.commitCount(str, str2, str3, d12);
    }
}
