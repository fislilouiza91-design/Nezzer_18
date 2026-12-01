package vg;

import aj1.j;
import android.widget.RemoteViews;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(RemoteViews remoteViews, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "678452683")) {
            iSurgeon.surgeon$dispatch("678452683", new Object[]{remoteViews, Integer.valueOf(i10)});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "496413238") ? ((Boolean) iSurgeon2.surgeon$dispatch("496413238", new Object[0])).booleanValue() : xf.b.a("rtl_status")) {
                remoteViews.setInt(i10, "setLayoutDirection", 1);
            } else {
                remoteViews.setInt(i10, "setLayoutDirection", 3);
            }
        } catch (Exception e10) {
            sf.a.b("RtlUtil", "adapterRtlByViewId e: " + e10);
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage() != null ? e10.getMessage() : CodeInputView.EMPTY_TEXT);
            j.f("Page_Push", "adapterRtlByViewId_Error", map);
        }
    }

    public static void b(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483602180")) {
            iSurgeon.surgeon$dispatch("1483602180", new Object[]{Boolean.valueOf(z10)});
            return;
        }
        xf.b.f("rtl_status", z10);
        sf.a.a("MainProcessRtlUtil", "module-launcher, saveMainProcessRtlStatus, isRtl:" + z10);
    }
}
