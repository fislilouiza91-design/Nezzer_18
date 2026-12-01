package com.braintreepayments.api;

import android.content.Context;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/braintreepayments/api/AnalyticsUploadWorker;", "Lcom/braintreepayments/api/AnalyticsBaseWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AnalyticsUploadWorker extends AnalyticsBaseWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(workerParameters, "params");
    }

    @NotNull
    public final ListenableWorker.Result doWork() {
        o0 o0Var;
        ListenableWorker.Result resultFailure;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "applicationContext");
        a aVar = new a(applicationContext);
        Context applicationContext2 = getApplicationContext();
        Data inputData = getInputData();
        kotlin.jvm.internal.i.e(inputData, "inputData");
        String string = inputData.getString("configuration");
        if (string != null) {
            try {
                o0Var = new o0(string);
            } catch (JSONException unused) {
                o0Var = null;
            }
        } else {
            o0Var = null;
        }
        String string2 = inputData.getString("authorization");
        n nVarA = string2 != null ? n.a.a(string2) : null;
        String string3 = inputData.getString("sessionId");
        String string4 = inputData.getString("integration");
        if (kotlin.collections.r.g(new Object[]{o0Var, nVarA, string3, string4}).contains(null)) {
            ListenableWorker.Result resultFailure2 = ListenableWorker.Result.failure();
            kotlin.jvm.internal.i.e(resultFailure2, "{\n            Listenable…esult.failure()\n        }");
            return resultFailure2;
        }
        try {
            g gVarA = aVar.b.a();
            ArrayList arrayListB = gVarA.b();
            if (!arrayListB.isEmpty()) {
                aVar.d.getClass();
                JSONObject jSONObjectA = a.a(nVarA, arrayListB, x0.a(applicationContext2, o0Var, string3, string4));
                c0 c0Var = aVar.a;
                String string5 = jSONObjectA.toString();
                kotlin.jvm.internal.i.e(string5, "analyticsRequest.toString()");
                c0Var.a(string5, o0Var, nVarA);
                gVarA.c(arrayListB);
            }
            resultFailure = ListenableWorker.Result.success();
        } catch (Exception unused2) {
            resultFailure = ListenableWorker.Result.failure();
        }
        kotlin.jvm.internal.i.e(resultFailure, "{\n            try {\n    …)\n            }\n        }");
        return resultFailure;
    }
}
