package u20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyEvent;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Map<String, List<IGalaxyEvent>> map) {
        List<IGalaxyEvent> value;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970744116")) {
            iSurgeon.surgeon$dispatch("1970744116", new Object[]{map});
            return;
        }
        if (map == null) {
            return;
        }
        for (Map.Entry<String, List<IGalaxyEvent>> entry : map.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null) {
                for (IGalaxyEvent iGalaxyEvent : value) {
                    if (iGalaxyEvent != null) {
                        iGalaxyEvent.record();
                    }
                }
            }
        }
    }

    public static void b(Map<String, List<IGalaxyEvent>> map) {
        List<IGalaxyEvent> value;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694561223")) {
            iSurgeon.surgeon$dispatch("1694561223", new Object[]{map});
            return;
        }
        if (map == null) {
            return;
        }
        for (Map.Entry<String, List<IGalaxyEvent>> entry : map.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null) {
                for (IGalaxyEvent iGalaxyEvent : value) {
                    if (iGalaxyEvent != null) {
                        iGalaxyEvent.rollBack();
                    }
                }
            }
        }
    }
}
