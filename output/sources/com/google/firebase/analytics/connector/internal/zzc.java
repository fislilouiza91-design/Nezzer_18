package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzix;
import com.google.android.gms.internal.measurement.zzja;
import com.google.android.gms.internal.measurement.zzjb;
import com.google.android.gms.measurement.internal.d;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzc {
    public static final /* synthetic */ int zza = 0;
    private static final zzjb zzb = zzjb.zzi("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", FirebaseAnalytics.Event.CAMPAIGN_DETAILS, "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    private static final zzja zzc = zzja.zzj("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
    private static final zzja zzd = zzja.zzi("auto", "app", "am");
    private static final zzja zze = zzja.zzh("_r", "_dbg");
    private static final zzja zzf;
    private static final zzja zzg;

    static {
        zzix zzixVar = new zzix();
        zzixVar.zza(d.f43975b);
        zzixVar.zza(d.f43976c);
        zzf = zzixVar.zzb();
        zzg = zzja.zzh("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    public static boolean zza(String str, String str2, Bundle bundle) {
        byte b12;
        if (!Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2)) {
            return true;
        }
        if (!zzd(str) || bundle == null) {
            return false;
        }
        zzja zzjaVar = zze;
        int size = zzjaVar.size();
        int i12 = 0;
        while (i12 < size) {
            boolean zContainsKey = bundle.containsKey((String) zzjaVar.get(i12));
            i12++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    b12 = 2;
                } else {
                    b12 = -1;
                }
            } else if (str.equals("fdl")) {
                b12 = 1;
            } else {
                b12 = -1;
            }
        } else if (str.equals(Constants.ScionAnalytics.ORIGIN_FCM)) {
            b12 = 0;
        } else {
            b12 = -1;
        }
        if (b12 == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        if (b12 == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        if (b12 != 2) {
            return false;
        }
        bundle.putString("_cis", "fiam_integration");
        return true;
    }

    public static boolean zzb(String str, Bundle bundle) {
        if (zzc.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        zzja zzjaVar = zze;
        int size = zzjaVar.size();
        int i12 = 0;
        while (i12 < size) {
            boolean zContainsKey = bundle.containsKey((String) zzjaVar.get(i12));
            i12++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzc(String str) {
        return !zzb.contains(str);
    }

    public static boolean zzd(String str) {
        return !zzd.contains(str);
    }

    public static boolean zze(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals(Constants.ScionAnalytics.ORIGIN_FCM) || str.equals("frc");
        }
        if (Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION.equals(str2)) {
            return str.equals(Constants.ScionAnalytics.ORIGIN_FCM) || str.equals("fiam");
        }
        if (zzf.contains(str2)) {
            return false;
        }
        zzja zzjaVar = zzg;
        int size = zzjaVar.size();
        int i12 = 0;
        while (i12 < size) {
            boolean zMatches = str2.matches((String) zzjaVar.get(i12));
            i12++;
            if (zMatches) {
                return false;
            }
        }
        return true;
    }
}
