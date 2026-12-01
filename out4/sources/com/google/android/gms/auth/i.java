package com.google.android.gms.auth;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.p0;
import com.google.android.gms.common.internal.t0;
import com.google.android.gms.common.k;
import com.google.android.gms.internal.auth.c4;
import com.google.android.gms.internal.auth.d4;
import com.google.android.gms.internal.auth.q0;
import com.google.android.gms.internal.auth.v1;
import com.google.android.gms.internal.auth.z3;
import com.google.android.gms.internal.auth.zzby;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@ShowFirstParty
public class i {

    @ShowFirstParty
    public static final String[] a = {"com.google", "com.google.work", "cn.google"};
    public static final ComponentName b = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
    public static final bi1.a c = new bi1.a("Auth", "GoogleAuthUtil");

    public static TokenData a(Context context, Bundle bundle) throws GoogleAuthException, IOException {
        TokenData tokenData;
        int i;
        ClassLoader classLoader = TokenData.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        Bundle bundle2 = bundle.getBundle("tokenDetails");
        if (bundle2 == null) {
            tokenData = null;
        } else {
            if (classLoader != null) {
                bundle2.setClassLoader(classLoader);
            }
            tokenData = (TokenData) bundle2.getParcelable("TokenData");
        }
        if (tokenData != null) {
            return tokenData;
        }
        String string = bundle.getString("Error");
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("userRecoveryPendingIntent");
        zzby zzbyVarZza = zzby.zza(string);
        bi1.a aVar = c;
        aVar.a("[GoogleAuthUtil] error status:" + zzbyVarZza + " with method:getTokenWithDetails", new Object[0]);
        if (!zzby.BAD_AUTHENTICATION.equals(zzbyVarZza) && !zzby.CAPTCHA.equals(zzbyVarZza) && !zzby.NEED_PERMISSION.equals(zzbyVarZza) && !zzby.NEED_REMOTE_CONSENT.equals(zzbyVarZza) && !zzby.NEEDS_BROWSER.equals(zzbyVarZza) && !zzby.USER_CANCEL.equals(zzbyVarZza) && !zzby.DEVICE_MANAGEMENT_REQUIRED.equals(zzbyVarZza) && !zzby.DM_INTERNAL_ERROR.equals(zzbyVarZza) && !zzby.DM_SYNC_DISABLED.equals(zzbyVarZza) && !zzby.DM_ADMIN_BLOCKED.equals(zzbyVarZza) && !zzby.DM_ADMIN_PENDING_APPROVAL.equals(zzbyVarZza) && !zzby.DM_STALE_SYNC_REQUIRED.equals(zzbyVarZza) && !zzby.DM_DEACTIVATED.equals(zzbyVarZza) && !zzby.DM_REQUIRED.equals(zzbyVarZza) && !zzby.THIRD_PARTY_DEVICE_MANAGEMENT_REQUIRED.equals(zzbyVarZza) && !zzby.DM_SCREENLOCK_REQUIRED.equals(zzbyVarZza)) {
            if (zzby.NETWORK_ERROR.equals(zzbyVarZza) || zzby.SERVICE_UNAVAILABLE.equals(zzbyVarZza) || zzby.INTNERNAL_ERROR.equals(zzbyVarZza) || zzby.AUTH_SECURITY_ERROR.equals(zzbyVarZza) || zzby.ACCOUNT_NOT_PRESENT.equals(zzbyVarZza)) {
                throw new IOException(string);
            }
            throw new GoogleAuthException(string);
        }
        q0.c(context);
        if (!z3.b.zza().zza()) {
            throw new UserRecoverableAuthException(string, intent);
        }
        if (pendingIntent != null && intent != null) {
            throw UserRecoverableAuthException.zza(string, intent, pendingIntent);
        }
        Object obj = com.google.android.gms.common.h.c;
        AtomicBoolean atomicBoolean = k.a;
        try {
            i = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = 0;
        }
        if (i >= Integer.MAX_VALUE && pendingIntent == null) {
            aVar.a("Recovery PendingIntent is missing on current Gms version: 2147483647 for method: getTokenWithDetails. It should always be present on or above Gms version 2147483647. This indicates a bug in Gms implementation.", new Object[0]);
        }
        if (intent == null) {
            aVar.a(android.taobao.windvane.extra.uc.i.b("no recovery Intent found with status=", string, " for method=getTokenWithDetails. This shouldn't happen"), new Object[0]);
        }
        throw new UserRecoverableAuthException(string, intent);
    }

