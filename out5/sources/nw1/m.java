package nw1;

import java.util.Collection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface m {

    @SourceDebugExtension({"SMAP\nResolutionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolutionScope.kt\norg/jetbrains/kotlin/resolve/scopes/ResolutionScope$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
    public static final class a {
        public static /* synthetic */ Collection a(m mVar, d dVar, int i) {
            if ((i & 1) != 0) {
                dVar = d.m;
            }
            j.a.getClass();
            return mVar.d(dVar, i.a);
        }
    }

    @NotNull
    Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull d dVar, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar);

    @Nullable
    kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull xv1.b bVar);
}
