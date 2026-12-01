package com.soundcloud.android.crop;

import android.graphics.Bitmap;
import xi1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48703c;

    public /* synthetic */ f(Object obj, Object obj2, int i12) {
        this.f48701a = i12;
        this.f48703c = obj;
        this.f48702b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48701a) {
            case 0:
                CropImageActivity.access$900((CropImageActivity) this.f48703c, (Bitmap) this.f48702b);
                return;
            default:
                synchronized (((r) this.f48703c).f73085b) {
                    try {
                        xi1.c cVar = ((r) this.f48703c).f73086c;
                        if (cVar != null) {
                            cVar.a((xi1.g) this.f48702b);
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
