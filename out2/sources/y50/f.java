package y50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.text.Regex;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final List<Pair<Regex, Integer>> b = r.g(new Pair[]{new Pair(new Regex("aliexpress\\.(com|ru|us)/s/(item|aidetail)/(\\d+)\\.html"), 3), new Pair(new Regex("aliexpress\\.(com|ru|us)/(item|aidetail)/.+/(\\d+)\\.html"), 3), new Pair(new Regex("aliexpress\\.(com|ru|us)/(item|i|aidetail)/(\\d+)\\.html"), 3)});

    @NotNull
    public static final Regex c = new Regex("aliexpress:/product/detail\\?.*productId=(\\d+)");

    public final String a(String str, boolean z) {
        kotlin.text.j jVarFind$default;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827294248")) {
            return (String) iSurgeon.surgeon$dispatch("827294248", new Object[]{this, str, Boolean.valueOf(z)});
        }
        if (z) {
            String strP = t.p(str, "//", "/");
            if (!t.t(strP, "aliexpress:/product/detail", false)) {
                strP = null;
            }
            if (strP != null && (jVarFind$default = Regex.find$default(c, strP, 0, 2, (Object) null)) != null) {
                return (String) y.J(1, jVarFind$default.b());
            }
        }
        return null;
    }

    public final String b(String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301890412")) {
            return (String) iSurgeon.surgeon$dispatch("1301890412", new Object[]{this, str});
        }
        for (Pair<Regex, Integer> pair : b) {
            Regex regex = (Regex) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            kotlin.text.j jVarFind$default = Regex.find$default(regex, str, 0, 2, (Object) null);
            if (jVarFind$default != null && (str2 = (String) y.J(iIntValue, jVarFind$default.b())) != null) {
                return str2;
            }
        }
        return null;
    }

    @Nullable
    public final String c(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047833526")) {
            return (String) iSurgeon.surgeon$dispatch("1047833526", new Object[]{this, str, Boolean.valueOf(z)});
        }
        try {
            String strB = b(str);
            return strB == null ? a(str, z) : strB;
        } catch (Exception unused) {
            return null;
        }
    }
}
