package uu1;

import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k<Object> f71005b = new k<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f71006a;

    public k(Object obj) {
        this.f71006a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return io.reactivex.internal.functions.a.a(this.f71006a, ((k) obj).f71006a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f71006a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        Object obj = this.f71006a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + "]";
        }
        return "OnNextNotification[" + obj + "]";
    }
}
