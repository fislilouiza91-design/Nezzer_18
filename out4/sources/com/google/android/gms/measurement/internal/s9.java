package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzpq;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.data.Message;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s9 extends q5 {
    public static final String[] g = {"firebase_", "google_", "ga_"};
    public static final String[] h = {"_err"};
    public SecureRandom c;
    public final AtomicLong d;
    public int e;
    public Integer f;

    public s9(x4 x4Var) {
        super(x4Var);
        this.f = null;
        this.d = new AtomicLong(0L);
    }

    public static boolean O(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean R(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static boolean S(String str) {
        com.google.android.gms.common.internal.g.e(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean T(Context context) {
        ActivityInfo receiverInfo;
        com.google.android.gms.common.internal.g.i(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean U(Context context) {
        com.google.android.gms.common.internal.g.i(context);
        return Build.VERSION.SDK_INT >= 24 ? b0(context, "com.google.android.gms.measurement.AppMeasurementJobService") : b0(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean V(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            com.google.android.gms.common.internal.g.i(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static byte[] W(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static final boolean X(int i, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public static boolean a0(String str, String[] strArr) {
        com.google.android.gms.common.internal.g.i(strArr);
        for (Object obj : strArr) {
            if (str == obj) {
                return true;
            }
            if (str != null && str.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @VisibleForTesting
    public static long i0(byte[] bArr) {
        com.google.android.gms.common.internal.g.i(bArr);
        int length = bArr.length;
        if (length <= 0) {
            throw new IllegalStateException();
        }
        int i = 0;
        long j = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j;
    }

    public static String m(int i, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i))).concat("...");
        }
        return null;
    }

    public static MessageDigest n() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static ArrayList p(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzac zzacVar = (zzac) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(HiAnalyticsConstant.BI_KEY_APP_ID, zzacVar.zza);
            bundle.putString(FirebaseAnalytics.Param.ORIGIN, zzacVar.zzb);
            bundle.putLong("creation_timestamp", zzacVar.zzd);
            bundle.putString(AuthenticationTokenClaims.JSON_KEY_NAME, zzacVar.zzc.zzb);
            Object objZza = zzacVar.zzc.zza();
            com.google.android.gms.common.internal.g.i(objZza);
            s5.b(bundle, objZza);
            bundle.putBoolean("active", zzacVar.zze);
            String str = zzacVar.zzf;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzau zzauVar = zzacVar.zzg;
            if (zzauVar != null) {
                bundle.putString("timed_out_event_name", zzauVar.zza);
                zzas zzasVar = zzauVar.zzb;
                if (zzasVar != null) {
                    bundle.putBundle("timed_out_event_params", zzasVar.zzc());
                }
            }
            bundle.putLong("trigger_timeout", zzacVar.zzh);
            zzau zzauVar2 = zzacVar.zzi;
            if (zzauVar2 != null) {
                bundle.putString("triggered_event_name", zzauVar2.zza);
                zzas zzasVar2 = zzauVar2.zzb;
                if (zzasVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzasVar2.zzc());
                }
            }
            bundle.putLong("triggered_timestamp", zzacVar.zzc.zzc);
            bundle.putLong("time_to_live", zzacVar.zzj);
            zzau zzauVar3 = zzacVar.zzk;
            if (zzauVar3 != null) {
                bundle.putString("expired_event_name", zzauVar3.zza);
                zzas zzasVar3 = zzauVar3.zzb;
                if (zzasVar3 != null) {
                    bundle.putBundle("expired_event_params", zzasVar3.zzc());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    @WorkerThread
    public static void s(f7 f7Var, Bundle bundle, boolean z) {
        if (bundle != null && f7Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = f7Var.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = f7Var.b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", f7Var.c);
                return;
            }
            z = false;
        }
        if (bundle != null && f7Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static void w(r9 r9Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        X(i, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        r9Var.a(bundle, str);
    }

    public final void A(zzcf zzcfVar, Bundle bundle) {
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning bundle value to wrapper");
        }
    }

    public final void B(zzcf zzcfVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning byte array to wrapper");
        }
    }

    public final void C(zzcf zzcfVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning int value to wrapper");
        }
    }

    public final void D(zzcf zzcfVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning long value to wrapper");
        }
    }

    public final void E(String str, zzcf zzcfVar) {
        try {
            zzcfVar.zze(androidx.recyclerview.widget.c.a("r", str));
        } catch (RemoteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning string value to wrapper");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    public final void F(String str, String str2, Bundle bundle, List list, boolean z) {
        int i;
        int iF0;
        int I;
        if (bundle == null) {
            return;
        }
        x4 x4Var = this.a;
        f fVar = x4Var.g;
        zzpq.zzc();
        if (fVar.a.g.o(null, g3.t0)) {
            s9 s9Var = fVar.a.l;
            x4.i(s9Var);
            if (s9Var.Q(231100000)) {
                i = 35;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        int i2 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                iF0 = !z ? f0(str3) : 0;
                if (iF0 == 0) {
                    iF0 = e0(str3);
                }
            } else {
                iF0 = 0;
            }
            if (iF0 != 0) {
                r(bundle, iF0, str3, iF0 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                boolean zO = O(bundle.get(str3));
                p3 p3Var = x4Var.i;
                if (zO) {
                    x4.k(p3Var);
                    p3Var.k.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    I = 22;
                } else {
                    I = I(str, str3, bundle.get(str3), bundle, list, z, false);
                }
                if (I != 0 && !"_ev".equals(str3)) {
                    r(bundle, I, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (S(str3) && !a0(str3, w5.d)) {
                    i2++;
                    boolean zQ = Q(231100000);
                    k3 k3Var = x4Var.m;
                    if (!zQ) {
                        x4.k(p3Var);
                        p3Var.h.c(k3Var.d(str), k3Var.b(bundle), "Item array not supported on client's version of Google Play Services (Android Only)");
                        X(23, bundle);
                        bundle.remove(str3);
                    } else if (i2 > i) {
                        zzpq.zzc();
                        if (x4Var.g.o(null, g3.t0)) {
                            x4.k(p3Var);
                            p3Var.h.c(k3Var.d(str), k3Var.b(bundle), "Item can't contain more than " + i + " item-scoped custom params");
                            X(28, bundle);
                            bundle.remove(str3);
                        } else {
                            x4.k(p3Var);
                            p3Var.h.c(k3Var.d(str), k3Var.b(bundle), "Item cannot contain custom parameters");
                            X(23, bundle);
                            bundle.remove(str3);
                        }
                    }
                }
            }
        }
    }

    public final boolean G(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        x4 x4Var = this.a;
        if (!zIsEmpty) {
            com.google.android.gms.common.internal.g.i(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(x4Var.b)) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.h.b(p3.n(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
                return false;
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                com.google.android.gms.common.internal.g.i(str2);
                if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    return true;
                }
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.h.b(p3.n(str2), "Invalid admob_app_id. Analytics disabled.");
                return false;
            }
            if (TextUtils.isEmpty(x4Var.b)) {
                p3 p3Var3 = x4Var.i;
                x4.k(p3Var3);
                p3Var3.h.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
        }
        return false;
    }

    public final boolean H(int i, String str, String str2) {
        x4 x4Var = this.a;
        if (str2 == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        p3 p3Var2 = x4Var.i;
        x4.k(p3Var2);
        p3Var2.h.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    @WorkerThread
    public final int I(String str, String str2, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i;
        int i2;
        int size;
        g();
        boolean zO = O(obj);
        int i3 = 0;
        x4 x4Var = this.a;
        if (!zO) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!a0(str2, w5.c)) {
                return 20;
            }
            g8 g8VarS = x4Var.s();
            g8VarS.g();
            g8VarS.h();
            if (g8VarS.o()) {
                s9 s9Var = g8VarS.a.l;
                x4.i(s9Var);
                if (s9Var.h0() < 200900) {
                    return 25;
                }
            }
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.k.d("Parameter array is too long; discarded. Value kind, name, array length", RemoteMessageConst.MessageBody.PARAM, str2, Integer.valueOf(size));
                i = 17;
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
            } else {
                i = 0;
            }
        }
        if (R(str) || R(str2)) {
            x4Var.getClass();
            i2 = 256;
        } else {
            x4Var.getClass();
            i2 = 100;
        }
        if (!K(i2, RemoteMessageConst.MessageBody.PARAM, str2, obj)) {
            if (!z2) {
                return 4;
            }
            if (obj instanceof Bundle) {
                F(str, str2, (Bundle) obj, list, z);
                return i;
            }
            if (obj instanceof Parcelable[]) {
                Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                int length = parcelableArr2.length;
                while (i3 < length) {
                    Parcelable parcelable = parcelableArr2[i3];
                    if (!(parcelable instanceof Bundle)) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.k.c(parcelable.getClass(), str2, "All Parcelable[] elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    F(str, str2, (Bundle) parcelable, list, z);
                    i3++;
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    if (!(obj2 instanceof Bundle)) {
                        p3 p3Var3 = x4Var.i;
                        x4.k(p3Var3);
                        p3Var3.k.c(obj2 != null ? obj2.getClass() : "null", str2, "All ArrayList elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    F(str, str2, (Bundle) obj2, list, z);
                    i3++;
                }
            }
        }
        return i;
    }

    public final boolean J(String str, String[] strArr, String[] strArr2, String str2) {
        x4 x4Var = this.a;
        if (str2 == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = g;
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(strArr3[i])) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.h.c(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !a0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && a0(str2, strArr2)) {
            return true;
        }
        p3 p3Var3 = x4Var.i;
        x4.k(p3Var3);
        p3Var3.h.c(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final boolean K(int i, String str, String str2, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String string = obj.toString();
        if (string.codePointCount(0, string.length()) > i) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.k.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
            return false;
        }
        return true;
    }

    public final boolean L(String str, String str2) {
        x4 x4Var = this.a;
        if (str2 == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.h.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                p3 p3Var3 = x4Var.i;
                x4.k(p3Var3);
                p3Var3.h.c(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                p3 p3Var4 = x4Var.i;
                x4.k(p3Var4);
                p3Var4.h.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean M(String str, String str2) {
        x4 x4Var = this.a;
        if (str2 == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.h.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.h.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            p3 p3Var3 = x4Var.i;
            x4.k(p3Var3);
            p3Var3.h.c(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                p3 p3Var4 = x4Var.i;
                x4.k(p3Var4);
                p3Var4.h.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    @WorkerThread
    public final boolean N(String str) {
        g();
        x4 x4Var = this.a;
        if (gi1.c.a(x4Var.a).a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        p3Var.m.b(str, "Permission not granted");
        return false;
    }

    @VisibleForTesting
    public final boolean P(Context context, String str) {
        Signature[] signatureArr;
        x4 x4Var = this.a;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoB = gi1.c.a(context).b(64, str);
            if (packageInfoB == null || (signatureArr = packageInfoB.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.b(e, "Package name not found");
            return true;
        } catch (CertificateException e2) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.b(e2, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean Q(int i) {
        Boolean bool = this.a.s().e;
        if (h0() < i / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int Y(String str) {
        boolean zEquals = "_ldl".equals(str);
        x4 x4Var = this.a;
        if (zEquals) {
            x4Var.getClass();
            return Message.FLAG_RET;
        }
        if ("_id".equals(str)) {
            x4Var.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            x4Var.getClass();
            return 100;
        }
        x4Var.getClass();
        return 36;
    }

    public final Object Z(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return m(i, obj.toString(), z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleL0 = l0((Bundle) parcelable);
                if (!bundleL0.isEmpty()) {
                    arrayList.add(bundleL0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int c0(Object obj, String str) {
        return "_ldl".equals(str) ? K(Y(str), "user property referrer", str, obj) : K(Y(str), "user property", str, obj) ? 0 : 7;
    }

    public final int d0(String str) {
        if (!L("event", str)) {
            return 2;
        }
        if (!J("event", v5.a, v5.b, str)) {
            return 13;
        }
        this.a.getClass();
        return !H(40, "event", str) ? 2 : 0;
    }

    public final int e0(String str) {
        if (!L("event param", str)) {
            return 3;
        }
        if (!J("event param", null, null, str)) {
            return 14;
        }
        this.a.getClass();
        return !H(40, "event param", str) ? 3 : 0;
    }

    public final int f0(String str) {
        if (!M("event param", str)) {
            return 3;
        }
        if (!J("event param", null, null, str)) {
            return 14;
        }
        this.a.getClass();
        return !H(40, "event param", str) ? 3 : 0;
    }

    public final int g0(String str) {
        if (!L("user property", str)) {
            return 6;
        }
        if (!J("user property", d.b, null, str)) {
            return 15;
        }
        this.a.getClass();
        return !H(24, "user property", str) ? 6 : 0;
    }

    @Override // com.google.android.gms.measurement.internal.q5
    public final boolean h() {
        return true;
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int h0() {
        if (this.f == null) {
            com.google.android.gms.common.i iVar = com.google.android.gms.common.i.b;
            Context context = this.a.a;
            iVar.getClass();
            AtomicBoolean atomicBoolean = com.google.android.gms.common.k.a;
            int i = 0;
            try {
                i = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            this.f = Integer.valueOf(i / 1000);
        }
        return this.f.intValue();
    }

    public final long j0() {
        long andIncrement;
        long j;
        if (this.d.get() != 0) {
            synchronized (this.d) {
                this.d.compareAndSet(-1L, 1L);
                andIncrement = this.d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.d) {
            long jNanoTime = System.nanoTime();
            this.a.n.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i = this.e + 1;
            this.e = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    public final Object k(Object obj, String str) {
        boolean zEquals = "_ev".equals(str);
        int i = 256;
        x4 x4Var = this.a;
        if (zEquals) {
            x4Var.getClass();
            return Z(256, obj, true, true);
        }
        if (R(str)) {
            x4Var.getClass();
        } else {
            x4Var.getClass();
            i = 100;
        }
        return Z(i, obj, false, true);
    }

    public final Bundle k0(Uri uri, boolean z) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    queryParameter5 = uri.getQueryParameter("utm_id");
                    queryParameter6 = uri.getQueryParameter("dclid");
                    queryParameter7 = uri.getQueryParameter("srsltid");
                    queryParameter8 = z ? uri.getQueryParameter("sfmc_id") : null;
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                }
                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && (!z || TextUtils.isEmpty(queryParameter8))) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("campaign", queryParameter);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("source", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("medium", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("gclid", queryParameter4);
                }
                String queryParameter9 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString(FirebaseAnalytics.Param.TERM, queryParameter9);
                }
                String queryParameter10 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter10)) {
                    bundle.putString("content", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter(FirebaseAnalytics.Param.ACLID);
                if (!TextUtils.isEmpty(queryParameter11)) {
                    bundle.putString(FirebaseAnalytics.Param.ACLID, queryParameter11);
                }
                String queryParameter12 = uri.getQueryParameter(FirebaseAnalytics.Param.CP1);
                if (!TextUtils.isEmpty(queryParameter12)) {
                    bundle.putString(FirebaseAnalytics.Param.CP1, queryParameter12);
                }
                String queryParameter13 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter13)) {
                    bundle.putString("anid", queryParameter13);
                }
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString(FirebaseAnalytics.Param.CAMPAIGN_ID, queryParameter5);
                }
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("dclid", queryParameter6);
                }
                String queryParameter14 = uri.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter14)) {
                    bundle.putString(FirebaseAnalytics.Param.SOURCE_PLATFORM, queryParameter14);
                }
                String queryParameter15 = uri.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter15)) {
                    bundle.putString(FirebaseAnalytics.Param.CREATIVE_FORMAT, queryParameter15);
                }
                String queryParameter16 = uri.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter16)) {
                    bundle.putString(FirebaseAnalytics.Param.MARKETING_TACTIC, queryParameter16);
                }
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("srsltid", queryParameter7);
                }
                if (z && !TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("sfmc_id", queryParameter8);
                }
                return bundle;
            } catch (UnsupportedOperationException e) {
                p3 p3Var = this.a.i;
                x4.k(p3Var);
                p3Var.i.b(e, "Install referrer url isn't a hierarchical URI");
            }
        }
        return null;
    }

    public final Object l(Object obj, String str) {
        return "_ldl".equals(str) ? Z(Y(str), obj, true, false) : Z(Y(str), obj, false, false);
    }

    public final Bundle l0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objK = k(bundle.get(str), str);
                if (objK == null) {
                    x4 x4Var = this.a;
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.k.b(x4Var.m.e(str), "Param value can't be null");
                } else {
                    x(str, bundle2, objK);
                }
            }
        }
        return bundle2;
    }

    public final Bundle m0(String str, Bundle bundle, List list, boolean z) {
        int iF0;
        boolean zA0 = a0(str, v5.d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        x4 x4Var = this.a;
        s9 s9Var = x4Var.g.a.l;
        x4.i(s9Var);
        int i = s9Var.Q(201500000) ? 100 : 25;
        int i2 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                iF0 = !z ? f0(str2) : 0;
                if (iF0 == 0) {
                    iF0 = e0(str2);
                }
            } else {
                iF0 = 0;
            }
            if (iF0 != 0) {
                r(bundle2, iF0, str2, iF0 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int I = I(str, str2, bundle.get(str2), bundle2, list, z, zA0);
                if (I == 17) {
                    r(bundle2, 17, str2, Boolean.FALSE);
                } else if (I != 0 && !"_ev".equals(str2)) {
                    r(bundle2, I, I == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (S(str2) && (i2 = i2 + 1) > i) {
                    String strC = androidx.core.os.l.c(i, "Event can't contain more than ", " params");
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    k3 k3Var = x4Var.m;
                    p3Var.h.c(k3Var.d(str), k3Var.b(bundle), strC);
                    X(5, bundle2);
                    bundle2.remove(str2);
                }
            }
        }
        return bundle2;
    }

    public final zzau n0(String str, Bundle bundle, String str2, long j, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (d0(str) != 0) {
            x4 x4Var = this.a;
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.b(x4Var.m.f(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleM0 = m0(str, bundle2, Collections.singletonList("_o"), true);
        if (z) {
            bundleM0 = l0(bundleM0);
        }
        com.google.android.gms.common.internal.g.i(bundleM0);
        return new zzau(str, new zzas(bundleM0), str2, j);
    }

    @EnsuresNonNull({"this.secureRandom"})
    @WorkerThread
    public final SecureRandom o() {
        g();
        if (this.c == null) {
            this.c = new SecureRandom();
        }
        return this.c;
    }

    @WorkerThread
    public final void q(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(Long.valueOf(j2), "Params already contained engagement");
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    public final void r(Bundle bundle, int i, String str, Object obj) {
        if (X(i, bundle)) {
            this.a.getClass();
            bundle.putString("_ev", m(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final void t(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                s9 s9Var = this.a.l;
                x4.i(s9Var);
                s9Var.x(str, bundle, bundle2.get(str));
            }
        }
    }

    public final void u(Parcelable[] parcelableArr, int i, boolean z) {
        com.google.android.gms.common.internal.g.i(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (S(str) && !a0(str, w5.d) && (i2 = i2 + 1) > i) {
                    x4 x4Var = this.a;
                    if (z) {
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        k3 k3Var = x4Var.m;
                        p3Var.h.c(k3Var.e(str), k3Var.b(bundle), "Param can't contain more than " + i + " item-scoped custom parameters");
                        X(28, bundle);
                    } else {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        k3 k3Var2 = x4Var.m;
                        p3Var2.h.c(k3Var2.e(str), k3Var2.b(bundle), "Param cannot contain item-scoped custom parameters");
                        X(23, bundle);
                    }
                    bundle.remove(str);
                }
            }
        }
    }

    public final void v(q3 q3Var, int i) {
        Bundle bundle = q3Var.d;
        int i2 = 0;
        for (String str : new TreeSet(bundle.keySet())) {
            if (S(str) && (i2 = i2 + 1) > i) {
                String strC = androidx.core.os.l.c(i, "Event can't contain more than ", " params");
                x4 x4Var = this.a;
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                String str2 = q3Var.a;
                k3 k3Var = x4Var.m;
                p3Var.h.c(k3Var.d(str2), k3Var.b(bundle), strC);
                X(5, bundle);
                bundle.remove(str);
            }
        }
    }

    public final void x(String str, Bundle bundle, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            x4 x4Var = this.a;
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.k.c(x4Var.m.e(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
        }
    }

    public final void y(zzcf zzcfVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning boolean value to wrapper");
        }
    }

    public final void z(zzcf zzcfVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning bundle list to wrapper");
        }
    }
}
