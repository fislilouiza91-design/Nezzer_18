package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.a;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.k0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractBinaryClassAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,338:1\n1563#2:339\n1634#2,3:340\n1563#2:343\n1634#2,3:344\n*S KotlinDebug\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n*L\n197#1:339\n197#1:340,3\n201#1:343\n201#1:344,3\n*E\n"})
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends a<? extends A>> implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.g<A> {

    @NotNull
    public final vv1.g a;

    public enum PropertyRelatedElement {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    }

    public static abstract class a<A> {
    }

    @SourceDebugExtension({"SMAP\nAbstractBinaryClassAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
    public static final class b {
        /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:56:0x00da  */
        /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
        @Nullable
        public static v a(@NotNull k0 container, boolean z, boolean z2, @Nullable Boolean bool, boolean z3, @NotNull vv1.g gVar, @NotNull gw1.c metadataVersion) {
            q qVar;
            v vVar;
            k0.a aVar;
            kotlin.jvm.internal.i.f(container, "container");
            kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
            u0 u0Var = container.c;
            if (z) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof k0.a) {
                    k0.a aVar2 = (k0.a) container;
                    if (aVar2.g == ProtoBuf$Class.Kind.INTERFACE) {
                        return u.a(gVar, aVar2.f.d(kotlin.reflect.jvm.internal.impl.name.f.i("DefaultImpls")), metadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof k0.b)) {
                    q qVar2 = u0Var instanceof q ? (q) u0Var : null;
                    lw1.d dVar = qVar2 != null ? qVar2.c : null;
                    if (dVar != null) {
                        String strD = dVar.d();
                        kotlin.jvm.internal.i.e(strD, "getInternalName(...)");
                        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(kotlin.text.t.q(strD, '/', '.'));
                        return u.a(gVar, new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), cVar.a.f()), metadataVersion);
                    }
                }
            }
            if (z2 && (container instanceof k0.a)) {
                k0.a aVar3 = (k0.a) container;
                if (aVar3.g == ProtoBuf$Class.Kind.COMPANION_OBJECT && (aVar = aVar3.e) != null) {
                    ProtoBuf$Class.Kind kind = ProtoBuf$Class.Kind.CLASS;
                    ProtoBuf$Class.Kind kind2 = aVar.g;
                    if (kind2 == kind || kind2 == ProtoBuf$Class.Kind.ENUM_CLASS || (z3 && (kind2 == ProtoBuf$Class.Kind.INTERFACE || kind2 == ProtoBuf$Class.Kind.ANNOTATION_CLASS))) {
                        u0 u0Var2 = aVar.c;
                        x xVar = u0Var2 instanceof x ? (x) u0Var2 : null;
                        if (xVar != null) {
                            return xVar.b;
                        }
                    } else if (container instanceof k0.b) {
                        kotlin.jvm.internal.i.d(u0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                        qVar = (q) u0Var;
                        vVar = qVar.d;
                        if (vVar == null) {
                            return u.a(gVar, qVar.b(), metadataVersion);
                        }
                        return vVar;
                    }
                } else if (container instanceof k0.b) {
                    kotlin.jvm.internal.i.d(u0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                    qVar = (q) u0Var;
                    vVar = qVar.d;
                    if (vVar == null) {
                        return u.a(gVar, qVar.b(), metadataVersion);
                    }
                    return vVar;
                }
            } else if ((container instanceof k0.b) && (u0Var instanceof q)) {
                kotlin.jvm.internal.i.d(u0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                qVar = (q) u0Var;
                vVar = qVar.d;
                if (vVar == null) {
                    return u.a(gVar, qVar.b(), metadataVersion);
                }
                return vVar;
            }
            return null;
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public AbstractBinaryClassAnnotationLoader(@NotNull vv1.g gVar) {
        this.a = gVar;
    }

    public static /* synthetic */ List m(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, k0 k0Var, y yVar, Boolean bool, boolean z, int i) {
        boolean z2 = (i & 4) == 0;
        if ((i & 16) != 0) {
            bool = null;
        }
        return abstractBinaryClassAnnotationLoader.l(k0Var, yVar, z2, false, bool, (i & 32) != 0 ? false : z);
    }

    @Nullable
    public static y n(@NotNull GeneratedMessageLite.ExtendableMessage proto, @NotNull gw1.d nameResolver, @NotNull gw1.h hVar, @NotNull AnnotatedCallableKind kind, boolean z) {
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(kind, "kind");
        if (proto instanceof ProtoBuf$Constructor) {
            kotlin.reflect.jvm.internal.impl.protobuf.e eVar = hw1.g.a;
            hw1.d.b bVarA = hw1.g.a((ProtoBuf$Constructor) proto, nameResolver, hVar);
            if (bVarA == null) {
                return null;
            }
            return y.a.a(bVarA);
        }
        if (proto instanceof ProtoBuf$Function) {
            kotlin.reflect.jvm.internal.impl.protobuf.e eVar2 = hw1.g.a;
            hw1.d.b bVarC = hw1.g.c((ProtoBuf$Function) proto, nameResolver, hVar);
            if (bVarC == null) {
                return null;
            }
            return y.a.a(bVarC);
        }
        if (!(proto instanceof ProtoBuf$Property)) {
            return null;
        }
        GeneratedMessageLite.e<ProtoBuf$Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.d;
        kotlin.jvm.internal.i.e(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) gw1.f.a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        int i = c.a[kind.ordinal()];
        if (i == 1) {
            if (!jvmPropertySignature.hasGetter()) {
                return null;
            }
            JvmProtoBuf.JvmMethodSignature getter = jvmPropertySignature.getGetter();
            kotlin.jvm.internal.i.e(getter, "getGetter(...)");
            return new y(nameResolver.getString(getter.getName()).concat(nameResolver.getString(getter.getDesc())));
        }
        if (i != 2) {
            if (i != 3) {
                return null;
            }
            return g.a((ProtoBuf$Property) proto, nameResolver, hVar, true, true, z);
        }
        if (!jvmPropertySignature.hasSetter()) {
            return null;
        }
        JvmProtoBuf.JvmMethodSignature setter = jvmPropertySignature.getSetter();
        kotlin.jvm.internal.i.e(setter, "getSetter(...)");
        return new y(nameResolver.getString(setter.getName()).concat(nameResolver.getString(setter.getDesc())));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final ArrayList a(@NotNull k0.a container) {
        kotlin.jvm.internal.i.f(container, "container");
        u0 u0Var = container.c;
        x xVar = u0Var instanceof x ? (x) u0Var : null;
        v vVar = xVar != null ? xVar.b : null;
        if (vVar != null) {
            ArrayList arrayList = new ArrayList(1);
            vVar.b(new f(this, arrayList));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.f.a()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final List<A> b(@NotNull k0 container, @NotNull ProtoBuf$EnumEntry protoBuf$EnumEntry) {
        kotlin.jvm.internal.i.f(container, "container");
        String string = container.a.getString(protoBuf$EnumEntry.getName());
        String desc = hw1.b.b(((k0.a) container).f.b());
        kotlin.jvm.internal.i.f(desc, "desc");
        return m(this, container, new y(ah1.e.a('#', string, desc)), null, false, 60);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final List c(@NotNull k0 k0Var, @NotNull GeneratedMessageLite.ExtendableMessage callableProto, @NotNull AnnotatedCallableKind kind, int i, @NotNull ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        kotlin.jvm.internal.i.f(callableProto, "callableProto");
        kotlin.jvm.internal.i.f(kind, "kind");
        int i2 = 0;
        y yVarN = n(callableProto, k0Var.a, k0Var.b, kind, false);
        if (yVarN == null) {
            return EmptyList.INSTANCE;
        }
        if (callableProto instanceof ProtoBuf$Function) {
            ProtoBuf$Function protoBuf$Function = (ProtoBuf$Function) callableProto;
            if (protoBuf$Function.hasReceiverType() || protoBuf$Function.hasReceiverTypeId()) {
                i2 = 1;
            }
        } else if (callableProto instanceof ProtoBuf$Property) {
            ProtoBuf$Property protoBuf$Property = (ProtoBuf$Property) callableProto;
            if (protoBuf$Property.hasReceiverType() || protoBuf$Property.hasReceiverTypeId()) {
                i2 = 1;
            }
        } else {
            if (!(callableProto instanceof ProtoBuf$Constructor)) {
                throw new UnsupportedOperationException("Unsupported message: " + callableProto.getClass());
            }
            k0.a aVar = (k0.a) k0Var;
            if (aVar.g == ProtoBuf$Class.Kind.ENUM_CLASS) {
                i2 = 2;
            } else if (aVar.h) {
                i2 = 1;
            }
        }
        return m(this, k0Var, new y(yVarN.a + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + (i + i2)), null, false, 60);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final List d(@NotNull k0 k0Var, @NotNull GeneratedMessageLite.ExtendableMessage proto, @NotNull AnnotatedCallableKind kind) {
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return r(k0Var, (ProtoBuf$Property) proto, PropertyRelatedElement.PROPERTY);
        }
        y yVarN = n(proto, k0Var.a, k0Var.b, kind, false);
        return yVarN == null ? EmptyList.INSTANCE : m(this, k0Var, yVarN, null, false, 60);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final List g(@NotNull k0 k0Var, @NotNull GeneratedMessageLite.ExtendableMessage proto, @NotNull AnnotatedCallableKind kind) {
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(kind, "kind");
        y yVarN = n(proto, k0Var.a, k0Var.b, kind, false);
        return yVarN != null ? m(this, k0Var, new y(aq0.a0.b(new StringBuilder(), yVarN.a, "@0")), null, false, 60) : EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final ArrayList h(@NotNull ProtoBuf$TypeParameter proto, @NotNull gw1.d nameResolver) {
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        Object extension = proto.getExtension(JvmProtoBuf.h);
        kotlin.jvm.internal.i.e(extension, "getExtension(...)");
        Iterable<ProtoBuf$Annotation> iterable = (Iterable) extension;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(iterable));
        for (ProtoBuf$Annotation protoBuf$Annotation : iterable) {
            kotlin.jvm.internal.i.c(protoBuf$Annotation);
            arrayList.add(((i) this).e.a(protoBuf$Annotation, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final List<A> i(@NotNull k0 k0Var, @NotNull ProtoBuf$Property proto) {
        kotlin.jvm.internal.i.f(proto, "proto");
        return r(k0Var, proto, PropertyRelatedElement.BACKING_FIELD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final ArrayList j(@NotNull ProtoBuf$Type proto, @NotNull gw1.d nameResolver) {
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        Object extension = proto.getExtension(JvmProtoBuf.f);
        kotlin.jvm.internal.i.e(extension, "getExtension(...)");
        Iterable<ProtoBuf$Annotation> iterable = (Iterable) extension;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(iterable));
        for (ProtoBuf$Annotation protoBuf$Annotation : iterable) {
            kotlin.jvm.internal.i.c(protoBuf$Annotation);
            arrayList.add(((i) this).e.a(protoBuf$Annotation, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.g
    @NotNull
    public final List<A> k(@NotNull k0 k0Var, @NotNull ProtoBuf$Property proto) {
        kotlin.jvm.internal.i.f(proto, "proto");
        return r(k0Var, proto, PropertyRelatedElement.DELEGATE_FIELD);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public final List<A> l(k0 k0Var, y yVar, boolean z, boolean z2, Boolean bool, boolean z3) {
        v vVarA = b.a(k0Var, z, z2, bool, z3, this.a, ((i) this).f);
        if (vVarA == null) {
            if (k0Var instanceof k0.a) {
                u0 u0Var = ((k0.a) k0Var).c;
                x xVar = u0Var instanceof x ? (x) u0Var : null;
                if (xVar != null) {
                    vVarA = xVar.b;
                } else {
                    vVarA = null;
                }
            } else {
                vVarA = null;
            }
        }
        if (vVarA == null) {
            return EmptyList.INSTANCE;
        }
        List<A> list = (List) ((h) ((LockBasedStorageManager.k) ((e) this).b).invoke(vVarA)).a.get(yVar);
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final boolean o(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar) {
        if (bVar.e() == null || !kotlin.jvm.internal.i.a(bVar.f().b(), "Container")) {
            return false;
        }
        v vVarA = u.a(this.a, bVar, ((i) this).f);
        if (vVarA == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = pv1.b.a;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ((vv1.f) vVarA).b(new pv1.a(ref$BooleanRef));
        return ref$BooleanRef.element;
    }

    @Nullable
    public abstract j p(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull u0 u0Var, @NotNull List list);

    @Nullable
    public final j q(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull vv1.b bVar2, @NotNull List result) {
        kotlin.jvm.internal.i.f(result, "result");
        if (pv1.b.a.contains(bVar)) {
            return null;
        }
        return p(bVar, bVar2, result);
    }

    public final List<A> r(k0 k0Var, ProtoBuf$Property protoBuf$Property, PropertyRelatedElement propertyRelatedElement) {
        Boolean boolC = gw1.b.B.c(protoBuf$Property.getFlags());
        boolean zD = hw1.g.d(protoBuf$Property);
        PropertyRelatedElement propertyRelatedElement2 = PropertyRelatedElement.PROPERTY;
        gw1.h hVar = k0Var.b;
        gw1.d dVar = k0Var.a;
        if (propertyRelatedElement == propertyRelatedElement2) {
            y yVarA = g.a(protoBuf$Property, dVar, hVar, (40 & 8) == 0, (40 & 16) == 0, true);
            return yVarA == null ? EmptyList.INSTANCE : m(this, k0Var, yVarA, boolC, zD, 8);
        }
        y yVarA2 = g.a(protoBuf$Property, dVar, hVar, (40 & 8) == 0, (40 & 16) == 0, true);
        if (yVarA2 == null) {
            return EmptyList.INSTANCE;
        }
        return kotlin.text.w.u(yVarA2.a, "$delegate", false) != (propertyRelatedElement == PropertyRelatedElement.DELEGATE_FIELD) ? EmptyList.INSTANCE : l(k0Var, yVarA2, true, true, boolC, zD);
    }
}
