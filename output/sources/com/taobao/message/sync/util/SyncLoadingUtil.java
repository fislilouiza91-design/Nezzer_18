package com.taobao.message.sync.util;

import android.taobao.windvane.jsbridge.api.c;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.sync.constant.SyncConstants;
import l2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncLoadingUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void closeMessageFragmentLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845670548")) {
            iSurgeon.surgeon$dispatch("1845670548", new Object[0]);
        } else {
            sendMsgloadStatusBroadcast(SyncConstants.MESSAGE_FRAGMENT_MSG_LOAD_END);
        }
    }

    public static int parseToInt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170295600")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1170295600", new Object[]{str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e12) {
            e12.printStackTrace();
            return 0;
        }
    }

    private static void sendMsgloadStatusBroadcast(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524205714")) {
            iSurgeon.surgeon$dispatch("-524205714", new Object[]{str});
        } else {
            if (Env.getApplication() == null) {
                return;
            }
            a.b(Env.getApplication()).d(c.b(str));
        }
    }
}
