package com.uc.webview.internal.setup.component;

import com.uc.crashsdk.export.ExitType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements Runnable {
    public final /* synthetic */ g a;

    public c(g gVar) {
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.a;
        gVar.getClass();
        l1 l1VarA = b.a(gVar);
        if (l1VarA != null) {
            gVar.c.add(l1VarA);
            gVar.f.put(l1VarA.a.d, l1VarA);
        }
        int[] iArr = {1, 2};
        for (int i = 0; i < 2; i++) {
            l1 l1VarA2 = l1.a(iArr[i]);
            gVar.c.add(l1VarA2);
            gVar.f.put(l1VarA2.a.d, l1VarA2);
        }
        int[] iArr2 = {3, 4};
        for (int i2 = 0; i2 < 2; i2++) {
            l1 l1VarA3 = l1.a(iArr2[i2]);
            gVar.d.add(l1VarA3);
            gVar.f.put(l1VarA3.a.d, l1VarA3);
        }
        int i3 = gVar.g;
        for (int i4 : i3 == 4 ? new int[]{101, 102} : i3 == 3 ? new int[]{102} : new int[]{101}) {
            l1 l1VarA4 = l1.a(i4);
            gVar.e.add(l1VarA4);
            gVar.f.put(l1VarA4.a.d, l1VarA4);
        }
        int i5 = gVar.g;
        for (int i6 : i5 == 4 ? new int[]{ExitType.UNEXP_REASON_CRASH_NATIVE, ExitType.UNEXP_REASON_CRASH_JAVA} : i5 == 3 ? new int[]{ExitType.UNEXP_REASON_CRASH_JAVA} : new int[]{ExitType.UNEXP_REASON_CRASH_NATIVE}) {
            l1 l1VarA5 = l1.a(i6);
            gVar.e.add(l1VarA5);
            gVar.f.put(l1VarA5.a.d, l1VarA5);
        }
        if (gVar.a) {
            b1.a(m.a).a("U4BaseM", new f(gVar));
            return;
        }
        gVar.a(i1.a());
        if (gVar.i) {
            return;
        }
        gVar.a();
        com.uc.webview.base.task.i.a("U4BaseM", new d(gVar), null, 0L);
    }
}
