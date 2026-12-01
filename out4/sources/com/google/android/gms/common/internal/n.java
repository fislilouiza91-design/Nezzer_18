package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n {

    @GuardedBy("cache")
    public static final androidx.collection.h a = new androidx.collection.h();

    @Nullable
    @GuardedBy("cache")
    public static Locale b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = gi1.c.a(context).a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    @NonNull
    public static String b(int i, Context context) {
        Resources resources = context.getResources();
        if (i == 1) {
            return resources.getString(2131887303);
        }
        if (i != 2) {
            return i != 3 ? resources.getString(R.string.ok) : resources.getString(2131887300);
        }
        return resources.getString(2131887310);
    }

    @NonNull
    public static String c(int i, Context context) {
        Resources resources = context.getResources();
        String strA = a(context);
        if (i == 1) {
            return resources.getString(2131887304, strA);
        }
        if (i == 2) {
            return ei1.d.b(context) ? resources.getString(2131887314) : resources.getString(2131887311, strA);
        }
        if (i == 3) {
            return resources.getString(2131887301, strA);
        }
        if (i == 5) {
            return e(context, "common_google_play_services_invalid_account_text", strA);
        }
        if (i == 7) {
            return e(context, "common_google_play_services_network_error_text", strA);
        }
        if (i == 9) {
            return resources.getString(2131887309, strA);
        }
        if (i == 20) {
            return e(context, "common_google_play_services_restricted_profile_text", strA);
        }
        switch (i) {
            case 16:
                return e(context, "common_google_play_services_api_unavailable_text", strA);
            case 17:
                return e(context, "common_google_play_services_sign_in_failed_text", strA);
            case 18:
                return resources.getString(2131887313, strA);
            default:
                return resources.getString(2131887308, strA);
        }
    }

    @Nullable
    public static String d(int i, Context context) {
        Resources resources = context.getResources();
        if (i == 1) {
            return resources.getString(2131887305);
        }
        if (i == 2) {
            return resources.getString(2131887312);
        }
        if (i == 3) {
            return resources.getString(2131887302);
        }
        if (i == 5) {
            return f(context, "common_google_play_services_invalid_account_title");
        }
        if (i == 7) {
            return f(context, "common_google_play_services_network_error_title");
        }
        if (i == 17) {
            return f(context, "common_google_play_services_sign_in_failed_title");
        }
        if (i != 20) {
            return null;
        }
        return f(context, "common_google_play_services_restricted_profile_title");
    }

    public static String e(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strF = f(context, str);
        if (strF == null) {
            strF = resources.getString(2131887308);
        }
        return String.format(resources.getConfiguration().locale, strF, str2);
    }

    @Nullable
    public static String f(Context context, String str) {
        Resources resourcesForApplication;
        androidx.collection.h hVar = a;
        synchronized (hVar) {
            try {
                Locale locale = androidx.core.os.i.a(context.getResources().getConfiguration()).a.get(0);
                if (!locale.equals(b)) {
                    hVar.clear();
                    b = locale;
                }
                String str2 = (String) hVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                int i = com.google.android.gms.common.j.e;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication != null) {
                    int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier != 0) {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            a.put(str, string);
                            return string;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
