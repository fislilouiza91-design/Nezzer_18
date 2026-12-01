package dh;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.widget.service.track.WidgetTrackConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2007829727")) {
        } else {
            map.put(WidgetTrackConstant.SINGLE_OS_EVENT_PARAMS, "Android_".concat(str));
        }
    }
}
