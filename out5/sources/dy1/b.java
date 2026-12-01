package dy1;

import android.util.Pair;
import java.util.ArrayList;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final String[] a = {"id: ", "event: ", "data: ", ": ", "retry: "};

    public static boolean a(byte[] bArr, byte[] bArr2, int i, int i2) {
        if (bArr == null && bArr2 == null) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != i2) {
            return false;
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (bArr[i3] != bArr2[i3 + i]) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList b(int i, byte[] bArr) {
        int i2;
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            for (int i3 = 0; i3 < i; i3 = i2 + 1) {
                i2 = i3;
                while (true) {
                    if (i2 >= i) {
                        i2 = -1;
                        break;
                    }
                    if (bArr[i2] == 10) {
                        TBSdkLog.d("mtopsdk.SSEProtocolParser", null, "[------indexOf] index = " + i2);
                        break;
                    }
                    i2++;
                }
                if (i2 == -1) {
                    i2 = i;
                }
                arrayList.add(new Pair(Integer.valueOf(i3), Integer.valueOf(i2 - i3)));
            }
        }
        return arrayList;
    }
}
