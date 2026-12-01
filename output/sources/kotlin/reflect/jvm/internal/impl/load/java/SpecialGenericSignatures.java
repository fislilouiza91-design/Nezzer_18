package kotlin.reflect.jvm.internal.impl.load.java;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.android.prefetchx.core.jsmodule.JSModulePojo;
import com.taobao.android.abilitykit.ability.storage.LocalStorageAbility;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSpecialGenericSignatures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,194:1\n1563#2:195\n1634#2,3:196\n1563#2:199\n1634#2,3:200\n1563#2:203\n1634#2,3:204\n1252#2,4:210\n1563#2:214\n1634#2,3:215\n1563#2:218\n1634#2,3:219\n1252#2,4:225\n1634#2,3:232\n1563#2:235\n1634#2,3:236\n1222#2,2:239\n1252#2,4:241\n13#3:207\n13#3:222\n480#4:208\n426#4:209\n480#4:223\n426#4:224\n153#5,3:229\n*S KotlinDebug\n*F\n+ 1 SpecialGenericSignatures.kt\norg/jetbrains/kotlin/load/java/SpecialGenericSignatures\n*L\n57#1:195\n57#1:196,3\n59#1:199\n59#1:200,3\n60#1:203\n60#1:204,3\n98#1:210,4\n104#1:214\n104#1:215,3\n105#1:218\n105#1:219,3\n168#1:225,4\n176#1:232,3\n180#1:235\n180#1:236,3\n181#1:239,2\n181#1:241,4\n63#1:207\n114#1:222\n98#1:208\n98#1:209\n168#1:223\n168#1:224\n172#1:229,3\n*E\n"})
public class SpecialGenericSignatures {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ArrayList f58407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList f58408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Object f58409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f58410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> f58411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Set<String> f58412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a.C0700a f58413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Object f58414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f58415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final HashSet f58416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f58417k;

    public enum SpecialSignatureInfo {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
        private final boolean isObjectReplacedWithTypeParameter;

        @Nullable
        private final String valueParametersSignature;

        SpecialSignatureInfo(String str, boolean z12) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z12;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TypeSafeBarrierDescription {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ TypeSafeBarrierDescription[] $VALUES;

        @Nullable
        private final Object defaultValue;
        public static final TypeSafeBarrierDescription NULL = new TypeSafeBarrierDescription("NULL", 0, null);
        public static final TypeSafeBarrierDescription INDEX = new TypeSafeBarrierDescription("INDEX", 1, -1);
        public static final TypeSafeBarrierDescription FALSE = new TypeSafeBarrierDescription("FALSE", 2, Boolean.FALSE);
        public static final TypeSafeBarrierDescription MAP_GET_OR_DEFAULT = new MAP_GET_OR_DEFAULT("MAP_GET_OR_DEFAULT", 3);

        public static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription {
            /* JADX WARN: Illegal instructions before constructor call */
            public MAP_GET_OR_DEFAULT(String str, int i12) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i12, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        private static final /* synthetic */ TypeSafeBarrierDescription[] $values() {
            return new TypeSafeBarrierDescription[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
        }

        static {
            TypeSafeBarrierDescription[] typeSafeBarrierDescriptionArr$values = $values();
            $VALUES = typeSafeBarrierDescriptionArr$values;
            $ENTRIES = kotlin.enums.b.a(typeSafeBarrierDescriptionArr$values);
        }

        public /* synthetic */ TypeSafeBarrierDescription(String str, int i12, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i12, obj);
        }

        public static TypeSafeBarrierDescription valueOf(String str) {
            return (TypeSafeBarrierDescription) Enum.valueOf(TypeSafeBarrierDescription.class, str);
        }

        public static TypeSafeBarrierDescription[] values() {
            return (TypeSafeBarrierDescription[]) $VALUES.clone();
        }

        private TypeSafeBarrierDescription(String str, int i12, Object obj) {
            super(str, i12);
            this.defaultValue = obj;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures$a$a, reason: collision with other inner class name */
        public static final class C0700a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f58418a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public final kotlin.reflect.jvm.internal.impl.name.f f58419b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @NotNull
            public final String f58420c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @NotNull
            public final String f58421d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @NotNull
            public final String f58422e;

            public C0700a(@NotNull String classInternalName, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull String str, @NotNull String str2) {
                kotlin.jvm.internal.i.f(classInternalName, "classInternalName");
                this.f58418a = classInternalName;
                this.f58419b = fVar;
                this.f58420c = str;
                this.f58421d = str2;
                String jvmDescriptor = fVar + '(' + str + ')' + str2;
                kotlin.jvm.internal.i.f(jvmDescriptor, "jvmDescriptor");
                this.f58422e = classInternalName + '.' + jvmDescriptor;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0700a)) {
                    return false;
                }
                C0700a c0700a = (C0700a) obj;
                return kotlin.jvm.internal.i.a(this.f58418a, c0700a.f58418a) && kotlin.jvm.internal.i.a(this.f58419b, c0700a.f58419b) && kotlin.jvm.internal.i.a(this.f58420c, c0700a.f58420c) && kotlin.jvm.internal.i.a(this.f58421d, c0700a.f58421d);
            }

            public final int hashCode() {
                return this.f58421d.hashCode() + d1.a((this.f58419b.hashCode() + (this.f58418a.hashCode() * 31)) * 31, 31, this.f58420c);
            }

            @NotNull
            public final String toString() {
                StringBuilder sb2 = new StringBuilder("NameAndSignature(classInternalName=");
                sb2.append(this.f58418a);
                sb2.append(", name=");
                sb2.append(this.f58419b);
                sb2.append(", parameters=");
                sb2.append(this.f58420c);
                sb2.append(", returnType=");
                return z0.b(sb2, this.f58421d, ')');
            }
        }