    public static Object b(Context context, ComponentName componentName, h hVar) throws IOException, GoogleAuthException {
        com.google.android.gms.common.b bVar = new com.google.android.gms.common.b();
        t0 t0VarA = com.google.android.gms.common.internal.e.a(context);
        try {
            t0VarA.getClass();
            try {
                if (!t0VarA.d(new p0(componentName), bVar, "GoogleAuthUtil", null)) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    Object objA = hVar.a(bVar.a());
                    t0VarA.c(new p0(componentName), bVar);
                    return objA;
                } catch (RemoteException | InterruptedException | TimeoutException e) {
                    throw new IOException("Error on service connection.", e);
                }
            } catch (Throwable th) {
                t0VarA.c(new p0(componentName), bVar);
                throw th;
            }
        } catch (SecurityException e2) {
            e2.getMessage();
            throw new IOException("SecurityException while binding to Auth service.", e2);
        }
    }

    public static Object c(b0 b0Var, String str) throws IOException, ApiException {
        bi1.a aVar = c;
        try {
            return xi1.j.a(b0Var);
        } catch (InterruptedException e) {
            String strB = android.taobao.windvane.extra.uc.i.b("Interrupted while waiting for the task of ", str, " to finish.");
            aVar.a(strB, new Object[0]);
            throw new IOException(strB, e);
        } catch (CancellationException e2) {
            String strB2 = android.taobao.windvane.extra.uc.i.b("Canceled while waiting for the task of ", str, " to finish.");
            aVar.a(strB2, new Object[0]);
            throw new IOException(strB2, e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof ApiException) {
                throw ((ApiException) cause);
            }
            String strB3 = android.taobao.windvane.extra.uc.i.b("Unable to get a result for ", str, " due to ExecutionException.");
            aVar.a(strB3, new Object[0]);
            throw new IOException(strB3, e3);
        }
    }

    public static void d(Context context) throws GoogleAuthException {
        try {
            k.a(context.getApplicationContext());
        } catch (GooglePlayServicesIncorrectManifestValueException | GooglePlayServicesNotAvailableException e) {
            throw new GoogleAuthException(e.getMessage(), e);
        } catch (GooglePlayServicesRepairableException e2) {
            throw new GooglePlayServicesAvailabilityException(e2.getConnectionStatusCode(), e2.getMessage(), e2.getIntent());
        }
    }

    public static void e(Context context, Bundle bundle) {
        String str = context.getApplicationInfo().packageName;
        bundle.putString("clientPackageName", str);
        if (TextUtils.isEmpty(bundle.getString("androidPackageName"))) {
            bundle.putString("androidPackageName", str);
        }
        bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    public static void f(Account account) {
        if (TextUtils.isEmpty(account.name)) {
            throw new IllegalArgumentException("Account name cannot be empty!");
        }
        String[] strArr = a;
        for (int i = 0; i < 3; i++) {
            if (strArr[i].equals(account.type)) {
                return;
            }
        }
        throw new IllegalArgumentException("Account type not supported");
    }

    public static boolean g(Context context) {
        if (com.google.android.gms.common.h.d.b(17895000, context) != 0) {
            return false;
        }
        v1 v1VarJ = ((d4) c4.b.a.zza()).zza().j();
        String str = context.getApplicationInfo().packageName;
        Iterator it = v1VarJ.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }
}
