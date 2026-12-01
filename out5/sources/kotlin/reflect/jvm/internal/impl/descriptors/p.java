package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p {

    @NotNull
    public static final d a;

    @NotNull
    public static final e b;

    @NotNull
    public static final f c;

    @NotNull
    public static final g d;

    @NotNull
    public static final h e;

    @NotNull
    public static final i f;

    @NotNull
    public static final j g;

    @NotNull
    public static final k h;

    @NotNull
    public static final l i;
    public static final Map<q, Integer> j;
    public static final h k;
    public static final a l;
    public static final b m;

    @Deprecated
    public static final c n;

    @NotNull
    public static final uw1.o o;

    @NotNull
    public static final HashMap p;

    public static class a implements ow1.g {
        @Override // ow1.g
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.types.e0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class b implements ow1.g {
        @Override // ow1.g
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.types.e0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class c implements ow1.g {
        @Override // ow1.g
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.types.e0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class d extends n {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.i, kotlin.reflect.jvm.internal.impl.descriptors.m] */
        /* JADX WARN: Type inference failed for: r4v6, types: [kotlin.reflect.jvm.internal.impl.descriptors.i] */
        /* JADX WARN: Type inference failed for: r4v7, types: [kotlin.reflect.jvm.internal.impl.descriptors.i] */
        /* JADX WARN: Type inference failed for: r4v9, types: [kotlin.reflect.jvm.internal.impl.descriptors.i] */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
            }
            if (iw1.h.s(mVar) && iw1.h.f(iVar) != v0.a) {
                return p.d(mVar, iVar);
            }
            if (mVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) {
                ((kotlin.reflect.jvm.internal.impl.descriptors.h) mVar).d();
            }
            while (mVar != 0) {
                mVar = mVar.d();
                if (((mVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) && !iw1.h.l(mVar)) || (mVar instanceof d0)) {
                    break;
                }
            }
            if (mVar == 0) {
                return false;
            }
            while (iVar != null) {
                if (mVar == iVar) {
                    return true;
                }
                if (iVar instanceof d0) {
                    return (mVar instanceof d0) && ((d0) mVar).c().equals(((d0) iVar).c()) && iw1.h.d(iVar).equals(iw1.h.d(mVar));
                }
                iVar = iVar.d();
            }
            return false;
        }
    }

    public static class e extends n {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarI;
            if (iVar == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
            }
            if (!p.a.c(bVar, mVar, iVar)) {
                return false;
            }
            if (bVar == p.m) {
                return true;
            }
            if (bVar == p.l || (iVarI = iw1.h.i(mVar, kotlin.reflect.jvm.internal.impl.descriptors.d.class, true)) == null || !(bVar instanceof ow1.i)) {
                return false;
            }
            return ((ow1.i) bVar).r().z0().equals(iVarI.z0());
        }
    }

    public static class f extends n {
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
        
            if (kotlin.reflect.jvm.internal.impl.types.v.a(r0) == false) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean c(@org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.descriptors.p.b r7, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.m r8, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.i r9) {
            /*
                r6 = this;
                r0 = 0
                r1 = 1
                if (r9 == 0) goto L99
                java.lang.Class<kotlin.reflect.jvm.internal.impl.descriptors.d> r2 = kotlin.reflect.jvm.internal.impl.descriptors.d.class
                kotlin.reflect.jvm.internal.impl.descriptors.i r3 = iw1.h.i(r8, r2, r1)
                kotlin.reflect.jvm.internal.impl.descriptors.d r3 = (kotlin.reflect.jvm.internal.impl.descriptors.d) r3
                r4 = 0
                kotlin.reflect.jvm.internal.impl.descriptors.i r9 = iw1.h.i(r9, r2, r4)
                kotlin.reflect.jvm.internal.impl.descriptors.d r9 = (kotlin.reflect.jvm.internal.impl.descriptors.d) r9
                if (r9 != 0) goto L16
                goto L4a
            L16:
                if (r3 == 0) goto L35
                boolean r5 = iw1.h.l(r3)
                if (r5 == 0) goto L35
                kotlin.reflect.jvm.internal.impl.descriptors.i r3 = iw1.h.i(r3, r2, r1)
                kotlin.reflect.jvm.internal.impl.descriptors.d r3 = (kotlin.reflect.jvm.internal.impl.descriptors.d) r3
                if (r3 == 0) goto L35
                kotlin.reflect.jvm.internal.impl.types.n0 r5 = r9.n()
                kotlin.reflect.jvm.internal.impl.descriptors.d r3 = r3.z0()
                boolean r3 = iw1.h.r(r5, r3)
                if (r3 == 0) goto L35
                goto L8b
            L35:
                boolean r3 = r8 instanceof kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
                if (r3 == 0) goto L41
                r3 = r8
                kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r3 = (kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor) r3
                kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r3 = iw1.h.t(r3)
                goto L42
            L41:
                r3 = r8
            L42:
                kotlin.reflect.jvm.internal.impl.descriptors.i r2 = iw1.h.i(r3, r2, r1)
                kotlin.reflect.jvm.internal.impl.descriptors.d r2 = (kotlin.reflect.jvm.internal.impl.descriptors.d) r2
                if (r2 != 0) goto L4b
            L4a:
                return r4
            L4b:
                kotlin.reflect.jvm.internal.impl.types.n0 r4 = r9.n()
                kotlin.reflect.jvm.internal.impl.descriptors.d r2 = r2.z0()
                boolean r2 = iw1.h.r(r4, r2)
                if (r2 == 0) goto L90
                kotlin.reflect.jvm.internal.impl.descriptors.p$c r2 = kotlin.reflect.jvm.internal.impl.descriptors.p.n
                if (r7 != r2) goto L5e
                goto L90
            L5e:
                boolean r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
                if (r2 != 0) goto L63
                goto L8b
            L63:
                boolean r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.h
                if (r2 == 0) goto L68
                goto L8b
            L68:
                kotlin.reflect.jvm.internal.impl.descriptors.p$b r2 = kotlin.reflect.jvm.internal.impl.descriptors.p.m
                if (r7 != r2) goto L6d
                goto L8b
            L6d:
                kotlin.reflect.jvm.internal.impl.descriptors.p$a r2 = kotlin.reflect.jvm.internal.impl.descriptors.p.l
                if (r7 == r2) goto L90
                if (r7 != 0) goto L74
                goto L90
            L74:
                boolean r2 = r7 instanceof ow1.h
                if (r2 == 0) goto L8c
                r0 = r7
                ow1.h r0 = (ow1.h) r0
                kotlin.reflect.jvm.internal.impl.types.e0 r0 = r0.b()
                boolean r2 = iw1.h.r(r0, r9)
                if (r2 != 0) goto L8b
                boolean r0 = kotlin.reflect.jvm.internal.impl.types.v.a(r0)
                if (r0 == 0) goto L90
            L8b:
                return r1
            L8c:
                r7.getType()
                throw r0
            L90:
                kotlin.reflect.jvm.internal.impl.descriptors.i r9 = r9.d()
                boolean r7 = r6.c(r7, r8, r9)
                return r7
            L99:
                r7 = 3
                java.lang.Object[] r7 = new java.lang.Object[r7]
                r8 = 1
                r9 = 0
                r0 = 2
                java.lang.String r1 = "from"
                r7[r9] = r1
                java.lang.String r9 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3"
                r7[r8] = r9
                java.lang.String r8 = "isVisible"
                r7[r0] = r8
                java.lang.String r8 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r7 = java.lang.String.format(r8, r7)
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                r8.<init>(r7)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.p.f.c(kotlin.reflect.jvm.internal.impl.descriptors.p$b, kotlin.reflect.jvm.internal.impl.descriptors.m, kotlin.reflect.jvm.internal.impl.descriptors.i):boolean");
        }
    }

    public static class g extends n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
            }
            if (!iw1.h.d(iVar).F(iw1.h.d(mVar))) {
                return false;
            }
            p.o.a(mVar, iVar);
            return true;
        }
    }

    public static class h extends n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar != null) {
                return true;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
        }
    }

    public static class i extends n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    public static class j extends n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    public static class k extends n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
        }
    }

    public static class l extends n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable b bVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
        }
    }

    static {
        d dVar = new d(h1.e.c);
        a = dVar;
        e eVar = new e(h1.f.c);
        b = eVar;
        f fVar = new f(h1.g.c);
        c = fVar;
        g gVar = new g(h1.b.c);
        d = gVar;
        h hVar = new h(h1.h.c);
        e = hVar;
        i iVar = new i(h1.d.c);
        f = iVar;
        j jVar = new j(h1.a.c);
        g = jVar;
        k kVar = new k(h1.c.c);
        h = kVar;
        l lVar = new l(h1.i.c);
        i = lVar;
        Collections.unmodifiableSet(kotlin.collections.o.A(new q[]{dVar, eVar, gVar, iVar}));
        HashMap map = new HashMap(6);
        map.put(eVar, 0);
        map.put(dVar, 0);
        map.put(gVar, 1);
        map.put(fVar, 1);
        map.put(hVar, 2);
        j = Collections.unmodifiableMap(map);
        k = hVar;
        l = new a();
        m = new b();
        n = new c();
        try {
            Iterator it = Arrays.asList(new uw1.o[0]).iterator();
            o = it.hasNext() ? (uw1.o) it.next() : uw1.o.a.a;
            p = new HashMap();
            f(dVar);
            f(eVar);
            f(fVar);
            f(gVar);
            f(hVar);
            f(iVar);
            f(jVar);
            f(kVar);
            f(lVar);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public static /* synthetic */ void a(int i2) {
        String str = i2 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i2 != 16 ? 3 : 2];
        if (i2 != 1 && i2 != 3 && i2 != 5 && i2 != 7) {
            switch (i2) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i2 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i2) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    @Nullable
    public static Integer b(@NotNull q qVar, @NotNull q qVar2) {
        if (qVar == null) {
            a(12);
            throw null;
        }
        if (qVar2 == null) {
            a(13);
            throw null;
        }
        Integer numA = qVar.a().a(qVar2.a());
        if (numA != null) {
            return numA;
        }
        Integer numA2 = qVar2.a().a(qVar.a());
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    @Nullable
    public static m c(@Nullable b bVar, @NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        m mVarC;
        if (callableMemberDescriptor == null) {
            a(8);
            throw null;
        }
        if (iVar == null) {
            a(9);
            throw null;
        }
        for (m mVar = (m) callableMemberDescriptor.z0(); mVar != null && mVar.getVisibility() != f; mVar = (m) iw1.h.i(mVar, m.class, true)) {
            if (!mVar.getVisibility().c(bVar, mVar, iVar)) {
                return mVar;
            }
        }
        if (!(callableMemberDescriptor instanceof tv1.s0) || (mVarC = c(bVar, ((tv1.s0) callableMemberDescriptor).M(), iVar)) == null) {
            return null;
        }
        return mVarC;
    }

    public static boolean d(@NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar == null) {
            a(7);
            throw null;
        }
        v0 v0VarF = iw1.h.f(iVar);
        if (v0VarF != v0.a) {
            return v0VarF.equals(iw1.h.f(mVar));
        }
        return false;
    }

    public static boolean e(@NotNull q qVar) {
        if (qVar != null) {
            return qVar == a || qVar == b;
        }
        a(14);
        throw null;
    }

    public static void f(n nVar) {
        p.put(nVar.a, nVar);
    }

    @NotNull
    public static q g(@NotNull i1 i1Var) {
        if (i1Var == null) {
            a(15);
            throw null;
        }
        q qVar = (q) p.get(i1Var);
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + i1Var);
    }
}
