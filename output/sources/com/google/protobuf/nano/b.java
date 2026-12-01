package com.google.protobuf.nano;

import androidx.core.os.l;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f46620a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f46621b;

    static {
        Charset.forName("ISO-8859-1");
        f46621b = new Object();
    }

    public static int a(int i12, int i13, Map map) {
        int iH = CodedOutputByteBufferNano.h(i12);
        int iE = 0;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iA = CodedOutputByteBufferNano.a(2, i13, value) + CodedOutputByteBufferNano.a(1, 9, key);
            iE += CodedOutputByteBufferNano.e(iA) + iH + iA;
        }
        return iE;
    }

    public static final Map b(a aVar, Map map, int i12, int i13) throws IOException {
        if (map == null) {
            map = new HashMap();
        }
        int iH = aVar.h();
        if (iH < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i14 = iH + aVar.f46616e;
        int i15 = aVar.f46618g;
        if (i14 > i15) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        aVar.f46618g = i14;
        int i16 = aVar.f46614c + aVar.f46615d;
        aVar.f46614c = i16;
        if (i16 > i14) {
            int i17 = i16 - i14;
            aVar.f46615d = i17;
            aVar.f46614c = i16 - i17;
        } else {
            aVar.f46615d = 0;
        }
        Serializable serializableC = null;
        Serializable serializableC2 = null;
        while (true) {
            int iK = aVar.k();
            if (iK == 0) {
                break;
            }
            if (iK == 10) {
                serializableC2 = aVar.c(9);
            } else if (iK == i13) {
                if (i12 == 11) {
                    aVar.b((c) serializableC);
                } else {
                    serializableC = aVar.c(i12);
                }
            } else if (!aVar.l(iK)) {
                break;
            }
        }
        if (aVar.f46617f != 0) {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
        aVar.f46618g = i15;
        int i18 = aVar.f46614c + aVar.f46615d;
        aVar.f46614c = i18;
        if (i18 > i15) {
            int i19 = i18 - i15;
            aVar.f46615d = i19;
            aVar.f46614c = i18 - i19;
        } else {
            aVar.f46615d = 0;
        }
        if (serializableC2 == null) {
            serializableC2 = c(9);
        }
        if (serializableC == null) {
            serializableC = c(i12);
        }
        map.put(serializableC2, serializableC);
        return map;
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [byte[], java.io.Serializable] */
    public static Serializable c(int i12) {
        switch (i12) {
            case 1:
                return Double.valueOf(0.0d);
            case 2:
                return Float.valueOf(0.0f);
            case 3:
            case 4:
            case 6:
            case 16:
            case 18:
                return 0L;
            case 5:
            case 7:
            case 13:
            case 14:
            case 15:
            case 17:
                return 0;
            case 8:
                return Boolean.FALSE;
            case 9:
                return "";
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException(l.c(i12, "Type: ", " is not a primitive type."));
            case 12:
                return e.f46623b;
        }
    }

    public static void d(CodedOutputByteBufferNano codedOutputByteBufferNano, Map map, int i12, int i13) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iA = CodedOutputByteBufferNano.a(2, i13, value) + CodedOutputByteBufferNano.a(1, 9, key);
            codedOutputByteBufferNano.w(i12, 2);
            codedOutputByteBufferNano.t(iA);
            codedOutputByteBufferNano.m(1, 9, key);
            codedOutputByteBufferNano.m(2, i13, value);
        }
    }
}
