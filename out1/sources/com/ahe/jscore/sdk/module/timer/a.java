package com.ahe.jscore.sdk.module.timer;

import android.app.Activity;
import com.ahe.jscore.jni.JSValue;
import com.alibaba.global.payment.ui.widgets.VerifyPasswordView;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.PersistedInstallation;
import java.io.IOException;
import mk1.e;
import tq0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6232b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f6231a = i10;
        this.f6232b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.firebase.installations.local.a aVarC;
        com.google.firebase.installations.local.a aVarH;
        switch (this.f6231a) {
            case 0:
                SingleTimer.AnonymousClass1.lambda$run$0((JSValue) this.f6232b);
                return;
            case 1:
                VerifyPasswordView.a((VerifyPasswordView) this.f6232b);
                return;
            case 2:
                g.c((Activity) this.f6232b);
                return;
            default:
                com.google.firebase.installations.a aVar = (com.google.firebase.installations.a) this.f6232b;
                aVar.getClass();
                synchronized (com.google.firebase.installations.a.m) {
                    try {
                        e eVar = aVar.a;
                        eVar.a();
                        xk1.b bVarA = xk1.b.a(eVar.a);
                        try {
                            aVarC = aVar.c.c();
                            if (bVarA != null) {
                                bVarA.b();
                            }
                        } catch (Throwable th2) {
                            if (bVarA != null) {
                                bVarA.b();
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                try {
                    PersistedInstallation.RegistrationStatus registrationStatusF = aVarC.f();
                    PersistedInstallation.RegistrationStatus registrationStatus = PersistedInstallation.RegistrationStatus.REGISTER_ERROR;
                    if (registrationStatusF == registrationStatus) {
                        aVarH = aVar.h(aVarC);
                    } else {
                        if (aVarC.f() == PersistedInstallation.RegistrationStatus.UNREGISTERED) {
                            aVarH = aVar.h(aVarC);
                        } else if (!aVar.d.a(aVarC)) {
                            return;
                        } else {
                            aVarH = aVar.d(aVarC);
                        }
                    }
                    aVar.e(aVarH);
                    aVar.l(aVarC, aVarH);
                    if (aVarH.f() == PersistedInstallation.RegistrationStatus.REGISTERED) {
                        aVar.k(aVarH.b);
                    }
                    if (aVarH.f() == registrationStatus) {
                        aVar.i(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
                        return;
                    }
                    PersistedInstallation.RegistrationStatus registrationStatus2 = PersistedInstallation.RegistrationStatus.NOT_GENERATED;
                    PersistedInstallation.RegistrationStatus registrationStatus3 = aVarH.c;
                    if (registrationStatus3 == registrationStatus2 || registrationStatus3 == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                        aVar.i(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        aVar.j(aVarH);
                        return;
                    }
                } catch (FirebaseInstallationsException e10) {
                    aVar.i(e10);
                    return;
                }
        }
    }
}
