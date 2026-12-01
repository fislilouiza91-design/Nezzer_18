package com.taobao.message.opensdk.permission;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
            utTrackProvider.commitCustomUTEvent(str, 2101, str2, (String) null, (String) null, map);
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
            utTrackProvider.commitCustomUTEvent(str, 19999, str2, (String) null, (String) null, map);
        }
    }

    public static void pageEventTrack(Activity activity, String str, boolean z, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640529413")) {
            iSurgeon.surgeon$dispatch("1640529413", new Object[]{activity, str, Boolean.valueOf(z), Long.valueOf(j)});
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
            utTrackProvider.commitCustomUTEvent(str, 2201, str2, (String) null, (String) null, map);
        }
    }

    public static void pageEventTrack(Activity activity, String str, boolean z, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397252858")) {
            iSurgeon.surgeon$dispatch("-1397252858", new Object[]{activity, str, Boolean.valueOf(z), map});
        }
    }

    public static void pageEventTrack(Activity activity, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191466655")) {
            iSurgeon.surgeon$dispatch("191466655", new Object[]{activity, str, Boolean.valueOf(z)});
        } else {
            pageEventTrack(activity, str, z, -1L);
        }
    }
}
