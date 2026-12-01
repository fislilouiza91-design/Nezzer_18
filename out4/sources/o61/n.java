package o61;

import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.y0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.util.AEWVPasskey;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements androidx.credentials.k<y0, GetCredentialException> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ AEWVPasskey.b f;
    public final /* synthetic */ i g;

    public n(i iVar, boolean z, String str, String str2, String str3, boolean z2, AEWVPasskey.b bVar) {
        this.g = iVar;
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z2;
        this.f = bVar;
    }

    public final void a(Object obj) {
        GetCredentialException getCredentialException = (GetCredentialException) obj;
        AEWVPasskey.b bVar = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954159464")) {
            iSurgeon.surgeon$dispatch("954159464", new Object[]{this, getCredentialException});
            return;
        }
        com.aliexpress.sky.user.util.c.a.d(false);
        Objects.toString(getCredentialException);
        try {
            i.e(this.g, getCredentialException);
            bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", String.valueOf(AEWVPasskey.ERROR_CODE_SYSTEM_GET_PASSKEY_ACCOUNT_RESULT_ERROR), getCredentialException.getMessage());
        } catch (Exception e) {
            bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", String.valueOf(AEWVPasskey.ERROR_CODE_SYSTEM_GET_PASSKEY_ACCOUNT_RESULT_EXCEPTION), e.getMessage());
            dm.j.a("CredentialsHandleFailureFailed", e);
        }
    }

    public final void onResult(Object obj) {
        AEWVPasskey.b bVar = this.f;
        y0 y0Var = (y0) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129003950")) {
            iSurgeon.surgeon$dispatch("-2129003950", new Object[]{this, y0Var});
            return;
        }
        try {
            com.aliexpress.sky.user.util.c.a.d(false);
            i.f(this.g, y0Var, this.a, this.b, this.c, this.d, this.e, bVar);
        } catch (Exception e) {
            bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", String.valueOf(AEWVPasskey.ERROR_CODE_SYSTEM_GET_PASSKEY_ACCOUNT_RESULT_FAILED), "");
            dm.j.a("CredentialsHandleSignInFailed", e);
        }
    }
}
