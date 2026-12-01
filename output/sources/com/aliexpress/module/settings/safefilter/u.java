package com.aliexpress.module.settings.safefilter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336424289")) {
            iSurgeon.surgeon$dispatch("-336424289", new Object[]{str, str2});
            return;
        }
        System.out.println("SafetyFilterUnifiedTag, " + str + AVFSCacheConstants.COMMA_SEP + str2);
    }

    public static void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125155710")) {
            iSurgeon.surgeon$dispatch("1125155710", new Object[]{str, str2});
            return;
        }
        System.err.println("SafetyFilterUnifiedTag, " + str + AVFSCacheConstants.COMMA_SEP + str2);
    }

    public static void c(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748402174")) {
            iSurgeon.surgeon$dispatch("-748402174", new Object[]{"SettingServiceImpl", "ON_USER_CHOOSE_FINISHED_ACTION, wantedSee: %s", objArr});
        } else {
            com.aliexpress.service.utils.l.a("SafetyFilterUnifiedTag", "SettingServiceImpl, ON_USER_CHOOSE_FINISHED_ACTION, wantedSee: %s", objArr);
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468052285")) {
            iSurgeon.surgeon$dispatch("-468052285", new Object[]{str, str2, objArr});
            return;
        }
        com.aliexpress.service.utils.l.c("SafetyFilterUnifiedTag", str + AVFSCacheConstants.COMMA_SEP + str2, objArr);
    }
}
