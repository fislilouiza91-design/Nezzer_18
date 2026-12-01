package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class k0 {

    @NotNull
    public final gw1.d a;

    @NotNull
    public final gw1.h b;

    @Nullable
    public final u0 c;

    public static final class a extends k0 {

        @NotNull
        public final ProtoBuf$Class d;

        @Nullable
        public final a e;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b f;

        @NotNull
        public final ProtoBuf$Class.Kind g;
        public final boolean h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ProtoBuf$Class classProto, @NotNull gw1.d nameResolver, @NotNull gw1.h hVar, @Nullable u0 u0Var, @Nullable a aVar) {
            super(nameResolver, hVar, u0Var);
            kotlin.jvm.internal.i.f(classProto, "classProto");
            kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
            this.d = classProto;
            this.e = aVar;
            this.f = i0.a(nameResolver, classProto.getFqName());
            ProtoBuf$Class.Kind kind = (ProtoBuf$Class.Kind) gw1.b.f.c(classProto.getFlags());
            this.g = kind == null ? ProtoBuf$Class.Kind.CLASS : kind;
            this.h = gw1.b.g.c(classProto.getFlags()).booleanValue();
            gw1.b.a aVar2 = gw1.b.h;
            classProto.getFlags();
            aVar2.getClass();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.k0
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.c a() {
            return this.f.a();
        }
    }

    public static final class b extends k0 {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.c d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull gw1.d nameResolver, @NotNull gw1.h hVar, @Nullable kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar) {
            super(nameResolver, hVar, qVar);
            kotlin.jvm.internal.i.f(fqName, "fqName");
            kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
            this.d = fqName;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.k0
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.c a() {
            return this.d;
        }
    }

    public k0(gw1.d dVar, gw1.h hVar, u0 u0Var) {
        this.a = dVar;
        this.b = hVar;
        this.c = u0Var;
    }

    @NotNull
    public abstract kotlin.reflect.jvm.internal.impl.name.c a();

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
