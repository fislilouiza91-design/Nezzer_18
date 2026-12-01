package o61;

import android.os.Handler;
import android.os.Looper;
import androidx.credentials.exceptions.CreateCredentialException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements androidx.credentials.k<androidx.credentials.c, CreateCredentialException> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m61.e f64055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f64056b;

    public s(i iVar, m61.e eVar) {
        this.f64056b = iVar;
        this.f64055a = eVar;
    }

    @Override // androidx.credentials.k
    public final void a(CreateCredentialException createCredentialException) {
        CreateCredentialException createCredentialException2 = createCredentialException;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873953051")) {
            iSurgeon.surgeon$dispatch("-1873953051", new Object[]{this, createCredentialException2});
            return;
        }
        com.aliexpress.sky.user.util.c.f40173a.d(false);
        i iVar = this.f64056b;
        if ("Setting".equals(iVar.f64017i)) {
            aj1.j.i(iVar.f64017i, "SettingPasskey_Add_pop_exp", null);
        } else {
            aj1.j.i(iVar.f64017i, "CreatePasskey_pop_exp", null);
        }
        new Handler(Looper.getMainLooper()).post(new r(this, createCredentialException2));
    }

    @Override // androidx.credentials.k
    public final void onResult(androidx.credentials.c cVar) {
        androidx.credentials.c cVar2 = cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99805183")) {
            iSurgeon.surgeon$dispatch("-99805183", new Object[]{this, cVar2});
            return;
        }
        com.aliexpress.sky.user.util.c.f40173a.d(false);
        i iVar = this.f64056b;
        if ("Setting".equals(iVar.f64017i)) {
            aj1.j.i(iVar.f64017i, "SettingPasskey_Add_pop_exp", null);
        } else {
            aj1.j.i(iVar.f64017i, "CreatePasskey_pop_exp", null);
        }
        new Handler(Looper.getMainLooper()).post(new q(this, cVar2));
    }
}
