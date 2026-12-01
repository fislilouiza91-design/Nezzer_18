package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c<Key, Value> extends e<Key, Value> {
    @Override // androidx.paging.e
    public final boolean b() {
        return true;
    }

    public abstract void e(int i10, @NonNull f1.a aVar, @NonNull d.a aVar2);

    public abstract void f(int i10, @NonNull f1.a aVar, @NonNull d.a aVar2);

    public abstract void g(@Nullable Object obj, int i10, @NonNull f1.a aVar, @NonNull d.a aVar2);

    public abstract Object h(int i10);
}
