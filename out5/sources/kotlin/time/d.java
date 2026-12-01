package kotlin.time;

import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1068:1\n1021#1,6:1070\n1024#1,3:1076\n1021#1,6:1079\n1021#1,6:1085\n1024#1,3:1091\n1#2:1069\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n*L\n936#1:1070,6\n970#1:1076,3\n973#1:1079,6\n976#1:1085,6\n1021#1:1091,3\n*E\n"})
public final class d {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = b.c;
        int i2 = c.a;
        return j2;
    }

    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final long b(long j, @NotNull DurationUnit unit) {
        i.f(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jA = e.a(4611686018426999999L, durationUnit, unit);
        if ((-jA) > j || j > jA) {
            DurationUnit targetUnit = DurationUnit.MILLISECONDS;
            i.f(targetUnit, "targetUnit");
            return a(kotlin.ranges.h.c(targetUnit.getTimeUnit().convert(j, unit.getTimeUnit())));
        }
        long jA2 = e.a(j, unit, durationUnit) << 1;
        int i = b.c;
        int i2 = c.a;
        return jA2;
    }
}
