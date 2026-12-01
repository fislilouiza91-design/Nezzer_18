package ky;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URLDecoder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230675522")) {
            return (String) iSurgeon.surgeon$dispatch("230675522", new Object[]{str});
        }
        i.f(str, "encoded");
        try {
            String strDecode = URLDecoder.decode(t.p(str, "+", "%2B"), "UTF-8");
            i.e(strDecode, "{\n            URLDecoder…%2B\"), \"UTF-8\")\n        }");
            return strDecode;
        } catch (Exception unused) {
            return str;
        }
    }
}
