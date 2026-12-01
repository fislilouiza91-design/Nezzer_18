package qv1;

import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface b {

    @NotNull
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @NotNull
        public static final Object b = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, qv1.a.a);
    }

    @NotNull
    g0 a(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull z zVar, @NotNull Iterable iterable, @NotNull sv1.c cVar, @NotNull sv1.a aVar, boolean z);
}
