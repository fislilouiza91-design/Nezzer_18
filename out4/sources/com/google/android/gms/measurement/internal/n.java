package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends q5 {
    public long c;
    public String d;
    public AccountManager e;
    public Boolean f;
    public long g;

    @Override // com.google.android.gms.measurement.internal.q5
    public final boolean h() {
        Calendar calendar = Calendar.getInstance();
        this.c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.d = com.aliexpress.framework.base.a.a(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    @WorkerThread
    public final long k() {
        g();
        return this.g;
    }

    public final long l() {
        i();
        return this.c;
    }

    public final String m() {
        i();
        return this.d;
    }

    @WorkerThread
    public final boolean n() {
        g();
        x4 x4Var = this.a;
        x4Var.n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.g > 86400000) {
            this.f = null;
        }
        Boolean bool = this.f;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context context = x4Var.a;
        int iA = ContextCompat.a(context, "android.permission.GET_ACCOUNTS");
        p3 p3Var = x4Var.i;
        if (iA != 0) {
            x4.k(p3Var);
            p3Var.j.a("Permission error checking for dasher/unicorn accounts");
            this.g = jCurrentTimeMillis;
            this.f = Boolean.FALSE;
            return false;
        }
        if (this.e == null) {
            this.e = AccountManager.get(context);
        }
        try {
            Account[] result = this.e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.f = Boolean.TRUE;
                this.g = jCurrentTimeMillis;
                return true;
            }
            Account[] result2 = this.e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f = Boolean.TRUE;
                this.g = jCurrentTimeMillis;
                return true;
            }
            this.g = jCurrentTimeMillis;
            this.f = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException e) {
            e = e;
            x4.k(p3Var);
            p3Var.g.b(e, "Exception checking account types");
        } catch (OperationCanceledException e2) {
            e = e2;
            x4.k(p3Var);
            p3Var.g.b(e, "Exception checking account types");
        } catch (IOException e3) {
            e = e3;
            x4.k(p3Var);
            p3Var.g.b(e, "Exception checking account types");
        }
    }
}
