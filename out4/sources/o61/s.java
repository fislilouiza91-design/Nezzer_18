package o61;

import android.os.Handler;
import android.os.Looper;
import androidx.credentials.exceptions.CreateCredentialException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements androidx.credentials.k<androidx.credentials.c, CreateCredentialException> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ m61.e a;
    public final /* synthetic */ i b;

    public s(i iVar, m61.e eVar) {
        this.b = iVar;
        this.a = eVar;
    }

    public final void a(Object obj) {
        CreateCredentialException createCredentialException = (CreateCredentialException) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873953051")) {
            iSurgeon.surgeon$dispatch("-1873953051", new Object[]{this, createCredentialException});
            return;
        }
        com.aliexpress.sky.user.util.c.a.d(false);
        i iVar = this.b;
        if ("Setting".equals(iVar.i)) {
            aj1.j.i(iVar.i, "SettingPasskey_Add_pop_exp", null);
        } else {
            aj1.j.i(iVar.i, "CreatePasskey_pop_exp", null);
        }
        new Handler(Looper.getMainLooper()).post(new r(this, createCredentialException));
    }

    public final void onResult(Object obj) {
        androidx.credentials.c cVar = (androidx.credentials.c) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99805183")) {
            iSurgeon.surgeon$dispatch("-99805183", new Object[]{this, cVar});
            return;
        }
        com.aliexpress.sky.user.util.c.a.d(false);
        i iVar = this.b;
        if ("Setting".equals(iVar.i)) {
            aj1.j.i(iVar.i, "SettingPasskey_Add_pop_exp", null);
        } else {
            aj1.j.i(iVar.i, "CreatePasskey_pop_exp", null);
        }
        new Handler(Looper.getMainLooper()).post(new q(this, cVar));
    }
}
