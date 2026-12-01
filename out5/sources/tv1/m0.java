package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.loader.file.FileLoader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class m0 extends z0 implements kotlin.reflect.jvm.internal.impl.descriptors.n0 {
    public final Modality i;
    public kotlin.reflect.jvm.internal.impl.descriptors.q j;
    public Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.n0> k;
    public final kotlin.reflect.jvm.internal.impl.descriptors.n0 l;
    public final CallableMemberDescriptor.Kind m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public List<kotlin.reflect.jvm.internal.impl.descriptors.q0> s;
    public kotlin.reflect.jvm.internal.impl.descriptors.q0 t;
    public p0 u;
    public ArrayList v;
    public n0 w;
    public o0 x;
    public w y;
    public w z;

    public class a {
        public kotlin.reflect.jvm.internal.impl.descriptors.i a;
        public Modality b;
        public kotlin.reflect.jvm.internal.impl.descriptors.q c;
        public CallableMemberDescriptor.Kind e;
        public final kotlin.reflect.jvm.internal.impl.descriptors.q0 h;
        public final kotlin.reflect.jvm.internal.impl.name.f i;
        public final kotlin.reflect.jvm.internal.impl.types.e0 j;
        public kotlin.reflect.jvm.internal.impl.descriptors.n0 d = null;
        public l1 f = l1.a;
        public boolean g = true;

        public a() {
            this.a = m0.this.d();
            this.b = m0.this.p();
            this.c = m0.this.getVisibility();
            this.e = m0.this.getKind();
            this.h = m0.this.t;
            this.i = m0.this.getName();
            this.j = m0.this.getType();
        }

        public static /* synthetic */ void a(int i) {
            String str = (i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? 2 : 3];
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = OfficialTabModelKey.NAME;
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i == 1) {
                objArr[1] = "setOwner";
            } else if (i == 2) {
                objArr[1] = "setOriginal";
            } else if (i == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i == 5) {
                objArr[1] = "setReturnType";
            } else if (i == 7) {
                objArr[1] = "setModality";
            } else if (i == 9) {
                objArr[1] = "setVisibility";
            } else if (i == 11) {
                objArr[1] = "setKind";
            } else if (i == 19) {
                objArr[1] = "setName";
            } else if (i == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i == 16) {
                objArr[1] = "setSubstitution";
            } else if (i != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i != 1 && i != 2 && i != 3 && i != 5 && i != 7 && i != 9 && i != 11 && i != 19 && i != 13 && i != 14 && i != 16 && i != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5, types: [kotlin.reflect.jvm.internal.impl.descriptors.t, tv1.l0, tv1.o0] */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.o0] */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4, types: [kotlin.reflect.jvm.internal.impl.descriptors.p0] */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v15, types: [tv1.l0, tv1.n0] */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r4v21, types: [tv1.w] */
        /* JADX WARN: Type inference failed for: r4v26 */
        /* JADX WARN: Type inference failed for: r4v30 */
        /* JADX WARN: Type inference failed for: r4v31, types: [kotlin.reflect.jvm.internal.impl.descriptors.t] */
        /* JADX WARN: Type inference failed for: r4v32 */
        /* JADX WARN: Type inference failed for: r4v33, types: [kotlin.reflect.jvm.internal.impl.types.e0] */
        /* JADX WARN: Type inference failed for: r4v40 */
        /* JADX WARN: Type inference failed for: r4v41 */
        /* JADX WARN: Type inference failed for: r4v42 */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13, types: [kotlin.reflect.jvm.internal.impl.descriptors.t] */
        /* JADX WARN: Type inference failed for: r5v25 */
        /* JADX WARN: Type inference failed for: r5v26 */
        /* JADX WARN: Type inference failed for: r5v8, types: [tv1.w] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.i, kotlin.reflect.jvm.internal.impl.descriptors.n0, tv1.m0, tv1.z0] */
        @Nullable
        public final m0 b() {
            c cVar;
            p0 p0Var;
            ?? n0Var;
            ?? o0Var;
            TypeSubstitutor typeSubstitutor;
            kv1.a<kotlin.reflect.jvm.internal.impl.storage.j<kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> aVar;
            p0 p0Var2;
            p0 p0Var3;
            m0 m0Var = m0.this;
            m0Var.getClass();
            kotlin.reflect.jvm.internal.impl.descriptors.i iVar = this.a;
            Modality modality = this.b;
            kotlin.reflect.jvm.internal.impl.descriptors.q qVar = this.c;
            kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var2 = this.d;
            CallableMemberDescriptor.Kind kind = this.e;
            kotlin.reflect.jvm.internal.impl.descriptors.u0.a aVar2 = kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
            ?? F0 = m0Var.F0(iVar, modality, qVar, n0Var2, kind, this.i);
            List<kotlin.reflect.jvm.internal.impl.descriptors.z0> typeParameters = m0Var.getTypeParameters();
            ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
            TypeSubstitutor typeSubstitutorB = kotlin.reflect.jvm.internal.impl.types.s.b(typeParameters, this.f, F0, arrayList);
            Variance variance = Variance.OUT_VARIANCE;
            kotlin.reflect.jvm.internal.impl.types.e0 e0Var = this.j;
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ = typeSubstitutorB.j(e0Var, variance);
            p0 p0Var4 = null;
            if (e0VarJ != null) {
                Variance variance2 = Variance.IN_VARIANCE;
                kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ2 = typeSubstitutorB.j(e0Var, variance2);
                if (e0VarJ2 != null) {
                    F0.H0(e0VarJ2);
                }
                kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var = this.h;
                if (q0Var != null) {
                    c cVarB = q0Var.b(typeSubstitutorB);
                    cVar = cVarB != null ? cVarB : null;
                }
                p0 p0Var5 = m0Var.u;
                if (p0Var5 != null) {
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ3 = typeSubstitutorB.j(p0Var5.getType(), variance2);
                    p0Var = e0VarJ3 == null ? null : new p0(F0, new ow1.d(F0, e0VarJ3, p0Var5.getValue()), p0Var5.getAnnotations());
                } else {
                    p0Var = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var2 : m0Var.s) {
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ4 = typeSubstitutorB.j(q0Var2.getType(), Variance.IN_VARIANCE);
                    if (e0VarJ4 == null) {
                        p0Var2 = p0Var4;
                        p0Var3 = p0Var2;
                    } else {
                        p0Var3 = p0Var4;
                        p0Var2 = new p0(F0, new ow1.c(F0, e0VarJ4, ((ow1.f) q0Var2.getValue()).a(), q0Var2.getValue()), q0Var2.getAnnotations());
                    }
                    if (p0Var2 != null) {
                        arrayList2.add(p0Var2);
                    }
                    p0Var4 = p0Var3;
                }
                ?? r18 = p0Var4;
                F0.I0(e0VarJ, arrayList, cVar, p0Var, arrayList2);
                n0 n0Var3 = m0Var.w;
                if (n0Var3 == null) {
                    n0Var = r18;
                } else {
                    rv1.g annotations = n0Var3.getAnnotations();
                    Modality modality2 = this.b;
                    kotlin.reflect.jvm.internal.impl.descriptors.q visibility = m0Var.w.getVisibility();
                    if (this.e == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && kotlin.reflect.jvm.internal.impl.descriptors.p.e(visibility.d())) {
                        visibility = kotlin.reflect.jvm.internal.impl.descriptors.p.h;
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.q qVar2 = visibility;
                    n0 n0Var4 = m0Var.w;
                    boolean z = n0Var4.e;
                    CallableMemberDescriptor.Kind kind2 = this.e;
                    kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var5 = this.d;
                    n0Var = new n0(F0, annotations, modality2, qVar2, z, n0Var4.f, n0Var4.i, kind2, n0Var5 == null ? r18 : n0Var5.getGetter(), aVar2);
                }
                if (n0Var != 0) {
                    n0 n0Var6 = m0Var.w;
                    kotlin.reflect.jvm.internal.impl.types.e0 e0Var2 = n0Var6.m;
                    n0Var.l = n0Var6.j0() != null ? n0Var6.j0().b(typeSubstitutorB) : r18;
                    n0Var.F0(e0Var2 != null ? typeSubstitutorB.j(e0Var2, Variance.OUT_VARIANCE) : r18);
                }
                o0 o0Var2 = m0Var.x;
                if (o0Var2 == null) {
                    o0Var = r18;
                } else {
                    rv1.g annotations2 = o0Var2.getAnnotations();
                    Modality modality3 = this.b;
                    kotlin.reflect.jvm.internal.impl.descriptors.q visibility2 = m0Var.x.getVisibility();
                    if (this.e == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && kotlin.reflect.jvm.internal.impl.descriptors.p.e(visibility2.d())) {
                        visibility2 = kotlin.reflect.jvm.internal.impl.descriptors.p.h;
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.q qVar3 = visibility2;
                    o0 o0Var3 = m0Var.x;
                    boolean z2 = o0Var3.e;
                    boolean z3 = o0Var3.f;
                    boolean z4 = o0Var3.i;
                    CallableMemberDescriptor.Kind kind3 = this.e;
                    kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var7 = this.d;
                    o0Var = new o0(F0, annotations2, modality3, qVar3, z2, z3, z4, kind3, n0Var7 == null ? r18 : n0Var7.getSetter(), aVar2);
                }
                if (o0Var != 0) {
                    typeSubstitutor = typeSubstitutorB;
                    List listF0 = z.F0(o0Var, m0Var.x.e(), typeSubstitutor, false, false, null);
                    if (listF0 == null) {
                        listF0 = Collections.singletonList(o0.E0(o0Var, DescriptorUtilsKt.e(this.a).n(), m0Var.x.e().get(0).getAnnotations()));
                    }
                    if (listF0.size() != 1) {
                        throw new IllegalStateException();
                    }
                    o0 o0Var4 = m0Var.x;
                    if (o0Var4 == null) {
                        m0.Z(31);
                        throw r18;
                    }
                    o0Var.l = o0Var4.j0() != null ? o0Var4.j0().b(typeSubstitutor) : r18;
                    f1 f1Var = (f1) listF0.get(0);
                    if (f1Var == null) {
                        o0.Z(6);
                        throw r18;
                    }
                    o0Var.m = f1Var;
                } else {
                    typeSubstitutor = typeSubstitutorB;
                }
                w wVar = m0Var.y;
                ?? wVar2 = wVar == null ? r18 : new w(wVar.getAnnotations(), F0);
                w wVar3 = m0Var.z;
                F0.G0(n0Var, o0Var, wVar2, wVar3 == null ? r18 : new w(wVar3.getAnnotations(), F0));
                if (this.g) {
                    xw1.g gVar = new xw1.g();
                    Iterator<? extends kotlin.reflect.jvm.internal.impl.descriptors.n0> it = m0Var.k().iterator();
                    while (it.hasNext()) {
                        gVar.add(it.next().b(typeSubstitutor));
                    }
                    F0.k = gVar;
                }
                if (m0Var.isConst() && (aVar = m0Var.h) != null) {
                    F0.z0(m0Var.g, aVar);
                }
                return F0;
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, @NotNull rv1.g gVar, @NotNull Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar, boolean z, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(iVar, gVar, fVar, z, u0Var);
        if (iVar == null) {
            Z(0);
            throw null;
        }
        if (gVar == null) {
            Z(1);
            throw null;
        }
        if (modality == null) {
            Z(2);
            throw null;
        }
        if (qVar == null) {
            Z(3);
            throw null;
        }
        if (fVar == null) {
            Z(4);
            throw null;
        }
        if (kind == null) {
            Z(5);
            throw null;
        }
        if (u0Var == null) {
            Z(6);
            throw null;
        }
        this.k = null;
        this.s = Collections.EMPTY_LIST;
        this.i = modality;
        this.j = qVar;
        this.l = n0Var == null ? this : n0Var;
        this.m = kind;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = z5;
        this.r = z6;
    }

    @NotNull
    public static m0 E0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.p.h hVar, boolean z, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        if (dVar == null) {
            Z(7);
            throw null;
        }
        if (modality == null) {
            Z(9);
            throw null;
        }
        if (hVar == null) {
            Z(10);
            throw null;
        }
        if (fVar == null) {
            Z(11);
            throw null;
        }
        if (kind == null) {
            Z(12);
            throw null;
        }
        if (u0Var != null) {
            return new m0(dVar, null, c0153a, modality, hVar, z, fVar, kind, u0Var, false, false, false, false, false);
        }
        Z(13);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case FileLoader.LOCAL_RES /* 36 */:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i == 38) {
            objArr[1] = "getOriginal";
        } else if (i == 39) {
            objArr[1] = "getKind";
        } else if (i == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 42) {
            switch (i) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
            case 34:
            case 35:
            case FileLoader.LOCAL_RES /* 36 */:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public final m0 k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, kotlin.reflect.jvm.internal.impl.descriptors.n nVar, CallableMemberDescriptor.Kind kind) {
        a aVar = new a();
        if (dVar == null) {
            a.a(0);
            throw null;
        }
        aVar.a = dVar;
        aVar.d = null;
        aVar.b = modality;
        if (nVar == null) {
            a.a(8);
            throw null;
        }
        aVar.c = nVar;
        if (kind == null) {
            a.a(10);
            throw null;
        }
        aVar.e = kind;
        aVar.g = false;
        m0 m0VarB = aVar.b();
        if (m0VarB != null) {
            return m0VarB;
        }
        Z(42);
        throw null;
    }

    @NotNull
    public m0 F0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, @NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.u0.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
        if (iVar == null) {
            Z(32);
            throw null;
        }
        if (modality == null) {
            Z(33);
            throw null;
        }
        if (qVar == null) {
            Z(34);
            throw null;
        }
        if (kind == null) {
            Z(35);
            throw null;
        }
        if (fVar == null) {
            Z(36);
            throw null;
        }
        rv1.g annotations = getAnnotations();
        boolean zIsConst = isConst();
        boolean zIsExternal = isExternal();
        return new m0(iVar, n0Var, annotations, modality, qVar, this.f, fVar, kind, aVar, this.n, zIsConst, this.p, zIsExternal, this.r);
    }

    @Override // tv1.y0, kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 G() {
        return this.t;
    }

    public final void G0(@Nullable n0 n0Var, @Nullable o0 o0Var, @Nullable w wVar, @Nullable w wVar2) {
        this.w = n0Var;
        this.x = o0Var;
        this.y = wVar;
        this.z = wVar2;
    }

    public final void I0(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @NotNull List list, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var, @Nullable p0 p0Var, @NotNull List list2) {
        if (e0Var == null) {
            Z(17);
            throw null;
        }
        if (list == null) {
            Z(18);
            throw null;
        }
        if (list2 == null) {
            Z(19);
            throw null;
        }
        this.e = e0Var;
        this.v = new ArrayList(list);
        this.u = p0Var;
        this.t = q0Var;
        this.s = list2;
    }

    @Override // tv1.y0, kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 J() {
        return this.u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final w K() {
        return this.z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return this.p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final n0 getGetter() {
        return this.w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor.Kind getKind() {
        CallableMemberDescriptor.Kind kind = this.m;
        if (kind != null) {
            return kind;
        }
        Z(39);
        throw null;
    }

    @Override // tv1.y0, kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e0 getReturnType() {
        kotlin.reflect.jvm.internal.impl.types.e0 type = getType();
        if (type != null) {
            return type;
        }
        Z(23);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.p0 getSetter() {
        return this.x;
    }

    @Override // tv1.y0, kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> getTypeParameters() {
        ArrayList arrayList = this.v;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.q qVar = this.j;
        if (qVar != null) {
            return qVar;
        }
        Z(25);
        throw null;
    }

    public boolean isConst() {
        return this.o;
    }

    public boolean isExternal() {
        return this.q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.n0> k() {
        Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.n0> collection = this.k;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        Z(41);
        throw null;
    }

    @Nullable
    public <V> V m0(kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<V> interfaceC0093a) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    @NotNull
    public final Modality p() {
        Modality modality = this.i;
        if (modality != null) {
            return modality;
        }
        Z(24);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final w p0() {
        return this.y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.q0> q0() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.q0> list = this.s;
        if (list != null) {
            return list;
        }
        Z(22);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g1
    public final boolean r0() {
        return this.n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @NotNull
    public final ArrayList s() {
        ArrayList arrayList = new ArrayList(2);
        n0 n0Var = this.w;
        if (n0Var != null) {
            arrayList.add(n0Var);
        }
        o0 o0Var = this.x;
        if (o0Var != null) {
            arrayList.add(o0Var);
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.i(this, d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void v0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection != 0) {
            this.k = collection;
        } else {
            Z(40);
            throw null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    public final boolean x() {
        return this.r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    public final kotlin.reflect.jvm.internal.impl.descriptors.n0 b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            Z(27);
            throw null;
        }
        if (typeSubstitutor.a.e()) {
            return this;
        }
        a aVar = new a();
        l1 l1VarG = typeSubstitutor.g();
        if (l1VarG == null) {
            a.a(15);
            throw null;
        }
        aVar.f = l1VarG;
        aVar.d = z0();
        return aVar.b();
    }

    @Override // tv1.p
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.n0 z0() {
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var = this.l;
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0VarZ0 = n0Var == this ? this : n0Var.z0();
        if (n0VarZ0 != null) {
            return n0VarZ0;
        }
        Z(38);
        throw null;
    }

    public void H0(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
    }
}
