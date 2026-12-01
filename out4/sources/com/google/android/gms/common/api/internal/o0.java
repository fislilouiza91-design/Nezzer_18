package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zak;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public o0(zact zactVar, zak zakVar) {
        this.c = zactVar;
        this.b = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zact.zad((zact) this.c, (zak) this.b);
                break;
            default:
                ze1.b bVar = (ze1.b) this.c;
                boolean zA = bVar.a.a(((ye1.a) this.b).a);
                aa0.t0.a();
                if (!zA) {
                    System.err.println("a_a, surgeon, apply p failed, clear p.");
                    bVar.e();
                } else {
                    System.out.println("a_a, surgeon, apply p success.");
                }
                break;
        }
    }

    public o0(ze1.b bVar, ye1.a aVar, com.ahe.android.hybridengine.animation.m0 m0Var) {
        this.c = bVar;
        this.b = aVar;
    }
}
