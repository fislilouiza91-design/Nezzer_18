package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeConstructor.kt\norg/jetbrains/kotlin/types/AbstractTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public abstract class h extends m {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<a> b;

    public static final class a {

        @NotNull
        public final Collection<e0> a;

        @NotNull
        public List<? extends e0> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Collection<? extends e0> allSupertypes) {
            kotlin.jvm.internal.i.f(allSupertypes, "allSupertypes");
            this.a = allSupertypes;
            this.b = kotlin.collections.q.b(qw1.i.d);
        }
    }

    public h(@NotNull kotlin.reflect.jvm.internal.impl.storage.n storageManager) {
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        this.b = storageManager.a(new g(this), new dw1.t0(this, 1));
    }

    @NotNull
    public abstract Collection<e0> e();

    @Nullable
    public e0 f() {
        return null;
    }

    @NotNull
    public Collection<e0> g(boolean z) {
        return EmptyList.INSTANCE;
    }

    @NotNull
    public abstract kotlin.reflect.jvm.internal.impl.descriptors.x0 h();

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final List<e0> getSupertypes() {
        return this.b.invoke().b;
    }

    @NotNull
    public List<e0> k(@NotNull List<e0> supertypes) {
        kotlin.jvm.internal.i.f(supertypes, "supertypes");
        return supertypes;
    }

    public void l(@NotNull e0 type) {
        kotlin.jvm.internal.i.f(type, "type");
    }
}
