package com.soundcloud.android.crop;

import android.graphics.Bitmap;
import xi1.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((CropImageActivity) this.c).m.clear();
                ((Bitmap) this.b).recycle();
                return;
            default:
                synchronized (((s) this.c).b) {
                    try {
                        xi1.d dVar = ((s) this.c).c;
                        if (dVar != null) {
                            Exception excJ = ((xi1.g) this.b).j();
                            com.google.android.gms.common.internal.g.i(excJ);
                            dVar.onFailure(excJ);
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
