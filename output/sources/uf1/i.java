package uf1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y f70611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f70612b;

        public a(Y y12, int i12) {
            this.f70611a = y12;
            this.f70612b = i12;
        }
    }

    public i(long j12) {
        this.initialMaxSize = j12;
        this.maxSize = j12;
    }

    private void evict() {
        trimToSize(this.maxSize);
    }

    public void clearMemory() {
        trimToSize(0L);
    }

    public synchronized boolean contains(@NonNull T t7) {
        return this.cache.containsKey(t7);
    }

    @Nullable
    public synchronized Y get(@NonNull T t7) {
        a<Y> aVar;
        aVar = this.cache.get(t7);
        return aVar != null ? aVar.f70611a : null;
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

    public int getSize(@Nullable Y y12) {
        return 1;
    }

    @Nullable
    public synchronized Y put(@NonNull T t7, @Nullable Y y12) {
        int size = getSize(y12);
        long j12 = size;
        if (j12 >= this.maxSize) {
            onItemEvicted(t7, y12);
            return null;
        }
        if (y12 != null) {
            this.currentSize += j12;
        }
        a<Y> aVarPut = this.cache.put(t7, y12 == null ? null : new a<>(y12, size));
        if (aVarPut != null) {
            this.currentSize -= (long) aVarPut.f70612b;
            if (!aVarPut.f70611a.equals(y12)) {
                onItemEvicted(t7, aVarPut.f70611a);
            }
        }
        evict();
        return aVarPut != null ? aVarPut.f70611a : null;
    }

    @Nullable
    public synchronized Y remove(@NonNull T t7) {
        a<Y> aVarRemove = this.cache.remove(t7);
        if (aVarRemove == null) {
            return null;
        }
        this.currentSize -= (long) aVarRemove.f70612b;
        return aVarRemove.f70611a;
    }

    public synchronized void setSizeMultiplier(float f12) {
        try {
            if (f12 < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.maxSize = Math.round(this.initialMaxSize * f12);
            evict();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void trimToSize(long j12) {
        while (this.currentSize > j12) {
            Iterator<Map.Entry<T, a<Y>>> it = this.cache.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.currentSize -= (long) value.f70612b;
            T key = next.getKey();
            it.remove();
            onItemEvicted(key, value.f70611a);
        }
    }

    public void onItemEvicted(@NonNull T t7, @Nullable Y y12) {
    }
}
