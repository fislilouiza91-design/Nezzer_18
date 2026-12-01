package com.aliexpress.android.aeflash.health.tools;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1374273629")) {
                return (String) iSurgeon.surgeon$dispatch("-1374273629", new Object[]{this, str});
            }
            i.f(str, "pageUrl");
            if (str.length() <= 1500) {
                return str;
            }
            String strSubstring = str.substring(0, SecExceptionCode.SEC_ERROR_SIMULATORDETECT);
            i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }
    }
}
