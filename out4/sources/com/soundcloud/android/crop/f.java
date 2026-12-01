package com.soundcloud.android.crop;

import android.graphics.Bitmap;
import xi1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CropImageActivity.access$900((CropImageActivity) this.c, (Bitmap) this.b);
                return;
            default:
                synchronized (((r) this.c).b) {
                    try {
                        xi1.c cVar = ((r) this.c).c;
                        if (cVar != null) {
                            cVar.a((xi1.g) this.b);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }
}
