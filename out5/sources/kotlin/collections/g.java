package kotlin.collections;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;
import kotlin.SinceKotlin;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
public abstract class g<K, V> extends AbstractMap<K, V> implements Map<K, V>, lv1.d {
    public abstract Set<Map.Entry<K, V>> a();

    public abstract /* bridge */ Set<Object> c();

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return (Set<K>) c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return ConcurrentWeakMap.b.get((ConcurrentWeakMap) this);
    }
}
