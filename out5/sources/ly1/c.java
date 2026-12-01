package ly1;

import anetwork.channel.entity.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends by1.b {
    public y3.a h;

    @Override // by1.d
    public final boolean a(int i) {
        return i == -200;
    }

    @Override // by1.c
    public final void b(by1.e eVar) {
        y3.a aVar = this.h;
        cy1.a aVar2 = this.a;
        j jVarB = dy1.a.b(aVar2);
        i iVar = new i();
        iVar.b = this;
        iVar.c = eVar;
        this.c = aVar.a(jVarB, aVar2.q, iVar);
    }
}
