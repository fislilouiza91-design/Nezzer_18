package com.google.protobuf.nano;

import androidx.core.app.q;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f46622a = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f46623b = new byte[0];

    public static final int a(a aVar, int i12) throws IOException {
        int i13 = aVar.f46616e;
        int i14 = aVar.f46613b;
        int i15 = i13 - i14;
        aVar.l(i12);
        int i16 = 1;
        while (aVar.k() == i12) {
            aVar.l(i12);
            i16++;
        }
        if (i15 > aVar.f46616e - i14) {
            StringBuilder sbA = q.a(i15, "Position ", " is beyond current ");
            sbA.append(aVar.f46616e - i14);
            throw new IllegalArgumentException(sbA.toString());
        }
        if (i15 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i15, "Bad position "));
        }
        aVar.f46616e = i14 + i15;
        return i16;
    }
}
