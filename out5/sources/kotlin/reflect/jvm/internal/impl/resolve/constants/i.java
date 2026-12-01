package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nConstantValueFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstantValueFactory.kt\norg/jetbrains/kotlin/resolve/constants/ConstantValueFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1617#2,9:104\n1869#2:113\n1870#2:115\n1626#2:116\n1#3:114\n*S KotlinDebug\n*F\n+ 1 ConstantValueFactory.kt\norg/jetbrains/kotlin/resolve/constants/ConstantValueFactory\n*L\n64#1:104,9\n64#1:113\n64#1:115\n64#1:116\n64#1:114\n*E\n"})
public final class i {

    @NotNull
    public static final i a = new i();

    public final b a(List list, h0 h0Var, PrimitiveType primitiveType) {
        List listI0 = kotlin.collections.y.i0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            g gVarB = b(it.next(), null);
            if (gVarB != null) {
                arrayList.add(gVarB);
            }
        }
        return h0Var != null ? new x(arrayList, h0Var.d.q(primitiveType)) : new b(arrayList, new h(primitiveType));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v23, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v29, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v34, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v39, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v45, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v50, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v55, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v58, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.reflect.jvm.internal.impl.resolve.constants.i] */
    @Nullable
    public final g b(@Nullable Object obj, @Nullable h0 h0Var) {
        ?? B;
        ?? B2;
        ?? B3;
        ?? B4;
        ?? B5;
        ?? B6;
        ?? B7;
        ?? B8;
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new u(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new n(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new s(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            Character ch = (Character) obj;
            ch.getClass();
            return new e(ch);
        }
        if (obj instanceof Float) {
            return new m(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            bool.getClass();
            return new c(bool);
        }
        if (obj instanceof String) {
            String value = (String) obj;
            kotlin.jvm.internal.i.f(value, "value");
            return new v(value);
        }
        int i = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            kotlin.jvm.internal.i.f(bArr, "<this>");
            int length = bArr.length;
            if (length == 0) {
                B8 = EmptyList.INSTANCE;
            } else if (length != 1) {
                B8 = new ArrayList(bArr.length);
                int length2 = bArr.length;
                while (i < length2) {
                    B8.add(Byte.valueOf(bArr[i]));
                    i++;
                }
            } else {
                B8 = kotlin.collections.q.b(Byte.valueOf(bArr[0]));
            }
            return a(B8, h0Var, PrimitiveType.BYTE);
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            kotlin.jvm.internal.i.f(sArr, "<this>");
            int length3 = sArr.length;
            if (length3 == 0) {
                B7 = EmptyList.INSTANCE;
            } else if (length3 != 1) {
                B7 = new ArrayList(sArr.length);
                int length4 = sArr.length;
                while (i < length4) {
                    B7.add(Short.valueOf(sArr[i]));
                    i++;
                }
            } else {
                B7 = kotlin.collections.q.b(Short.valueOf(sArr[0]));
            }
            return a(B7, h0Var, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            kotlin.jvm.internal.i.f(iArr, "<this>");
            int length5 = iArr.length;
            if (length5 == 0) {
                B6 = EmptyList.INSTANCE;
            } else if (length5 != 1) {
                B6 = new ArrayList(iArr.length);
                int length6 = iArr.length;
                while (i < length6) {
                    B6.add(Integer.valueOf(iArr[i]));
                    i++;
                }
            } else {
                B6 = kotlin.collections.q.b(Integer.valueOf(iArr[0]));
            }
            return a(B6, h0Var, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            kotlin.jvm.internal.i.f(jArr, "<this>");
            int length7 = jArr.length;
            if (length7 == 0) {
                B5 = EmptyList.INSTANCE;
            } else if (length7 != 1) {
                B5 = new ArrayList(jArr.length);
                int length8 = jArr.length;
                while (i < length8) {
                    B5.add(Long.valueOf(jArr[i]));
                    i++;
                }
            } else {
                B5 = kotlin.collections.q.b(Long.valueOf(jArr[0]));
            }
            return a(B5, h0Var, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            kotlin.jvm.internal.i.f(cArr, "<this>");
            int length9 = cArr.length;
            if (length9 == 0) {
                B4 = EmptyList.INSTANCE;
            } else if (length9 != 1) {
                B4 = new ArrayList(cArr.length);
                int length10 = cArr.length;
                while (i < length10) {
                    B4.add(Character.valueOf(cArr[i]));
                    i++;
                }
            } else {
                B4 = kotlin.collections.q.b(Character.valueOf(cArr[0]));
            }
            return a(B4, h0Var, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            kotlin.jvm.internal.i.f(fArr, "<this>");
            int length11 = fArr.length;
            if (length11 == 0) {
                B3 = EmptyList.INSTANCE;
            } else if (length11 != 1) {
                B3 = new ArrayList(fArr.length);
                int length12 = fArr.length;
                while (i < length12) {
                    B3.add(Float.valueOf(fArr[i]));
                    i++;
                }
            } else {
                B3 = kotlin.collections.q.b(Float.valueOf(fArr[0]));
            }
            return a(B3, h0Var, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            kotlin.jvm.internal.i.f(dArr, "<this>");
            int length13 = dArr.length;
            if (length13 == 0) {
                B2 = EmptyList.INSTANCE;
            } else if (length13 != 1) {
                B2 = new ArrayList(dArr.length);
                int length14 = dArr.length;
                while (i < length14) {
                    B2.add(Double.valueOf(dArr[i]));
                    i++;
                }
            } else {
                B2 = kotlin.collections.q.b(Double.valueOf(dArr[0]));
            }
            return a(B2, h0Var, PrimitiveType.DOUBLE);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new t(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.i.f(zArr, "<this>");
        int length15 = zArr.length;
        if (length15 == 0) {
            B = EmptyList.INSTANCE;
        } else if (length15 != 1) {
            B = new ArrayList(zArr.length);
            int length16 = zArr.length;
            while (i < length16) {
                B.add(Boolean.valueOf(zArr[i]));
                i++;
            }
        } else {
            B = kotlin.collections.q.b(Boolean.valueOf(zArr[0]));
        }
        return a(B, h0Var, PrimitiveType.BOOLEAN);
    }
}
