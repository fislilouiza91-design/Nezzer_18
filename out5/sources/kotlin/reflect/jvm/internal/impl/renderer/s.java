package kotlin.reflect.jvm.internal.impl.renderer;

import com.taobao.tao.util.OssImageUrlStrategy;
import com.uc.crashsdk.export.ExitType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.descriptors.c1;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.g1;
import kotlin.reflect.jvm.internal.impl.descriptors.l0;
import kotlin.reflect.jvm.internal.impl.descriptors.p0;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.impl.types.t1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.b0;
import tv1.d0;
import tv1.h0;
import tv1.j0;
import tv1.m0;
import tv1.n0;
import tv1.o0;
import tv1.x0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDescriptorRendererImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1225:1\n152#1,10:1226\n152#1,10:1236\n2746#2,3:1246\n774#2:1249\n865#2,2:1250\n1563#2:1252\n1634#2,3:1253\n774#2:1256\n865#2,2:1257\n1563#2:1259\n1634#2,3:1260\n1563#2:1263\n1634#2,3:1264\n1617#2,9:1268\n1869#2:1277\n1870#2:1279\n1626#2:1280\n2746#2,3:1281\n2746#2,3:1284\n774#2:1287\n865#2,2:1288\n1634#2,3:1290\n1#3:1267\n1#3:1278\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n*L\n138#1:1226,10\n145#1:1236,10\n200#1:1246,3\n501#1:1249\n501#1:1250,2\n502#1:1252\n502#1:1253,3\n504#1:1256\n504#1:1257,2\n504#1:1259\n504#1:1260,3\n506#1:1263\n506#1:1264,3\n515#1:1268,9\n515#1:1277\n515#1:1279\n515#1:1280\n606#1:1281,3\n608#1:1284,3\n824#1:1287\n824#1:1288,2\n847#1:1290,3\n515#1:1278\n*E\n"})
public final class s extends m implements t {
    public static final /* synthetic */ int f = 0;

    @NotNull
    public final x d;

    @NotNull
    public final kotlin.e e = kotlin.f.b(new n(this));

