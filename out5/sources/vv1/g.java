package vv1;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.kotlin.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectKotlinClassFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectKotlinClassFinder.kt\norg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClassFinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class g implements t {

    @NotNull
    public final ClassLoader a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.d b = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.d();

    public g(@NotNull ClassLoader classLoader) {
        this.a = classLoader;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.t
    @Nullable
    public final t.a.b a(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull gw1.c metadataVersion) {
        f fVarA;
        kotlin.jvm.internal.i.f(classId, "classId");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        String strQ = kotlin.text.t.q(classId.b.a.a, '.', '$');
        kotlin.reflect.jvm.internal.impl.name.c cVar = classId.a;
        if (!cVar.a.c()) {
            strQ = cVar + '.' + strQ;
        }
        Class<?> clsA = e.a(this.a, strQ);
        if (clsA == null || (fVarA = f.a.a(clsA)) == null) {
            return null;
        }
        return new t.a.b(fVarA);
    }

    @Nullable
    public final t.a.b b(@NotNull cw1.g javaClass, @NotNull gw1.c metadataVersion) {
        String str;
        Class<?> clsA;
        f fVarA;
        kotlin.jvm.internal.i.f(javaClass, "javaClass");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        kotlin.reflect.jvm.internal.impl.name.c cVarC = javaClass.c();
        if (cVarC == null || (str = cVarC.a.a) == null || (clsA = e.a(this.a, str)) == null || (fVarA = f.a.a(clsA)) == null) {
            return null;
        }
        return new t.a.b(fVarA);
    }
}
