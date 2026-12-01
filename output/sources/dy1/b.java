package dy1;

import android.util.Pair;
import java.util.ArrayList;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f51800a = {"id: ", "event: ", "data: ", ": ", "retry: "};

    public static boolean a(byte[] bArr, byte[] bArr2, int i12, int i13) {
        if (bArr == null && bArr2 == null) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != i13) {
            return false;
        }
        for (int i14 = 0; i14 < bArr.length; i14++) {
            if (bArr[i14] != bArr2[i14 + i12]) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList b(int i12, byte[] bArr) {
        int i13;
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            for (int i14 = 0; i14 < i12; i14 = i13 + 1) {
                i13 = i14;
                while (true) {
                    if (i13 >= i12) {
                        i13 = -1;
                        break;
                    }
                    if (bArr[i13] == 10) {
                        TBSdkLog.d("mtopsdk.SSEProtocolParser", null, "[------indexOf] index = " + i13);
                        break;
                    }
                    i13++;
                }
                if (i13 == -1) {
                    i13 = i12;
                }
                arrayList.add(new Pair(Integer.valueOf(i14), Integer.valueOf(i13 - i14)));
            }
        }
        return arrayList;
    }
}
