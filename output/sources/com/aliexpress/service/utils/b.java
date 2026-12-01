package com.aliexpress.service.utils;

import com.taobao.tao.image.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f39284a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F', 'G', 'H', Logger.LEVEL_I, 'J', 'K', Logger.LEVEL_L, 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', Logger.LEVEL_V, Logger.LEVEL_W, 'X', 'Y', 'Z', '-', '_'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f39285b = new HashMap(64);

    static {
        int i12 = 0;
        while (true) {
            char[] cArr = f39284a;
            if (i12 >= 64) {
                return;
            }
            f39285b.put(Character.valueOf(cArr[i12]), Integer.valueOf(i12));
            i12++;
        }
    }
}
