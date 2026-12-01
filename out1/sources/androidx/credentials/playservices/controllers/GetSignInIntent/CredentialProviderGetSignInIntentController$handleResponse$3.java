package androidx.credentials.playservices.controllers.GetSignInIntent;

import androidx.credentials.y0;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class CredentialProviderGetSignInIntentController$handleResponse$3 extends Lambda implements kv1.a<l> {
    final /* synthetic */ y0 $response;
    final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$3(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, y0 y0Var) {
        super(0);
        this.this$0 = credentialProviderGetSignInIntentController;
        this.$response = y0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, y0 y0Var) {
        i.f(credentialProviderGetSignInIntentController, "this$0");
        i.f(y0Var, "$response");
        credentialProviderGetSignInIntentController.getCallback().onResult(y0Var);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m50invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m50invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        final y0 y0Var = this.$response;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.b
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$3.invoke$lambda$0(credentialProviderGetSignInIntentController, y0Var);
            }
        });
    }
}
