package com.google.protobuf.nano;

import androidx.core.os.l;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static final Charset a = Charset.forName("UTF-8");
    public static final Object b;

    static {
        Charset.forName("ISO-8859-1");
        b = new Object();
    }

    public static int a(int i, int i2, Map map) {
        int iH = CodedOutputByteBufferNano.h(i);
        int iE = 0;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iA = CodedOutputByteBufferNano.a(2, i2, value) + CodedOutputByteBufferNano.a(1, 9, key);
            iE += CodedOutputByteBufferNano.e(iA) + iH + iA;
        }
        return iE;
    }

    public static final Map b(a aVar, Map map, int i, int i2) throws IOException {
        if (map == null) {
            map = new HashMap();
        }
        int iH = aVar.h();
        if (iH < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i3 = iH + aVar.e;
        int i4 = aVar.g;
        if (i3 > i4) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        aVar.g = i3;
        int i5 = aVar.c + aVar.d;
        aVar.c = i5;
        if (i5 > i3) {
            int i6 = i5 - i3;
            aVar.d = i6;
            aVar.c = i5 - i6;
        } else {
            aVar.d = 0;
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
            } else if (iK == i2) {
                if (i == 11) {
                    aVar.b((c) serializableC);
                } else {
                    serializableC = aVar.c(i);
                }
            } else if (!aVar.l(iK)) {
                break;
            }
        }
        if (aVar.f != 0) {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
        aVar.g = i4;
        int i7 = aVar.c + aVar.d;
        aVar.c = i7;
        if (i7 > i4) {
            int i8 = i7 - i4;
            aVar.d = i8;
            aVar.c = i7 - i8;
        } else {
            aVar.d = 0;
        }
        if (serializableC2 == null) {
            serializableC2 = c(9);
        }
        if (serializableC == null) {
            serializableC = c(i);
        }
        map.put(serializableC2, serializableC);
        return map;
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [byte[], java.io.Serializable] */
    public static Serializable c(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(0.0d);
            case 2:
                return Float.valueOf(BitmapDescriptorFactory.HUE_RED);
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
                throw new IllegalArgumentException(l.c(i, "Type: ", " is not a primitive type."));
            case 12:
                return e.b;
        }
    }

    public static void d(CodedOutputByteBufferNano codedOutputByteBufferNano, Map map, int i, int i2) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iA = CodedOutputByteBufferNano.a(2, i2, value) + CodedOutputByteBufferNano.a(1, 9, key);
            codedOutputByteBufferNano.w(i, 2);
            codedOutputByteBufferNano.t(iA);
            codedOutputByteBufferNano.m(1, 9, key);
            codedOutputByteBufferNano.m(2, i2, value);
        }
    }
}
