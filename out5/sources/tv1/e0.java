package tv1;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0 {

    @NotNull
    public final List<h0> a;

    @NotNull
    public final EmptySet b;

    @NotNull
    public final EmptyList c;

    public e0(@NotNull List list, @NotNull EmptySet modulesWhoseInternalsAreVisible, @NotNull EmptyList directExpectedByDependencies, @NotNull EmptySet allExpectedByDependencies) {
        kotlin.jvm.internal.i.f(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        kotlin.jvm.internal.i.f(directExpectedByDependencies, "directExpectedByDependencies");
        kotlin.jvm.internal.i.f(allExpectedByDependencies, "allExpectedByDependencies");
        this.a = list;
        this.b = modulesWhoseInternalsAreVisible;
        this.c = directExpectedByDependencies;
    }
}
