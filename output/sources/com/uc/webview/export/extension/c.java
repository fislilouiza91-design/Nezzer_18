package com.uc.webview.export.extension;

import com.uc.webview.base.KeyIdMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[][] f49301a;

    static {
        int[][] iArr = KeyIdMap.f49145c;
        int[] iArr2 = iArr[0];
        int[] iArr3 = {iArr2[0], iArr2[1]};
        int[] iArr4 = iArr[1];
        int[] iArr5 = {iArr4[0], iArr4[1]};
        int[] iArr6 = iArr[2];
        int[] iArr7 = {iArr6[0], iArr6[1]};
        int i12 = iArr[3][0];
        int[] iArr8 = iArr[4];
        int i13 = iArr8[1];
        f49301a = new int[][]{iArr3, iArr5, iArr7, new int[]{i12, i13}, new int[]{iArr8[0], i13}};
    }
}
