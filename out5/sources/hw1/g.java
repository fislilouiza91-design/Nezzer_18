package hw1;

import aq0.a0;
import gw1.h;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJvmProtoBufUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1563#2:142\n1634#2,3:143\n1563#2:146\n1634#2,3:147\n1563#2:150\n1634#2,3:151\n1#3:154\n*S KotlinDebug\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n*L\n79#1:142\n79#1:143,3\n81#1:146\n81#1:147,3\n103#1:150\n103#1:151,3\n*E\n"})
public final class g {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.protobuf.e a;

    static {
        kotlin.reflect.jvm.internal.impl.protobuf.e eVar = new kotlin.reflect.jvm.internal.impl.protobuf.e();
        eVar.a(JvmProtoBuf.a);
        eVar.a(JvmProtoBuf.b);
        eVar.a(JvmProtoBuf.c);
        eVar.a(JvmProtoBuf.d);
        eVar.a(JvmProtoBuf.e);
        eVar.a(JvmProtoBuf.f);
        eVar.a(JvmProtoBuf.g);
        eVar.a(JvmProtoBuf.h);
        eVar.a(JvmProtoBuf.i);
        eVar.a(JvmProtoBuf.j);
        eVar.a(JvmProtoBuf.k);
        eVar.a(JvmProtoBuf.l);
        eVar.a(JvmProtoBuf.m);
        eVar.a(JvmProtoBuf.n);
        a = eVar;
    }

