package com.google.android.gms.common;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.internal.base.zad;
import com.google.android.gms.internal.base.zae;
import com.google.errorprone.annotations.RestrictedInheritance;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {zad.class, zae.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
public final class h extends i {
    public static final Object c = new Object();
    public static final h d = new h();

    @Nullable
    public static AlertDialog d(@NonNull Activity activity, int i, @Nullable com.google.android.gms.common.internal.q qVar, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(com.google.android.gms.common.internal.n.c(i, activity));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strB = com.google.android.gms.common.internal.n.b(i, activity);
        if (strB != null) {
            builder.setPositiveButton(strB, qVar);
        }
        String strD = com.google.android.gms.common.internal.n.d(i, activity);
        if (strD != null) {
            builder.setTitle(strD);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    public static void e(Activity activity, AlertDialog alertDialog, String str, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                m mVar = new m();
                com.google.android.gms.common.internal.g.j(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                mVar.a = alertDialog;
                if (onCancelListener != null) {
                    mVar.b = onCancelListener;
                }
                mVar.show(supportFragmentManager, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        android.app.FragmentManager fragmentManager = activity.getFragmentManager();
        c cVar = new c();
        com.google.android.gms.common.internal.g.j(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        cVar.a = alertDialog;
        if (onCancelListener != null) {
            cVar.b = onCancelListener;
        }
        cVar.show(fragmentManager, str);
    }

    @Nullable
    public final AlertDialog c(@NonNull Activity activity, int i, int i2, @Nullable GoogleApiActivity googleApiActivity) {
        return d(activity, i, new com.google.android.gms.common.internal.o(super.a(activity, i, "d"), activity, i2), googleApiActivity);
    }

    @TargetApi(20)
    public final void f(Context context, int i, @Nullable PendingIntent pendingIntent) {
        int i2;
        new IllegalArgumentException();
        if (i == 18) {
            new n(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strF = i == 6 ? com.google.android.gms.common.internal.n.f(context, "common_google_play_services_resolution_required_title") : com.google.android.gms.common.internal.n.d(i, context);
        if (strF == null) {
            strF = context.getResources().getString(2131887307);
        }
        String strE = (i == 6 || i == 19) ? com.google.android.gms.common.internal.n.e(context, "common_google_play_services_resolution_required_text", com.google.android.gms.common.internal.n.a(context)) : com.google.android.gms.common.internal.n.c(i, context);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService(RemoteMessageConst.NOTIFICATION);
        com.google.android.gms.common.internal.g.i(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        androidx.core.app.v vVar = new androidx.core.app.v(context, (String) null);
        vVar.o = true;
        vVar.g(16, true);
        vVar.e = androidx.core.app.v.b(strF);
        androidx.core.app.u uVar = new androidx.core.app.u();
        uVar.e = androidx.core.app.v.b(strE);
        vVar.j(uVar);
        if (ei1.d.a(context)) {
            vVar.z.icon = context.getApplicationInfo().icon;
            vVar.k = 2;
            if (ei1.d.b(context)) {
                vVar.b.add(new NotificationCompat.Action(resources.getString(2131887319), pendingIntent));
            } else {
                vVar.g = pendingIntent;
            }
        } else {
            vVar.z.icon = R.drawable.stat_sys_warning;
            vVar.k(resources.getString(2131887307));
            vVar.z.when = System.currentTimeMillis();
            vVar.g = pendingIntent;
            vVar.d(strE);
        }
        if (ei1.i.a()) {
            if (!ei1.i.a()) {
                throw new IllegalStateException();
            }
            synchronized (c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(2131887306);
            if (notificationChannel == null) {
                ah.q.d(notificationManager, g.a(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                ah.q.d(notificationManager, notificationChannel);
            }
            vVar.w = "com.google.android.gms.availability";
        }
        Notification notificationA = vVar.a();
        if (i == 1 || i == 2 || i == 3) {
            k.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationA);
    }

    @ResultIgnorabilityUnspecified
    public final void g(@NonNull Activity activity, @NonNull com.google.android.gms.common.api.internal.i iVar, int i, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i, new com.google.android.gms.common.internal.p(super.a(activity, i, "d"), iVar), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        e(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
