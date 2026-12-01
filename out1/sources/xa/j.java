package xa;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URLDecoder;
import kotlin.jvm.JvmStatic;
import kotlin.text.t;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final String a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443245987")) {
            return (String) iSurgeon.surgeon$dispatch("-1443245987", new Object[]{str});
        }
        if (str == null || str.length() == 0) {
            return str;
        }
        try {
            return URLDecoder.decode(za.b.f17439a.q() ? t.p(str, "+", "%2B") : str, "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }
}
