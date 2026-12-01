package xk1;

import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xi1.h<String> f73206a;

    public f(xi1.h<String> hVar) {
        this.f73206a = hVar;
    }

    @Override // xk1.i
    public final boolean a(com.google.firebase.installations.local.a aVar) {
        if (aVar.f() != PersistedInstallation.RegistrationStatus.UNREGISTERED && aVar.f() != PersistedInstallation.RegistrationStatus.REGISTERED && aVar.f() != PersistedInstallation.RegistrationStatus.REGISTER_ERROR) {
            return false;
        }
        this.f73206a.d(aVar.f46533b);
        return true;
    }

    @Override // xk1.i
    public final boolean b(Exception exc) {
        return false;
    }
}
