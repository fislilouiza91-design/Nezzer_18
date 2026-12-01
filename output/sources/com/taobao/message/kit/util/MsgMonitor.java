package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MsgMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void commitCount(String str, String str2, double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829768055")) {
            iSurgeon.surgeon$dispatch("-829768055", new Object[]{str, str2, Double.valueOf(d12)});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().commitCount(str, str2, d12);
        }
    }

    public static void commitFail(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827835740")) {
            iSurgeon.surgeon$dispatch("-1827835740", new Object[]{str, str2, str3, str4});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().commitFail(str, str2, str3, str4);
        }
    }

    public static void commitStat(String str, String str2, Map<String, String> map, Map<String, Double> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773546118")) {
            iSurgeon.surgeon$dispatch("-773546118", new Object[]{str, str2, map, map2});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().commitStat(str, str2, map, map2);
        }
    }

    public static void commitSuccess(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017016353")) {
            iSurgeon.surgeon$dispatch("1017016353", new Object[]{str, str2});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().commitSuccess(str, str2);
        }
    }

    public static void register(String str, String str2, List<String> list, List<String> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027271420")) {
            iSurgeon.surgeon$dispatch("-1027271420", new Object[]{str, str2, list, list2});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().register(str, str2, list, list2);
        }
    }

    public static void commitCount(String str, String str2, String str3, double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1497763521")) {
            iSurgeon.surgeon$dispatch("-1497763521", new Object[]{str, str2, str3, Double.valueOf(d12)});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().commitCount(str, str2, str3, d12);
        }
    }

    public static void commitFail(String str, String str2, String str3, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736623762")) {
            iSurgeon.surgeon$dispatch("-1736623762", new Object[]{str, str2, str3, str4, str5});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().commitFail(str, str2, str3, str4, str5);
        }
    }

    public static void commitSuccess(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564016043")) {
            iSurgeon.surgeon$dispatch("564016043", new Object[]{str, str2, str3});
        } else {
            if (ConfigManager.getInstance().getMonitorAdapter() == null) {
                return;
            }
            ConfigManager.getInstance().getMonitorAdapter().commitSuccess(str, str2, str3);
        }
    }
}
