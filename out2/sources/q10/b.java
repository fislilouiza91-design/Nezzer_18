package q10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Set;
import kotlin.collections.o0;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final Set<String> b = o0.e("splcheck_suggest");

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1877224376") ? ((Boolean) iSurgeon.surgeon$dispatch("-1877224376", new Object[]{this, str})).booleanValue() : !y.A(b, str);
    }

    public final boolean b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2023431255") ? ((Boolean) iSurgeon.surgeon$dispatch("-2023431255", new Object[]{this, str})).booleanValue() : !str.equals("forbidden_keywords");
    }
}
