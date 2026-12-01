package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Set;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nClassDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n295#3,2:93\n*S KotlinDebug\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n*L\n57#1:93,2\n*E\n"})
public final class k {

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.b> c;

    @NotNull
    public final m a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h b;

    public static final class a {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b a;

        @Nullable
        public final h b;

        public a(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId, @Nullable h hVar) {
            kotlin.jvm.internal.i.f(classId, "classId");
            this.a = classId;
            this.b = hVar;
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj instanceof a) {
                return kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVarG = qv1.n.a.c.g();
        c = kotlin.collections.o0.e(new kotlin.reflect.jvm.internal.impl.name.b(cVarG.b(), cVarG.a.f()));
    }

    public k(@NotNull m components) {
        kotlin.jvm.internal.i.f(components, "components");
        this.a = components;
        this.b = components.a.f(new j(this));
    }

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d a(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId, @Nullable h hVar) {
        kotlin.jvm.internal.i.f(classId, "classId");
        return (kotlin.reflect.jvm.internal.impl.descriptors.d) this.b.invoke(new a(classId, hVar));
    }
}
