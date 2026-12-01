package androidx.credentials;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.CancellationSignal;
import androidx.annotation.RequiresApi;
import androidx.credentials.exceptions.CreateCredentialProviderConfigurationException;
import androidx.credentials.exceptions.GetCredentialProviderConfigurationException;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(16)
@SuppressLint({"ObsoleteSdkInt"})
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f2086a;

    public l(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        this.f2086a = context;
    }

    public final void a(@NotNull Activity activity, @NotNull b bVar, @Nullable CancellationSignal cancellationSignal, @NotNull ExecutorService executorService, @NotNull k kVar) {
        kotlin.jvm.internal.i.f(activity, "context");
        kotlin.jvm.internal.i.f(executorService, "executor");
        n nVarA = o.a(new o(this.f2086a));
        if (nVarA == null) {
            kVar.a(new CreateCredentialProviderConfigurationException("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            nVarA.onCreateCredential(activity, bVar, cancellationSignal, executorService, kVar);
        }
    }

    public final void b(@NotNull Activity activity, @NotNull x0 x0Var, @Nullable CancellationSignal cancellationSignal, @NotNull ExecutorService executorService, @NotNull k kVar) {
        kotlin.jvm.internal.i.f(executorService, "executor");
        n nVarA = o.a(new o(activity));
        if (nVarA == null) {
            kVar.a(new GetCredentialProviderConfigurationException("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            nVarA.onGetCredential(activity, x0Var, cancellationSignal, executorService, kVar);
        }
    }
}
