package o61;

import androidx.credentials.exceptions.CreateCredentialException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CreateCredentialException a;
    public final /* synthetic */ s b;

    public r(s sVar, CreateCredentialException createCredentialException) {
        this.b = sVar;
        this.a = createCredentialException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326048066")) {
            iSurgeon.surgeon$dispatch("-326048066", new Object[]{this});
            return;
        }
        CreateCredentialException createCredentialException = this.a;
        createCredentialException.getMessage();
        this.b.a.a(createCredentialException.getMessage());
    }
}
