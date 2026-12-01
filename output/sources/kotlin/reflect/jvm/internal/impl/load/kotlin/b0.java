package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface b0 {

    public static final class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f58649a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.b0
        @NotNull
        public final EmptyList a(@NotNull String packageFqName) {
            kotlin.jvm.internal.i.f(packageFqName, "packageFqName");
            return EmptyList.INSTANCE;
        }
    }

    @NotNull
    EmptyList a(@NotNull String str);
}
