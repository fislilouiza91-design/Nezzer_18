package com.aliexpress.common.util;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        new HashMap();
    }

    public static void a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498722945")) {
            iSurgeon.surgeon$dispatch("-498722945", new Object[]{activity});
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619208872")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-619208872", new Object[0])).booleanValue();
        }
        return false;
    }

    public static void c(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683164542")) {
            iSurgeon.surgeon$dispatch("-683164542", new Object[]{str, strArr});
        }
    }
}
