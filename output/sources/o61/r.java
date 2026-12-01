package o61;

import androidx.credentials.exceptions.CreateCredentialException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CreateCredentialException f64053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f64054b;

    public r(s sVar, CreateCredentialException createCredentialException) {
        this.f64054b = sVar;
        this.f64053a = createCredentialException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326048066")) {
            iSurgeon.surgeon$dispatch("-326048066", new Object[]{this});
            return;
        }
        CreateCredentialException createCredentialException = this.f64053a;
        createCredentialException.getMessage();
        this.f64054b.f64055a.a(createCredentialException.getMessage());
    }
}
