package com.uc.webview.internal.setup.component;

import com.uc.crashsdk.export.ExitType;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h {
    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        r1[] r1VarArr = s1.a;
        for (int i = 0; i < 5; i++) {
            r1 r1Var = r1VarArr[i];
        }
        int[][] iArr = {new int[]{1, 2}, new int[]{3, 4}, new int[]{101, ExitType.UNEXP_REASON_CRASH_NATIVE}, new int[]{102, ExitType.UNEXP_REASON_CRASH_JAVA}};
        for (int i2 = 0; i2 < 4; i2++) {
            int[] iArr2 = iArr[i2];
            if (iArr2 != null) {
                for (int i3 : iArr2) {
                    arrayList.add(l1.b(i3));
                }
            }
        }
        return arrayList;
    }
}
