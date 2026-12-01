package com.lazada.msg.ui.util;

import android.graphics.Color;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final Integer a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127790017")) {
            return (Integer) iSurgeon.surgeon$dispatch("-127790017", new Object[]{str});
        }
        if (str != null) {
            try {
                if (str.length() != 0) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.i.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (lowerCase.charAt(0) != '0' || lowerCase.charAt(1) != 'x') {
                        return Integer.valueOf(Color.parseColor(lowerCase));
                    }
                    String strSubstring = lowerCase.substring(1);
                    kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                    kotlin.text.c.a(16);
                    long j12 = Long.parseLong(strSubstring, 16);
                    if (lowerCase.length() == 8) {
                        j12 |= 4278190080L;
                    } else if (lowerCase.length() != 10) {
                    }
                    return Integer.valueOf((int) j12);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }
}
