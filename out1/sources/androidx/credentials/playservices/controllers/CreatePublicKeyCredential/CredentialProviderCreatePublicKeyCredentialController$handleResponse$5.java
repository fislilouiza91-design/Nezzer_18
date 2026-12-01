package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import androidx.credentials.k;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class CredentialProviderCreatePublicKeyCredentialController$handleResponse$5 extends Lambda implements kv1.a<l> {
    final /* synthetic */ androidx.credentials.c $response;
    final /* synthetic */ CredentialProviderCreatePublicKeyCredentialController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderCreatePublicKeyCredentialController$handleResponse$5(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, androidx.credentials.c cVar) {
        super(0);
        this.this$0 = credentialProviderCreatePublicKeyCredentialController;
        this.$response = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, androidx.credentials.c cVar) {
        kotlin.jvm.internal.i.f(credentialProviderCreatePublicKeyCredentialController, "this$0");
        kotlin.jvm.internal.i.f(cVar, "$response");
        k kVar = credentialProviderCreatePublicKeyCredentialController.callback;
        if (kVar != null) {
            kVar.onResult(cVar);
        } else {
            kotlin.jvm.internal.i.o("callback");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m39invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m39invoke() {
        Executor executor = this.this$0.executor;
        if (executor == null) {
            kotlin.jvm.internal.i.o("executor");
            throw null;
        }
        final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.this$0;
        final androidx.credentials.c cVar = this.$response;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.d
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePublicKeyCredentialController$handleResponse$5.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, cVar);
            }
        });
    }
}
