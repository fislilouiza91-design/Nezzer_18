package androidx.profileinstaller;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import aq0.a0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3253a = {112, 114, 111, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f3254b = {112, 114, 109, 0};

    @NonNull
    public static byte[] a(@NonNull e[] eVarArr, @NonNull byte[] bArr) throws IOException {
        int length = 0;
        for (e eVar : eVarArr) {
            length += ((((eVar.f3244g * 2) + 7) & (-8)) / 8) + (eVar.f3242e * 2) + b(eVar.f3238a, eVar.f3239b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + eVar.f3243f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, l.f3257c)) {
            for (e eVar2 : eVarArr) {
                j(byteArrayOutputStream, eVar2, b(eVar2.f3238a, eVar2.f3239b, bArr));
                l(byteArrayOutputStream, eVar2);
                int[] iArr = eVar2.f3245h;
                int length2 = iArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length2) {
                    int i12 = iArr[i10];
                    f.f(byteArrayOutputStream, i12 - i11);
                    i10++;
                    i11 = i12;
                }
                k(byteArrayOutputStream, eVar2);
            }
        } else {
            for (e eVar3 : eVarArr) {
                j(byteArrayOutputStream, eVar3, b(eVar3.f3238a, eVar3.f3239b, bArr));
            }
            for (e eVar4 : eVarArr) {
                l(byteArrayOutputStream, eVar4);
                int[] iArr2 = eVar4.f3245h;
                int length3 = iArr2.length;
                int i13 = 0;
                int i14 = 0;
                while (i13 < length3) {
                    int i15 = iArr2[i13];
                    f.f(byteArrayOutputStream, i15 - i14);
                    i13++;
                    i14 = i15;
                }
                k(byteArrayOutputStream, eVar4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    @NonNull
    public static String b(@NonNull String str, @NonNull String str2, @NonNull byte[] bArr) {
        byte[] bArr2 = l.f3259e;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = l.f3258d;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return a0.b(m0.b.a(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(@NonNull ByteArrayInputStream byteArrayInputStream, int i10) throws IOException {
        int[] iArr = new int[i10];
        int iD = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iD += (int) f.d(byteArrayInputStream, 2);
            iArr[i11] = iD;
        }
        return iArr;
    }

    @NonNull
    public static e[] d(@NonNull FileInputStream fileInputStream, @NonNull byte[] bArr, @NonNull byte[] bArr2, e[] eVarArr) throws IOException {
        byte[] bArr3 = l.f3260f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, l.f3261g)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iD = (int) f.d(fileInputStream, 2);
            byte[] bArrC = f.c(fileInputStream, (int) f.d(fileInputStream, 4), (int) f.d(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
            try {
                e[] eVarArrF = f(byteArrayInputStream, bArr2, iD, eVarArr);
                byteArrayInputStream.close();
                return eVarArrF;
            } catch (Throwable th2) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (Arrays.equals(l.f3255a, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iD2 = (int) f.d(fileInputStream, 1);
        byte[] bArrC2 = f.c(fileInputStream, (int) f.d(fileInputStream, 4), (int) f.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrC2);
        try {
            e[] eVarArrE = e(byteArrayInputStream2, iD2, eVarArr);
            byteArrayInputStream2.close();
            return eVarArrE;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    @NonNull
    public static e[] e(@NonNull ByteArrayInputStream byteArrayInputStream, int i10, e[] eVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new e[0];
        }
        if (i10 != eVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iD = (int) f.d(byteArrayInputStream, 2);
            iArr[i11] = (int) f.d(byteArrayInputStream, 2);
            strArr[i11] = new String(f.b(byteArrayInputStream, iD), StandardCharsets.UTF_8);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            e eVar = eVarArr[i12];
            if (!eVar.f3239b.equals(strArr[i12])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            eVar.f3242e = i13;
            eVar.f3245h = c(byteArrayInputStream, i13);
        }
        return eVarArr;
    }

    @NonNull
    public static e[] f(@NonNull ByteArrayInputStream byteArrayInputStream, @NonNull byte[] bArr, int i10, e[] eVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new e[0];
        }
        if (i10 != eVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            f.d(byteArrayInputStream, 2);
            String str = new String(f.b(byteArrayInputStream, (int) f.d(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jD = f.d(byteArrayInputStream, 4);
            int iD = (int) f.d(byteArrayInputStream, 2);
            e eVar = null;
            if (eVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i12 = 0; i12 < eVarArr.length; i12++) {
                    if (eVarArr[i12].f3239b.equals(strSubstring)) {
                        eVar = eVarArr[i12];
                        break;
                    }
                }
            }
            if (eVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            eVar.f3241d = jD;
            int[] iArrC = c(byteArrayInputStream, iD);
            if (Arrays.equals(bArr, l.f3259e)) {
                eVar.f3242e = iD;
                eVar.f3245h = iArrC;
            }
        }
        return eVarArr;
    }

    @NonNull
    public static e[] g(@NonNull FileInputStream fileInputStream, @NonNull byte[] bArr, @NonNull String str) throws IOException {
        if (!Arrays.equals(bArr, l.f3256b)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iD = (int) f.d(fileInputStream, 1);
        byte[] bArrC = f.c(fileInputStream, (int) f.d(fileInputStream, 4), (int) f.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrC);
        try {
            e[] eVarArrH = h(byteArrayInputStream, str, iD);
            byteArrayInputStream.close();
            return eVarArrH;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @NonNull
    public static e[] h(@NonNull ByteArrayInputStream byteArrayInputStream, @NonNull String str, int i10) throws IOException {
        TreeMap<Integer, Integer> treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new e[0];
        }
        e[] eVarArr = new e[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iD = (int) f.d(byteArrayInputStream, 2);
            int iD2 = (int) f.d(byteArrayInputStream, 2);
            eVarArr[i11] = new e(str, new String(f.b(byteArrayInputStream, iD), StandardCharsets.UTF_8), f.d(byteArrayInputStream, 4), iD2, (int) f.d(byteArrayInputStream, 4), (int) f.d(byteArrayInputStream, 4), new int[iD2], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            e eVar = eVarArr[i12];
            int iAvailable = byteArrayInputStream.available() - eVar.f3243f;
            int iD3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = eVar.f3246i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iD3 += (int) f.d(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iD3), 1);
                for (int iD4 = (int) f.d(byteArrayInputStream, 2); iD4 > 0; iD4--) {
                    f.d(byteArrayInputStream, 2);
                    int iD5 = (int) f.d(byteArrayInputStream, 1);
                    if (iD5 != 6 && iD5 != 7) {
                        while (iD5 > 0) {
                            f.d(byteArrayInputStream, 1);
                            for (int iD6 = (int) f.d(byteArrayInputStream, 1); iD6 > 0; iD6--) {
                                f.d(byteArrayInputStream, 2);
                            }
                            iD5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            eVar.f3245h = c(byteArrayInputStream, eVar.f3242e);
            int i13 = eVar.f3244g;
            BitSet bitSetValueOf = BitSet.valueOf(f.b(byteArrayInputStream, (((i13 * 2) + 7) & (-8)) / 8));
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = bitSetValueOf.get(i14) ? 2 : 0;
                if (bitSetValueOf.get(i14 + i13)) {
                    i15 |= 4;
                }
                if (i15 != 0) {
                    Integer num = treeMap.get(Integer.valueOf(i14));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i14), Integer.valueOf(i15 | num.intValue()));
                }
            }
        }
        return eVarArr;
    }

    public static boolean i(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull byte[] bArr, @NonNull e[] eVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = l.f3255a;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = l.f3256b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(eVarArr, bArr3);
                f.e(byteArrayOutputStream, eVarArr.length, 1);
                f.e(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrA2 = f.a(bArrA);
                f.e(byteArrayOutputStream, bArrA2.length, 4);
                byteArrayOutputStream.write(bArrA2);
                return true;
            }
            byte[] bArr4 = l.f3258d;
            if (Arrays.equals(bArr, bArr4)) {
                f.e(byteArrayOutputStream, eVarArr.length, 1);
                for (e eVar : eVarArr) {
                    int size = eVar.f3246i.size() * 4;
                    String strB = b(eVar.f3238a, eVar.f3239b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    f.f(byteArrayOutputStream, strB.getBytes(charset).length);
                    f.f(byteArrayOutputStream, eVar.f3245h.length);
                    f.e(byteArrayOutputStream, size, 4);
                    f.e(byteArrayOutputStream, eVar.f3240c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator<Integer> it = eVar.f3246i.keySet().iterator();
                    while (it.hasNext()) {
                        f.f(byteArrayOutputStream, it.next().intValue());
                        f.f(byteArrayOutputStream, 0);
                    }
                    for (int i10 : eVar.f3245h) {
                        f.f(byteArrayOutputStream, i10);
                    }
                }
                return true;
            }
            byte[] bArr5 = l.f3257c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA3 = a(eVarArr, bArr5);
                f.e(byteArrayOutputStream, eVarArr.length, 1);
                f.e(byteArrayOutputStream, bArrA3.length, 4);
                byte[] bArrA4 = f.a(bArrA3);
                f.e(byteArrayOutputStream, bArrA4.length, 4);
                byteArrayOutputStream.write(bArrA4);
                return true;
            }
            byte[] bArr6 = l.f3259e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            f.f(byteArrayOutputStream, eVarArr.length);
            for (e eVar2 : eVarArr) {
                String strB2 = b(eVar2.f3238a, eVar2.f3239b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                f.f(byteArrayOutputStream, strB2.getBytes(charset2).length);
                TreeMap<Integer, Integer> treeMap = eVar2.f3246i;
                f.f(byteArrayOutputStream, treeMap.size());
                f.f(byteArrayOutputStream, eVar2.f3245h.length);
                f.e(byteArrayOutputStream, eVar2.f3240c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator<Integer> it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    f.f(byteArrayOutputStream, it2.next().intValue());
                }
                for (int i11 : eVar2.f3245h) {
                    f.f(byteArrayOutputStream, i11);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            f.f(byteArrayOutputStream2, eVarArr.length);
            int i12 = 2;
            for (e eVar3 : eVarArr) {
                f.e(byteArrayOutputStream2, eVar3.f3240c, 4);
                f.e(byteArrayOutputStream2, eVar3.f3241d, 4);
                f.e(byteArrayOutputStream2, eVar3.f3244g, 4);
                String strB3 = b(eVar3.f3238a, eVar3.f3239b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                f.f(byteArrayOutputStream2, length2);
                i12 = i12 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i12 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray.length);
            }
            m mVar = new m(FileSectionType.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(mVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i13 = 0;
            for (int i14 = 0; i14 < eVarArr.length; i14++) {
                try {
                    e eVar4 = eVarArr[i14];
                    f.f(byteArrayOutputStream3, i14);
                    f.f(byteArrayOutputStream3, eVar4.f3242e);
                    i13 = i13 + 4 + (eVar4.f3242e * 2);
                    int[] iArr = eVar4.f3245h;
                    int length3 = iArr.length;
                    int i15 = 0;
                    int i16 = 0;
                    while (i15 < length3) {
                        int i17 = iArr[i15];
                        f.f(byteArrayOutputStream3, i17 - i16);
                        i15++;
                        i16 = i17;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i13 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray2.length);
            }
            m mVar2 = new m(FileSectionType.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(mVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i18 = 0;
            int i19 = 0;
            while (i18 < eVarArr.length) {
                try {
                    e eVar5 = eVarArr[i18];
                    Iterator<Map.Entry<Integer, Integer>> it3 = eVar5.f3246i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= it3.next().getValue().intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream5, eVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream6, eVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            f.f(byteArrayOutputStream4, i18);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i20 = i19 + 6;
                            ArrayList arrayList4 = arrayList3;
                            f.e(byteArrayOutputStream4, length4, 4);
                            f.f(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i19 = i20 + length4;
                            i18++;
                            arrayList3 = arrayList4;
                        } catch (Throwable th4) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th6;
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                            throw th6;
                        }
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th8;
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                        throw th8;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i19 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i19 + ", does not match actual size " + byteArray5.length);
            }
            m mVar3 = new m(FileSectionType.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(mVar3);
            long j10 = 4;
            long size2 = j10 + j10 + 4 + ((long) (arrayList2.size() * 16));
            f.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i21 = 0;
            while (i21 < arrayList2.size()) {
                m mVar4 = (m) arrayList2.get(i21);
                f.e(byteArrayOutputStream, mVar4.f3262a.getValue(), 4);
                f.e(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = mVar4.f3263b;
                if (mVar4.f3264c) {
                    long length5 = bArr7.length;
                    byte[] bArrA5 = f.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrA5);
                    f.e(byteArrayOutputStream, bArrA5.length, 4);
                    f.e(byteArrayOutputStream, length5, 4);
                    length = bArrA5.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    f.e(byteArrayOutputStream, bArr7.length, 4);
                    f.e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i21++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i22));
            }
            return true;
        } catch (Throwable th10) {
            try {
                byteArrayOutputStream2.close();
                throw th10;
            } catch (Throwable th11) {
                th10.addSuppressed(th11);
                throw th10;
            }
        }
    }

    public static void j(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull e eVar, @NonNull String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        f.f(byteArrayOutputStream, str.getBytes(charset).length);
        f.f(byteArrayOutputStream, eVar.f3242e);
        f.e(byteArrayOutputStream, eVar.f3243f, 4);
        f.e(byteArrayOutputStream, eVar.f3240c, 4);
        f.e(byteArrayOutputStream, eVar.f3244g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull e eVar) throws IOException {
        byte[] bArr = new byte[(((eVar.f3244g * 2) + 7) & (-8)) / 8];
        for (Map.Entry<Integer, Integer> entry : eVar.f3246i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                int i10 = iIntValue / 8;
                bArr[i10] = (byte) (bArr[i10] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i11 = iIntValue + eVar.f3244g;
                int i12 = i11 / 8;
                bArr[i12] = (byte) ((1 << (i11 % 8)) | bArr[i12]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(@NonNull ByteArrayOutputStream byteArrayOutputStream, @NonNull e eVar) throws IOException {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : eVar.f3246i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                f.f(byteArrayOutputStream, iIntValue - i10);
                f.f(byteArrayOutputStream, 0);
                i10 = iIntValue;
            }
        }
    }
}
