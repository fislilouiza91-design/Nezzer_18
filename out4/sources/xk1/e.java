package xk1;

import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements i {
    public final j a;
    public final xi1.h<g> b;

    public e(j jVar, xi1.h<g> hVar) {
        this.a = jVar;
        this.b = hVar;
    }

    @Override // xk1.i
    public final boolean a(com.google.firebase.installations.local.a aVar) {
        if (aVar.f() != PersistedInstallation.RegistrationStatus.REGISTERED || this.a.a(aVar)) {
            return false;
        }
        String str = aVar.d;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.b.b(new a(str, aVar.f, aVar.g));
        return true;
    }

    @Override // xk1.i
    public final boolean b(Exception exc) {
        this.b.c(exc);
        return true;
    }
}
