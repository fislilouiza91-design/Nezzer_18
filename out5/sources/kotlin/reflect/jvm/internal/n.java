package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class n {

    public static final class a extends n {

        @NotNull
        public final Field a;

        public a(@NotNull Field field) {
            kotlin.jvm.internal.i.f(field, "field");
            this.a = field;
        }

        @Override // kotlin.reflect.jvm.internal.n
        @NotNull
        public final String a() {
            StringBuilder sb = new StringBuilder();
            Field field = this.a;
            String name = field.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            sb.append(kotlin.reflect.jvm.internal.impl.load.java.z.a(name));
            sb.append("()");
            Class<?> type = field.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            sb.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(type));
            return sb.toString();
        }
    }

    public static final class b extends n {

        @NotNull
        public final Method a;

        @Nullable
        public final Method b;

        public b(@NotNull Method getterMethod, @Nullable Method method) {
            kotlin.jvm.internal.i.f(getterMethod, "getterMethod");
            this.a = getterMethod;
            this.b = method;
        }

        @Override // kotlin.reflect.jvm.internal.n
        @NotNull
        public final String a() {
            return com.google.android.play.core.splitinstall.internal.q.c(this.a);
        }
    }

    @SourceDebugExtension({"SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
    public static final class c extends n {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.n0 a;

        @NotNull
        public final ProtoBuf$Property b;

        @NotNull
        public final JvmProtoBuf.JvmPropertySignature c;

        @NotNull
        public final gw1.d d;

        @NotNull
        public final gw1.h e;

        @NotNull
        public final String f;

        /* JADX WARN: Code duplicated, block: B:25:0x00e7  */
        public c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, @NotNull ProtoBuf$Property proto, @NotNull JvmProtoBuf.JvmPropertySignature jvmPropertySignature, @NotNull gw1.d nameResolver, @NotNull gw1.h typeTable) {
            String string;
            String string2;
            kotlin.jvm.internal.i.f(proto, "proto");
            kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
            kotlin.jvm.internal.i.f(typeTable, "typeTable");
            this.a = n0Var;
            this.b = proto;
            this.c = jvmPropertySignature;
            this.d = nameResolver;
            this.e = typeTable;
            if (jvmPropertySignature.hasGetter()) {
                string2 = nameResolver.getString(jvmPropertySignature.getGetter().getName()).concat(nameResolver.getString(jvmPropertySignature.getGetter().getDesc()));
            } else {
                hw1.d.a aVarB = hw1.g.b(proto, nameResolver, typeTable, true);
                if (aVarB == null) {
                    throw new KotlinReflectionInternalError("No field signature for property: " + n0Var);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(kotlin.reflect.jvm.internal.impl.load.java.z.a(aVarB.a));
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = n0Var.d();
                kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
                if (kotlin.jvm.internal.i.a(n0Var.getVisibility(), kotlin.reflect.jvm.internal.impl.descriptors.p.d) && (iVarD instanceof DeserializedClassDescriptor)) {
                    GeneratedMessageLite.e<ProtoBuf$Class, Integer> classModuleName = JvmProtoBuf.i;
                    kotlin.jvm.internal.i.e(classModuleName, "classModuleName");
                    Integer num = (Integer) gw1.f.a(((DeserializedClassDescriptor) iVarD).e, classModuleName);
                    string = "$" + kotlin.reflect.jvm.internal.impl.name.g.a.replace(num != null ? nameResolver.getString(num.intValue()) : "main", "_");
                } else if (kotlin.jvm.internal.i.a(n0Var.getVisibility(), kotlin.reflect.jvm.internal.impl.descriptors.p.a) && (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0)) {
                    kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y) n0Var).E;
                    if (!androidx.fragment.app.g0.b(qVar) || qVar.c == null) {
                        string = "";
                    } else {
                        StringBuilder sb2 = new StringBuilder("$");
                        String strD = qVar.b.d();
                        kotlin.jvm.internal.i.e(strD, "getInternalName(...)");
                        sb2.append(kotlin.reflect.jvm.internal.impl.name.f.i(kotlin.text.w.S(strD, '/')).b());
                        string = sb2.toString();
                    }
                } else {
                    string = "";
                }
                sb.append(string);
                sb.append("()");
                sb.append(aVarB.b);
                string2 = sb.toString();
            }
            this.f = string2;
        }

        @Override // kotlin.reflect.jvm.internal.n
        @NotNull
        public final String a() {
            return this.f;
        }
    }

    public static final class d extends n {

        @NotNull
        public final l.e a;

        @Nullable
        public final l.e b;

        public d(@NotNull l.e eVar, @Nullable l.e eVar2) {
            this.a = eVar;
            this.b = eVar2;
        }

        @Override // kotlin.reflect.jvm.internal.n
        @NotNull
        public final String a() {
            return this.a.b;
        }
    }

    @NotNull
    public abstract String a();
}
