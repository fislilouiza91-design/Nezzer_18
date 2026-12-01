package gg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510637245")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1510637245", new Object[]{charSequence})).booleanValue();
        }
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1972668810")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1972668810", new Object[]{str})).booleanValue();
        }
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i12 = 0; i12 < length; i12++) {
            if (!Character.isWhitespace(str.charAt(i12))) {
                return false;
            }
        }
        return true;
    }
}
