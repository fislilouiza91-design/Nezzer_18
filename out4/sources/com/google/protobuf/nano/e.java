package com.google.protobuf.nano;

import androidx.core.app.q;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static final String[] a = new String[0];
    public static final byte[] b = new byte[0];

    public static final int a(a aVar, int i) throws IOException {
        int i2 = aVar.e;
        int i3 = aVar.b;
        int i4 = i2 - i3;
        aVar.l(i);
        int i5 = 1;
        while (aVar.k() == i) {
            aVar.l(i);
            i5++;
        }
        if (i4 > aVar.e - i3) {
            StringBuilder sbA = q.a(i4, "Position ", " is beyond current ");
            sbA.append(aVar.e - i3);
            throw new IllegalArgumentException(sbA.toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i4, "Bad position "));
        }
        aVar.e = i3 + i4;
        return i5;
    }
}
