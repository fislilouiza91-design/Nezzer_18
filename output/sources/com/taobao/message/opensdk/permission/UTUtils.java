package com.taobao.message.opensdk.permission;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.accs.utl.UTMini;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.UTTrackProvider;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class UTUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "UTUtils";

    public static final void clickEventTrack(String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803437721")) {
            iSurgeon.surgeon$dispatch("1803437721", new Object[]{str, str2, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitCustomUTEvent(str, 2101, str2, null, null, map);
        }
    }

    public static final void customEventTrack(String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1714624518")) {
            iSurgeon.surgeon$dispatch("-1714624518", new Object[]{str, str2, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitCustomUTEvent(str, UTMini.EVENTID_AGOO, str2, null, null, map);
        }
    }

    public static void pageEventTrack(Activity activity, String str, boolean z12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640529413")) {
            iSurgeon.surgeon$dispatch("1640529413", new Object[]{activity, str, Boolean.valueOf(z12), Long.valueOf(j12)});
        }
    }

    public static final void showEventTrack(String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1160259206")) {
            iSurgeon.surgeon$dispatch("1160259206", new Object[]{str, str2, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitCustomUTEvent(str, SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM, str2, null, null, map);
        }
    }

    public static void pageEventTrack(Activity activity, String str, boolean z12, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397252858")) {
            iSurgeon.surgeon$dispatch("-1397252858", new Object[]{activity, str, Boolean.valueOf(z12), map});
        }
    }

    public static void pageEventTrack(Activity activity, String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191466655")) {
            iSurgeon.surgeon$dispatch("191466655", new Object[]{activity, str, Boolean.valueOf(z12)});
        } else {
            pageEventTrack(activity, str, z12, -1L);
        }
    }
}
