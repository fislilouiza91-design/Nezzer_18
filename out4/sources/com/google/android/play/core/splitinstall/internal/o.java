package com.google.android.play.core.splitinstall.internal;

import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o {
    public static m a() {
        switch (Build.VERSION.SDK_INT) {
            case 21:
                return new t();
            case 22:
                return new u3.n();
            case 23:
                return new x();
            case 24:
                return new y();
            case 25:
                return new a0();
            case 26:
                return new c0();
            case 27:
                if (Build.VERSION.PREVIEW_SDK_INT == 0) {
                    return new d0();
                }
                break;
        }
        return new f0();
    }
}
