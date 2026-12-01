package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import androidx.collection.h;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzho {
    private static volatile zzii zza;

    private zzho() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034 A[Catch: all -> 0x001f, TryCatch #6 {all -> 0x001f, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0015, B:18:0x0034, B:72:0x013c, B:13:0x0022, B:15:0x002a, B:20:0x003b, B:22:0x0041, B:24:0x0047, B:25:0x004b, B:71:0x0137, B:73:0x013f, B:74:0x0142, B:75:0x0143, B:26:0x004f, B:27:0x0052, B:28:0x005f, B:30:0x0065, B:35:0x0076, B:37:0x007c, B:38:0x0080, B:58:0x0108, B:59:0x010b, B:67:0x012c, B:66:0x0117, B:68:0x012d, B:69:0x0132, B:70:0x0133, B:33:0x006d, B:34:0x0072), top: B:90:0x0005, inners: #4 }] */
    public static zzii zza(Context context) {
        zzii zziiVar;
        zzii zziiVarZzc;
        zzii zziiVarZzc2;
        synchronized (zzho.class) {
            try {
                zziiVar = zza;
                if (zziiVar == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    if (!str.equals("eng") && !str.equals("userdebug")) {
                        zziiVarZzc2 = zzii.zzc();
                    } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                        if (zzhb.zzb() && !context.isDeviceProtectedStorage()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                                zziiVarZzc = file.exists() ? zzii.zzd(file) : zzii.zzc();
                            } catch (RuntimeException unused) {
                                zziiVarZzc = zzii.zzc();
                            }
                            if (zziiVarZzc.zzb()) {
                                Object objZza = zziiVarZzc.zza();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) objZza)));
                                    try {
                                        h hVar = new h();
                                        HashMap map = new HashMap();
                                        while (true) {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            String[] strArrSplit = line.split(" ", 3);
                                            if (strArrSplit.length == 3) {
                                                String str3 = new String(strArrSplit[0]);
                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                String strDecode2 = (String) map.get(strArrSplit[2]);
                                                if (strDecode2 == null) {
                                                    String str4 = new String(strArrSplit[2]);
                                                    strDecode2 = Uri.decode(str4);
                                                    if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                        map.put(str4, strDecode2);
                                                    }
                                                }
                                                if (!hVar.containsKey(str3)) {
                                                    hVar.put(str3, new h());
                                                }
                                                ((h) hVar.get(str3)).put(strDecode, strDecode2);
                                            }
                                        }
                                        objZza.toString();
                                        context.getPackageName();
                                        zzhh zzhhVar = new zzhh(hVar);
                                        bufferedReader.close();
                                        zziiVarZzc2 = zzii.zzd(zzhhVar);
                                    } catch (Throwable th2) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable th3) {
                                            try {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        throw th2;
                                    }
                                } catch (IOException e12) {
                                    throw new RuntimeException(e12);
                                }
                            } else {
                                zziiVarZzc2 = zzii.zzc();
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } else {
                        zziiVarZzc2 = zzii.zzc();
                    }
                    zziiVar = zziiVarZzc2;
                    zza = zziiVar;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return zziiVar;
    }
}
