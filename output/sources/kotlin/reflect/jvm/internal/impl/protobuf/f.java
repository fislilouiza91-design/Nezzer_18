package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.f.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f59054d = new f(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59057c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f59055a = new r(16);

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f59059b;

        static {
            int[] iArr = new int[WireFormat$FieldType.values().length];
            f59059b = iArr;
            try {
                iArr[WireFormat$FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59059b[WireFormat$FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59059b[WireFormat$FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59059b[WireFormat$FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59059b[WireFormat$FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59059b[WireFormat$FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59059b[WireFormat$FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f59059b[WireFormat$FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f59059b[WireFormat$FieldType.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f59059b[WireFormat$FieldType.BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f59059b[WireFormat$FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f59059b[WireFormat$FieldType.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f59059b[WireFormat$FieldType.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f59059b[WireFormat$FieldType.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f59059b[WireFormat$FieldType.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f59059b[WireFormat$FieldType.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f59059b[WireFormat$FieldType.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f59059b[WireFormat$FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat$JavaType.values().length];
            f59058a = iArr2;
            try {
                iArr2[WireFormat$JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f59058a[WireFormat$JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f59058a[WireFormat$JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f59058a[WireFormat$JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f59058a[WireFormat$JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f59058a[WireFormat$JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f59058a[WireFormat$JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f59058a[WireFormat$JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f59058a[WireFormat$JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public interface b<T extends b<T>> extends Comparable<T> {
        GeneratedMessageLite.b c(m.a aVar, m mVar);

        WireFormat$JavaType e();

        boolean f();

        WireFormat$FieldType g();

        int getNumber();

        boolean isPacked();
    }

    public f() {
    }

    public static int c(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        int iE;
        int size;
        switch (a.f59059b[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                return 8;
            case 2:
                ((Float) obj).getClass();
                return 4;
            case 3:
                return CodedOutputStream.f(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.f(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.c(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                return 8;
            case 7:
                ((Integer) obj).getClass();
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                return 1;
            case 9:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return CodedOutputStream.e(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e12) {
                    throw new RuntimeException("UTF-8 not supported.", e12);
                }
            case 10:
                if (!(obj instanceof c)) {
                    byte[] bArr = (byte[]) obj;
                    return CodedOutputStream.e(bArr.length) + bArr.length;
                }
                c cVar = (c) obj;
                iE = CodedOutputStream.e(cVar.size());
                size = cVar.size();
                break;
                break;
            case 11:
                return CodedOutputStream.e(((Integer) obj).intValue());
            case 12:
                ((Integer) obj).getClass();
                return 4;
            case 13:
                ((Long) obj).getClass();
                return 8;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return CodedOutputStream.e((iIntValue >> 31) ^ (iIntValue << 1));
            case 15:
                long jLongValue = ((Long) obj).longValue();
                return CodedOutputStream.f((jLongValue >> 63) ^ (jLongValue << 1));
            case 16:
                return ((m) obj).getSerializedSize();
            case 17:
                if (!(obj instanceof h)) {
                    iE = ((m) obj).getSerializedSize();
                    size = CodedOutputStream.e(iE);
                } else {
                    h hVar = (h) obj;
                    hVar.getClass();
                    iE = hVar.f59063a.getSerializedSize();
                    size = CodedOutputStream.e(iE);
                }
                break;
            case 18:
                return obj instanceof g.a ? CodedOutputStream.c(((g.a) obj).getNumber()) : CodedOutputStream.c(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return size + iE;
    }

    public static int d(b<?> bVar, Object obj) {
        int iG;
        int iC;
        WireFormat$FieldType wireFormat$FieldTypeG = bVar.g();
        int number = bVar.getNumber();
        if (bVar.f()) {
            int iC2 = 0;
            if (!bVar.isPacked()) {
                for (Object obj2 : (List) obj) {
                    int iG2 = CodedOutputStream.g(number);
                    if (wireFormat$FieldTypeG == WireFormat$FieldType.GROUP) {
                        iG2 *= 2;
                    }
                    iC2 += c(wireFormat$FieldTypeG, obj2) + iG2;
                }
                return iC2;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iC2 += c(wireFormat$FieldTypeG, it.next());
            }
            iG = CodedOutputStream.g(number) + iC2;
            iC = CodedOutputStream.e(iC2);
        } else {
            iG = CodedOutputStream.g(number);
            if (wireFormat$FieldTypeG == WireFormat$FieldType.GROUP) {
                iG *= 2;
            }
            iC = c(wireFormat$FieldTypeG, obj);
        }
        return iC + iG;
    }

    public static boolean f(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.e() != WireFormat$JavaType.MESSAGE) {
            return true;
        }
        if (bVar.f()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((m) it.next()).isInitialized()) {
                    return false;
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (value instanceof m) {
            return ((m) value).isInitialized();
        }
        if (value instanceof h) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static Object i(d dVar, WireFormat$FieldType wireFormat$FieldType) throws IOException {
        switch (a.f59059b[wireFormat$FieldType.ordinal()]) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(dVar.j()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(dVar.i()));
            case 3:
                return Long.valueOf(dVar.l());
            case 4:
                return Long.valueOf(dVar.l());
            case 5:
                return Integer.valueOf(dVar.k());
            case 6:
                return Long.valueOf(dVar.j());
            case 7:
                return Integer.valueOf(dVar.i());
            case 8:
                return Boolean.valueOf(dVar.l() != 0);
            case 9:
                int iK = dVar.k();
                int i12 = dVar.f59042b;
                int i13 = dVar.f59044d;
                if (iK > i12 - i13 || iK <= 0) {
                    return iK == 0 ? "" : new String(dVar.h(iK), "UTF-8");
                }
                String str = new String(dVar.f59041a, i13, iK, "UTF-8");
                dVar.f59044d += iK;
                return str;
            case 10:
                return dVar.e();
            case 11:
                return Integer.valueOf(dVar.k());
            case 12:
                return Integer.valueOf(dVar.i());
            case 13:
                return Long.valueOf(dVar.j());
            case 14:
                int iK2 = dVar.k();
                return Integer.valueOf((-(iK2 & 1)) ^ (iK2 >>> 1));
            case 15:
                long jL = dVar.l();
                return Long.valueOf((-(jL & 1)) ^ (jL >>> 1));
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public static void k(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        obj.getClass();
        boolean z12 = true;
        boolean z13 = false;
        switch (a.f59058a[wireFormat$FieldType.getJavaType().ordinal()]) {
            case 1:
                z13 = obj instanceof Integer;
                break;
            case 2:
                z13 = obj instanceof Long;
                break;
            case 3:
                z13 = obj instanceof Float;
                break;
            case 4:
                z13 = obj instanceof Double;
                break;
            case 5:
                z13 = obj instanceof Boolean;
                break;
            case 6:
                z13 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof c) && !(obj instanceof byte[])) {
                    z12 = false;
                }
                z13 = z12;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof g.a)) {
                    z12 = false;
                }
                z13 = z12;
                break;
            case 9:
                if (!(obj instanceof m) && !(obj instanceof h)) {
                    z12 = false;
                }
                z13 = z12;
                break;
        }
        if (!z13) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void l(CodedOutputStream codedOutputStream, WireFormat$FieldType wireFormat$FieldType, int i12, Object obj) throws IOException {
        if (wireFormat$FieldType != WireFormat$FieldType.GROUP) {
            codedOutputStream.v(i12, wireFormat$FieldType.getWireType());
            m(codedOutputStream, wireFormat$FieldType, obj);
        } else {
            codedOutputStream.v(i12, 3);
            ((m) obj).writeTo(codedOutputStream);
            codedOutputStream.v(i12, 4);
        }
    }

    public static void m(CodedOutputStream codedOutputStream, WireFormat$FieldType wireFormat$FieldType, Object obj) throws IOException {
        switch (a.f59059b[wireFormat$FieldType.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                codedOutputStream.getClass();
                codedOutputStream.s(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                codedOutputStream.getClass();
                codedOutputStream.r(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                codedOutputStream.u(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.u(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.m(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.s(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.r(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.o(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 9:
                codedOutputStream.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                codedOutputStream.t(bytes.length);
                codedOutputStream.q(bytes);
                break;
            case 10:
                if (!(obj instanceof c)) {
                    byte[] bArr = (byte[]) obj;
                    codedOutputStream.getClass();
                    codedOutputStream.t(bArr.length);
                    codedOutputStream.q(bArr);
                } else {
                    c cVar = (c) obj;
                    codedOutputStream.getClass();
                    codedOutputStream.t(cVar.size());
                    codedOutputStream.p(cVar);
                }
                break;
            case 11:
                codedOutputStream.t(((Integer) obj).intValue());
                break;
            case 12:
                codedOutputStream.r(((Integer) obj).intValue());
                break;
            case 13:
                codedOutputStream.s(((Long) obj).longValue());
                break;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                codedOutputStream.t((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 15:
                long jLongValue = ((Long) obj).longValue();
                codedOutputStream.u((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 16:
                codedOutputStream.getClass();
                ((m) obj).writeTo(codedOutputStream);
                break;
            case 17:
                m mVar = (m) obj;
                codedOutputStream.getClass();
                codedOutputStream.t(mVar.getSerializedSize());
                mVar.writeTo(codedOutputStream);
                break;
            case 18:
                if (!(obj instanceof g.a)) {
                    codedOutputStream.m(((Integer) obj).intValue());
                } else {
                    codedOutputStream.m(((g.a) obj).getNumber());
                }
                break;
        }
    }

    public final void a(GeneratedMessageLite.d dVar, Object obj) {
        List arrayList;
        if (!dVar.f59026d) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        k(dVar.f59025c, obj);
        Object objE = e(dVar);
        if (objE == null) {
            arrayList = new ArrayList();
            this.f59055a.f(dVar, arrayList);
        } else {
            arrayList = (List) objE;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final f<FieldDescriptorType> clone() {
        r rVar;
        f<FieldDescriptorType> fVar = new f<>();
        int i12 = 0;
        while (true) {
            rVar = this.f59055a;
            if (i12 >= rVar.f59086b.size()) {
                break;
            }
            s<K, V>.b bVar = rVar.f59086b.get(i12);
            fVar.j((b) bVar.getKey(), bVar.getValue());
            i12++;
        }
        for (Map.Entry<Object, Object> entry : rVar.d()) {
            fVar.j((b) entry.getKey(), entry.getValue());
        }
        fVar.f59057c = this.f59057c;
        return fVar;
    }

    public final Object e(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f59055a.get(fielddescriptortype);
        return obj instanceof h ? ((h) obj).a() : obj;
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.util.List] */
    public final void g() {
        if (this.f59056b) {
            return;
        }
        r rVar = this.f59055a;
        if (!rVar.f59088d) {
            for (int i12 = 0; i12 < rVar.f59086b.size(); i12++) {
                s<K, V>.b bVar = rVar.f59086b.get(i12);
                if (((b) bVar.getKey()).f()) {
                    bVar.setValue(Collections.unmodifiableList((List) bVar.getValue()));
                }
            }
            for (Map.Entry<Object, Object> entry : rVar.d()) {
                if (((b) entry.getKey()).f()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!rVar.f59088d) {
            rVar.f59087c = rVar.f59087c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(rVar.f59087c);
            rVar.f59088d = true;
        }
        this.f59056b = true;
    }

    public final void h(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof h) {
            value = ((h) value).a();
        }
        boolean zF = key.f();
        r rVar = this.f59055a;
        if (zF) {
            Object objE = e(key);
            if (objE == null) {
                objE = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) objE;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            rVar.f(key, objE);
            return;
        }
        if (key.e() != WireFormat$JavaType.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            rVar.f(key, value);
            return;
        }
        Object objE2 = e(key);
        if (objE2 != null) {
            rVar.f(key, key.c(((m) objE2).toBuilder(), (m) value).build());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        rVar.f(key, value);
    }

    public final void j(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.f()) {
            k(fielddescriptortype.g(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k(fielddescriptortype.g(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof h) {
            this.f59057c = true;
        }
        this.f59055a.f(fielddescriptortype, obj);
    }

    public f(int i12) {
        g();
    }
}
