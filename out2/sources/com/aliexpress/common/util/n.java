package com.aliexpress.common.util;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        new HashSet(100);
    }

    public static void a(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1313548400")) {
            iSurgeon.surgeon$dispatch("-1313548400", new Object[]{aEApp});
            return;
        }
        try {
            ib0.a.c().B("CACHE_RECENTLY_SEARCH");
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("RecentViewedUtil", e, new Object[0]);
        }
    }

    public static void b(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1243332611")) {
            iSurgeon.surgeon$dispatch("1243332611", new Object[]{aEApp});
            return;
        }
        try {
            ib0.a.c().B("CACHE_RECENTLY_VIEWED");
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("RecentViewedUtil", e, new Object[0]);
        }
    }

    public static ArrayList c(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036114392")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("-2036114392", new Object[]{context, str, 2});
        }
        ArrayList arrayListQ = ib0.a.c().q(20, "CACHE_RECENTLY_SEARCH");
        if (arrayListQ == null || arrayListQ.size() <= 0) {
            return arrayListQ;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < arrayListQ.size(); i++) {
            if (((String) arrayListQ.get(i)).contains(str) && i < 2) {
                arrayList.add((String) arrayListQ.get(i));
            }
        }
        return arrayList;
    }
}
