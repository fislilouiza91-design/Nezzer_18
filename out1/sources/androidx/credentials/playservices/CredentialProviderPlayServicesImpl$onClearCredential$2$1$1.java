package androidx.credentials.playservices;

import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.ClearCredentialUnknownException;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class CredentialProviderPlayServicesImpl$onClearCredential$2$1$1 extends Lambda implements kv1.a<l> {
    final /* synthetic */ androidx.credentials.k<Void, ClearCredentialException> $callback;
    final /* synthetic */ Exception $e;
    final /* synthetic */ Executor $executor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderPlayServicesImpl$onClearCredential$2$1$1(Exception exc, Executor executor, androidx.credentials.k<Void, ClearCredentialException> kVar) {
        super(0);
        this.$e = exc;
        this.$executor = executor;
        this.$callback = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(androidx.credentials.k kVar, Exception exc) {
        kotlin.jvm.internal.i.f(kVar, "$callback");
        kotlin.jvm.internal.i.f(exc, "$e");
        kVar.a(new ClearCredentialUnknownException(exc.getMessage()));
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m25invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m25invoke() {
        Objects.toString(this.$e);
        Executor executor = this.$executor;
        final androidx.credentials.k<Void, ClearCredentialException> kVar = this.$callback;
        final Exception exc = this.$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.d
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl$onClearCredential$2$1$1.invoke$lambda$0(kVar, exc);
            }
        });
    }
}
