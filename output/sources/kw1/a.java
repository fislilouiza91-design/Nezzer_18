package kw1;

import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements Comparable<a> {
    @NotNull
    public abstract DeprecationLevelValue a();

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        a other = aVar;
        i.f(other, "other");
        return a().compareTo(other.a());
    }
}
