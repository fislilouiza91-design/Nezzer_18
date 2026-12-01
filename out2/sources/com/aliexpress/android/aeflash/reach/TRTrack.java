package com.aliexpress.android.aeflash.reach;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import java.util.Map;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TRTrack {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static String EVENT_REMINDER_NO = "TR_REMINDER_NO";
    public static String EVENT_REMINDER_SHOW = "TR_REMINDER_SHOW";
    public static String EVENT_REMINDER_YES = "TR_REMINDER_YES";
    public static String TAG = "TRTrack";

    public static void onCommitEvent(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543193239")) {
            iSurgeon.surgeon$dispatch("1543193239", new Object[]{str, map});
            return;
        }
        try {
            i.u(str, map);
        } catch (Exception e) {
            e.a.a(TAG, "onCommitEvent", e);
        }
    }

    public static void onUserClick(String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689045991")) {
            iSurgeon.surgeon$dispatch("1689045991", new Object[]{str, str2, map});
            return;
        }
        try {
            i.F(str, str2, map);
        } catch (Exception e) {
            e.a.a(TAG, "onUserClick", e);
        }
    }
}
