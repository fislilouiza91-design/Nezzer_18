package gl1;

import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f53754b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[][] f53755c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f53756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[][] f53757e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f53758a;

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        f53756d = iArr;
        iArr[0][32] = 1;
        for (int i12 = 65; i12 <= 90; i12++) {
            f53756d[0][i12] = i12 - 63;
        }
        f53756d[1][32] = 1;
        for (int i13 = 97; i13 <= 122; i13++) {
            f53756d[1][i13] = i13 - 95;
        }
        f53756d[2][32] = 1;
        for (int i14 = 48; i14 <= 57; i14++) {
            f53756d[2][i14] = i14 - 46;
        }
        int[] iArr2 = f53756d[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR};
        for (int i15 = 0; i15 < 28; i15++) {
            f53756d[3][iArr3[i15]] = i15;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 125};
        for (int i16 = 0; i16 < 31; i16++) {
            int i17 = iArr4[i16];
            if (i17 > 0) {
                f53756d[4][i17] = i16;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f53757e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f53757e;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public d(byte[] bArr) {
        this.f53758a = bArr;
    }

    public static LinkedList a(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            Iterator it2 = linkedList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    linkedList2.add(fVar);
                    break;
                }
                f fVar2 = (f) it2.next();
                if (fVar2.c(fVar)) {
                    break;
                }
                if (fVar.c(fVar2)) {
                    it2.remove();
                }
            }
        }
        return linkedList2;
    }
}
