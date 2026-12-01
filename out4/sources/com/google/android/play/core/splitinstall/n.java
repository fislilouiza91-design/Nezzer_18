package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.splitinstall.internal.a1;
import com.google.android.play.core.splitinstall.internal.t0;
import com.google.android.play.core.splitinstall.internal.u0;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends a1 {
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ t0 d;
    public final /* synthetic */ xi1.h e;
    public final /* synthetic */ q f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, xi1.h hVar, ArrayList arrayList, ArrayList arrayList2, t0 t0Var, xi1.h hVar2) {
        super(hVar);
        this.f = qVar;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = t0Var;
        this.e = hVar2;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        xi1.h hVar = this.e;
        q qVar = this.f;
        t0 t0Var = this.d;
        ArrayList arrayList = this.b;
        ArrayList arrayListB = q.b(arrayList);
        ArrayList<String> arrayList2 = this.c;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        for (String str : arrayList2) {
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            arrayList3.add(bundle);
        }
        arrayListB.addAll(arrayList3);
        try {
            t0Var.a.add(new u0(2, System.currentTimeMillis()));
            qVar.b.m.zzj(qVar.a, arrayListB, q.a(t0Var), new zzba(qVar, hVar));
        } catch (RemoteException e) {
            q.c.c(e, "startInstall(%s,%s)", arrayList, arrayList2);
            hVar.c(new RuntimeException(e));
        }
    }
}
