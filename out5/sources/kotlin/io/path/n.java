package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements kotlin.sequences.i<Path> {
    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<Path> iterator() {
        kotlin.collections.o.k(PathWalkOption.BREADTH_FIRST, null);
        throw null;
    }
}
