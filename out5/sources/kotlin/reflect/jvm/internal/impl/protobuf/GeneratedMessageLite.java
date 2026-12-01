package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class GeneratedMessageLite extends kotlin.reflect.jvm.internal.impl.protobuf.a implements Serializable {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat$JavaType.values().length];
            a = iArr;
            try {
                iArr[WireFormat$JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat$JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class b<MessageType extends GeneratedMessageLite, BuilderType extends b> extends kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0101a<BuilderType> {
        public kotlin.reflect.jvm.internal.impl.protobuf.c a = kotlin.reflect.jvm.internal.impl.protobuf.c.a;

        @Override // 
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public abstract BuilderType c(MessageType messagetype);
    }

    public static abstract class c<MessageType extends ExtendableMessage<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements n {
        public f<d> b = f.d;
        public boolean c;

        public final void d(MessageType messagetype) {
            r rVar;
            if (!this.c) {
                this.b = this.b.clone();
                this.c = true;
            }
            f<d> fVar = this.b;
            f fVar2 = ((ExtendableMessage) messagetype).extensions;
            fVar.getClass();
            int i = 0;
            while (true) {
                int size = fVar2.a.b.size();
                rVar = fVar2.a;
                if (i >= size) {
                    break;
                }
                fVar.h(rVar.b.get(i));
                i++;
            }
            Iterator<Map.Entry<Object, Object>> it = rVar.d().iterator();
            while (it.hasNext()) {
                fVar.h((Map.Entry) it.next());
            }
        }
    }

    public static final class d implements f.b<d> {
        public final g.b<?> a;
        public final int b;
        public final WireFormat$FieldType c;
        public final boolean d;
        public final boolean e;

        public d(g.b<?> bVar, int i, WireFormat$FieldType wireFormat$FieldType, boolean z, boolean z2) {
            this.a = bVar;
            this.b = i;
            this.c = wireFormat$FieldType;
            this.d = z;
            this.e = z2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.f.b
        public final b c(m.a aVar, m mVar) {
            return ((b) aVar).c((GeneratedMessageLite) mVar);
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.b - ((d) obj).b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.f.b
        public final WireFormat$JavaType e() {
            return this.c.getJavaType();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.f.b
        public final boolean f() {
            return this.d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.f.b
        public final WireFormat$FieldType g() {
            return this.c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.f.b
        public final int getNumber() {
            return this.b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.f.b
        public final boolean isPacked() {
            return this.e;
        }
    }

    public static class e<ContainingType extends m, Type> {
        public final ContainingType a;
        public final Type b;
        public final m c;
        public final d d;
        public final Method e;

        public e(ContainingType containingtype, Type type, m mVar, d dVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (dVar.c == WireFormat$FieldType.MESSAGE && mVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.a = containingtype;
            this.b = type;
            this.c = mVar;
            this.d = dVar;
            if (g.a.class.isAssignableFrom(cls)) {
                this.e = GeneratedMessageLite.getMethodOrDie(cls, "valueOf", Integer.TYPE);
            } else {
                this.e = null;
            }
        }

        public final Object a(Object obj) {
            return this.d.c.getJavaType() == WireFormat$JavaType.ENUM ? GeneratedMessageLite.invokeOrDie(this.e, null, (Integer) obj) : obj;
        }

        public final Object b(Object obj) {
            return this.d.c.getJavaType() == WireFormat$JavaType.ENUM ? Integer.valueOf(((g.a) obj).getNumber()) : obj;
        }
    }

    public GeneratedMessageLite() {
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e2) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb = new StringBuilder(strValueOf.length() + name.length() + 45);
            com.lazada.msg.ui.component.translationpanel.i.b(sb, "Generated message class \"", name, "\" missing method \"", strValueOf);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <ContainingType extends m, Type> e<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType containingtype, m mVar, g.b<?> bVar, int i, WireFormat$FieldType wireFormat$FieldType, boolean z, Class cls) {
        return new e<>(containingtype, Collections.EMPTY_LIST, mVar, new d(bVar, i, wireFormat$FieldType, true, z), cls);
    }

    public static <ContainingType extends m, Type> e<ContainingType, Type> newSingularGeneratedExtension(ContainingType containingtype, Type type, m mVar, g.b<?> bVar, int i, WireFormat$FieldType wireFormat$FieldType, Class cls) {
        return new e<>(containingtype, type, mVar, new d(bVar, i, wireFormat$FieldType, false, false), cls);
    }

    public abstract /* synthetic */ m getDefaultInstanceForType();

    public o<? extends m> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public abstract /* synthetic */ int getSerializedSize();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.n
    public abstract /* synthetic */ boolean isInitialized();

    public void makeExtensionsImmutable() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public abstract /* synthetic */ m.a newBuilderForType();

    public boolean parseUnknownField(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, CodedOutputStream codedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.e eVar, int i) throws IOException {
        return dVar.q(i, codedOutputStream);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public abstract /* synthetic */ m.a toBuilder();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public abstract /* synthetic */ void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    public GeneratedMessageLite(b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0019  */
    public static <MessageType extends m> boolean parseUnknownField(f<d> fVar, MessageType messagetype, kotlin.reflect.jvm.internal.impl.protobuf.d dVar, CodedOutputStream codedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.e eVar, int i) throws IOException {
        boolean z;
        boolean z2;
        Object objBuild;
        m mVar;
        int i2 = i & 7;
        eVar.getClass();
        e<?, ?> eVar2 = eVar.a.get(new kotlin.reflect.jvm.internal.impl.protobuf.e.a(messagetype, i >>> 3));
        if (eVar2 == null) {
            z = true;
            z2 = false;
        } else {
            d dVar2 = eVar2.d;
            WireFormat$FieldType wireFormat$FieldType = dVar2.c;
            f fVar2 = f.d;
            if (i2 == wireFormat$FieldType.getWireType()) {
                z = false;
                z2 = false;
            } else if (dVar2.d && dVar2.c.isPackable() && i2 == 2) {
                z = false;
                z2 = true;
            } else {
                z = true;
                z2 = false;
            }
        }
        if (z) {
            return dVar.q(i, codedOutputStream);
        }
        if (z2) {
            int iD = dVar.d(dVar.k());
            d dVar3 = eVar2.d;
            if (dVar3.c == WireFormat$FieldType.ENUM) {
                while (dVar.b() > 0) {
                    g.a aVarA = dVar3.a.a(dVar.k());
                    if (aVarA == null) {
                        return true;
                    }
                    fVar.a(dVar3, eVar2.b(aVarA));
                }
            } else {
                while (dVar.b() > 0) {
                    fVar.a(dVar3, f.i(dVar, dVar3.c));
                }
            }
            dVar.c(iD);
            return true;
        }
        int i3 = a.a[eVar2.d.c.getJavaType().ordinal()];
        d dVar4 = eVar2.d;
        if (i3 == 1) {
            m.a builder = (dVar4.d || (mVar = (m) fVar.e(dVar4)) == null) ? null : mVar.toBuilder();
            if (builder == null) {
                builder = eVar2.c.newBuilderForType();
            }
            if (dVar4.c == WireFormat$FieldType.GROUP) {
                int i4 = dVar.i;
                if (i4 >= 64) {
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
                dVar.i = i4 + 1;
                builder.r(dVar, eVar);
                dVar.a((dVar4.b << 3) | 4);
                dVar.i--;
            } else {
                int iK = dVar.k();
                if (dVar.i >= 64) {
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
                int iD2 = dVar.d(iK);
                dVar.i++;
                builder.r(dVar, eVar);
                dVar.a(0);
                dVar.i--;
                dVar.c(iD2);
            }
            objBuild = builder.build();
        } else if (i3 != 2) {
            objBuild = f.i(dVar, dVar4.c);
        } else {
            int iK2 = dVar.k();
            g.a aVarA2 = dVar4.a.a(iK2);
            if (aVarA2 == null) {
                codedOutputStream.t(i);
                codedOutputStream.t(iK2);
                return true;
            }
            objBuild = aVarA2;
        }
        if (dVar4.d) {
            fVar.a(dVar4, eVar2.b(objBuild));
            return true;
        }
        fVar.j(dVar4, eVar2.b(objBuild));
        return true;
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements n {
        private final f<d> extensions;

        public class a {
            public final Iterator<Map.Entry<d, Object>> a;
            public Map.Entry<d, Object> b;

            public a(ExtendableMessage extendableMessage) {
                Iterator<Map.Entry<d, Object>> it;
                f fVar = extendableMessage.extensions;
                boolean z = fVar.c;
                r rVar = fVar.a;
                if (z) {
                    Iterator<Map.Entry<K, Object>> it2 = ((s.d) rVar.entrySet()).iterator();
                    h.b bVar = new h.b();
                    bVar.a = it2;
                    it = bVar;
                } else {
                    it = ((s.d) rVar.entrySet()).iterator();
                }
                this.a = it;
                if (it.hasNext()) {
                    this.b = it.next();
                }
            }

            public final void a(int i, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<d, Object> entry = this.b;
                    if (entry == null || entry.getKey().b >= i) {
                        return;
                    }
                    d key = this.b.getKey();
                    Object value = this.b.getValue();
                    f fVar = f.d;
                    WireFormat$FieldType wireFormat$FieldType = key.c;
                    int i2 = key.b;
                    if (key.d) {
                        List list = (List) value;
                        if (key.e) {
                            codedOutputStream.v(i2, 2);
                            Iterator it = list.iterator();
                            int iC = 0;
                            while (it.hasNext()) {
                                iC += f.c(wireFormat$FieldType, it.next());
                            }
                            codedOutputStream.t(iC);
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                f.m(codedOutputStream, wireFormat$FieldType, it2.next());
                            }
                        } else {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                f.l(codedOutputStream, wireFormat$FieldType, i2, it3.next());
                            }
                        }
                    } else if (value instanceof h) {
                        f.l(codedOutputStream, wireFormat$FieldType, i2, ((h) value).a());
                    } else {
                        f.l(codedOutputStream, wireFormat$FieldType, i2, value);
                    }
                    Iterator<Map.Entry<d, Object>> it4 = this.a;
                    if (it4.hasNext()) {
                        this.b = it4.next();
                    } else {
                        this.b = null;
                    }
                }
            }
        }

        public ExtendableMessage() {
            this.extensions = new f<>();
        }

        private void verifyExtensionContainingType(e<MessageType, ?> eVar) {
            if (eVar.a != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public boolean extensionsAreInitialized() {
            f<d> fVar = this.extensions;
            int i = 0;
            while (true) {
                r rVar = fVar.a;
                if (i >= rVar.b.size()) {
                    Iterator<Map.Entry<Object, Object>> it = rVar.d().iterator();
                    while (it.hasNext()) {
                        if (!f.f(it.next())) {
                            break;
                        }
                    }
                    return true;
                }
                if (!f.f(rVar.b.get(i))) {
                    break;
                }
                i++;
            }
            return false;
        }

        public int extensionsSerializedSize() {
            r rVar;
            f<d> fVar = this.extensions;
            int i = 0;
            int iD = 0;
            while (true) {
                rVar = fVar.a;
                if (i >= rVar.b.size()) {
                    break;
                }
                s<K, V>.b bVar = rVar.b.get(i);
                iD += f.d((f.b) bVar.getKey(), bVar.getValue());
                i++;
            }
            for (Map.Entry<Object, Object> entry : rVar.d()) {
                iD += f.d((f.b) entry.getKey(), entry.getValue());
            }
            return iD;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public abstract /* synthetic */ m getDefaultInstanceForType();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [Type, java.util.ArrayList] */
        public final <Type> Type getExtension(e<MessageType, Type> eVar) {
            verifyExtensionContainingType(eVar);
            Type type = (Type) this.extensions.e(eVar.d);
            if (type == null) {
                return eVar.b;
            }
            d dVar = eVar.d;
            if (!dVar.d) {
                return (Type) eVar.a(type);
            }
            if (dVar.c.getJavaType() != WireFormat$JavaType.ENUM) {
                return type;
            }
            ?? r1 = (Type) new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                r1.add(eVar.a(it.next()));
            }
            return r1;
        }

        public final <Type> int getExtensionCount(e<MessageType, List<Type>> eVar) {
            verifyExtensionContainingType(eVar);
            f<d> fVar = this.extensions;
            d dVar = eVar.d;
            fVar.getClass();
            if (!dVar.d) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objE = fVar.e(dVar);
            if (objE == null) {
                return 0;
            }
            return ((List) objE).size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
        public abstract /* synthetic */ int getSerializedSize();

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean hasExtension(e<MessageType, Type> eVar) {
            verifyExtensionContainingType(eVar);
            f<d> fVar = this.extensions;
            d dVar = eVar.d;
            fVar.getClass();
            if (dVar.d) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return fVar.a.get(dVar) != null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.n
        public abstract /* synthetic */ boolean isInitialized();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void makeExtensionsImmutable() {
            this.extensions.g();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
        public abstract /* synthetic */ m.a newBuilderForType();

        public ExtendableMessage<MessageType>.a newExtensionWriter() {
            return new a(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public boolean parseUnknownField(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, CodedOutputStream codedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.e eVar, int i) throws IOException {
            return GeneratedMessageLite.parseUnknownField(this.extensions, getDefaultInstanceForType(), dVar, codedOutputStream, eVar, i);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
        public abstract /* synthetic */ m.a toBuilder();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
        public abstract /* synthetic */ void writeTo(CodedOutputStream codedOutputStream) throws IOException;

        public ExtendableMessage(c<MessageType, ?> cVar) {
            cVar.b.g();
            cVar.c = false;
            this.extensions = cVar.b;
        }

        public final <Type> Type getExtension(e<MessageType, List<Type>> eVar, int i) {
            verifyExtensionContainingType(eVar);
            f<d> fVar = this.extensions;
            d dVar = eVar.d;
            fVar.getClass();
            if (dVar.d) {
                Object objE = fVar.e(dVar);
                if (objE != null) {
                    return (Type) eVar.a(((List) objE).get(i));
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
    }
}