    @Nullable
    public static d.b a(@NotNull ProtoBuf$Constructor proto, @NotNull gw1.d nameResolver, @NotNull h typeTable) {
        String strN;
        i.f(proto, "proto");
        i.f(nameResolver, "nameResolver");
        i.f(typeTable, "typeTable");
        GeneratedMessageLite.e<ProtoBuf$Constructor, JvmProtoBuf.JvmMethodSignature> constructorSignature = JvmProtoBuf.a;
        i.e(constructorSignature, "constructorSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) gw1.f.a(proto, constructorSignature);
        String string = (jvmMethodSignature == null || !jvmMethodSignature.hasName()) ? "<init>" : nameResolver.getString(jvmMethodSignature.getName());
        if (jvmMethodSignature == null || !jvmMethodSignature.hasDesc()) {
            List<ProtoBuf$ValueParameter> valueParameterList = proto.getValueParameterList();
            i.e(valueParameterList, "getValueParameterList(...)");
            List<ProtoBuf$ValueParameter> list = valueParameterList;
            ArrayList arrayList = new ArrayList(s.m(list));
            for (ProtoBuf$ValueParameter protoBuf$ValueParameter : list) {
                i.c(protoBuf$ValueParameter);
                String strE = e(gw1.g.e(protoBuf$ValueParameter, typeTable), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strN = y.N(arrayList, "", "(", ")V", null, 56);
        } else {
            strN = nameResolver.getString(jvmMethodSignature.getDesc());
        }
        return new d.b(string, strN);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v2 java.lang.String, still in use, count: 2, list:
          (r3v2 java.lang.String) from 0x005b: IF  (r3v2 java.lang.String) == (null java.lang.String)  -> B:23:0x005d A[HIDDEN] (LINE:92)
          (r3v2 java.lang.String) from 0x005e: PHI (r3 I:??) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:22:0x005b, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @org.jetbrains.annotations.Nullable
    public static hw1.d.a b(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property r3, @org.jetbrains.annotations.NotNull gw1.d r4, @org.jetbrains.annotations.NotNull gw1.h r5, boolean r6) {
        /*
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.i.f(r3, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.i.f(r4, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.i.f(r5, r0)
            kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$e<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property, kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature> r0 = kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.i.e(r0, r1)
            java.lang.Object r0 = gw1.f.a(r3, r0)
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature r0 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L5d
        L20:
            boolean r2 = r0.hasField()
            if (r2 == 0) goto L2b
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature r0 = r0.getField()
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 != 0) goto L31
            if (r6 == 0) goto L31
            goto L5d
        L31:
            if (r0 == 0) goto L3e
            boolean r6 = r0.hasName()
            if (r6 == 0) goto L3e
            int r6 = r0.getName()
            goto L42
        L3e:
            int r6 = r3.getName()
        L42:
            if (r0 == 0) goto L53
            boolean r2 = r0.hasDesc()
            if (r2 == 0) goto L53
            int r3 = r0.getDesc()
            java.lang.String r3 = r4.getString(r3)
            goto L5e
        L53:
            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type r3 = gw1.g.d(r3, r5)
            java.lang.String r3 = e(r3, r4)
            if (r3 != 0) goto L5e
        L5d:
            return r1
        L5e:
            hw1.d$a r5 = new hw1.d$a
            java.lang.String r4 = r4.getString(r6)
            r5.<init>(r4, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hw1.g.b(kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property, gw1.d, gw1.h, boolean):hw1.d$a");
    }

    @Nullable
    public static d.b c(@NotNull ProtoBuf$Function proto, @NotNull gw1.d nameResolver, @NotNull h typeTable) {
        String strB;
        i.f(proto, "proto");
        i.f(nameResolver, "nameResolver");
        i.f(typeTable, "typeTable");
        GeneratedMessageLite.e<ProtoBuf$Function, JvmProtoBuf.JvmMethodSignature> methodSignature = JvmProtoBuf.b;
        i.e(methodSignature, "methodSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) gw1.f.a(proto, methodSignature);
        int name = (jvmMethodSignature == null || !jvmMethodSignature.hasName()) ? proto.getName() : jvmMethodSignature.getName();
        if (jvmMethodSignature == null || !jvmMethodSignature.hasDesc()) {
            List listH = r.h(gw1.g.b(proto, typeTable));
            List<ProtoBuf$ValueParameter> valueParameterList = proto.getValueParameterList();
            i.e(valueParameterList, "getValueParameterList(...)");
            List<ProtoBuf$ValueParameter> list = valueParameterList;
            ArrayList arrayList = new ArrayList(s.m(list));
            for (ProtoBuf$ValueParameter protoBuf$ValueParameter : list) {
                i.c(protoBuf$ValueParameter);
                arrayList.add(gw1.g.e(protoBuf$ValueParameter, typeTable));
            }
            ArrayList arrayListV = y.V(listH, arrayList);
            ArrayList arrayList2 = new ArrayList(s.m(arrayListV));
            Iterator it = arrayListV.iterator();
            while (it.hasNext()) {
                String strE = e((ProtoBuf$Type) it.next(), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(gw1.g.c(proto, typeTable), nameResolver);
            if (strE2 == null) {
                return null;
            }
            strB = a0.b(new StringBuilder(), y.N(arrayList2, "", "(", ")", null, 56), strE2);
        } else {
            strB = nameResolver.getString(jvmMethodSignature.getDesc());
        }
        return new d.b(nameResolver.getString(name), strB);
    }

    @JvmStatic
    public static final boolean d(@NotNull ProtoBuf$Property proto) {
        i.f(proto, "proto");
        gw1.b.a aVar = c.a;
        Object extension = proto.getExtension(JvmProtoBuf.e);
        i.e(extension, "getExtension(...)");
        return aVar.c(((Number) extension).intValue()).booleanValue();
    }

    public static String e(ProtoBuf$Type protoBuf$Type, gw1.d dVar) {
        if (protoBuf$Type.hasClassName()) {
            return b.b(dVar.b(protoBuf$Type.getClassName()));
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final Pair<e, ProtoBuf$Class> f(@NotNull String[] strArr, @NotNull String[] strings) {
        i.f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(strArr));
        return new Pair<>(g(byteArrayInputStream, strings), ProtoBuf$Class.parseFrom(byteArrayInputStream, a));
    }

    public static e g(ByteArrayInputStream byteArrayInputStream, String[] strings) throws IOException {
        JvmProtoBuf.StringTableTypes delimitedFrom = JvmProtoBuf.StringTableTypes.parseDelimitedFrom(byteArrayInputStream, a);
        i.e(delimitedFrom, "parseDelimitedFrom(...)");
        i.f(strings, "strings");
        List<Integer> localNameList = delimitedFrom.getLocalNameList();
        Set setM0 = localNameList.isEmpty() ? EmptySet.INSTANCE : y.m0(localNameList);
        List<JvmProtoBuf.StringTableTypes.Record> recordList = delimitedFrom.getRecordList();
        i.e(recordList, "getRecordList(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(recordList.size());
        for (JvmProtoBuf.StringTableTypes.Record record : recordList) {
            int range = record.getRange();
            for (int i = 0; i < range; i++) {
                arrayList.add(record);
            }
        }
        arrayList.trimToSize();
        return new e(strings, setM0, arrayList);
    }

    @JvmStatic
    @NotNull
    public static final Pair<e, ProtoBuf$Package> h(@NotNull String[] data, @NotNull String[] strings) {
        i.f(data, "data");
        i.f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(data));
        return new Pair<>(g(byteArrayInputStream, strings), ProtoBuf$Package.parseFrom(byteArrayInputStream, a));
    }
}
