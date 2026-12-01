package o61;

import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.y0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements androidx.credentials.k<y0, GetCredentialException> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;

    public m(i iVar) {
        this.a = iVar;
    }

    public final void a(Object obj) {
        GetCredentialException getCredentialException = (GetCredentialException) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200472551")) {
            iSurgeon.surgeon$dispatch("1200472551", new Object[]{this, getCredentialException});
            return;
        }
        com.aliexpress.sky.user.util.c.a.d(false);
        Objects.toString(getCredentialException);
        try {
            i.e(this.a, getCredentialException);
        } catch (Exception e) {
            dm.j.a("CredentialsHandleFailureFailed", e);
        }
    }

    public final void onResult(Object obj) throws Throwable {
        y0 y0Var = (y0) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198384845")) {
            iSurgeon.surgeon$dispatch("-198384845", new Object[]{this, y0Var});
            return;
        }
        try {
            com.aliexpress.sky.user.util.c.a.d(false);
            this.a.v(y0Var);
        } catch (Exception e) {
            dm.j.a("CredentialsHandleSignInFailed", e);
        }
    }
}
