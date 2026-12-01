package qc;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2035828797") ? (String) iSurgeon.surgeon$dispatch("2035828797", new Object[0]) : "_aop_signature";
    }

    public static String b(@NonNull AEApp aEApp, @NonNull String str, @NonNull String str2, @NonNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114691793")) {
            return (String) iSurgeon.surgeon$dispatch("2114691793", new Object[]{aEApp, str, str2, arrayList});
        }
        int iIndexOf = str2.indexOf("param2");
        if (iIndexOf != -1) {
            str2 = str2.substring(iIndexOf);
        }
        if (str2 != null) {
            return b.a(aEApp.getApplicationContext(), str, str2, arrayList);
        }
        return null;
    }
}
