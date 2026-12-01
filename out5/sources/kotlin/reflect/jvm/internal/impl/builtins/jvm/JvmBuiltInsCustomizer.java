package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import com.uc.crashsdk.export.ExitType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.o0;
import kotlin.collections.y;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.v;
import kotlin.reflect.jvm.internal.impl.load.kotlin.a0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.z;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.k0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJvmBuiltInsCustomizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,376:1\n1761#2,3:377\n1617#2,9:380\n1869#2:389\n1870#2:391\n1626#2:392\n1563#2:393\n1634#2,3:394\n774#2:397\n865#2:398\n1761#2,3:399\n866#2:402\n774#2:403\n865#2:404\n2746#2,3:405\n866#2:408\n1563#2:409\n1634#2,3:410\n1761#2,3:413\n1617#2,9:416\n1869#2:425\n1870#2:427\n1626#2:428\n1#3:390\n1#3:426\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n*L\n120#1:377,3\n136#1:380,9\n136#1:389\n136#1:391\n136#1:392\n195#1:393\n195#1:394,3\n209#1:397\n209#1:398\n214#1:399,3\n209#1:402\n317#1:403\n317#1:404\n319#1:405,3\n317#1:408\n326#1:409\n326#1:410,3\n353#1:413,3\n257#1:416,9\n257#1:425\n257#1:427\n257#1:428\n136#1:390\n257#1:426\n*E\n"})
public final class JvmBuiltInsCustomizer implements sv1.a, sv1.c {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] h;

    @NotNull
    public final h0 a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i b;

    @NotNull
    public final n0 c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.a<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.descriptors.d> e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i f;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.g<Pair<String, String>, rv1.g> g;

    public enum JDKMemberStatus {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JDKMemberStatus.values().length];
            try {
                iArr[JDKMemberStatus.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JDKMemberStatus.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JDKMemberStatus.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[JDKMemberStatus.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(JvmBuiltInsCustomizer.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        h = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(JvmBuiltInsCustomizer.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, mVar), androidx.core.app.q.c(JvmBuiltInsCustomizer.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, mVar)};
    }

    public JvmBuiltInsCustomizer(@NotNull h0 h0Var, @NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull j jVar) {
        this.a = h0Var;
        this.b = new LockBasedStorageManager.h(lockBasedStorageManager, jVar);
        tv1.m mVar = new tv1.m(new p(h0Var, new kotlin.reflect.jvm.internal.impl.name.c("java.io")), kotlin.reflect.jvm.internal.impl.name.f.i("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, kotlin.collections.q.b(new k0(lockBasedStorageManager, new m(this))), lockBasedStorageManager);
        mVar.D0(nw1.j.b.b, EmptySet.INSTANCE, null);
        n0 n0VarN = mVar.n();
        kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
        this.c = n0VarN;
        this.d = new LockBasedStorageManager.h(lockBasedStorageManager, new k(this, lockBasedStorageManager));
        this.e = lockBasedStorageManager.d();
        this.f = new LockBasedStorageManager.h(lockBasedStorageManager, new l(this));
        this.g = lockBasedStorageManager.e(new dw1.n(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:107:0x030b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0319  */
    /* JADX WARN: Code duplicated, block: B:110:0x0331  */
    /* JADX WARN: Code duplicated, block: B:112:0x0339  */
    /* JADX WARN: Code duplicated, block: B:116:0x0370  */
    /* JADX WARN: Code duplicated, block: B:121:0x0382  */
    /* JADX WARN: Code duplicated, block: B:124:0x0387  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0354 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x011e  */
    /* JADX WARN: Code duplicated, block: B:83:0x023f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0241  */
    /* JADX WARN: Code duplicated, block: B:86:0x025d  */
    /* JADX WARN: Code duplicated, block: B:94:0x027a  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x02e8  */
    @Override // sv1.a
    @NotNull
    public final Collection<t0> a(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) throws Throwable {
        List listE;
        Object objA;
        t0 t0Var;
        Iterable<t0> iterable;
        boolean z;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD;
        boolean zBooleanValue;
        ArrayList arrayList;
        kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY0;
        int i;
        boolean z2;
        t0 t0Var2;
        kotlin.reflect.jvm.internal.impl.name.f name2;
        boolean zA;
        kotlin.reflect.jvm.internal.impl.storage.g<Pair<String, String>, rv1.g> gVar;
        rv1.g gVar2;
        int i2 = 0;
        int i3 = 1;
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
        boolean zEquals = name.equals(kotlin.reflect.jvm.internal.impl.builtins.jvm.a.e);
        kotlin.reflect.l<Object>[] lVarArr = h;
        if (zEquals && (classDescriptor instanceof DeserializedClassDescriptor)) {
            kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
            if (qv1.l.b(classDescriptor, qv1.n.a.g) || qv1.l.r(classDescriptor) != null) {
                DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
                List<ProtoBuf$Function> functionList = deserializedClassDescriptor.e.getFunctionList();
                kotlin.jvm.internal.i.e(functionList, "getFunctionList(...)");
                List<ProtoBuf$Function> list = functionList;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (i0.b(deserializedClassDescriptor.l.b, ((ProtoBuf$Function) it.next()).getName()).equals(kotlin.reflect.jvm.internal.impl.builtins.jvm.a.e)) {
                            return EmptyList.INSTANCE;
                        }
                    }
                }
                kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY1 = ((t0) y.Y(((n0) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, lVarArr[1])).l().g(name, NoLookupLocation.FROM_BUILTINS))).y0();
                aVarY1.i(deserializedClassDescriptor);
                aVarY1.g(kotlin.reflect.jvm.internal.impl.descriptors.p.e);
                aVarY1.o(deserializedClassDescriptor.n());
                aVarY1.c(deserializedClassDescriptor.C0());
                kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild = aVarY1.build();
                kotlin.jvm.internal.i.c(tVarBuild);
                return kotlin.collections.q.b((t0) tVarBuild);
            }
        }
        g().getClass();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVarF = f(classDescriptor);
        if (mVarF != null) {
            kotlin.reflect.jvm.internal.impl.name.c cVarG = DescriptorUtilsKt.g(mVarF);
            b builtIns = b.f;
            kotlin.jvm.internal.i.f(builtIns, "builtIns");
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = d.b(cVarG, builtIns);
            if (dVarB == null) {
                listE = EmptySet.INSTANCE;
            } else {
                String str = c.a;
                kotlin.reflect.jvm.internal.impl.name.c cVar = c.k.get(DescriptorUtilsKt.h(dVarB));
                listE = cVar == null ? o0.e(dVarB) : kotlin.collections.r.g(dVarB, builtIns.j(cVar));
            }
            Iterable iterable2 = listE;
            kotlin.jvm.internal.i.f(iterable2, "<this>");
            if (iterable2 instanceof List) {
                List list2 = (List) iterable2;
                if (list2.isEmpty()) {
                    objA = null;
                } else {
                    objA = androidx.appcompat.view.menu.a.a(1, list2);
                }
            } else {
                Iterator it2 = iterable2.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        next = it2.next();
                    }
                    objA = next;
                } else {
                    objA = null;
                }
            }
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) objA;
            if (dVar == null) {
                iterable = EmptyList.INSTANCE;
            } else {
                int i4 = xw1.g.c;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(iterable2));
                Iterator it3 = iterable2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(DescriptorUtilsKt.g((kotlin.reflect.jvm.internal.impl.descriptors.d) it3.next()));
                }
                xw1.g gVar3 = new xw1.g();
                gVar3.addAll(arrayList2);
                String str2 = c.a;
                boolean zContainsKey = c.j.containsKey(iw1.h.g(classDescriptor));
                kotlin.reflect.jvm.internal.impl.name.c cVarG2 = DescriptorUtilsKt.g(mVarF);
                n nVar = new n(mVarF, dVar, i2);
                LockBasedStorageManager.b bVar = (LockBasedStorageManager.b) this.e;
                bVar.getClass();
                V vInvoke = bVar.invoke(new LockBasedStorageManager.e(cVarG2, nVar));
                if (vInvoke == 0) {
                    LockBasedStorageManager.b.a(3);
                    throw null;
                }
                nw1.j jVarQ = ((kotlin.reflect.jvm.internal.impl.descriptors.d) vInvoke).Q();
                kotlin.jvm.internal.i.e(jVarQ, "getUnsubstitutedMemberScope(...)");
                Collection<? extends t0> collectionG = jVarQ.g(name, NoLookupLocation.FROM_BUILTINS);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : collectionG) {
                    t0 t0Var3 = (t0) obj;
                    if (t0Var3.getKind() == CallableMemberDescriptor.Kind.DECLARATION && t0Var3.getVisibility().a().b && !qv1.l.C(t0Var3)) {
                        Collection<? extends CallableMemberDescriptor> collectionK = t0Var3.k();
                        kotlin.jvm.internal.i.e(collectionK, "getOverriddenDescriptors(...)");
                        Collection<? extends CallableMemberDescriptor> collection = collectionK;
                        if ((collection instanceof Collection) && collection.isEmpty()) {
                            iVarD = t0Var3.d();
                            kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            if (t.e.contains(z.a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD, a0.a(t0Var3, 3))) ^ zContainsKey) {
                                zBooleanValue = true;
                            } else {
                                Boolean boolD = xw1.b.d(kotlin.collections.q.b(t0Var3), o.a, new dw1.r(this, i3));
                                kotlin.jvm.internal.i.e(boolD, "ifAny(...)");
                                zBooleanValue = boolD.booleanValue();
                            }
                            if (zBooleanValue) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            Iterator<T> it4 = collection.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = ((kotlin.reflect.jvm.internal.impl.descriptors.t) it4.next()).d();
                                    kotlin.jvm.internal.i.e(iVarD2, "getContainingDeclaration(...)");
                                    if (gVar3.contains(DescriptorUtilsKt.g(iVarD2))) {
                                    }
                                } else {
                                    iVarD = t0Var3.d();
                                    kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                    if (t.e.contains(z.a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD, a0.a(t0Var3, 3))) ^ zContainsKey) {
                                        zBooleanValue = true;
                                    } else {
                                        Boolean boolD2 = xw1.b.d(kotlin.collections.q.b(t0Var3), o.a, new dw1.r(this, i3));
                                        kotlin.jvm.internal.i.e(boolD2, "ifAny(...)");
                                        zBooleanValue = boolD2.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        z = true;
                                    }
                                }
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList3.add(obj);
                    }
                }
                t0Var = null;
                iterable = arrayList3;
            }
            arrayList = new ArrayList();
            for (t0 t0Var4 : iterable) {
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD3 = t0Var4.d();
                kotlin.jvm.internal.i.d(iVarD3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                kotlin.reflect.jvm.internal.impl.descriptors.t tVarB = t0Var4.b(TypeSubstitutor.e(u.a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD3, classDescriptor)));
                kotlin.jvm.internal.i.d(tVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
                aVarY0 = ((t0) tVarB).y0();
                aVarY0.i(classDescriptor);
                aVarY0.c(classDescriptor.C0());
                aVarY0.n();
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD4 = t0Var4.d();
                kotlin.jvm.internal.i.d(iVarD4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Object objB = xw1.b.b(kotlin.collections.q.b((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD4), new anetwork.channel.entity.c(this), new q(a0.a(t0Var4, 3), new Ref$ObjectRef()));
                kotlin.jvm.internal.i.e(objB, "dfs(...)");
                i = a.a[((JDKMemberStatus) objB).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        name2 = t0Var4.getName();
                        zA = kotlin.jvm.internal.i.a(name2, r.a);
                        gVar = this.g;
                        if (zA) {
                            gVar2 = (rv1.g) ((LockBasedStorageManager.k) gVar).invoke(new Pair(t0Var4.getName().b(), "first"));
                        } else {
                            if (kotlin.jvm.internal.i.a(name2, r.b)) {
                                throw new IllegalStateException(("Unexpected name: " + t0Var4.getName()).toString());
                            }
                            gVar2 = (rv1.g) ((LockBasedStorageManager.k) gVar).invoke(new Pair(t0Var4.getName().b(), "last"));
                        }
                        aVarY0.k(gVar2);
                    } else if (i != 3) {
                        aVarY0.k((rv1.g) kotlin.reflect.jvm.internal.impl.storage.m.a(this.f, lVarArr[2]));
                    } else if (i != 4) {
                        t0Var2 = t0Var;
                    } else {
                        if (i == 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        kotlin.l lVar = kotlin.l.a;
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild2 = aVarY0.build();
                    kotlin.jvm.internal.i.c(tVarBuild2);
                    t0Var2 = (t0) tVarBuild2;
                } else {
                    if (classDescriptor.p() == Modality.FINAL || classDescriptor.getKind() == ClassKind.ENUM_CLASS) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        t0Var2 = t0Var;
                    } else {
                        aVarY0.d();
                        kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild3 = aVarY0.build();
                        kotlin.jvm.internal.i.c(tVarBuild3);
                        t0Var2 = (t0) tVarBuild3;
                    }
                }
                if (t0Var2 != null) {
                    arrayList.add(t0Var2);
                }
            }
            return arrayList;
        }
        iterable = EmptyList.INSTANCE;
        t0Var = null;
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD5 = t0Var4.d();
            kotlin.jvm.internal.i.d(iVarD5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            kotlin.reflect.jvm.internal.impl.descriptors.t tVarB2 = t0Var4.b(TypeSubstitutor.e(u.a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD5, classDescriptor)));
            kotlin.jvm.internal.i.d(tVarB2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            aVarY0 = ((t0) tVarB2).y0();
            aVarY0.i(classDescriptor);
            aVarY0.c(classDescriptor.C0());
            aVarY0.n();
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD6 = t0Var4.d();
            kotlin.jvm.internal.i.d(iVarD6, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Object objB2 = xw1.b.b(kotlin.collections.q.b((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD6), new anetwork.channel.entity.c(this), new q(a0.a(t0Var4, 3), new Ref$ObjectRef()));
            kotlin.jvm.internal.i.e(objB2, "dfs(...)");
            i = a.a[((JDKMemberStatus) objB2).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    name2 = t0Var4.getName();
                    zA = kotlin.jvm.internal.i.a(name2, r.a);
                    gVar = this.g;
                    if (zA) {
                        gVar2 = (rv1.g) ((LockBasedStorageManager.k) gVar).invoke(new Pair(t0Var4.getName().b(), "first"));
                    } else {
                        if (kotlin.jvm.internal.i.a(name2, r.b)) {
                            throw new IllegalStateException(("Unexpected name: " + t0Var4.getName()).toString());
                        }
                        gVar2 = (rv1.g) ((LockBasedStorageManager.k) gVar).invoke(new Pair(t0Var4.getName().b(), "last"));
                    }
                    aVarY0.k(gVar2);
                } else if (i != 3) {
                    aVarY0.k((rv1.g) kotlin.reflect.jvm.internal.impl.storage.m.a(this.f, lVarArr[2]));
                } else if (i != 4) {
                    t0Var2 = t0Var;
                } else {
                    if (i == 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kotlin.l lVar2 = kotlin.l.a;
                }
                kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild4 = aVarY0.build();
                kotlin.jvm.internal.i.c(tVarBuild4);
                t0Var2 = (t0) tVarBuild4;
            } else {
                if (classDescriptor.p() == Modality.FINAL) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    t0Var2 = t0Var;
                } else {
                    aVarY0.d();
                    kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild5 = aVarY0.build();
                    kotlin.jvm.internal.i.c(tVarBuild5);
                    t0Var2 = (t0) tVarBuild5;
                }
            }
            if (t0Var2 != null) {
                arrayList.add(t0Var2);
            }
        }
        return arrayList;
    }

    @Override // sv1.c
    public final boolean b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor, @NotNull kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.z zVar) {
        kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVarF = f(classDescriptor);
        if (mVarF == null || !zVar.getAnnotations().S(sv1.d.a)) {
            return true;
        }
        g().getClass();
        String strA = a0.a(zVar, 3);
        v vVarD0 = mVarF.D0();
        kotlin.reflect.jvm.internal.impl.name.f name = zVar.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        Collection<t0> collectionG = vVarD0.g(name, NoLookupLocation.FROM_BUILTINS);
        if ((collectionG instanceof Collection) && collectionG.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionG.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.i.a(a0.a((t0) it.next(), 3), strA)) {
                return true;
            }
        }
        return false;
    }

    @Override // sv1.a
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
        kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
        if (classDescriptor.getKind() != ClassKind.CLASS) {
            return EmptyList.INSTANCE;
        }
        g().getClass();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVarF = f(classDescriptor);
        if (mVarF == null) {
            return EmptyList.INSTANCE;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = d.b(DescriptorUtilsKt.g(mVarF), b.f);
        if (dVarB == null) {
            return EmptyList.INSTANCE;
        }
        TypeSubstitutor typeSubstitutorE = TypeSubstitutor.e(u.a(dVarB, mVarF));
        List<kotlin.reflect.jvm.internal.impl.descriptors.c> listInvoke = mVarF.q.q.invoke();
        ArrayList<kotlin.reflect.jvm.internal.impl.descriptors.c> arrayList = new ArrayList();
        for (Object obj : listInvoke) {
            kotlin.reflect.jvm.internal.impl.descriptors.c cVar = (kotlin.reflect.jvm.internal.impl.descriptors.c) obj;
            if (cVar.getVisibility().a().b) {
                Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> collectionH = dVarB.h();
                kotlin.jvm.internal.i.e(collectionH, "getConstructors(...)");
                Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> collection = collectionH;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            kotlin.reflect.jvm.internal.impl.descriptors.c cVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.c) it.next();
                            kotlin.jvm.internal.i.c(cVar2);
                            if (OverridingUtil.j(cVar2, cVar.b(typeSubstitutorE)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                            }
                        }
                    }
                }
                if (cVar.e().size() == 1) {
                    List<f1> listE = cVar.e();
                    kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                    kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((f1) y.Z(listE)).getType().F0().b();
                    if (kotlin.jvm.internal.i.a(fVarB != null ? DescriptorUtilsKt.h(fVarB) : null, DescriptorUtilsKt.h(classDescriptor))) {
                    }
                }
                if (!qv1.l.C(cVar) && !t.f.contains(z.a(mVarF, a0.a(cVar, 3)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        for (kotlin.reflect.jvm.internal.impl.descriptors.c cVar3 : arrayList) {
            kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> aVarY0 = cVar3.y0();
            aVarY0.i(classDescriptor);
            aVarY0.o(classDescriptor.n());
            aVarY0.n();
            aVarY0.f(typeSubstitutorE.g());
            if (!t.g.contains(z.a(mVarF, a0.a(cVar3, 3)))) {
                aVarY0.k((rv1.g) kotlin.reflect.jvm.internal.impl.storage.m.a(this.f, h[2]));
            }
            kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild = aVarY0.build();
            kotlin.jvm.internal.i.d(tVarBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((kotlin.reflect.jvm.internal.impl.descriptors.c) tVarBuild);
        }
        return arrayList2;
    }

    @Override // sv1.a
    @NotNull
    public final Collection<e0> d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
        boolean zIsAssignableFrom = true;
        kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
        kotlin.reflect.jvm.internal.impl.name.d dVarH = DescriptorUtilsKt.h(classDescriptor);
        LinkedHashSet linkedHashSet = t.a;
        kotlin.reflect.jvm.internal.impl.name.d dVar = qv1.n.a.g;
        boolean z = dVarH.equals(dVar) || qv1.n.a.g0.get(dVarH) != null;
        n0 n0Var = this.c;
        if (z) {
            return kotlin.collections.r.g((n0) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, h[1]), n0Var);
        }
        if (!dVarH.equals(dVar) && qv1.n.a.g0.get(dVarH) == null) {
            String str = c.a;
            kotlin.reflect.jvm.internal.impl.name.b bVarF = c.f(dVarH);
            if (bVarF == null) {
                zIsAssignableFrom = false;
            } else {
                try {
                    zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(bVarF.a().a.a));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
            }
        }
        return zIsAssignableFrom ? kotlin.collections.q.b(n0Var) : EmptyList.INSTANCE;
    }

    @Override // sv1.a
    public final Collection e(kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
        Set<kotlin.reflect.jvm.internal.impl.name.f> setA;
        kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
        g().getClass();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVarF = f(classDescriptor);
        return (mVarF == null || (setA = mVarF.D0().a()) == null) ? EmptySet.INSTANCE : setA;
    }

    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m f(kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        kotlin.reflect.jvm.internal.impl.name.c cVarA;
        if (dVar == null) {
            qv1.l.a(ExitType.UNEXP_REASON_CRASH_JAVA);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
        if (!qv1.l.b(dVar, qv1.n.a.a) && qv1.l.J(dVar)) {
            kotlin.reflect.jvm.internal.impl.name.d dVarH = DescriptorUtilsKt.h(dVar);
            if (dVarH.d()) {
                String str = c.a;
                kotlin.reflect.jvm.internal.impl.name.b bVarF = c.f(dVarH);
                if (bVarF != null && (cVarA = bVarF.a()) != null) {
                    kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = kotlin.reflect.jvm.internal.impl.descriptors.o.b(g().a, cVarA, NoLookupLocation.FROM_BUILTINS);
                    if (dVarB instanceof kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m) {
                        return (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m) dVarB;
                    }
                }
            }
        }
        return null;
    }

    public final JvmBuiltIns.a g() {
        return (JvmBuiltIns.a) kotlin.reflect.jvm.internal.impl.storage.m.a(this.b, h[0]);
    }
}
