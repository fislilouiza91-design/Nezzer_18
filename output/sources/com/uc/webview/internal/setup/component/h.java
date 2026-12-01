package com.uc.webview.internal.setup.component;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h {
    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        r1[] r1VarArr = s1.f49600a;
        for (int i12 = 0; i12 < 5; i12++) {
            r1 r1Var = r1VarArr[i12];
        }
        int[][] iArr = {new int[]{1, 2}, new int[]{3, 4}, new int[]{101, 109}, new int[]{102, 108}};
        for (int i13 = 0; i13 < 4; i13++) {
            int[] iArr2 = iArr[i13];
            if (iArr2 != null) {
                for (int i14 : iArr2) {
                    arrayList.add(l1.b(i14));
                }
            }
        }
        return arrayList;
    }
}
