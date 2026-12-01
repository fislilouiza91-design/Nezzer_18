package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d<T> extends WeakReference<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public final int f59915a;

    public d(T t7, @Nullable ReferenceQueue<T> referenceQueue) {
        super(t7, referenceQueue);
        this.f59915a = t7 != null ? t7.hashCode() : 0;
    }
}
