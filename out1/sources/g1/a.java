package g1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<K, b.c<K, V>> f13419e = new HashMap<>();

    @Override // g1.b
    @Nullable
    public final b.c<K, V> a(K k10) {
        return this.f13419e.get(k10);
    }

    @Override // g1.b
    public final V c(@NonNull K k10, @NonNull V v10) {
        b.c<K, V> cVarA = a(k10);
        if (cVarA != null) {
            return cVarA.f13425b;
        }
        HashMap<K, b.c<K, V>> map = this.f13419e;
        b.c<K, V> cVar = new b.c<>(k10, v10);
        this.f13423d++;
        b.c<K, V> cVar2 = this.f13421b;
        if (cVar2 == null) {
            this.f13420a = cVar;
            this.f13421b = cVar;
        } else {
            cVar2.f13426c = cVar;
            cVar.f13427d = cVar2;
            this.f13421b = cVar;
        }
        map.put(k10, cVar);
        return null;
    }

    @Override // g1.b
    public final V d(@NonNull K k10) {
        V v10 = (V) super.d(k10);
        this.f13419e.remove(k10);
        return v10;
    }
}
