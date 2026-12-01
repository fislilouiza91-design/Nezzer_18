package com.braintreepayments.api;

import android.content.pm.PackageManager;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class r implements o {
    public final /* synthetic */ z a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ r(z zVar, String str, String str2, String str3, boolean z) {
        this.a = zVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
    }

    @Override // com.braintreepayments.api.o
    public final void a(final n nVar, BraintreeException braintreeException) {
        final z zVar = this.a;
        kotlin.jvm.internal.i.f(zVar, "this$0");
        final String str = this.b;
        if (nVar != null) {
            final String str2 = this.d;
            final boolean z = this.e;
            final String str3 = this.c;
            zVar.b(new u(zVar, new q0() { // from class: com.braintreepayments.api.w
                @Override // com.braintreepayments.api.q0
                public final void a(o0 o0Var, Exception exc) {
                    z zVar2 = zVar;
                    kotlin.jvm.internal.i.f(zVar2, "this$0");
                    String str4 = str;
                    kotlin.jvm.internal.i.f(str4, "$eventName");
                    zVar2.k.a.getClass();
                    boolean z2 = false;
                    try {
                        if (zVar2.a.getPackageManager().getApplicationInfo("com.venmo", 0) != null) {
                            z2 = true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (o0Var != null) {
                        a aVar = zVar2.e;
                        aVar.getClass();
                        n nVar2 = nVar;
                        kotlin.jvm.internal.i.f(nVar2, "authorization");
                        Data.Builder builder = new Data.Builder();
                        String str5 = nVar2.a;
                        Data dataBuild = builder.putString("authorization", str5).putString("eventName", "android.".concat(str4)).putString("payPalContextId", str3).putString("linkType", str2).putLong("timestamp", jCurrentTimeMillis).putBoolean("venmoInstalled", z2).putBoolean("isVaultRequest", z).build();
                        kotlin.jvm.internal.i.e(dataBuild, "Builder()\n            .p…est)\n            .build()");
                        OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(AnalyticsWriteToDbWorker.class).setInputData(dataBuild).build();
                        kotlin.jvm.internal.i.e(oneTimeWorkRequestBuild, "Builder(AnalyticsWriteTo…\n                .build()");
                        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.APPEND_OR_REPLACE;
                        WorkManager workManager = aVar.c;
                        workManager.enqueueUniqueWork("writeAnalyticsToDb", existingWorkPolicy, oneTimeWorkRequestBuild);
                        Data dataBuild2 = new Data.Builder().putString("authorization", str5).putString("configuration", o0Var.o).putString("sessionId", zVar2.c).putString("integration", zVar2.b).build();
                        kotlin.jvm.internal.i.e(dataBuild2, "Builder()\n            .p…ion)\n            .build()");
                        OneTimeWorkRequest oneTimeWorkRequestBuild2 = new OneTimeWorkRequest.Builder(AnalyticsUploadWorker.class).setInitialDelay(30L, TimeUnit.SECONDS).setInputData(dataBuild2).build();
                        kotlin.jvm.internal.i.e(oneTimeWorkRequestBuild2, "Builder(AnalyticsUploadW…ata)\n            .build()");
                        OneTimeWorkRequest oneTimeWorkRequest = oneTimeWorkRequestBuild2;
                        workManager.enqueueUniqueWork("uploadAnalytics", ExistingWorkPolicy.KEEP, oneTimeWorkRequest);
                        kotlin.jvm.internal.i.e(oneTimeWorkRequest.getId(), "analyticsWorkRequest.id");
                    }
                }
            }));
        }
    }
}
