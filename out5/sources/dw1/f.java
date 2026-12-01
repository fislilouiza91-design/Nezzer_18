package dw1;

import java.util.Iterator;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements rv1.g {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c a;

    public f(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqNameToMatch) {
        kotlin.jvm.internal.i.f(fqNameToMatch, "fqNameToMatch");
        this.a = fqNameToMatch;
    }

    @Override // rv1.g
    public final boolean S(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return rv1.g.b.b(this, cVar);
    }

    @Override // rv1.g
    public final rv1.c i(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        if (fqName.equals(this.a)) {
            return e.a;
        }
        return null;
    }

    @Override // rv1.g
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<rv1.c> iterator() {
        return EmptyList.INSTANCE.iterator();
    }
}