        public static final C0700a a(String str, String str2, String str3, String str4) {
            ArrayList arrayList = SpecialGenericSignatures.f58407a;
            return new C0700a(str, kotlin.reflect.jvm.internal.impl.name.f.i(str2), str3, str4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v54, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.util.Map] */
    static {
        Set<String> setA = kotlin.collections.o.A(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(setA));
        for (String str : setA) {
            String desc = JvmPrimitiveType.BOOLEAN.getDesc();
            kotlin.jvm.internal.i.e(desc, "getDesc(...)");
            arrayList.add(a.a("java/util/Collection", str, "Ljava/util/Collection;", desc));
        }
        f58407a = arrayList;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0700a) it.next()).f58422e);
        }
        f58408b = arrayList2;
        ArrayList arrayList3 = f58407a;
        ArrayList arrayList4 = new ArrayList(kotlin.collections.s.m(arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((a.C0700a) it2.next()).f58419b.b());
        }
        String strConcat = "java/util/".concat("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String desc2 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.i.e(desc2, "getDesc(...)");
        a.C0700a c0700aA = a.a(strConcat, "contains", "Ljava/lang/Object;", desc2);
        TypeSafeBarrierDescription typeSafeBarrierDescription = TypeSafeBarrierDescription.FALSE;
        Pair pair = new Pair(c0700aA, typeSafeBarrierDescription);
        String strConcat2 = "java/util/".concat("Collection");
        String desc3 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.i.e(desc3, "getDesc(...)");
        Pair pair2 = new Pair(a.a(strConcat2, LocalStorageAbility.API_REMOVE, "Ljava/lang/Object;", desc3), typeSafeBarrierDescription);
        String strConcat3 = "java/util/".concat("Map");
        String desc4 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.i.e(desc4, "getDesc(...)");
        Pair pair3 = new Pair(a.a(strConcat3, "containsKey", "Ljava/lang/Object;", desc4), typeSafeBarrierDescription);
        String strConcat4 = "java/util/".concat("Map");
        String desc5 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.i.e(desc5, "getDesc(...)");
        Pair pair4 = new Pair(a.a(strConcat4, "containsValue", "Ljava/lang/Object;", desc5), typeSafeBarrierDescription);
        String strConcat5 = "java/util/".concat("Map");
        String desc6 = jvmPrimitiveType.getDesc();
        kotlin.jvm.internal.i.e(desc6, "getDesc(...)");
        Pair pair5 = new Pair(a.a(strConcat5, LocalStorageAbility.API_REMOVE, "Ljava/lang/Object;Ljava/lang/Object;", desc6), typeSafeBarrierDescription);
        Pair pair6 = new Pair(a.a("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
        a.C0700a c0700aA2 = a.a("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        TypeSafeBarrierDescription typeSafeBarrierDescription2 = TypeSafeBarrierDescription.NULL;
        Pair pair7 = new Pair(c0700aA2, typeSafeBarrierDescription2);
        Pair pair8 = new Pair(a.a("java/util/".concat("Map"), LocalStorageAbility.API_REMOVE, "Ljava/lang/Object;", "Ljava/lang/Object;"), typeSafeBarrierDescription2);
        String strConcat6 = "java/util/".concat("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String desc7 = jvmPrimitiveType2.getDesc();
        kotlin.jvm.internal.i.e(desc7, "getDesc(...)");
        a.C0700a c0700aA3 = a.a(strConcat6, "indexOf", "Ljava/lang/Object;", desc7);
        TypeSafeBarrierDescription typeSafeBarrierDescription3 = TypeSafeBarrierDescription.INDEX;
        Pair pair9 = new Pair(c0700aA3, typeSafeBarrierDescription3);
        String strConcat7 = "java/util/".concat("List");
        String desc8 = jvmPrimitiveType2.getDesc();
        kotlin.jvm.internal.i.e(desc8, "getDesc(...)");
        Map mapI = kotlin.collections.i0.i(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(a.a(strConcat7, "lastIndexOf", "Ljava/lang/Object;", desc8), typeSafeBarrierDescription3));
        f58409c = mapI;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.h0.a(mapI.size()));
        for (Map.Entry entry : mapI.entrySet()) {
            linkedHashMap.put(((a.C0700a) entry.getKey()).f58422e, entry.getValue());
        }
        f58410d = linkedHashMap;
        LinkedHashSet linkedHashSetC = o0.c(f58409c.keySet(), f58407a);
        ArrayList arrayList5 = new ArrayList(kotlin.collections.s.m(linkedHashSetC));
        Iterator it3 = linkedHashSetC.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((a.C0700a) it3.next()).f58419b);
        }
        f58411e = kotlin.collections.y.m0(arrayList5);
        ArrayList arrayList6 = new ArrayList(kotlin.collections.s.m(linkedHashSetC));
        Iterator it4 = linkedHashSetC.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((a.C0700a) it4.next()).f58422e);
        }
        f58412f = kotlin.collections.y.m0(arrayList6);
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String desc9 = jvmPrimitiveType3.getDesc();
        kotlin.jvm.internal.i.e(desc9, "getDesc(...)");
        a.C0700a c0700aA4 = a.a("java/util/List", "removeAt", desc9, "Ljava/lang/Object;");
        f58413g = c0700aA4;
        String strConcat8 = "java/lang/".concat("Number");
        String desc10 = JvmPrimitiveType.BYTE.getDesc();
        kotlin.jvm.internal.i.e(desc10, "getDesc(...)");
        Pair pair10 = new Pair(a.a(strConcat8, "toByte", "", desc10), kotlin.reflect.jvm.internal.impl.name.f.i("byteValue"));
        String strConcat9 = "java/lang/".concat("Number");
        String desc11 = JvmPrimitiveType.SHORT.getDesc();
        kotlin.jvm.internal.i.e(desc11, "getDesc(...)");
        Pair pair11 = new Pair(a.a(strConcat9, "toShort", "", desc11), kotlin.reflect.jvm.internal.impl.name.f.i("shortValue"));
        String strConcat10 = "java/lang/".concat("Number");
        String desc12 = jvmPrimitiveType3.getDesc();
        kotlin.jvm.internal.i.e(desc12, "getDesc(...)");
        Pair pair12 = new Pair(a.a(strConcat10, "toInt", "", desc12), kotlin.reflect.jvm.internal.impl.name.f.i("intValue"));
        String strConcat11 = "java/lang/".concat("Number");
        String desc13 = JvmPrimitiveType.LONG.getDesc();
        kotlin.jvm.internal.i.e(desc13, "getDesc(...)");
        Pair pair13 = new Pair(a.a(strConcat11, "toLong", "", desc13), kotlin.reflect.jvm.internal.impl.name.f.i("longValue"));
        String strConcat12 = "java/lang/".concat("Number");
        String desc14 = JvmPrimitiveType.FLOAT.getDesc();
        kotlin.jvm.internal.i.e(desc14, "getDesc(...)");
        Pair pair14 = new Pair(a.a(strConcat12, "toFloat", "", desc14), kotlin.reflect.jvm.internal.impl.name.f.i("floatValue"));
        String strConcat13 = "java/lang/".concat("Number");
        String desc15 = JvmPrimitiveType.DOUBLE.getDesc();
        kotlin.jvm.internal.i.e(desc15, "getDesc(...)");
        Pair pair15 = new Pair(a.a(strConcat13, "toDouble", "", desc15), kotlin.reflect.jvm.internal.impl.name.f.i("doubleValue"));
        Pair pair16 = new Pair(c0700aA4, kotlin.reflect.jvm.internal.impl.name.f.i(LocalStorageAbility.API_REMOVE));
        String strConcat14 = "java/lang/".concat("CharSequence");
        String desc16 = jvmPrimitiveType3.getDesc();
        kotlin.jvm.internal.i.e(desc16, "getDesc(...)");
        String desc17 = JvmPrimitiveType.CHAR.getDesc();
        kotlin.jvm.internal.i.e(desc17, "getDesc(...)");
        Map mapI2 = kotlin.collections.i0.i(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(a.a(strConcat14, "get", desc16, desc17), kotlin.reflect.jvm.internal.impl.name.f.i("charAt")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicInteger"), JSModulePojo.LOAD, "", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("get")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicInteger"), "store", "I", "V"), kotlin.reflect.jvm.internal.impl.name.f.i("set")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicInteger"), "exchange", "I", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicInteger"), "fetchAndAdd", "I", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndAdd")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicInteger"), "addAndFetch", "I", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("addAndGet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLong"), JSModulePojo.LOAD, "", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("get")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLong"), "store", "J", "V"), kotlin.reflect.jvm.internal.impl.name.f.i("set")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLong"), "exchange", "J", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLong"), "fetchAndAdd", "J", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndAdd")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLong"), "addAndFetch", "J", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("addAndGet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicBoolean"), JSModulePojo.LOAD, "", "Z"), kotlin.reflect.jvm.internal.impl.name.f.i("get")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicBoolean"), "store", "Z", "V"), kotlin.reflect.jvm.internal.impl.name.f.i("set")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicBoolean"), "exchange", "Z", "Z"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicReference"), JSModulePojo.LOAD, "", "Ljava/lang/Object;"), kotlin.reflect.jvm.internal.impl.name.f.i("get")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicReference"), "store", "Ljava/lang/Object;", "V"), kotlin.reflect.jvm.internal.impl.name.f.i("set")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "loadAt", "I", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("get")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "storeAt", "II", "V"), kotlin.reflect.jvm.internal.impl.name.f.i("set")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "exchangeAt", "II", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), kotlin.reflect.jvm.internal.impl.name.f.i("compareAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndAdd")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), kotlin.reflect.jvm.internal.impl.name.f.i("addAndGet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "loadAt", "I", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("get")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "storeAt", "IJ", "V"), kotlin.reflect.jvm.internal.impl.name.f.i("set")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "exchangeAt", "IJ", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), kotlin.reflect.jvm.internal.impl.name.f.i("compareAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndAdd")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), kotlin.reflect.jvm.internal.impl.name.f.i("addAndGet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), kotlin.reflect.jvm.internal.impl.name.f.i("get")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), kotlin.reflect.jvm.internal.impl.name.f.i("set")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), kotlin.reflect.jvm.internal.impl.name.f.i("getAndSet")), new Pair(a.a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), kotlin.reflect.jvm.internal.impl.name.f.i("compareAndSet")));
        f58414h = mapI2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.h0.a(mapI2.size()));
        for (Map.Entry entry2 : mapI2.entrySet()) {
            linkedHashMap2.put(((a.C0700a) entry2.getKey()).f58422e, entry2.getValue());
        }
        f58415i = linkedHashMap2;
        ?? r1 = f58414h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r1.entrySet()) {
            a.C0700a c0700a = (a.C0700a) entry3.getKey();
            kotlin.reflect.jvm.internal.impl.name.f name = (kotlin.reflect.jvm.internal.impl.name.f) entry3.getValue();
            String classInternalName = c0700a.f58418a;
            String str2 = c0700a.f58420c;
            String str3 = c0700a.f58421d;
            kotlin.jvm.internal.i.f(classInternalName, "classInternalName");
            kotlin.jvm.internal.i.f(name, "name");
            String jvmDescriptor = name + '(' + str2 + ')' + str3;
            kotlin.jvm.internal.i.f(jvmDescriptor, "jvmDescriptor");
            linkedHashSet.add(classInternalName + '.' + jvmDescriptor);
        }
        Set setKeySet = f58414h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((a.C0700a) it5.next()).f58419b);
        }
        f58416j = hashSet;
        Set<Map.Entry> setEntrySet = f58414h.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(kotlin.collections.s.m(setEntrySet));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((a.C0700a) entry4.getKey()).f58419b, entry4.getValue()));
        }
        int iA = kotlin.collections.h0.a(kotlin.collections.s.m(arrayList7));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
        for (Pair pair17 : arrayList7) {
            linkedHashMap3.put((kotlin.reflect.jvm.internal.impl.name.f) pair17.getSecond(), (kotlin.reflect.jvm.internal.impl.name.f) pair17.getFirst());
        }
        f58417k = linkedHashMap3;
    }
}
