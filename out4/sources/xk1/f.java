package xk1;

import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements i {
    public final xi1.h<String> a;

    public f(xi1.h<String> hVar) {
        this.a = hVar;
    }

    @Override // xk1.i
    public final boolean a(com.google.firebase.installations.local.a aVar) {
        if (aVar.f() != PersistedInstallation.RegistrationStatus.UNREGISTERED && aVar.f() != PersistedInstallation.RegistrationStatus.REGISTERED && aVar.f() != PersistedInstallation.RegistrationStatus.REGISTER_ERROR) {
            return false;
        }
        this.a.d(aVar.b);
        return true;
    }

    @Override // xk1.i
    public final boolean b(Exception exc) {
        return false;
    }
}
