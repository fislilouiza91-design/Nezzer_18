package com.taobao.message.common.code;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class OfficialDbCodeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String getDbCodeId(@Nullable Code code, @Nullable Code code2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1631681924") ? (String) iSurgeon.surgeon$dispatch("1631681924", new Object[]{code, code2}) : getDbCodeId(SessionCodeConverter.getSessionId(code), SessionCodeConverter.getSessionId(code2));
    }

    public static String getDbCodeId(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748631344")) {
            return (String) iSurgeon.surgeon$dispatch("-748631344", new Object[]{str, str2});
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return a.a(str, "_p", str2);
    }
}
