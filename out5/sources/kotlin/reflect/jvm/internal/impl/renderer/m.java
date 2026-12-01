package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class m {

    @JvmField
    @NotNull
    public static final s a;

    @JvmField
    @NotNull
    public static final s b;

    @JvmField
    @NotNull
    public static final s c;

    public static final class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.m$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0105a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                a = iArr;
            }
        }

        @NotNull
        public static s a(@NotNull kv1.l changeOptions) {
            kotlin.jvm.internal.i.f(changeOptions, "changeOptions");
            x xVar = new x();
            changeOptions.invoke(xVar);
            xVar.a = true;
            return new s(xVar);
        }
    }

    public interface b {

        public static final class a implements b {

            @NotNull
            public static final a a = new a();

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void a(@NotNull StringBuilder builder) {
                kotlin.jvm.internal.i.f(builder, "builder");
                builder.append("(");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void b(@NotNull f1 parameter, @NotNull StringBuilder builder) {
                kotlin.jvm.internal.i.f(parameter, "parameter");
                kotlin.jvm.internal.i.f(builder, "builder");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void c(@NotNull f1 f1Var, int i, int i2, @NotNull StringBuilder builder) {
                kotlin.jvm.internal.i.f(builder, "builder");
                if (i != i2 - 1) {
                    builder.append(", ");
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void d(@NotNull StringBuilder builder) {
                kotlin.jvm.internal.i.f(builder, "builder");
                builder.append(")");
            }
        }

        void a(@NotNull StringBuilder sb);

        void b(@NotNull f1 f1Var, @NotNull StringBuilder sb);

        void c(@NotNull f1 f1Var, int i, int i2, @NotNull StringBuilder sb);

        void d(@NotNull StringBuilder sb);
    }

    static {
        a.a(kotlin.reflect.jvm.internal.impl.renderer.b.a);
        a.a(d.a);
        a.a(e.a);
        a.a(f.a);
        a.a(g.a);
        a.a(h.a);
        a = a.a(i.a);
        a.a(j.a);
        b = a.a(k.a);
        c = a.a(l.a);
        a.a(c.a);
    }
}
