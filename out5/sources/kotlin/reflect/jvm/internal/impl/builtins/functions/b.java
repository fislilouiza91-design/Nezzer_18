package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.d0;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.d1;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.x0;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import nw1.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv1.n;
import rv1.g;
import tv1.v0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nFunctionClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1563#2:147\n1634#2,3:148\n*S KotlinDebug\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n*L\n54#1:147\n54#1:148,3\n*E\n"})
public final class b extends tv1.a {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b l = new kotlin.reflect.jvm.internal.impl.name.b(n.l, kotlin.reflect.jvm.internal.impl.name.f.i("Function"));

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b m = new kotlin.reflect.jvm.internal.impl.name.b(n.i, kotlin.reflect.jvm.internal.impl.name.f.i("KFunction"));

    @NotNull
    public final LockBasedStorageManager e;

    @NotNull
    public final qv1.c f;

    @NotNull
    public final e g;
    public final int h;

    @NotNull
    public final a i;

    @NotNull
    public final c j;

    @NotNull
    public final List<z0> k;

    @SourceDebugExtension({"SMAP\nFunctionClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1563#2:147\n1634#2,2:148\n1563#2:150\n1634#2,3:151\n1636#2:154\n*S KotlinDebug\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor\n*L\n113#1:147\n113#1:148,2\n117#1:150\n117#1:151,3\n113#1:154\n*E\n"})
    public final class a extends kotlin.reflect.jvm.internal.impl.types.b {
        public a() {
            super(b.this.e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.b, kotlin.reflect.jvm.internal.impl.types.e1
        public final kotlin.reflect.jvm.internal.impl.descriptors.f b() {
            return b.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        public final boolean c() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final Collection<e0> e() {
            List listG;
            b bVar = b.this;
            e eVar = bVar.g;
            e.a aVar = e.a.c;
            if (i.a(eVar, aVar)) {
                listG = q.b(b.l);
            } else {
                boolean zA = i.a(eVar, e.b.c);
                int i = bVar.h;
                if (zA) {
                    listG = r.g(b.m, new kotlin.reflect.jvm.internal.impl.name.b(n.l, aVar.a(i)));
                } else {
                    e.d dVar = e.d.c;
                    if (i.a(eVar, dVar)) {
                        listG = q.b(b.l);
                    } else {
                        if (!i.a(eVar, e.c.c)) {
                            int i2 = yw1.a.a;
                            throw new IllegalStateException("should not be called");
                        }
                        listG = r.g(b.m, new kotlin.reflect.jvm.internal.impl.name.b(n.f, dVar.a(i)));
                    }
                }
            }
            z zVarD = bVar.f.d();
            List<kotlin.reflect.jvm.internal.impl.name.b> list = listG;
            ArrayList arrayList = new ArrayList(s.m(list));
            for (kotlin.reflect.jvm.internal.impl.name.b bVar2 : list) {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = FindClassInModuleKt.a(zVarD, bVar2);
                if (dVarA == null) {
                    throw new IllegalStateException(("Built-in class " + bVar2 + " not found").toString());
                }
                List listG0 = y.g0(dVarA.g().getParameters().size(), bVar.k);
                ArrayList arrayList2 = new ArrayList(s.m(listG0));
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new k1(((z0) it.next()).n()));
                }
                c1.b.getClass();
                arrayList.add(h0.b(c1.c, dVarA, arrayList2));
            }
            return y.i0(arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        @NotNull
        public final List<z0> getParameters() {
            return b.this.k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final x0 h() {
            return x0.a.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.b
        /* JADX INFO: renamed from: n */
        public final kotlin.reflect.jvm.internal.impl.descriptors.d b() {
            return b.this;
        }

        @NotNull
        public final String toString() {
            return b.this.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull qv1.c containingDeclaration, @NotNull e eVar, int i) {
        super(lockBasedStorageManager, eVar.a(i));
        i.f(containingDeclaration, "containingDeclaration");
        this.e = lockBasedStorageManager;
        this.f = containingDeclaration;
        this.g = eVar;
        this.h = i;
        this.i = new a();
        this.j = new c(lockBasedStorageManager, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i);
        ArrayList arrayList2 = new ArrayList(s.m(intRange));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iC = ((d0) it).c();
            arrayList.add(v0.G0(this, Variance.IN_VARIANCE, kotlin.reflect.jvm.internal.impl.name.f.i("P" + iC), arrayList.size(), this.e));
            arrayList2.add(l.a);
        }
        arrayList.add(v0.G0(this, Variance.OUT_VARIANCE, kotlin.reflect.jvm.internal.impl.name.f.i("R"), arrayList.size(), this.e));
        this.k = y.i0(arrayList);
        FunctionClassKind.a aVar = FunctionClassKind.Companion;
        e functionTypeKind = this.g;
        aVar.getClass();
        i.f(functionTypeKind, "functionTypeKind");
        if (functionTypeKind.equals(e.a.c) || functionTypeKind.equals(e.d.c) || functionTypeKind.equals(e.b.c)) {
            return;
        }
        functionTypeKind.equals(e.c.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean B0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final d1<n0> O() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean T() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean W() {
        return false;
    }

    @Override // tv1.d0
    public final j a0(kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        return this.f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final j d0() {
        return j.b.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.descriptors.d e0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final u0 f() {
        return u0.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final e1 g() {
        return this.i;
    }

    @Override // rv1.a
    @NotNull
    public final g getAnnotations() {
        return g.a.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final ClassKind getKind() {
        return ClassKind.INTERFACE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x, kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        p.h PUBLIC = p.e;
        i.e(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final Collection h() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isValue() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.g
    @NotNull
    public final List<z0> o() {
        return this.k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x
    @NotNull
    public final Modality p() {
        return Modality.ABSTRACT;
    }

    @NotNull
    public final String toString() {
        String strB = getName().b();
        i.e(strB, "asString(...)");
        return strB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final Collection u() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g
    public final boolean w() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.descriptors.c z() {
        return null;
    }
}
