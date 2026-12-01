package uw1;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.a1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c<T> implements Iterable<T>, lv1.a {
    public abstract int a();

    public abstract void c(int i12, @NotNull a1 a1Var);

    @Nullable
    public abstract T get(int i12);

    @Override // java.lang.Iterable
    public abstract Iterator<T> iterator();
}
