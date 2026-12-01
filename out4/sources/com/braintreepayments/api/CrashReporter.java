package com.braintreepayments.api;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CrashReporter implements Thread.UncaughtExceptionHandler {

    @NotNull
    public final WeakReference<z> a;

    @Nullable
    public Thread.UncaughtExceptionHandler b;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/braintreepayments/api/CrashReporter$Cause;", "", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Cause {
    }

    public CrashReporter(@NotNull z zVar) {
        kotlin.jvm.internal.i.f(zVar, "braintreeClient");
        this.a = new WeakReference<>(zVar);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(@NotNull Thread thread, @NotNull Throwable th) {
        final n nVar;
        kotlin.jvm.internal.i.f(thread, "thread");
        kotlin.jvm.internal.i.f(th, "exception");
        final z zVar = this.a.get();
        if (zVar == null) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
            Thread.setDefaultUncaughtExceptionHandler(this.b);
            this.b = null;
            return;
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        kotlin.jvm.internal.i.e(string, "stringWriter.toString()");
        char c = 0;
        if (kotlin.text.w.u(string, "com.braintreepayments", false)) {
            c = 2;
        } else {
            String string2 = stringWriter.toString();
            kotlin.jvm.internal.i.e(string2, "stringWriter.toString()");
            if (kotlin.text.w.u(string2, "com.paypal", false)) {
                c = 1;
            }
        }
        if ((c == 1 || c == 2) && (nVar = zVar.d.a) != null) {
            zVar.b(new u(zVar, new q0() { // from class: com.braintreepayments.api.t
                @Override // com.braintreepayments.api.q0
                public final void a(o0 o0Var, Exception exc) {
                    z zVar2 = zVar;
                    n nVar2 = nVar;
                    kotlin.jvm.internal.i.f(nVar2, "$authorization");
                    a aVar = zVar2.e;
                    aVar.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    aVar.d.getClass();
                    try {
                        JSONObject jSONObjectA = a.a(nVar2, kotlin.collections.q.b(new f("android.crash", null, null, jCurrentTimeMillis, false, false)), x0.a(zVar2.a, o0Var, zVar2.c, zVar2.b));
                        c0 c0Var = aVar.a;
                        String string3 = jSONObjectA.toString();
                        kotlin.jvm.internal.i.e(string3, "analyticsRequest.toString()");
                        c0Var.b("https://api-m.paypal.com/v1/tracking/batch/events", string3, null, nVar2, kotlin.collections.i0.e(), new d1());
                    } catch (JSONException unused) {
                    }
                }
            }));
            kotlin.l lVar = kotlin.l.a;
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.b;
        if (uncaughtExceptionHandler2 != null) {
            uncaughtExceptionHandler2.uncaughtException(thread, th);
        }
    }
}
