package kotlin.reflect.jvm.internal;

import java.util.List;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w2 {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.renderer.s a = kotlin.reflect.jvm.internal.impl.renderer.m.a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KParameter.Kind.values().length];
            try {
                iArr[KParameter.Kind.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.Kind.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.Kind.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static void a(StringBuilder sb, CallableMemberDescriptor callableMemberDescriptor) {
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarG = z2.g(callableMemberDescriptor);
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarJ = callableMemberDescriptor.J();
        if (q0VarG != null) {
            kotlin.reflect.jvm.internal.impl.types.e0 type = q0VarG.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            sb.append(d(type));
            sb.append(".");
        }
        boolean z = (q0VarG == null || q0VarJ == null) ? false : true;
        if (z) {
            sb.append("(");
        }
        if (q0VarJ != null) {
            kotlin.reflect.jvm.internal.impl.types.e0 type2 = q0VarJ.getType();
            kotlin.jvm.internal.i.e(type2, "getType(...)");
            sb.append(d(type2));
            sb.append(".");
        }
        if (z) {
            sb.append(")");
        }
    }

    @NotNull
    public static String b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.t descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append("fun ");
        a(sb, descriptor);
        kotlin.reflect.jvm.internal.impl.name.f name = descriptor.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        sb.append(a.P(name, true));
        List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE = descriptor.e();
        kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
        kotlin.collections.y.M(listE, sb, ", ", "(", ")", u2.a, 48);
        sb.append(": ");
        kotlin.reflect.jvm.internal.impl.types.e0 returnType = descriptor.getReturnType();
        kotlin.jvm.internal.i.c(returnType);
        sb.append(d(returnType));
        return sb.toString();
    }

    @NotNull
    public static String c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.n0 descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        StringBuilder sb = new StringBuilder();
        sb.append(descriptor.I() ? "var " : "val ");
        a(sb, descriptor);
        kotlin.reflect.jvm.internal.impl.name.f name = descriptor.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        sb.append(a.P(name, true));
        sb.append(": ");
        kotlin.reflect.jvm.internal.impl.types.e0 type = descriptor.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        sb.append(d(type));
        return sb.toString();
    }

    @NotNull
    public static String d(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 type) {
        kotlin.jvm.internal.i.f(type, "type");
        return a.Y(type);
    }
}