    public final class a implements kotlin.reflect.jvm.internal.impl.descriptors.k<kotlin.l, StringBuilder> {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.s$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0106a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[PropertyAccessorRenderingPolicy.values().length];
                try {
                    iArr[PropertyAccessorRenderingPolicy.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object a(tv1.c cVar, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            builder.append(cVar.getName());
            return kotlin.l.a;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0048  */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object b(tv1.k kVar, Object obj) {
            boolean z;
            kotlin.reflect.jvm.internal.impl.descriptors.c cVarZ;
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s sVar = s.this;
            sVar.getClass();
            sVar.y(builder, kVar, null);
            x xVar = sVar.d;
            xVar.getClass();
            kotlin.reflect.l<?>[] lVarArr = x.Y;
            if (((Boolean) xVar.o.b(xVar, lVarArr[13])).booleanValue() || kVar.V().p() != Modality.SEALED) {
                kotlin.reflect.jvm.internal.impl.descriptors.q visibility = kVar.getVisibility();
                kotlin.jvm.internal.i.e(visibility, "getVisibility(...)");
                if (sVar.i0(visibility, builder)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            sVar.K(builder, kVar);
            boolean zBooleanValue = ((Boolean) xVar.P.b(xVar, lVarArr[40])).booleanValue();
            boolean z2 = kVar.E;
            boolean z3 = zBooleanValue || !z2 || z;
            if (z3) {
                builder.append(sVar.J("constructor"));
            }
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarN0 = kVar.d();
            kotlin.jvm.internal.i.e(dVarN0, "getContainingDeclaration(...)");
            if (((Boolean) xVar.A.b(xVar, lVarArr[25])).booleanValue()) {
                if (z3) {
                    builder.append(" ");
                }
                sVar.Q(dVarN0, builder, true);
                sVar.d0(kVar.getTypeParameters(), builder, false);
            }
            List<f1> listE = kVar.e();
            kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
            sVar.h0(listE, kVar.Y(), builder);
            if (((Boolean) xVar.q.b(xVar, lVarArr[15])).booleanValue() && !z2 && (cVarZ = dVarN0.z()) != null) {
                List<f1> listE2 = cVarZ.e();
                kotlin.jvm.internal.i.e(listE2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listE2) {
                    f1 f1Var = (f1) obj2;
                    if (!f1Var.t0() && f1Var.n0() == null) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    builder.append(" : ");
                    builder.append(sVar.J("this"));
                    builder.append(kotlin.collections.y.N(arrayList, ", ", "(", ")", q.a, 24));
                }
            }
            if (((Boolean) xVar.A.b(xVar, x.Y[25])).booleanValue()) {
                sVar.j0(builder, kVar.getTypeParameters());
            }
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object c(o0 o0Var, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            o(o0Var, builder, "setter");
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object d(n0 n0Var, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            o(n0Var, builder, "getter");
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object e(x0 x0Var, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s.this.g0(x0Var, true, builder, true);
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object f(d0 d0Var, Object obj) {
            kotlin.reflect.jvm.internal.impl.descriptors.c cVarZ;
            String str;
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s sVar = s.this;
            sVar.getClass();
            boolean z = d0Var.getKind() == ClassKind.ENUM_ENTRY;
            if (!sVar.r()) {
                List<q0> listS = d0Var.S();
                kotlin.jvm.internal.i.e(listS, "getContextReceivers(...)");
                sVar.C(builder, listS);
                sVar.y(builder, d0Var, null);
                if (!z) {
                    kotlin.reflect.jvm.internal.impl.descriptors.q visibility = d0Var.getVisibility();
                    kotlin.jvm.internal.i.e(visibility, "getVisibility(...)");
                    sVar.i0(visibility, builder);
                }
                if ((d0Var.getKind() != ClassKind.INTERFACE || d0Var.p() != Modality.ABSTRACT) && (!d0Var.getKind().isSingleton() || d0Var.p() != Modality.FINAL)) {
                    Modality modalityP = d0Var.p();
                    kotlin.jvm.internal.i.e(modalityP, "getModality(...)");
                    sVar.M(modalityP, builder, s.v(d0Var));
                }
                sVar.L(d0Var, builder);
                sVar.O(builder, "inner", sVar.q().contains(DescriptorRendererModifier.INNER) && d0Var.w());
                sVar.O(builder, "data", sVar.q().contains(DescriptorRendererModifier.DATA) && d0Var.B0());
                sVar.O(builder, "inline", sVar.q().contains(DescriptorRendererModifier.INLINE) && d0Var.isInline());
                sVar.O(builder, "value", sVar.q().contains(DescriptorRendererModifier.VALUE) && d0Var.isValue());
                sVar.O(builder, "fun", sVar.q().contains(DescriptorRendererModifier.FUN) && d0Var.W());
                if (d0Var instanceof y0) {
                    str = "typealias";
                } else if (d0Var.T()) {
                    str = "companion object";
                } else {
                    switch (m.a.C0105a.a[d0Var.getKind().ordinal()]) {
                        case 1:
                            str = "class";
                            break;
                        case 2:
                            str = "interface";
                            break;
                        case 3:
                            str = "enum class";
                            break;
                        case 4:
                            str = "object";
                            break;
                        case 5:
                            str = "annotation class";
                            break;
                        case 6:
                            str = "enum entry";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                builder.append(sVar.J(str));
            }
            boolean zL = iw1.h.l(d0Var);
            x xVar = sVar.d;
            if (zL) {
                if (((Boolean) xVar.G.b(xVar, x.Y[31])).booleanValue()) {
                    if (sVar.r()) {
                        builder.append("companion object");
                    }
                    s.X(builder);
                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = d0Var.d();
                    if (iVarD != null) {
                        builder.append("of ");
                        kotlin.reflect.jvm.internal.impl.name.f name = iVarD.getName();
                        kotlin.jvm.internal.i.e(name, "getName(...)");
                        builder.append(sVar.P(name, false));
                    }
                }
                if (sVar.u() || !kotlin.jvm.internal.i.a(d0Var.getName(), kotlin.reflect.jvm.internal.impl.name.h.b)) {
                    if (!sVar.r()) {
                        s.X(builder);
                    }
                    kotlin.reflect.jvm.internal.impl.name.f name2 = d0Var.getName();
                    kotlin.jvm.internal.i.e(name2, "getName(...)");
                    builder.append(sVar.P(name2, true));
                }
            } else {
                if (!sVar.r()) {
                    s.X(builder);
                }
                sVar.Q(d0Var, builder, true);
            }
            if (!z) {
                List<z0> listO = d0Var.o();
                kotlin.jvm.internal.i.e(listO, "getDeclaredTypeParameters(...)");
                sVar.d0(listO, builder, false);
                sVar.A(d0Var, builder);
                if (!d0Var.getKind().isSingleton() && ((Boolean) xVar.i.b(xVar, x.Y[7])).booleanValue() && (cVarZ = d0Var.z()) != null) {
                    builder.append(" ");
                    sVar.y(builder, cVarZ, null);
                    kotlin.reflect.jvm.internal.impl.descriptors.q visibility2 = cVarZ.getVisibility();
                    kotlin.jvm.internal.i.e(visibility2, "getVisibility(...)");
                    sVar.i0(visibility2, builder);
                    builder.append(sVar.J("constructor"));
                    List<f1> listE = cVarZ.e();
                    kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                    sVar.h0(listE, cVarZ.Y(), builder);
                }
                if (!((Boolean) xVar.x.b(xVar, x.Y[22])).booleanValue() && !qv1.l.E(d0Var.n())) {
                    Collection<e0> supertypes = d0Var.g().getSupertypes();
                    kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
                    if (!supertypes.isEmpty() && (supertypes.size() != 1 || !qv1.l.x(supertypes.iterator().next()))) {
                        s.X(builder);
                        builder.append(": ");
                        kotlin.collections.y.M(supertypes, builder, ", ", null, null, new r(sVar), 60);
                    }
                }
                sVar.j0(builder, listO);
            }
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object g(j0 j0Var, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s sVar = s.this;
            sVar.getClass();
            builder.append(sVar.J("package-fragment"));
            String strH = sVar.H(j0Var.e.a);
            if (strH.length() > 0) {
                builder.append(" ");
                builder.append(strH);
            }
            if (sVar.d.n()) {
                builder.append(" in ");
                sVar.Q(j0Var.d(), builder, false);
            }
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object h(Object obj, h0 h0Var) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s.this.Q(h0Var, builder, true);
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object i(m0 descriptor, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(descriptor, "descriptor");
            kotlin.jvm.internal.i.f(builder, "builder");
            s.n(s.this, descriptor, builder);
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object j(tv1.j jVar, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s.this.b0(jVar, builder, true);
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final /* bridge */ /* synthetic */ kotlin.l k(kotlin.reflect.jvm.internal.impl.descriptors.t tVar, StringBuilder sb) {
            n(tVar, sb);
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object l(b0 b0Var, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s sVar = s.this;
            sVar.getClass();
            builder.append(sVar.J("package"));
            String strH = sVar.H(b0Var.d.a);
            if (strH.length() > 0) {
                builder.append(" ");
                builder.append(strH);
            }
            if (sVar.d.n()) {
                builder.append(" in context of ");
                sVar.Q(b0Var.c, builder, false);
            }
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object m(tv1.f fVar, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.i.f(builder, "builder");
            s sVar = s.this;
            sVar.getClass();
            sVar.y(builder, fVar, null);
            kotlin.reflect.jvm.internal.impl.descriptors.n nVar = fVar.f;
            kotlin.jvm.internal.i.e(nVar, "getVisibility(...)");
            sVar.i0(nVar, builder);
            sVar.L(fVar, builder);
            builder.append(sVar.J("typealias"));
            builder.append(" ");
            sVar.Q(fVar, builder, true);
            sVar.d0(fVar.o(), builder, false);
            sVar.A(fVar, builder);
            builder.append(" = ");
            builder.append(sVar.Y(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a0) fVar).l0()));
            return kotlin.l.a;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:56:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:58:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:59:0x01b6  */
        public final void n(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull StringBuilder builder) {
            String strY;
            boolean z;
            kotlin.jvm.internal.i.f(builder, "builder");
            s sVar = s.this;
            boolean zR = sVar.r();
            x xVar = sVar.d;
            if (!zR) {
                w wVar = xVar.g;
                kotlin.reflect.l<?>[] lVarArr = x.Y;
                if (!((Boolean) wVar.b(xVar, lVarArr[5])).booleanValue()) {
                    List<q0> listQ0 = tVar.q0();
                    kotlin.jvm.internal.i.e(listQ0, "getContextReceiverParameters(...)");
                    sVar.C(builder, listQ0);
                    sVar.y(builder, tVar, null);
                    kotlin.reflect.jvm.internal.impl.descriptors.q visibility = tVar.getVisibility();
                    kotlin.jvm.internal.i.e(visibility, "getVisibility(...)");
                    sVar.i0(visibility, builder);
                    sVar.N(builder, tVar);
                    if (((Boolean) xVar.T.b(xVar, lVarArr[44])).booleanValue()) {
                        sVar.L(tVar, builder);
                    }
                    sVar.T(builder, tVar);
                    if (((Boolean) xVar.T.b(xVar, lVarArr[44])).booleanValue()) {
                        boolean z2 = false;
                        if (tVar.isOperator()) {
                            Collection<? extends CallableMemberDescriptor> collectionK = tVar.k();
                            kotlin.jvm.internal.i.e(collectionK, "getOverriddenDescriptors(...)");
                            Collection<? extends CallableMemberDescriptor> collection = collectionK;
                            if (!collection.isEmpty()) {
                                Iterator<T> it = collection.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((kotlin.reflect.jvm.internal.impl.descriptors.t) it.next()).isOperator()) {
                                            if (!((Boolean) xVar.O.b(xVar, x.Y[39])).booleanValue()) {
                                                z = false;
                                            }
                                        }
                                    }
                                }
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                        if (tVar.isInfix()) {
                            Collection<? extends CallableMemberDescriptor> collectionK2 = tVar.k();
                            kotlin.jvm.internal.i.e(collectionK2, "getOverriddenDescriptors(...)");
                            Collection<? extends CallableMemberDescriptor> collection2 = collectionK2;
                            if (!collection2.isEmpty()) {
                                Iterator<T> it2 = collection2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((kotlin.reflect.jvm.internal.impl.descriptors.t) it2.next()).isInfix()) {
                                            if (!((Boolean) xVar.O.b(xVar, x.Y[39])).booleanValue()) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    z2 = true;
                                    break;
                                }
                            }
                            z2 = true;
                            break;
                        }
                        sVar.O(builder, "tailrec", tVar.y());
                        sVar.O(builder, "suspend", tVar.isSuspend());
                        sVar.O(builder, "inline", tVar.isInline());
                        sVar.O(builder, "infix", z2);
                        sVar.O(builder, "operator", z);
                    } else {
                        sVar.O(builder, "suspend", tVar.isSuspend());
                    }
                    sVar.K(builder, tVar);
                    if (sVar.u()) {
                        if (tVar.u0()) {
                            builder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                        }
                        if (tVar.x0()) {
                            builder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                        }
                    }
                }
                builder.append(sVar.J("fun"));
                builder.append(" ");
                List<z0> typeParameters = tVar.getTypeParameters();
                kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
                sVar.d0(typeParameters, builder, true);
                sVar.V(builder, tVar);
            }
            sVar.Q(tVar, builder, true);
            List<f1> listE = tVar.e();
            kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
            sVar.h0(listE, tVar.Y(), builder);
            sVar.W(builder, tVar);
            e0 returnType = tVar.getReturnType();
            w wVar2 = xVar.l;
            kotlin.reflect.l<?>[] lVarArr2 = x.Y;
            if (!((Boolean) wVar2.b(xVar, lVarArr2[10])).booleanValue()) {
                if (((Boolean) xVar.k.b(xVar, lVarArr2[9])).booleanValue() || returnType == null) {
                    builder.append(": ");
                    if (returnType == null) {
                        strY = "[NULL]";
                    } else {
                        strY = sVar.Y(returnType);
                    }
                    builder.append(strY);
                } else {
                    kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
                    if (!qv1.l.D(returnType, qv1.n.a.d)) {
                        builder.append(": ");
                        if (returnType == null) {
                            strY = "[NULL]";
                        } else {
                            strY = sVar.Y(returnType);
                        }
                        builder.append(strY);
                    }
                }
            }
            List<z0> typeParameters2 = tVar.getTypeParameters();
            kotlin.jvm.internal.i.e(typeParameters2, "getTypeParameters(...)");
            sVar.j0(builder, typeParameters2);
        }

        public final void o(kotlin.reflect.jvm.internal.impl.descriptors.m0 m0Var, StringBuilder sb, String str) {
            s sVar = s.this;
            x xVar = sVar.d;
            int i = C0106a.a[((PropertyAccessorRenderingPolicy) xVar.H.b(xVar, x.Y[32])).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    n(m0Var, sb);
                    return;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
            }
            sVar.L(m0Var, sb);
            sb.append(str.concat(" for "));
            kotlin.reflect.jvm.internal.impl.descriptors.n0 n0VarP = m0Var.P();
            kotlin.jvm.internal.i.e(n0VarP, "getCorrespondingProperty(...)");
            s.n(sVar, n0VarP, sb);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[RenderingFormat.values().length];
            try {
                iArr[RenderingFormat.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderingFormat.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[ParameterNameRenderingPolicy.values().length];
            try {
                iArr2[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    public s(@NotNull x xVar) {
        this.d = xVar;
    }

    public static void X(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    public static boolean k0(e0 e0Var) {
        if (!qv1.i.h(e0Var)) {
            return false;
        }
        List<i1> listD0 = e0Var.D0();
        if ((listD0 instanceof Collection) && listD0.isEmpty()) {
            return true;
        }
        Iterator<T> it = listD0.iterator();
        while (it.hasNext()) {
            if (((i1) it.next()).a()) {
                return false;
            }
        }
        return true;
    }

    public static final void n(s sVar, kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, StringBuilder sb) {
        if (!sVar.r()) {
            x xVar = sVar.d;
            w wVar = xVar.g;
            kotlin.reflect.l<?>[] lVarArr = x.Y;
            if (!((Boolean) wVar.b(xVar, lVarArr[5])).booleanValue()) {
                List<q0> listQ0 = n0Var.q0();
                kotlin.jvm.internal.i.e(listQ0, "getContextReceiverParameters(...)");
                sVar.C(sb, listQ0);
                if (sVar.q().contains(DescriptorRendererModifier.ANNOTATIONS)) {
                    sVar.y(sb, n0Var, null);
                    tv1.w wVarP0 = n0Var.p0();
                    if (wVarP0 != null) {
                        sVar.y(sb, wVarP0, AnnotationUseSiteTarget.FIELD);
                    }
                    tv1.w wVarK = n0Var.K();
                    if (wVarK != null) {
                        sVar.y(sb, wVarK, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((PropertyAccessorRenderingPolicy) xVar.H.b(xVar, lVarArr[32])) == PropertyAccessorRenderingPolicy.NONE) {
                        n0 getter = n0Var.getGetter();
                        if (getter != null) {
                            sVar.y(sb, getter, AnnotationUseSiteTarget.PROPERTY_GETTER);
                        }
                        p0 setter = n0Var.getSetter();
                        if (setter != null) {
                            sVar.y(sb, setter, AnnotationUseSiteTarget.PROPERTY_SETTER);
                            List<f1> listE = setter.e();
                            kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                            f1 f1Var = (f1) kotlin.collections.y.Z(listE);
                            kotlin.jvm.internal.i.c(f1Var);
                            sVar.y(sb, f1Var, AnnotationUseSiteTarget.SETTER_PARAMETER);
                        }
                    }
                }
                kotlin.reflect.jvm.internal.impl.descriptors.q visibility = n0Var.getVisibility();
                kotlin.jvm.internal.i.e(visibility, "getVisibility(...)");
                sVar.i0(visibility, sb);
                sVar.O(sb, "const", sVar.q().contains(DescriptorRendererModifier.CONST) && n0Var.isConst());
                sVar.L(n0Var, sb);
                sVar.N(sb, n0Var);
                sVar.T(sb, n0Var);
                sVar.O(sb, "lateinit", sVar.q().contains(DescriptorRendererModifier.LATEINIT) && n0Var.r0());
                sVar.K(sb, n0Var);
            }
            sVar.f0(n0Var, sb, false);
            List<z0> typeParameters = n0Var.getTypeParameters();
            kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
            sVar.d0(typeParameters, sb, true);
            sVar.V(sb, n0Var);
        }
        sVar.Q(n0Var, sb, true);
        sb.append(": ");
        e0 type = n0Var.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        sb.append(sVar.Y(type));
        sVar.W(sb, n0Var);
        sVar.I(n0Var, sb);
        List<z0> typeParameters2 = n0Var.getTypeParameters();
        kotlin.jvm.internal.i.e(typeParameters2, "getTypeParameters(...)");
        sVar.j0(sb, typeParameters2);
    }

    public static Modality v(kotlin.reflect.jvm.internal.impl.descriptors.x xVar) {
        if (xVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            return ((kotlin.reflect.jvm.internal.impl.descriptors.d) xVar).getKind() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = xVar.d();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD : null;
        if (dVar == null) {
            return Modality.FINAL;
        }
        if (!(xVar instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) xVar;
        Collection<? extends CallableMemberDescriptor> collectionK = callableMemberDescriptor.k();
        kotlin.jvm.internal.i.e(collectionK, "getOverriddenDescriptors(...)");
        if (!collectionK.isEmpty() && dVar.p() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if (dVar.getKind() != ClassKind.INTERFACE || kotlin.jvm.internal.i.a(callableMemberDescriptor.getVisibility(), kotlin.reflect.jvm.internal.impl.descriptors.p.a)) {
            return Modality.FINAL;
        }
        Modality modalityP = callableMemberDescriptor.p();
        Modality modality = Modality.ABSTRACT;
        return modalityP == modality ? modality : Modality.OPEN;
    }

    public final void A(kotlin.reflect.jvm.internal.impl.descriptors.g gVar, StringBuilder sb) {
        List<z0> listO = gVar.o();
        kotlin.jvm.internal.i.e(listO, "getDeclaredTypeParameters(...)");
        List<z0> parameters = gVar.g().getParameters();
        kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
        if (u() && gVar.w() && parameters.size() > listO.size()) {
            sb.append(" /*captured type parameters: ");
            c0(sb, parameters.subList(listO.size(), parameters.size()));
            sb.append("*/");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String B(kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVar) {
        x xVar = this.d;
        kv1.l lVar = (kv1.l) xVar.v.b(xVar, x.Y[20]);
        if (lVar != null) {
            return (String) lVar.invoke(gVar);
        }
        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b) {
            Iterable iterable = (Iterable) ((kotlin.reflect.jvm.internal.impl.resolve.constants.b) gVar).a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strB = B((kotlin.reflect.jvm.internal.impl.resolve.constants.g) it.next());
                if (strB != null) {
                    arrayList.add(strB);
                }
            }
            return kotlin.collections.y.N(arrayList, ", ", "{", "}", null, 56);
        }
        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.a) {
            return kotlin.text.w.I(x((rv1.c) ((kotlin.reflect.jvm.internal.impl.resolve.constants.a) gVar).a, null), "@");
        }
        if (!(gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r)) {
            return gVar.toString();
        }
        kotlin.reflect.jvm.internal.impl.resolve.constants.r.a aVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.r.a) ((kotlin.reflect.jvm.internal.impl.resolve.constants.r) gVar).a;
        if (aVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.C0107a) {
            return ((kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.C0107a) aVar).a + "::class";
        }
        if (!(aVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b)) {
            throw new NoWhenBranchMatchedException();
        }
        kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b bVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b) aVar;
        String strC = bVar.a.a.a().a.a;
        int i = bVar.a.b;
        for (int i2 = 0; i2 < i; i2++) {
            strC = androidx.room.j.c('>', "kotlin.Array<", strC);
        }
        return android.taobao.windvane.jsbridge.api.d.b(strC, "::class");
    }

    public final void C(StringBuilder sb, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("context(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            q0 q0Var = (q0) it.next();
            y(sb, q0Var, AnnotationUseSiteTarget.RECEIVER);
            e0 type = q0Var.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            sb.append(G(type));
            if (i == kotlin.collections.r.f(list)) {
                sb.append(") ");
            } else {
                sb.append(", ");
            }
            i = i2;
        }
    }

    public final void D(StringBuilder sb, kotlin.reflect.jvm.internal.impl.types.n0 n0Var) {
        y(sb, n0Var, null);
        kotlin.reflect.jvm.internal.impl.types.p pVar = n0Var instanceof kotlin.reflect.jvm.internal.impl.types.p ? (kotlin.reflect.jvm.internal.impl.types.p) n0Var : null;
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var2 = pVar != null ? pVar.b : null;
        if (i0.a(n0Var)) {
            boolean z = n0Var instanceof qw1.g;
            boolean z2 = z && ((qw1.g) n0Var).d.isUnresolved();
            x xVar = this.d;
            if (z2 && ((Boolean) xVar.V.b(xVar, x.Y[47])).booleanValue()) {
                qw1.i iVar = qw1.i.a;
                if (z) {
                    ((qw1.g) n0Var).d.isUnresolved();
                }
                e1 e1VarF0 = n0Var.F0();
                kotlin.jvm.internal.i.d(e1VarF0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb.append(E(((qw1.h) e1VarF0).b[0]));
            } else {
                if (!z || ((Boolean) xVar.X.b(xVar, x.Y[49])).booleanValue()) {
                    sb.append(n0Var.F0().toString());
                } else {
                    sb.append(((qw1.g) n0Var).h);
                }
                sb.append(Z(n0Var.D0()));
            }
        } else {
            if (n0Var instanceof kotlin.reflect.jvm.internal.impl.types.x0) {
                throw null;
            }
            if (n0Var2 instanceof kotlin.reflect.jvm.internal.impl.types.x0) {
                ((kotlin.reflect.jvm.internal.impl.types.x0) n0Var2).getClass();
                throw null;
            }
            e1 e1VarF1 = n0Var.F0();
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = n0Var.F0().b();
            l0 l0VarA = c1.a(n0Var, fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.g ? (kotlin.reflect.jvm.internal.impl.descriptors.g) fVarB : null, 0);
            if (l0VarA == null) {
                sb.append(a0(e1VarF1));
                sb.append(Z(n0Var.D0()));
            } else {
                U(sb, l0VarA);
            }
            kotlin.l lVar = kotlin.l.a;
        }
        if (n0Var.G0()) {
            sb.append("?");
        }
        if (n0Var instanceof kotlin.reflect.jvm.internal.impl.types.p) {
            sb.append(" & Any");
        }
    }

    public final String E(String str) {
        int i = b.a[s().ordinal()];
        if (i == 1) {
            return str;
        }
        if (i == 2) {
            return android.taobao.windvane.extra.uc.i.b("<font color=red><b>", str, "</b></font>");
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String F(@NotNull String lowerRendered, @NotNull String upperRendered, @NotNull qv1.l lVar) {
        kotlin.jvm.internal.i.f(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.i.f(upperRendered, "upperRendered");
        if (a0.d(lowerRendered, upperRendered)) {
            return kotlin.text.t.t(upperRendered, "(", false) ? android.taobao.windvane.extra.uc.i.b("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        String strU = kotlin.text.w.U(p().a(lVar.j(qv1.n.a.C), this), "Collection");
        String strC = a0.c(lowerRendered, strU.concat("Mutable"), upperRendered, strU, strU.concat("(Mutable)"));
        if (strC != null) {
            return strC;
        }
        String strC2 = a0.c(lowerRendered, strU.concat("MutableMap.MutableEntry"), upperRendered, strU.concat("Map.Entry"), strU.concat("(Mutable)Map.(Mutable)Entry"));
        if (strC2 != null) {
            return strC2;
        }
        String strU2 = kotlin.text.w.U(p().a(lVar.k("Array"), this), "Array");
        StringBuilder sbA = m0.b.a(strU2);
        sbA.append(o("Array<"));
        String string = sbA.toString();
        StringBuilder sbA2 = m0.b.a(strU2);
        sbA2.append(o("Array<out "));
        String string2 = sbA2.toString();
        StringBuilder sbA3 = m0.b.a(strU2);
        sbA3.append(o("Array<(out) "));
        String strC3 = a0.c(lowerRendered, string, upperRendered, string2, sbA3.toString());
        if (strC3 != null) {
            return strC3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    public final String G(e0 e0Var) {
        String strY = Y(e0Var);
        return ((!k0(e0Var) || p1.e(e0Var)) && !(e0Var instanceof kotlin.reflect.jvm.internal.impl.types.p)) ? strY : androidx.room.j.c(')', "(", strY);
    }

    @NotNull
    public final String H(@NotNull kotlin.reflect.jvm.internal.impl.name.d fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return o(a0.b(kotlin.reflect.jvm.internal.impl.name.d.e(fqName)));
    }

    public final void I(g1 g1Var, StringBuilder sb) {
        kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVarF0;
        String strB;
        x xVar = this.d;
        if (!((Boolean) xVar.u.b(xVar, x.Y[19])).booleanValue() || (gVarF0 = g1Var.f0()) == null || (strB = B(gVarF0)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(o(strB));
    }

    public final String J(String str) {
        int i = b.a[s().ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            x xVar = this.d;
            if (!((Boolean) xVar.W.b(xVar, x.Y[48])).booleanValue()) {
                return android.taobao.windvane.extra.uc.i.b("<b>", str, "</b>");
            }
        }
        return str;
    }

    public final void K(StringBuilder sb, CallableMemberDescriptor callableMemberDescriptor) {
        if (q().contains(DescriptorRendererModifier.MEMBER_KIND) && u() && callableMemberDescriptor.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            sb.append("/*");
            sb.append(vw1.a.c(callableMemberDescriptor.getKind().name()));
            sb.append("*/ ");
        }
    }

    public final void L(kotlin.reflect.jvm.internal.impl.descriptors.x xVar, StringBuilder sb) {
        O(sb, "external", xVar.isExternal());
        boolean z = false;
        O(sb, "expect", q().contains(DescriptorRendererModifier.EXPECT) && xVar.b0());
        if (q().contains(DescriptorRendererModifier.ACTUAL) && xVar.R()) {
            z = true;
        }
        O(sb, "actual", z);
    }

    public final void M(Modality modality, StringBuilder sb, Modality modality2) {
        x xVar = this.d;
        if (((Boolean) xVar.p.b(xVar, x.Y[14])).booleanValue() || modality != modality2) {
            O(sb, vw1.a.c(modality.name()), q().contains(DescriptorRendererModifier.MODALITY));
        }
    }

    public final void N(StringBuilder sb, CallableMemberDescriptor callableMemberDescriptor) {
        if (iw1.h.s(callableMemberDescriptor) && callableMemberDescriptor.p() == Modality.FINAL) {
            return;
        }
        x xVar = this.d;
        if (((OverrideRenderingPolicy) xVar.B.b(xVar, x.Y[26])) == OverrideRenderingPolicy.RENDER_OVERRIDE && callableMemberDescriptor.p() == Modality.OPEN && !callableMemberDescriptor.k().isEmpty()) {
            return;
        }
        Modality modalityP = callableMemberDescriptor.p();
        kotlin.jvm.internal.i.e(modalityP, "getModality(...)");
        M(modalityP, sb, v(callableMemberDescriptor));
    }

    public final void O(StringBuilder sb, String str, boolean z) {
        if (z) {
            sb.append(J(str));
            sb.append(" ");
        }
    }

    @NotNull
    public final String P(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, boolean z) {
        String strO = o(a0.a(fVar));
        x xVar = this.d;
        return (((Boolean) xVar.W.b(xVar, x.Y[48])).booleanValue() && s() == RenderingFormat.HTML && z) ? android.taobao.windvane.extra.uc.i.b("<b>", strO, "</b>") : strO;
    }

    public final void Q(kotlin.reflect.jvm.internal.impl.descriptors.i iVar, StringBuilder sb, boolean z) {
        kotlin.reflect.jvm.internal.impl.name.f name = iVar.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        sb.append(P(name, z));
    }

    public final void R(StringBuilder sb, e0 e0Var) {
        s1 s1VarI0 = e0Var.I0();
        kotlin.reflect.jvm.internal.impl.types.a aVar = s1VarI0 instanceof kotlin.reflect.jvm.internal.impl.types.a ? (kotlin.reflect.jvm.internal.impl.types.a) s1VarI0 : null;
        if (aVar == null) {
            S(sb, e0Var);
            return;
        }
        x xVar = this.d;
        w wVar = xVar.R;
        kotlin.reflect.l<?>[] lVarArr = x.Y;
        boolean zBooleanValue = ((Boolean) wVar.b(xVar, lVarArr[42])).booleanValue();
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var = aVar.c;
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var2 = aVar.b;
        if (zBooleanValue) {
            S(sb, n0Var2);
            if (((Boolean) xVar.S.b(xVar, lVarArr[43])).booleanValue()) {
                RenderingFormat renderingFormatS = s();
                RenderingFormat renderingFormat = RenderingFormat.HTML;
                if (renderingFormatS == renderingFormat) {
                    sb.append("<font color=\"808080\"><i>");
                }
                sb.append(" /* ");
                sb.append("from: ");
                S(sb, n0Var);
                sb.append(" */");
                if (s() == renderingFormat) {
                    sb.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        S(sb, n0Var);
        if (((Boolean) xVar.Q.b(xVar, lVarArr[41])).booleanValue()) {
            RenderingFormat renderingFormatS2 = s();
            RenderingFormat renderingFormat2 = RenderingFormat.HTML;
            if (renderingFormatS2 == renderingFormat2) {
                sb.append("<font color=\"808080\"><i>");
            }
            sb.append(" /* ");
            sb.append("= ");
            S(sb, n0Var2);
            sb.append(" */");
            if (s() == renderingFormat2) {
                sb.append("</i></font>");
            }
        }
    }

    public final void S(StringBuilder sb, e0 e0Var) {
        kotlin.reflect.jvm.internal.impl.name.f fVarC;
        String strO;
        boolean z = e0Var instanceof t1;
        x xVar = this.d;
        if (z && xVar.n() && !((t1) e0Var).K0()) {
            sb.append("<Not computed yet>");
            return;
        }
        s1 s1VarI0 = e0Var.I0();
        if (s1VarI0 instanceof kotlin.reflect.jvm.internal.impl.types.x) {
            sb.append(((kotlin.reflect.jvm.internal.impl.types.x) s1VarI0).N0(this, this));
            return;
        }
        if (!(s1VarI0 instanceof kotlin.reflect.jvm.internal.impl.types.n0)) {
            throw new NoWhenBranchMatchedException();
        }
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var = (kotlin.reflect.jvm.internal.impl.types.n0) s1VarI0;
        if (n0Var.equals(p1.b) || n0Var.F0() == p1.a.b) {
            sb.append("???");
            return;
        }
        e1 e1VarF0 = n0Var.F0();
        if ((e1VarF0 instanceof qw1.h) && ((qw1.h) e1VarF0).a == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE) {
            if (!((Boolean) xVar.t.b(xVar, x.Y[18])).booleanValue()) {
                sb.append("???");
                return;
            }
            e1 e1VarF1 = n0Var.F0();
            kotlin.jvm.internal.i.d(e1VarF1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb.append(E(((qw1.h) e1VarF1).b[0]));
            return;
        }
        if (i0.a(n0Var)) {
            D(sb, n0Var);
            return;
        }
        if (!k0(n0Var)) {
            D(sb, n0Var);
            return;
        }
        int length = sb.length();
        ((s) this.e.getValue()).y(sb, n0Var, null);
        boolean z2 = sb.length() != length;
        e0 e0VarF = qv1.i.f(n0Var);
        List<e0> listD = qv1.i.d(n0Var);
        boolean zI = qv1.i.i(n0Var);
        boolean zG0 = n0Var.G0();
        boolean z3 = zG0 || (z2 && e0VarF != null);
        if (z3) {
            if (zI) {
                sb.insert(length, '(');
            } else {
                if (z2) {
                    if (sb.length() == 0) {
                        throw new NoSuchElementException("Char sequence is empty.");
                    }
                    kotlin.text.c.b(sb.charAt(kotlin.text.w.y(sb)));
                    if (sb.charAt(kotlin.text.w.y(sb) - 1) != ')') {
                        sb.insert(kotlin.text.w.y(sb), "()");
                    }
                }
                sb.append("(");
            }
        }
        if (!listD.isEmpty()) {
            sb.append("context(");
            Iterator<e0> it = listD.subList(0, kotlin.collections.r.f(listD)).iterator();
            while (it.hasNext()) {
                R(sb, it.next());
                sb.append(", ");
            }
            R(sb, (e0) kotlin.collections.y.P(listD));
            sb.append(") ");
        }
        O(sb, "suspend", zI);
        if (e0VarF != null) {
            boolean z4 = (k0(e0VarF) && !e0VarF.G0()) || qv1.i.i(e0VarF) || !e0VarF.getAnnotations().isEmpty() || (e0VarF instanceof kotlin.reflect.jvm.internal.impl.types.p);
            if (z4) {
                sb.append("(");
            }
            R(sb, e0VarF);
            if (z4) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!qv1.i.h(n0Var) || n0Var.getAnnotations().i(qv1.n.a.p) == null || n0Var.D0().size() > 1) {
            int i = 0;
            for (i1 i1Var : qv1.i.g(n0Var)) {
                int i2 = i + 1;
                if (i > 0) {
                    sb.append(", ");
                }
                if (((Boolean) xVar.U.b(xVar, x.Y[45])).booleanValue()) {
                    e0 type = i1Var.getType();
                    kotlin.jvm.internal.i.e(type, "getType(...)");
                    fVarC = qv1.i.c(type);
                } else {
                    fVarC = null;
                }
                if (fVarC != null) {
                    sb.append(P(fVarC, false));
                    sb.append(": ");
                }
                sb.append(e0(i1Var));
                i = i2;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        int i3 = b.a[s().ordinal()];
        if (i3 == 1) {
            strO = o("->");
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            strO = "&rarr;";
        }
        sb.append(strO);
        sb.append(" ");
        qv1.i.h(n0Var);
        e0 type2 = ((i1) kotlin.collections.y.P(n0Var.D0())).getType();
        kotlin.jvm.internal.i.e(type2, "getType(...)");
        R(sb, type2);
        if (z3) {
            sb.append(")");
        }
        if (zG0) {
            sb.append("?");
        }
    }

    public final void T(StringBuilder sb, CallableMemberDescriptor callableMemberDescriptor) {
        if (q().contains(DescriptorRendererModifier.OVERRIDE) && !callableMemberDescriptor.k().isEmpty()) {
            x xVar = this.d;
            if (((OverrideRenderingPolicy) xVar.B.b(xVar, x.Y[26])) != OverrideRenderingPolicy.RENDER_OPEN) {
                O(sb, "override", true);
                if (u()) {
                    sb.append("/*");
                    sb.append(callableMemberDescriptor.k().size());
                    sb.append("*/ ");
                }
            }
        }
    }

    public final void U(StringBuilder sb, l0 l0Var) {
        l0 l0Var2 = l0Var.c;
        kotlin.reflect.jvm.internal.impl.descriptors.g gVar = l0Var.a;
        if (l0Var2 != null) {
            U(sb, l0Var2);
            sb.append('.');
            kotlin.reflect.jvm.internal.impl.name.f name = gVar.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            sb.append(P(name, false));
        } else {
            e1 e1VarG = gVar.g();
            kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
            sb.append(a0(e1VarG));
        }
        sb.append(Z(l0Var.b));
    }

    public final void V(StringBuilder sb, CallableMemberDescriptor callableMemberDescriptor) {
        q0 q0VarJ = callableMemberDescriptor.J();
        if (q0VarJ != null) {
            y(sb, q0VarJ, AnnotationUseSiteTarget.RECEIVER);
            e0 type = q0VarJ.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            sb.append(G(type));
            sb.append(".");
        }
    }

    public final void W(StringBuilder sb, CallableMemberDescriptor callableMemberDescriptor) {
        q0 q0VarJ;
        x xVar = this.d;
        if (((Boolean) xVar.F.b(xVar, x.Y[30])).booleanValue() && (q0VarJ = callableMemberDescriptor.J()) != null) {
            sb.append(" on ");
            e0 type = q0VarJ.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            sb.append(Y(type));
        }
    }

    @NotNull
    public final String Y(@NotNull e0 type) {
        kotlin.jvm.internal.i.f(type, "type");
        StringBuilder sb = new StringBuilder();
        x xVar = this.d;
        R(sb, (e0) ((kv1.l) xVar.y.b(xVar, x.Y[23])).invoke(type));
        return sb.toString();
    }

    @NotNull
    public final String Z(@NotNull List<? extends i1> typeArguments) {
        kotlin.jvm.internal.i.f(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(o("<"));
        kotlin.collections.y.M(typeArguments, sb, ", ", null, null, new p(this), 60);
        sb.append(o(">"));
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void a() {
        this.d.a();
    }

    @NotNull
    public final String a0(@NotNull e1 typeConstructor) {
        kotlin.jvm.internal.i.f(typeConstructor, "typeConstructor");
        kotlin.reflect.jvm.internal.impl.descriptors.f klass = typeConstructor.b();
        if ((klass instanceof z0) || (klass instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) || (klass instanceof y0)) {
            kotlin.jvm.internal.i.f(klass, "klass");
            return qw1.i.f(klass) ? klass.g().toString() : p().a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof kotlin.reflect.jvm.internal.impl.types.d0 ? ((kotlin.reflect.jvm.internal.impl.types.d0) typeConstructor).e(o.a) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void b() {
        this.d.b();
    }

    public final void b0(z0 z0Var, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(o("<"));
        }
        if (u()) {
            sb.append("/*");
            sb.append(z0Var.getIndex());
            sb.append("*/ ");
        }
        O(sb, "reified", z0Var.t());
        String label = z0Var.i().getLabel();
        boolean z2 = true;
        O(sb, label, label.length() > 0);
        y(sb, z0Var, null);
        Q(z0Var, sb, z);
        int size = z0Var.getUpperBounds().size();
        if ((size > 1 && !z) || size == 1) {
            e0 next = z0Var.getUpperBounds().iterator().next();
            if (next == null) {
                qv1.l.a(141);
                throw null;
            }
            if (!qv1.l.x(next) || !next.G0()) {
                sb.append(" : ");
                sb.append(Y(next));
            }
        } else if (z) {
            for (e0 e0Var : z0Var.getUpperBounds()) {
                if (e0Var == null) {
                    qv1.l.a(141);
                    throw null;
                }
                if (!qv1.l.x(e0Var) || !e0Var.G0()) {
                    if (z2) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    sb.append(Y(e0Var));
                    z2 = false;
                }
            }
        }
        if (z) {
            sb.append(o(">"));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void c(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        kotlin.jvm.internal.i.f(parameterNameRenderingPolicy, "<set-?>");
        this.d.c(parameterNameRenderingPolicy);
    }

    public final void c0(StringBuilder sb, List<? extends z0> list) {
        Iterator<? extends z0> it = list.iterator();
        while (it.hasNext()) {
            b0(it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void d() {
        this.d.d();
    }

    public final void d0(List<? extends z0> list, StringBuilder sb, boolean z) {
        x xVar = this.d;
        if (((Boolean) xVar.w.b(xVar, x.Y[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb.append(o("<"));
        c0(sb, list);
        sb.append(o(">"));
        if (z) {
            sb.append(" ");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void e(@NotNull RenderingFormat renderingFormat) {
        kotlin.jvm.internal.i.f(renderingFormat, "<set-?>");
        this.d.e(renderingFormat);
    }

    @NotNull
    public final String e0(@NotNull i1 typeProjection) {
        kotlin.jvm.internal.i.f(typeProjection, "typeProjection");
        StringBuilder sb = new StringBuilder();
        kotlin.collections.y.M(kotlin.collections.q.b(typeProjection), sb, ", ", null, null, new p(this), 60);
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void f() {
        this.d.f();
    }

    public final void f0(g1 g1Var, StringBuilder sb, boolean z) {
        if (z || !(g1Var instanceof f1)) {
            sb.append(J(g1Var.I() ? "var" : "val"));
            sb.append(" ");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.c> g() {
        return this.d.g();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    public final void g0(f1 f1Var, boolean z, StringBuilder sb, boolean z2) {
        boolean z3;
        if (z2) {
            sb.append(J("value-parameter"));
            sb.append(" ");
        }
        if (u()) {
            sb.append("/*");
            sb.append(f1Var.getIndex());
            sb.append("*/ ");
        }
        y(sb, f1Var, null);
        O(sb, "crossinline", f1Var.i0());
        O(sb, "noinline", f1Var.g0());
        x xVar = this.d;
        w wVar = xVar.r;
        kotlin.reflect.l<?>[] lVarArr = x.Y;
        boolean z4 = false;
        if (((Boolean) wVar.b(xVar, lVarArr[16])).booleanValue()) {
            kotlin.reflect.jvm.internal.impl.descriptors.a aVarD = f1Var.d();
            kotlin.reflect.jvm.internal.impl.descriptors.c cVar = aVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.c ? (kotlin.reflect.jvm.internal.impl.descriptors.c) aVarD : null;
            if (cVar == null || !cVar.U()) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3) {
            O(sb, "actual", ((Boolean) xVar.s.b(xVar, lVarArr[17])).booleanValue());
        }
        e0 type = f1Var.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        e0 e0VarN0 = f1Var.n0();
        e0 e0Var = e0VarN0 == null ? type : e0VarN0;
        O(sb, "vararg", e0VarN0 != null);
        if (z3 || (z2 && !r())) {
            f0(f1Var, sb, z3);
        }
        if (z) {
            Q(f1Var, sb, z2);
            sb.append(": ");
        }
        sb.append(Y(e0Var));
        I(f1Var, sb);
        if (u() && e0VarN0 != null) {
            sb.append(" /*");
            sb.append(Y(type));
            sb.append("*/");
        }
        if (((kv1.l) xVar.z.b(xVar, lVarArr[24])) != null) {
            if (xVar.n() ? f1Var.t0() : DescriptorUtilsKt.a(f1Var)) {
                z4 = true;
            }
        }
        if (z4) {
            StringBuilder sb2 = new StringBuilder(" = ");
            kv1.l lVar = (kv1.l) xVar.z.b(xVar, lVarArr[24]);
            kotlin.jvm.internal.i.c(lVar);
            sb2.append((String) lVar.invoke(f1Var));
            sb.append(sb2.toString());
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void h() {
        this.d.h();
    }

    public final void h0(Collection<? extends f1> collection, boolean z, StringBuilder sb) {
        x xVar = this.d;
        int i = b.b[((ParameterNameRenderingPolicy) xVar.E.b(xVar, x.Y[29])).ordinal()];
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z) {
            }
            z2 = false;
        }
        int size = collection.size();
        t().a(sb);
        int i2 = 0;
        for (f1 f1Var : collection) {
            t().b(f1Var, sb);
            g0(f1Var, z2, sb, false);
            t().c(f1Var, i2, size, sb);
            i2++;
        }
        t().d(sb);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void i() {
        this.d.i();
    }

    public final boolean i0(kotlin.reflect.jvm.internal.impl.descriptors.q qVar, StringBuilder sb) {
        if (!q().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        x xVar = this.d;
        w wVar = xVar.n;
        kotlin.reflect.l<?>[] lVarArr = x.Y;
        if (((Boolean) wVar.b(xVar, lVarArr[12])).booleanValue()) {
            qVar = qVar.d();
        }
        if (!((Boolean) xVar.o.b(xVar, lVarArr[13])).booleanValue() && qVar.equals(kotlin.reflect.jvm.internal.impl.descriptors.p.k)) {
            return false;
        }
        sb.append(J(qVar.b()));
        sb.append(" ");
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void j(@NotNull Set<? extends DescriptorRendererModifier> set) {
        kotlin.jvm.internal.i.f(set, "<set-?>");
        this.d.j(set);
    }

    public final void j0(StringBuilder sb, List list) {
        x xVar = this.d;
        if (((Boolean) xVar.w.b(xVar, x.Y[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z0 z0Var = (z0) it.next();
            List<e0> upperBounds = z0Var.getUpperBounds();
            kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
            for (e0 e0Var : kotlin.collections.y.C(upperBounds, 1)) {
                StringBuilder sb2 = new StringBuilder();
                kotlin.reflect.jvm.internal.impl.name.f name = z0Var.getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                sb2.append(P(name, false));
                sb2.append(" : ");
                kotlin.jvm.internal.i.c(e0Var);
                sb2.append(Y(e0Var));
                arrayList.add(sb2.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(" ");
        sb.append(J("where"));
        sb.append(" ");
        kotlin.collections.y.M(arrayList, sb, ", ", null, null, null, 124);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void k(@NotNull LinkedHashSet linkedHashSet) {
        this.d.k(linkedHashSet);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void l(@NotNull kotlin.reflect.jvm.internal.impl.renderer.a aVar) {
        this.d.l(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void m() {
        this.d.m();
    }

    public final String o(String str) {
        return s().escape(str);
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.renderer.a p() {
        x xVar = this.d;
        return (kotlin.reflect.jvm.internal.impl.renderer.a) xVar.b.b(xVar, x.Y[0]);
    }

    @NotNull
    public final Set<DescriptorRendererModifier> q() {
        x xVar = this.d;
        return (Set) xVar.e.b(xVar, x.Y[3]);
    }

    public final boolean r() {
        x xVar = this.d;
        return ((Boolean) xVar.f.b(xVar, x.Y[4])).booleanValue();
    }

    @NotNull
    public final RenderingFormat s() {
        x xVar = this.d;
        return (RenderingFormat) xVar.D.b(xVar, x.Y[28]);
    }

    @NotNull
    public final m.b t() {
        x xVar = this.d;
        return (m.b) xVar.C.b(xVar, x.Y[27]);
    }

    public final boolean u() {
        x xVar = this.d;
        return ((Boolean) xVar.j.b(xVar, x.Y[8])).booleanValue();
    }

    @NotNull
    public final String w(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i declarationDescriptor) {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD;
        String str;
        kotlin.jvm.internal.i.f(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb = new StringBuilder();
        declarationDescriptor.v(new a(), sb);
        x xVar = this.d;
        w wVar = xVar.c;
        kotlin.reflect.l<?>[] lVarArr = x.Y;
        if (((Boolean) wVar.b(xVar, lVarArr[1])).booleanValue() && !(declarationDescriptor instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) && !(declarationDescriptor instanceof kotlin.reflect.jvm.internal.impl.descriptors.j0) && (iVarD = declarationDescriptor.d()) != null && !(iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.z)) {
            sb.append(" ");
            int i = b.a[s().ordinal()];
            if (i == 1) {
                str = "defined in";
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "<i>defined in</i>";
            }
            sb.append(str);
            sb.append(" ");
            kotlin.reflect.jvm.internal.impl.name.d dVarG = iw1.h.g(iVarD);
            kotlin.jvm.internal.i.e(dVarG, "getFqName(...)");
            sb.append(dVarG.c() ? "root package" : H(dVarG));
            if (((Boolean) xVar.d.b(xVar, lVarArr[2])).booleanValue() && (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) && (declarationDescriptor instanceof kotlin.reflect.jvm.internal.impl.descriptors.l)) {
                ((kotlin.reflect.jvm.internal.impl.descriptors.l) declarationDescriptor).f().getClass();
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    @NotNull
    public final String x(@NotNull rv1.c annotation, @Nullable AnnotationUseSiteTarget annotationUseSiteTarget) {
        kotlin.reflect.jvm.internal.impl.descriptors.c cVarZ;
        List<f1> listE;
        kotlin.jvm.internal.i.f(annotation, "annotation");
        StringBuilder sb = new StringBuilder();
        sb.append(OssImageUrlStrategy.FIRST_LEVEL_CONCAT);
        if (annotationUseSiteTarget != null) {
            sb.append(annotationUseSiteTarget.getRenderName() + ':');
        }
        e0 type = annotation.getType();
        sb.append(Y(type));
        x xVar = this.d;
        xVar.getClass();
        kotlin.reflect.l<?>[] lVarArr = x.Y;
        kotlin.reflect.l<?> lVar = lVarArr[38];
        w wVar = xVar.N;
        if (((AnnotationArgumentsRenderingPolicy) wVar.b(xVar, lVar)).getIncludeAnnotationArguments()) {
            Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> mapA = annotation.a();
            ?? arrayList = 0;
            arrayList = 0;
            arrayList = 0;
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = ((Boolean) xVar.I.b(xVar, lVarArr[33])).booleanValue() ? DescriptorUtilsKt.d(annotation) : null;
            if (dVarD != null && (cVarZ = dVarD.z()) != null && (listE = cVarZ.e()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listE) {
                    if (((f1) obj).t0()) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(kotlin.collections.s.m(arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((f1) it.next()).getName());
                }
            }
            if (arrayList == 0) {
                arrayList = EmptyList.INSTANCE;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : (Iterable) arrayList) {
                if (!mapA.containsKey((kotlin.reflect.jvm.internal.impl.name.f) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(kotlin.collections.s.m(arrayList3));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((kotlin.reflect.jvm.internal.impl.name.f) it2.next()).b() + " = ...");
            }
            Set<Map.Entry<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> setEntrySet = mapA.entrySet();
            ArrayList arrayList5 = new ArrayList(kotlin.collections.s.m(setEntrySet));
            Iterator it3 = setEntrySet.iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                kotlin.reflect.jvm.internal.impl.name.f fVar = (kotlin.reflect.jvm.internal.impl.name.f) entry.getKey();
                kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fVar.b());
                sb2.append(" = ");
                sb2.append(!arrayList.contains(fVar) ? B(gVar) : "...");
                arrayList5.add(sb2.toString());
            }
            List listD0 = kotlin.collections.y.d0(kotlin.collections.y.V(arrayList4, arrayList5));
            if (((AnnotationArgumentsRenderingPolicy) wVar.b(xVar, x.Y[38])).getIncludeEmptyAnnotationArguments() || !listD0.isEmpty()) {
                kotlin.collections.y.M(listD0, sb, ", ", "(", ")", null, ExitType.UNEXP_REASON_FREEZER);
            }
        }
        if (u() && (i0.a(type) || (type.F0().b() instanceof c0.b))) {
            sb.append(" /* annotation class not found */");
        }
        return sb.toString();
    }

    public final void y(StringBuilder sb, rv1.a aVar, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (q().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            boolean z = aVar instanceof e0;
            x xVar = this.d;
            Set<kotlin.reflect.jvm.internal.impl.name.c> setG = z ? xVar.g() : (Set) xVar.K.b(xVar, x.Y[35]);
            kv1.l lVar = (kv1.l) xVar.M.b(xVar, x.Y[37]);
            for (rv1.c cVar : aVar.getAnnotations()) {
                if (!kotlin.collections.y.A(setG, cVar.c()) && !kotlin.jvm.internal.i.a(cVar.c(), qv1.n.a.r) && (lVar == null || ((Boolean) lVar.invoke(cVar)).booleanValue())) {
                    sb.append(x(cVar, annotationUseSiteTarget));
                    if (((Boolean) xVar.J.b(xVar, x.Y[34])).booleanValue()) {
                        sb.append('\n');
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }
}
