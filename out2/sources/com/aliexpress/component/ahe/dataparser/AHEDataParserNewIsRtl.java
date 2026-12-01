package com.aliexpress.component.ahe.dataparser;

import android.app.Activity;
import bc0.o;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.List;
import kb0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEDataParserNewIsRtl extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean isNewRtl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922850110")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1922850110", new Object[0])).booleanValue();
        }
        if (a.c() == null) {
            return isRtl();
        }
        List<WeakReference<Activity>> listD = a.c().d();
        if (listD == null || listD.isEmpty()) {
            return isRtl();
        }
        Activity activity = listD.get(0).get();
        if (activity == null) {
            return isRtl();
        }
        return activity.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static boolean isRtl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965706108")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("965706108", new Object[0])).booleanValue();
        }
        return AHEngine.p().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2051572888")) {
            return iSurgeon.surgeon$dispatch("-2051572888", new Object[]{this, objArr, aHERuntimeContext});
        }
        return o.e() ? Boolean.valueOf(isNewRtl()) : Boolean.valueOf(isRtl());
    }

    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1119994489") ? (String) iSurgeon.surgeon$dispatch("1119994489", new Object[]{this}) : "isRTL";
    }
}
