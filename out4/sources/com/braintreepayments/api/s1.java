package com.braintreepayments.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.MainThread;
import java.util.UUID;
import lib.android.paypal.com.magnessdk.Environment;
import lib.android.paypal.com.magnessdk.InvalidInputException;
import lib.android.paypal.com.magnessdk.MagnesSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s1 {
    public final j1 a;
    public final k2 b;

    public s1() {
        j1 j1Var = new j1();
        k2 k2Var = new k2();
        this.a = j1Var;
        this.b = k2Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: lib.android.paypal.com.magnessdk.InvalidInputException */
    @MainThread
    public final String a(Context context, t1 t1Var, o0 o0Var) {
        lib.android.paypal.com.magnessdk.b bVar = (lib.android.paypal.com.magnessdk.b) this.a.a;
        if (context == null) {
            return "";
        }
        Environment environment = o0Var.b.equalsIgnoreCase("sandbox") ? Environment.SANDBOX : Environment.LIVE;
        try {
            Context applicationContext = context.getApplicationContext();
            MagnesSource.DEFAULT.getVersion();
            int version = MagnesSource.BRAINTREE.getVersion();
            String str = t1Var.a;
            if (str == null || str.isEmpty() || !str.matches("^[a-zA-Z0-9-]*$") || str.length() > 36 || str.length() < 30) {
                throw new InvalidInputException(lib.android.paypal.com.magnessdk.c.b.c.c.toString());
            }
            boolean z = t1Var.c;
            i20.f fVar = new i20.f();
            fVar.a = version;
            fVar.b = str;
            fVar.d = applicationContext;
            fVar.e = environment;
            fVar.c = z;
            bVar.c(fVar);
            return bVar.a(context.getApplicationContext(), t1Var.b).a;
        } catch (InvalidInputException unused) {
            return "";
        }
    }

    public final String b(Context context) {
        this.b.getClass();
        e0 e0VarA = e0.a(context);
        kotlin.jvm.internal.i.e(e0VarA, "getInstance(context)");
        SharedPreferences sharedPreferences = e0VarA.a;
        String string = sharedPreferences.getString("InstallationGUID", null);
        if (string == null) {
            string = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("InstallationGUID", string).apply();
        }
        kotlin.jvm.internal.i.e(string, "installationGUID");
        return string;
    }
}
