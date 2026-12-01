package com.taobao.message.kit.util;

import androidx.annotation.StringRes;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ResourceUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String getStringResourceById(@StringRes int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576182246") ? (String) iSurgeon.surgeon$dispatch("1576182246", new Object[]{Integer.valueOf(i12)}) : Env.getApplication().getString(i12);
    }

    public static String getStringResourceByName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478163331")) {
            return (String) iSurgeon.surgeon$dispatch("-478163331", new Object[]{str});
        }
        try {
            return Env.getApplication().getString(Env.getApplication().getResources().getIdentifier(str, Constants.DefType.DEF_TYPE_STRING, Env.getApplication().getPackageName()));
        } catch (Exception unused) {
            return null;
        }
    }
}
