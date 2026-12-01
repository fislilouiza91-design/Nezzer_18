package ry0;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051854315")) {
            iSurgeon.surgeon$dispatch("2051854315", new Object[]{context});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2094623136")) {
            iSurgeon2.surgeon$dispatch("2094623136", new Object[]{context});
        } else {
            ib0.a.c().B("CACHE_SEARCH_CATEGORY_HISTORY_VIEWED");
        }
    }
}
