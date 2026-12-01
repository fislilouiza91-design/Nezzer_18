package com.aliexpress.common.util;

import android.R;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends f61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void e(Object obj, String str, int i, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "249709355")) {
            iSurgeon.surgeon$dispatch("249709355", new Object[]{obj, str, Integer.valueOf(i), strArr});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2074020917")) {
            iSurgeon2.surgeon$dispatch("-2074020917", new Object[]{obj, str, Integer.valueOf(R.string.ok), Integer.valueOf(R.string.cancel), Integer.valueOf(i), strArr});
        } else {
            f61.b.a(obj);
            f61.b.b(obj, strArr, i);
        }
    }

    public static void g(MainActivity mainActivity, String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988491157")) {
            Boolean bool = Boolean.TRUE;
            iSurgeon.surgeon$dispatch("-1988491157", new Object[]{mainActivity, bool, bool, str, 100, strArr});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1206097653")) {
            Integer numValueOf = Integer.valueOf(R.string.ok);
            Integer numValueOf2 = Integer.valueOf(R.string.cancel);
            Boolean bool2 = Boolean.TRUE;
            iSurgeon2.surgeon$dispatch("-1206097653", new Object[]{mainActivity, bool2, bool2, str, numValueOf, numValueOf2, 100, strArr});
            return;
        }
        f61.b.a(mainActivity);
        boolean z = false;
        for (String str2 : strArr) {
            z = z || f61.b.f(mainActivity, str2);
        }
        new AlertDialog.Builder(mainActivity).setMessage(str).setCancelable(false).setPositiveButton(R.string.ok, new a(z, mainActivity, mainActivity, strArr)).create().show();
    }
}
