package m20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final e a = new e();

    @NotNull
    public final String a(@Nullable String str, @NotNull String str2, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292671436")) {
            return (String) iSurgeon.surgeon$dispatch("-1292671436", new Object[]{this, map, str, str2});
        }
        Object obj = map.get(str);
        return obj instanceof String ? (String) obj : str2;
    }

    public final float b(@NotNull String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586899038")) {
            return ((Float) iSurgeon.surgeon$dispatch("1586899038", new Object[]{this, str, Float.valueOf(f)})).floatValue();
        }
        i.g(str, "s");
        try {
            if (w.C(str, ".", 0, false, 6) != w.F(str, ".", 0, 6)) {
                String strSubstring = str.substring(0, w.F(str, ".", 0, 6));
                i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(w.F(str, ".", 0, 6) + 1);
                i.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                str = strSubstring.concat(strSubstring2);
            }
            Float fValueOf = Float.valueOf(str);
            i.b(fValueOf, "java.lang.Float.valueOf(temp)");
            return fValueOf.floatValue();
        } catch (NumberFormatException unused) {
            return f;
        }
    }

    public final int c(int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828688183")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1828688183", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        try {
            Integer numValueOf = Integer.valueOf(str);
            i.b(numValueOf, "Integer.valueOf(s)");
            return numValueOf.intValue();
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
