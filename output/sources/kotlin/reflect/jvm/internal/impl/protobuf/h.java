package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends i {

    public static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map.Entry<K, h> f59061a;

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f59061a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            h value = this.f59061a.getValue();
            if (value == null) {
                return null;
            }
            return value.a();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!(obj instanceof m)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            h value = this.f59061a.getValue();
            m mVar = value.f59063a;
            value.f59063a = (m) obj;
            return mVar;
        }
    }

    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<Map.Entry<K, Object>> f59062a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f59062a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f59062a.next();
            if (!(next.getValue() instanceof h)) {
                return next;
            }
            a aVar = new a();
            aVar.f59061a = next;
            return aVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f59062a.remove();
        }
    }

    public final m a() {
        if (this.f59063a == null) {
            synchronized (this) {
                if (this.f59063a == null) {
                    try {
                        this.f59063a = null;
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return this.f59063a;
    }

    public final boolean equals(Object obj) {
        return a().equals(obj);
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
