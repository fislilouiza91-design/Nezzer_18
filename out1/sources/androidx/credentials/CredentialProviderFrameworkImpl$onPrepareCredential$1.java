package androidx.credentials;

import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialUnsupportedException;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CredentialProviderFrameworkImpl$onPrepareCredential$1 extends Lambda implements kv1.a<kotlin.l> {
    final /* synthetic */ k<Object, GetCredentialException> $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderFrameworkImpl$onPrepareCredential$1(k<Object, GetCredentialException> kVar) {
        super(0);
        this.$callback = kVar;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m18invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m18invoke() {
        this.$callback.a(new GetCredentialUnsupportedException("Your device doesn't support credential manager"));
    }
}
