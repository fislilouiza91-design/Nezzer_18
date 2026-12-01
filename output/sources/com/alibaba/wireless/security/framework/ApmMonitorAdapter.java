package com.alibaba.wireless.security.framework;

import android.taobao.windvane.extra.uc.m;
import com.taobao.ju.track.param.BaseParamBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ApmMonitorAdapter {
    public static boolean isEnableFullTrackRecord() {
        return SGApmMonitorManager.getInstance().isEnableFullTrackRecord();
    }

    public static boolean isForeground() {
        return SGApmMonitorManager.getInstance().isForeground();
    }

    public static void jstage(String str, String str2) {
        SGApmMonitorManager.getInstance().addTrackInfo("j_" + str + BaseParamBuilder.DIVIDER + str2);
    }

    public static void jstageEnd(String str, String str2) {
        SGApmMonitorManager.getInstance().addTrackInfo(m.a("j_", str, BaseParamBuilder.DIVIDER, str2, "_e"));
    }

    public static void jstageStart(String str, String str2) {
        SGApmMonitorManager.getInstance().addTrackInfo(m.a("j_", str, BaseParamBuilder.DIVIDER, str2, "_s"));
    }

    public static void stage(String str, String str2) {
        SGApmMonitorManager.getInstance().addTrackInfo(str + BaseParamBuilder.DIVIDER + str2);
    }

    public static void stageEnd(String str, String str2) {
        SGApmMonitorManager.getInstance().addTrackInfo(str + BaseParamBuilder.DIVIDER + str2 + "_e");
    }

    public static void stageStart(String str, String str2) {
        SGApmMonitorManager.getInstance().addTrackInfo(str + BaseParamBuilder.DIVIDER + str2 + "_s");
    }
}
