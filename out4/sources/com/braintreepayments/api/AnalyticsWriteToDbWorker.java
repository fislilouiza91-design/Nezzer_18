package com.braintreepayments.api;

import android.content.Context;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/braintreepayments/api/AnalyticsWriteToDbWorker;", "Lcom/braintreepayments/api/AnalyticsBaseWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AnalyticsWriteToDbWorker extends AnalyticsBaseWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsWriteToDbWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(workerParameters, "params");
    }

    @NotNull
    public final ListenableWorker.Result doWork() {
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "applicationContext");
        a aVar = new a(applicationContext);
        Data inputData = getInputData();
        kotlin.jvm.internal.i.e(inputData, "inputData");
        String string = inputData.getString("eventName");
        String string2 = inputData.getString("payPalContextId");
        String string3 = inputData.getString("linkType");
        long j = inputData.getLong("timestamp", -1L);
        boolean z = inputData.getBoolean("venmoInstalled", false);
        boolean z2 = inputData.getBoolean("isVaultRequest", false);
        if (string == null || j == -1) {
            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
            kotlin.jvm.internal.i.e(resultFailure, "{\n            Listenable…esult.failure()\n        }");
            return resultFailure;
        }
        aVar.b.a().a(new f(string, string2, string3, j, z, z2));
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        kotlin.jvm.internal.i.e(resultSuccess, "{\n            val event …esult.success()\n        }");
        return resultSuccess;
    }
}
