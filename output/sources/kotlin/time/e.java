package kotlin.time;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class e {
    @SinceKotlin(version = "1.5")
    public static final long a(long j12, @NotNull DurationUnit sourceUnit, @NotNull DurationUnit targetUnit) {
        i.f(sourceUnit, "sourceUnit");
        i.f(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j12, sourceUnit.getTimeUnit());
    }
}
