package o61;

import androidx.credentials.exceptions.CreateCredentialException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements androidx.credentials.k<androidx.credentials.c, CreateCredentialException> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;

    public p(i iVar) {
        this.a = iVar;
    }

    public final void a(Object obj) {
        CreateCredentialException createCredentialException = (CreateCredentialException) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "235080198")) {
            iSurgeon.surgeon$dispatch("235080198", new Object[]{this, createCredentialException});
        } else {
            com.aliexpress.sky.user.util.c.a.d(false);
            i.h(this.a, createCredentialException);
        }
    }

    public final void onResult(Object obj) {
        androidx.credentials.c cVar = (androidx.credentials.c) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066891136")) {
            iSurgeon.surgeon$dispatch("1066891136", new Object[]{this, cVar});
        } else {
            com.aliexpress.sky.user.util.c.a.d(false);
            i.g(this.a, cVar);
        }
    }
}
