package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,884:1\n1#2:885\n*E\n"})
public class TypeCheckerState {
    public final boolean a;
    public final boolean b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.b c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.e d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.f e;
    public int f;

    @Nullable
    public ArrayDeque<rw1.e> g;

    @Nullable
    public xw1.g h;

    public enum LowerCapturedTypePolicy {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    }

    public static abstract class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0109a extends a {
        }

        @SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,884:1\n1#2:885\n*E\n"})
        public static final class b extends a {

            @NotNull
            public static final b a = new b();

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.a
            @NotNull
            public final rw1.e a(@NotNull TypeCheckerState state, @NotNull rw1.d type) {
                kotlin.jvm.internal.i.f(state, "state");
                kotlin.jvm.internal.i.f(type, "type");
                return state.c.z(type);
            }
        }

        public static final class c extends a {

            @NotNull
            public static final c a = new c();

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.a
            public final rw1.e a(TypeCheckerState state, rw1.d type) {
                kotlin.jvm.internal.i.f(state, "state");
                kotlin.jvm.internal.i.f(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        @SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$UpperIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,884:1\n1#2:885\n*E\n"})
        public static final class d extends a {

            @NotNull
            public static final d a = new d();

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.a
            @NotNull
            public final rw1.e a(@NotNull TypeCheckerState state, @NotNull rw1.d type) {
                kotlin.jvm.internal.i.f(state, "state");
                kotlin.jvm.internal.i.f(type, "type");
                return state.c.d0(type);
            }
        }

        @NotNull
        public abstract rw1.e a(@NotNull TypeCheckerState typeCheckerState, @NotNull rw1.d dVar);
    }

    public TypeCheckerState(boolean z, boolean z2, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.b typeSystemContext, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.e kotlinTypePreparator, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.i.f(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.a = z;
        this.b = z2;
        this.c = typeSystemContext;
        this.d = kotlinTypePreparator;
        this.e = kotlinTypeRefiner;
    }

    public final void a() {
        ArrayDeque<rw1.e> arrayDeque = this.g;
        kotlin.jvm.internal.i.c(arrayDeque);
        arrayDeque.clear();
        xw1.g gVar = this.h;
        kotlin.jvm.internal.i.c(gVar);
        gVar.clear();
    }

    public final void b() {
        if (this.g == null) {
            this.g = new ArrayDeque<>(4);
        }
        if (this.h == null) {
            this.h = new xw1.g();
        }
    }

    @NotNull
    public final rw1.d c(@NotNull rw1.d type) {
        kotlin.jvm.internal.i.f(type, "type");
        return this.d.k(type);
    }
}
