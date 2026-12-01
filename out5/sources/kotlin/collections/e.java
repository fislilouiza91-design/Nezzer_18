package kotlin.collections;

import java.util.AbstractCollection;
import java.util.Collection;
import kotlin.SinceKotlin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
public abstract class e<E> extends AbstractCollection<E> implements Collection<E>, lv1.b {
    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return ((kotlin.collections.builders.e) this).a.size();
    }
}
