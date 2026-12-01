package com.soundcloud.android.crop;

import android.graphics.Bitmap;
import xi1.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48706c;

    public /* synthetic */ g(Object obj, Object obj2, int i12) {
        this.f48704a = i12;
        this.f48706c = obj;
        this.f48705b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48704a) {
            case 0:
                ((CropImageActivity) this.f48706c).f48656m.clear();
                ((Bitmap) this.f48705b).recycle();
                return;
            default:
                synchronized (((s) this.f48706c).f73088b) {
                    try {
                        xi1.d dVar = ((s) this.f48706c).f73089c;
                        if (dVar != null) {
                            Exception excJ = ((xi1.g) this.f48705b).j();
                            com.google.android.gms.common.internal.g.i(excJ);
                            dVar.onFailure(excJ);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
