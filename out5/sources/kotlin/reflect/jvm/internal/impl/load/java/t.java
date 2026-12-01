package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t implements ExternalOverridabilityCondition {

    public static final class a {
        public static boolean a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a superDescriptor, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a subDescriptor) {
            kotlin.jvm.internal.i.f(superDescriptor, "superDescriptor");
            kotlin.jvm.internal.i.f(subDescriptor, "subDescriptor");
            if (!(subDescriptor instanceof JavaMethodDescriptor) || !(superDescriptor instanceof kotlin.reflect.jvm.internal.impl.descriptors.t)) {
                return false;
            }
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            javaMethodDescriptor.e().size();
            kotlin.reflect.jvm.internal.impl.descriptors.t tVar = (kotlin.reflect.jvm.internal.impl.descriptors.t) superDescriptor;
            tVar.e().size();
            List<f1> listE = javaMethodDescriptor.z0().e();
            kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
            List<f1> listE2 = tVar.z0().e();
            kotlin.jvm.internal.i.e(listE2, "getValueParameters(...)");
            for (Pair pair : kotlin.collections.y.o0(listE, listE2)) {
                f1 f1Var = (f1) pair.component1();
                f1 f1Var2 = (f1) pair.component2();
                kotlin.jvm.internal.i.c(f1Var);
                boolean z = b((kotlin.reflect.jvm.internal.impl.descriptors.t) subDescriptor, f1Var) instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.r.c;
                kotlin.jvm.internal.i.c(f1Var2);
                if (z != (b(tVar, f1Var2) instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.r.c)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
        
            if (kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.g(r0).equals(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.g(r2)) != false) goto L49;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static kotlin.reflect.jvm.internal.impl.load.kotlin.r b(kotlin.reflect.jvm.internal.impl.descriptors.t r8, kotlin.reflect.jvm.internal.impl.descriptors.f1 r9) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.t.a.b(kotlin.reflect.jvm.internal.impl.descriptors.t, kotlin.reflect.jvm.internal.impl.descriptors.f1):kotlin.reflect.jvm.internal.impl.load.kotlin.r");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public final ExternalOverridabilityCondition.Contract a() {
        return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        if (kotlin.jvm.internal.i.a(r0, kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(r1, 2)) != false) goto L45;
     */
    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result b(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.a r6, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.a r7, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.descriptors.d r8) {
        /*
            r5 = this;
            java.lang.String r0 = "superDescriptor"
            kotlin.jvm.internal.i.f(r6, r0)
            java.lang.String r0 = "subDescriptor"
            kotlin.jvm.internal.i.f(r7, r0)
            boolean r0 = r6 instanceof kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
            if (r0 == 0) goto La8
            boolean r0 = r7 instanceof kotlin.reflect.jvm.internal.impl.descriptors.t
            if (r0 == 0) goto La8
            boolean r0 = qv1.l.z(r7)
            if (r0 == 0) goto L1a
            goto La8
        L1a:
            int r0 = kotlin.reflect.jvm.internal.impl.load.java.f.l
            r0 = r7
            kotlin.reflect.jvm.internal.impl.descriptors.t r0 = (kotlin.reflect.jvm.internal.impl.descriptors.t) r0
            kotlin.reflect.jvm.internal.impl.name.f r1 = r0.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.i.e(r1, r2)
            boolean r1 = kotlin.reflect.jvm.internal.impl.load.java.f.b(r1)
            if (r1 != 0) goto L41
            java.util.ArrayList r1 = kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures.a
            kotlin.reflect.jvm.internal.impl.name.f r1 = r0.getName()
            kotlin.jvm.internal.i.e(r1, r2)
            java.util.HashSet r2 = kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures.j
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L41
            goto La8
        L41:
            r1 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r1 = (kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor) r1
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r1 = kotlin.reflect.jvm.internal.impl.load.java.i0.c(r1)
            boolean r2 = r6 instanceof kotlin.reflect.jvm.internal.impl.descriptors.t
            if (r2 == 0) goto L50
            r3 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.t r3 = (kotlin.reflect.jvm.internal.impl.descriptors.t) r3
            goto L51
        L50:
            r3 = 0
        L51:
            if (r3 == 0) goto L5e
            boolean r4 = r0.u0()
            boolean r3 = r3.u0()
            if (r4 != r3) goto L5e
            goto L67
        L5e:
            if (r1 == 0) goto La5
            boolean r3 = r0.u0()
            if (r3 != 0) goto L67
            goto La5
        L67:
            boolean r3 = r8 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
            if (r3 == 0) goto La8
            kotlin.reflect.jvm.internal.impl.descriptors.t r3 = r0.j0()
            if (r3 == 0) goto L72
            goto La8
        L72:
            if (r1 == 0) goto La8
            boolean r8 = kotlin.reflect.jvm.internal.impl.load.java.i0.d(r8, r1)
            if (r8 == 0) goto L7b
            goto La8
        L7b:
            boolean r8 = r1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.t
            if (r8 == 0) goto La5
            if (r2 == 0) goto La5
            kotlin.reflect.jvm.internal.impl.descriptors.t r1 = (kotlin.reflect.jvm.internal.impl.descriptors.t) r1
            kotlin.reflect.jvm.internal.impl.descriptors.t r8 = kotlin.reflect.jvm.internal.impl.load.java.f.a(r1)
            if (r8 == 0) goto La5
            r8 = 2
            java.lang.String r0 = kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(r0, r8)
            r1 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.t r1 = (kotlin.reflect.jvm.internal.impl.descriptors.t) r1
            kotlin.reflect.jvm.internal.impl.descriptors.t r1 = r1.z0()
            java.lang.String r2 = "getOriginal(...)"
            kotlin.jvm.internal.i.e(r1, r2)
            java.lang.String r8 = kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(r1, r8)
            boolean r8 = kotlin.jvm.internal.i.a(r0, r8)
            if (r8 == 0) goto La5
            goto La8
        La5:
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.INCOMPATIBLE
            return r6
        La8:
            boolean r6 = kotlin.reflect.jvm.internal.impl.load.java.t.a.a(r6, r7)
            if (r6 == 0) goto Lb1
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.INCOMPATIBLE
            return r6
        Lb1:
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.UNKNOWN
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.t.b(kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.d):kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result");
    }
}
