package uf1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i<T, Y> {
    private final Map<T, a<Y>> cache = new LinkedHashMap(100, 0.75f, true);
    private long currentSize;
    private final long initialMaxSize;
    private long maxSize;

    public static final class a<Y> {
        public final Y a;
        public final int b;

        public a(Y y, int i) {
            this.a = y;
            this.b = i;
        }
    }

    public i(long j) {
        this.initialMaxSize = j;
        this.maxSize = j;
    }

    private void evict() {
        trimToSize(this.maxSize);
    }

    public void clearMemory() {
        trimToSize(0L);
    }

    public synchronized boolean contains(@NonNull T t) {
        return this.cache.containsKey(t);
    }

    @Nullable
    public synchronized Y get(@NonNull T t) {
        a<Y> aVar;
        aVar = this.cache.get(t);
        return aVar != null ? aVar.a : null;
    }

    public synchronized int getCount() {
        return this.cache.size();
    }

    public synchronized long getCurrentSize() {
        return this.currentSize;
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    public int getSize(@Nullable Y y) {
        return 1;
    }

    @Nullable
    public synchronized Y put(@NonNull T t, @Nullable Y y) {
        int size = getSize(y);
        long j = size;
        if (j >= this.maxSize) {
            onItemEvicted(t, y);
            return null;
        }
        if (y != null) {
            this.currentSize += j;
        }
        a<Y> aVarPut = this.cache.put(t, y == null ? null : new a<>(y, size));
        if (aVarPut != null) {
            this.currentSize -= (long) aVarPut.b;
            if (!aVarPut.a.equals(y)) {
                onItemEvicted(t, aVarPut.a);
            }
        }
        evict();
        return aVarPut != null ? aVarPut.a : null;
    }

    @Nullable
    public synchronized Y remove(@NonNull T t) {
        a<Y> aVarRemove = this.cache.remove(t);
        if (aVarRemove == null) {
            return null;
        }
        this.currentSize -= (long) aVarRemove.b;
        return aVarRemove.a;
    }

    public synchronized void setSizeMultiplier(float f) {
        try {
            if (f < BitmapDescriptorFactory.HUE_RED) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.maxSize = Math.round(this.initialMaxSize * f);
            evict();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void trimToSize(long j) {
        while (this.currentSize > j) {
            Iterator<Map.Entry<T, a<Y>>> it = this.cache.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.currentSize -= (long) value.b;
            T key = next.getKey();
            it.remove();
            onItemEvicted(key, value.a);
        }
    }

    public void onItemEvicted(@NonNull T t, @Nullable Y y) {
    }
}
