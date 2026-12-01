package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.loader.file.FileLoader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class z extends p implements kotlin.reflect.jvm.internal.impl.descriptors.t {
    public final kotlin.reflect.jvm.internal.impl.descriptors.t A;
    public final CallableMemberDescriptor.Kind B;

    @Nullable
    public kotlin.reflect.jvm.internal.impl.descriptors.t C;
    public Map<kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<?>, Object> D;
    public List<kotlin.reflect.jvm.internal.impl.descriptors.z0> e;
    public List<f1> f;
    public kotlin.reflect.jvm.internal.impl.types.e0 g;
    public List<kotlin.reflect.jvm.internal.impl.descriptors.q0> h;
    public p0 i;
    public kotlin.reflect.jvm.internal.impl.descriptors.q0 j;
    public Modality k;
    public kotlin.reflect.jvm.internal.impl.descriptors.q l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> y;
    public volatile x z;

    public class a implements kotlin.reflect.jvm.internal.impl.descriptors.t.a<kotlin.reflect.jvm.internal.impl.descriptors.t> {

        @NotNull
        public l1 a;

        @NotNull
        public kotlin.reflect.jvm.internal.impl.descriptors.i b;

        @NotNull
        public Modality c;

        @NotNull
        public kotlin.reflect.jvm.internal.impl.descriptors.q d;

        @Nullable
        public kotlin.reflect.jvm.internal.impl.descriptors.t e;

        @NotNull
        public CallableMemberDescriptor.Kind f;

        @NotNull
        public List<f1> g;

        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.q0> h;

        @Nullable
        public p0 i;

        @Nullable
        public kotlin.reflect.jvm.internal.impl.descriptors.q0 j;

        @NotNull
        public kotlin.reflect.jvm.internal.impl.types.e0 k;

        @Nullable
        public kotlin.reflect.jvm.internal.impl.name.f l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q;
        public EmptyList r;
        public rv1.g s;
        public boolean t;
        public final LinkedHashMap u;
        public Boolean v;
        public boolean w;
        public final /* synthetic */ z x;

        public a(@NotNull z zVar, @NotNull l1 l1Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull List list, @Nullable List list2, @NotNull p0 p0Var, kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
            if (l1Var == null) {
                s(0);
                throw null;
            }
            if (iVar == null) {
                s(1);
                throw null;
            }
            if (modality == null) {
                s(2);
                throw null;
            }
            if (qVar == null) {
                s(3);
                throw null;
            }
            if (kind == null) {
                s(4);
                throw null;
            }
            if (list == null) {
                s(5);
                throw null;
            }
            if (list2 == null) {
                s(6);
                throw null;
            }
            if (e0Var == null) {
                s(7);
                throw null;
            }
            this.x = zVar;
            this.e = null;
            this.j = zVar.j;
            this.m = true;
            this.n = false;
            this.o = false;
            this.p = false;
            this.q = zVar.t;
            this.r = null;
            this.s = null;
            this.t = zVar.u;
            this.u = new LinkedHashMap();
            this.v = null;
            this.w = false;
            this.a = l1Var;
            this.b = iVar;
            this.c = modality;
            this.d = qVar;
            this.f = kind;
            this.g = list;
            this.h = list2;
            this.i = p0Var;
            this.k = e0Var;
            this.l = null;
        }

        public static /* synthetic */ void s(int i) {
            String str;
            int i2;
            switch (i) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case FileLoader.LOCAL_FILE /* 33 */:
                case 34:
                case FileLoader.LOCAL_RES /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case FileLoader.LOCAL_FILE /* 33 */:
                case 34:
                case FileLoader.LOCAL_RES /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    i2 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                case 39:
                default:
                    i2 = 3;
                    break;
            }
            Object[] objArr = new Object[i2];
            switch (i) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case FileLoader.LOCAL_FILE /* 33 */:
                case 34:
                case FileLoader.LOCAL_RES /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = OfficialTabModelKey.NAME;
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case FileLoader.LOCAL_FILE /* 33 */:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case FileLoader.LOCAL_RES /* 36 */:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case FileLoader.LOCAL_FILE /* 33 */:
                case 34:
                case FileLoader.LOCAL_RES /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case FileLoader.LOCAL_FILE /* 33 */:
                case 34:
                case FileLoader.LOCAL_RES /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a a(@NotNull EmptyList emptyList) {
            if (emptyList != null) {
                this.r = emptyList;
                return this;
            }
            s(21);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a b(@NotNull List list) {
            if (list != null) {
                this.g = list;
                return this;
            }
            s(19);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @Nullable
        public final kotlin.reflect.jvm.internal.impl.descriptors.t build() {
            return this.x.E0(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a c(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var) {
            this.j = q0Var;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a d() {
            this.t = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a e() {
            this.m = false;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a f(@NotNull l1 l1Var) {
            if (l1Var != null) {
                this.a = l1Var;
                return this;
            }
            s(37);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a g(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar) {
            if (qVar != null) {
                this.d = qVar;
                return this;
            }
            s(12);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a h() {
            this.q = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a i(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
            if (dVar != null) {
                this.b = dVar;
                return this;
            }
            s(8);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a j(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
            if (fVar != null) {
                this.l = fVar;
                return this;
            }
            s(17);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a k(@NotNull rv1.g gVar) {
            if (gVar != null) {
                this.s = gVar;
                return this;
            }
            s(35);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a l(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.c cVar) {
            this.e = cVar;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a m(@NotNull Modality modality) {
            if (modality != null) {
                this.c = modality;
                return this;
            }
            s(10);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a n() {
            this.o = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a o(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
            if (e0Var != null) {
                this.k = e0Var;
                return this;
            }
            s(23);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a p() {
            this.u.put(JavaMethodDescriptor.H, Boolean.TRUE);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a q(@NotNull CallableMemberDescriptor.Kind kind) {
            if (kind != null) {
                this.f = kind;
                return this;
            }
            s(14);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.t.a r() {
            this.n = true;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar) {
        super(iVar, gVar, fVar, u0Var);
        if (iVar == null) {
            Z(0);
            throw null;
        }
        if (gVar == null) {
            Z(1);
            throw null;
        }
        if (fVar == null) {
            Z(2);
            throw null;
        }
        if (kind == null) {
            Z(3);
            throw null;
        }
        if (u0Var == null) {
            Z(4);
            throw null;
        }
        this.l = kotlin.reflect.jvm.internal.impl.descriptors.p.i;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = false;
        this.y = null;
        this.z = null;
        this.C = null;
        this.D = null;
        this.A = tVar == null ? this : tVar;
        this.B = kind;
    }

    @Nullable
    public static ArrayList F0(kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull List list, @NotNull TypeSubstitutor typeSubstitutor, boolean z, boolean z2, @Nullable boolean[] zArr) {
        kotlin.reflect.jvm.internal.impl.descriptors.m aVar;
        if (list == null) {
            Z(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f1 f1Var = (f1) it.next();
            kotlin.reflect.jvm.internal.impl.types.e0 type = f1Var.getType();
            Variance variance = Variance.IN_VARIANCE;
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ = typeSubstitutor.j(type, variance);
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarN0 = f1Var.n0();
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ2 = e0VarN0 == null ? null : typeSubstitutor.j(e0VarN0, variance);
            if (e0VarJ == null) {
                return null;
            }
            if ((e0VarJ != f1Var.getType() || e0VarN0 != e0VarJ2) && zArr != null) {
                zArr[0] = true;
            }
            y yVar = f1Var instanceof x0.a ? new y((List) ((x0.a) f1Var).l.getValue()) : null;
            f1 f1Var2 = z ? null : f1Var;
            int index = f1Var.getIndex();
            rv1.g annotations = f1Var.getAnnotations();
            kotlin.reflect.jvm.internal.impl.name.f name = f1Var.getName();
            boolean zT0 = f1Var.t0();
            boolean zI0 = f1Var.i0();
            boolean zG0 = f1Var.g0();
            kotlin.reflect.jvm.internal.impl.descriptors.u0 source = z2 ? f1Var.f() : kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
            kotlin.jvm.internal.i.f(annotations, "annotations");
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(source, "source");
            if (yVar == null) {
                aVar = new x0(tVar, f1Var2, index, annotations, name, e0VarJ, zT0, zI0, zG0, e0VarJ2, source);
            } else {
                aVar = new x0.a(tVar, f1Var2, index, annotations, name, e0VarJ, zT0, zI0, zG0, e0VarJ2, source, yVar);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i2 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    public abstract z D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar);

    /* JADX WARN: Code duplicated, block: B:100:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:103:0x0201  */
    /* JADX WARN: Code duplicated, block: B:111:0x0222  */
    /* JADX WARN: Code duplicated, block: B:113:0x0226  */
    /* JADX WARN: Code duplicated, block: B:115:0x0229  */
    /* JADX WARN: Code duplicated, block: B:117:0x0231  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x0139  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c  */
    /* JADX WARN: Code duplicated, block: B:84:0x019d  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f2  */
    @Nullable
    public z E0(@NotNull a aVar) {
        p0 p0Var;
        p0 p0Var2;
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var;
        c cVar;
        ArrayList arrayListF0;
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ;
        boolean z;
        boolean z2;
        Boolean bool;
        boolean zBooleanValue;
        LinkedHashMap linkedHashMap;
        Map<kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<?>, Object> map;
        kotlin.reflect.jvm.internal.impl.descriptors.t tVar;
        x xVar;
        c cVarB;
        boolean z3;
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ2;
        boolean z4;
        if (aVar == null) {
            Z(25);
            throw null;
        }
        boolean[] zArr = new boolean[1];
        rv1.g gVarA = aVar.s != null ? rv1.i.a(getAnnotations(), aVar.s) : getAnnotations();
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar = aVar.b;
        kotlin.reflect.jvm.internal.impl.descriptors.t tVar2 = aVar.e;
        CallableMemberDescriptor.Kind kind = aVar.f;
        kotlin.reflect.jvm.internal.impl.name.f fVar = aVar.l;
        kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF = aVar.o ? (tVar2 != null ? tVar2 : z0()).f() : kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
        if (u0VarF == null) {
            Z(27);
            throw null;
        }
        z zVarD0 = D0(kind, iVar, tVar2, u0VarF, fVar, gVarA);
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> typeParameters = aVar.r;
        if (typeParameters == null) {
            typeParameters = getTypeParameters();
        }
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorC = kotlin.reflect.jvm.internal.impl.types.s.c(typeParameters, aVar.a, zVarD0, arrayList, zArr);
        if (typeSubstitutorC != null) {
            ArrayList arrayList2 = new ArrayList();
            if (aVar.h.isEmpty()) {
                p0Var = aVar.i;
                if (p0Var != null) {
                    e0VarJ2 = typeSubstitutorC.j(p0Var.getType(), Variance.IN_VARIANCE);
                    if (e0VarJ2 != null) {
                        p0 p0Var3 = new p0(zVarD0, new ow1.d(zVarD0, e0VarJ2, aVar.i.getValue()), aVar.i.getAnnotations());
                        boolean z5 = zArr[0];
                        if (e0VarJ2 != aVar.i.getType()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zArr[0] = z4 | z5;
                        p0Var2 = p0Var3;
                    }
                } else {
                    p0Var2 = null;
                }
                q0Var = aVar.j;
                if (q0Var != null) {
                    cVarB = q0Var.b(typeSubstitutorC);
                    if (cVarB != null) {
                        boolean z6 = zArr[0];
                        if (cVarB != aVar.j) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zArr[0] = z6 | z3;
                        cVar = cVarB;
                    }
                } else {
                    cVar = null;
                }
                arrayListF0 = F0(zVarD0, aVar.g, typeSubstitutorC, aVar.p, aVar.o, zArr);
                if (arrayListF0 != null) {
                    boolean z7 = zArr[0];
                    if (e0VarJ != aVar.k) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z7 | z;
                    zArr[0] = z2;
                    if (z2) {
                    }
                    zVarD0.G0(p0Var2, cVar, arrayList2, arrayList, arrayListF0, e0VarJ, aVar.c, aVar.d);
                    zVarD0.m = this.m;
                    zVarD0.n = this.n;
                    zVarD0.o = this.o;
                    zVarD0.p = this.p;
                    zVarD0.q = this.q;
                    zVarD0.v = this.v;
                    zVarD0.r = this.r;
                    zVarD0.s = this.s;
                    zVarD0.J0(this.w);
                    zVarD0.t = aVar.q;
                    zVarD0.u = aVar.t;
                    bool = aVar.v;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = this.x;
                    }
                    zVarD0.K0(zBooleanValue);
                    if (aVar.u.isEmpty()) {
                        linkedHashMap = aVar.u;
                        map = this.D;
                        if (map != null) {
                            for (Map.Entry<kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<?>, Object> entry : map.entrySet()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            zVarD0.D = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            zVarD0.D = linkedHashMap;
                        }
                    } else {
                        linkedHashMap = aVar.u;
                        map = this.D;
                        if (map != null) {
                            while (r3.hasNext()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            zVarD0.D = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            zVarD0.D = linkedHashMap;
                        }
                    }
                    if (aVar.n) {
                        tVar = this.C;
                        if (tVar == null) {
                            tVar = this;
                        }
                        zVarD0.C = tVar.b(typeSubstitutorC);
                    } else {
                        tVar = this.C;
                        if (tVar == null) {
                            tVar = this;
                        }
                        zVarD0.C = tVar.b(typeSubstitutorC);
                    }
                    if (aVar.m) {
                        if (aVar.a.e()) {
                            xVar = this.z;
                            if (xVar != null) {
                                zVarD0.z = xVar;
                                return zVarD0;
                            }
                            zVarD0.v0(k());
                            return zVarD0;
                        }
                        zVarD0.z = new x(this, typeSubstitutorC);
                    }
                    return zVarD0;
                }
            } else {
                int i = 0;
                for (kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var2 : aVar.h) {
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ3 = typeSubstitutorC.j(q0Var2.getType(), Variance.IN_VARIANCE);
                    if (e0VarJ3 != null) {
                        int i2 = i + 1;
                        arrayList2.add(iw1.g.b(zVarD0, e0VarJ3, ((ow1.f) q0Var2.getValue()).a(), q0Var2.getAnnotations(), i));
                        zArr[0] = zArr[0] | (e0VarJ3 != q0Var2.getType());
                        i = i2;
                    }
                }
                p0Var = aVar.i;
                if (p0Var != null) {
                    e0VarJ2 = typeSubstitutorC.j(p0Var.getType(), Variance.IN_VARIANCE);
                    if (e0VarJ2 != null) {
                        p0 p0Var4 = new p0(zVarD0, new ow1.d(zVarD0, e0VarJ2, aVar.i.getValue()), aVar.i.getAnnotations());
                        boolean z8 = zArr[0];
                        if (e0VarJ2 != aVar.i.getType()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zArr[0] = z4 | z8;
                        p0Var2 = p0Var4;
                    }
                } else {
                    p0Var2 = null;
                }
                q0Var = aVar.j;
                if (q0Var != null) {
                    cVarB = q0Var.b(typeSubstitutorC);
                    if (cVarB != null) {
                        boolean z9 = zArr[0];
                        if (cVarB != aVar.j) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zArr[0] = z9 | z3;
                        cVar = cVarB;
                    }
                } else {
                    cVar = null;
                }
                arrayListF0 = F0(zVarD0, aVar.g, typeSubstitutorC, aVar.p, aVar.o, zArr);
                if (arrayListF0 != null && (e0VarJ = typeSubstitutorC.j(aVar.k, Variance.OUT_VARIANCE)) != null) {
                    boolean z10 = zArr[0];
                    if (e0VarJ != aVar.k) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z10 | z;
                    zArr[0] = z2;
                    if (z2 && aVar.w) {
                        return this;
                    }
                    zVarD0.G0(p0Var2, cVar, arrayList2, arrayList, arrayListF0, e0VarJ, aVar.c, aVar.d);
                    zVarD0.m = this.m;
                    zVarD0.n = this.n;
                    zVarD0.o = this.o;
                    zVarD0.p = this.p;
                    zVarD0.q = this.q;
                    zVarD0.v = this.v;
                    zVarD0.r = this.r;
                    zVarD0.s = this.s;
                    zVarD0.J0(this.w);
                    zVarD0.t = aVar.q;
                    zVarD0.u = aVar.t;
                    bool = aVar.v;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = this.x;
                    }
                    zVarD0.K0(zBooleanValue);
                    if (aVar.u.isEmpty() || this.D != null) {
                        linkedHashMap = aVar.u;
                        map = this.D;
                        if (map != null) {
                            while (r3.hasNext()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            zVarD0.D = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            zVarD0.D = linkedHashMap;
                        }
                    }
                    if (aVar.n || this.C != null) {
                        tVar = this.C;
                        if (tVar == null) {
                            tVar = this;
                        }
                        zVarD0.C = tVar.b(typeSubstitutorC);
                    }
                    if (aVar.m && !z0().k().isEmpty()) {
                        if (aVar.a.e()) {
                            xVar = this.z;
                            if (xVar != null) {
                                zVarD0.z = xVar;
                                return zVarD0;
                            }
                            zVarD0.v0(k());
                            return zVarD0;
                        }
                        zVarD0.z = new x(this, typeSubstitutorC);
                    }
                    return zVarD0;
                }
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 G() {
        return this.j;
    }

    @NotNull
    public void G0(@Nullable p0 p0Var, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @Nullable Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar) {
        if (list == null) {
            Z(5);
            throw null;
        }
        if (list2 == null) {
            Z(6);
            throw null;
        }
        if (list3 == null) {
            Z(7);
            throw null;
        }
        if (qVar == null) {
            Z(8);
            throw null;
        }
        this.e = kotlin.collections.y.i0(list2);
        this.f = kotlin.collections.y.i0(list3);
        this.g = e0Var;
        this.k = modality;
        this.l = qVar;
        this.i = p0Var;
        this.j = q0Var;
        this.h = list;
        for (int i = 0; i < list2.size(); i++) {
            kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var = (kotlin.reflect.jvm.internal.impl.descriptors.z0) list2.get(i);
            if (z0Var.getIndex() != i) {
                throw new IllegalStateException(z0Var + " index is " + z0Var.getIndex() + " but position is " + i);
            }
        }
        for (int i2 = 0; i2 < list3.size(); i2++) {
            f1 f1Var = (f1) list3.get(i2);
            if (f1Var.getIndex() != i2) {
                throw new IllegalStateException(f1Var + "index is " + f1Var.getIndex() + " but position is " + i2);
            }
        }
    }

    @NotNull
    public final a H0(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return new a(this, typeSubstitutor.g(), d(), p(), getVisibility(), getKind(), e(), q0(), this.i, getReturnType());
        }
        Z(24);
        throw null;
    }

    public final <V> void I0(kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<V> interfaceC0093a, Object obj) {
        if (this.D == null) {
            this.D = new LinkedHashMap();
        }
        this.D.put(interfaceC0093a, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 J() {
        return this.i;
    }

    public void J0(boolean z) {
        this.w = z;
    }

    public void K0(boolean z) {
        this.x = z;
    }

    public final void L0(@NotNull kotlin.reflect.jvm.internal.impl.types.n0 n0Var) {
        if (n0Var != null) {
            this.g = n0Var;
        } else {
            Z(11);
            throw null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        return this.s;
    }

    public boolean Y() {
        return this.x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return this.r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f1> e() {
        List<f1> list = this.f;
        if (list != null) {
            return list;
        }
        Z(19);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor.Kind getKind() {
        CallableMemberDescriptor.Kind kind = this.B;
        if (kind != null) {
            return kind;
        }
        Z(21);
        throw null;
    }

    public kotlin.reflect.jvm.internal.impl.types.e0 getReturnType() {
        return this.g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> getTypeParameters() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = this.e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.q qVar = this.l;
        if (qVar != null) {
            return qVar;
        }
        Z(16);
        throw null;
    }

    public boolean isExternal() {
        return this.o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean isInfix() {
        if (this.n) {
            return true;
        }
        Iterator<? extends CallableMemberDescriptor> it = z0().k().iterator();
        while (it.hasNext()) {
            if (((kotlin.reflect.jvm.internal.impl.descriptors.t) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean isOperator() {
        if (this.m) {
            return true;
        }
        Iterator<? extends CallableMemberDescriptor> it = z0().k().iterator();
        while (it.hasNext()) {
            if (((kotlin.reflect.jvm.internal.impl.descriptors.t) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.t
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.t j0() {
        return this.C;
    }

    @NotNull
    public Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> k() {
        x xVar = this.z;
        if (xVar != null) {
            this.y = xVar.invoke();
            this.z = null;
        }
        Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> collection = this.y;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        Z(14);
        throw null;
    }

    public <V> V m0(kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<V> interfaceC0093a) {
        Map<kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<?>, Object> map = this.D;
        if (map == null) {
            return null;
        }
        return (V) map.get(interfaceC0093a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    @NotNull
    public final Modality p() {
        Modality modality = this.k;
        if (modality != null) {
            return modality;
        }
        Z(15);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.q0> q0() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.q0> list = this.h;
        if (list != null) {
            return list;
        }
        Z(13);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean u0() {
        return this.t;
    }

    public <R, D> R v(kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return kVar.k(this, d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void v0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            Z(17);
            throw null;
        }
        this.y = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((kotlin.reflect.jvm.internal.impl.descriptors.t) it.next()).x0()) {
                this.u = true;
                return;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean x0() {
        return this.u;
    }

    public boolean y() {
        return this.q;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> y0() {
        return H0(TypeSubstitutor.b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public kotlin.reflect.jvm.internal.impl.descriptors.t k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, kotlin.reflect.jvm.internal.impl.descriptors.n nVar, CallableMemberDescriptor.Kind kind) {
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarBuild = y0().i(dVar).m(modality).g(nVar).q(kind).e().build();
        if (tVarBuild != null) {
            return tVarBuild;
        }
        Z(26);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.t, kotlin.reflect.jvm.internal.impl.descriptors.w0
    public kotlin.reflect.jvm.internal.impl.descriptors.t b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            Z(22);
            throw null;
        }
        if (typeSubstitutor.a.e()) {
            return this;
        }
        a aVarH0 = H0(typeSubstitutor);
        aVarH0.e = z0();
        aVarH0.o = true;
        aVarH0.w = true;
        return aVarH0.x.E0(aVarH0);
    }

    @Override // tv1.p
    @NotNull
    /* JADX INFO: renamed from: a */
    public kotlin.reflect.jvm.internal.impl.descriptors.t z0() {
        kotlin.reflect.jvm.internal.impl.descriptors.t tVar = this.A;
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarZ0 = tVar == this ? this : tVar.z0();
        if (tVarZ0 != null) {
            return tVarZ0;
        }
        Z(20);
        throw null;
    }
}
