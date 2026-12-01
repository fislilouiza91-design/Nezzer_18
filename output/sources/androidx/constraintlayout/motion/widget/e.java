package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.os.UserManager;
import android.view.View;
import com.google.android.gms.internal.auth.b0;
import com.google.android.gms.internal.auth.g0;
import com.google.android.gms.internal.auth.q0;
import com.google.android.gms.internal.auth.s0;
import com.google.android.gms.internal.auth.zzdh;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1455a;

    public /* synthetic */ e(Context context) {
        this.f1455a = context;
    }

    public float a(View view, String str) {
        HashMap map = (HashMap) this.f1455a;
        if (!map.containsKey(view)) {
            return Float.NaN;
        }
        HashMap map2 = (HashMap) map.get(view);
        if (!map2.containsKey(str)) {
            return Float.NaN;
        }
        float[] fArr = (float[]) map2.get(str);
        if (fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[Catch: all -> 0x0025, TryCatch #4 {all -> 0x0025, blocks: (B:4:0x000b, B:6:0x000f, B:8:0x001b, B:18:0x003a, B:75:0x014b, B:13:0x0028, B:15:0x0030, B:20:0x0041, B:25:0x004e, B:27:0x0054, B:28:0x0058, B:74:0x0146, B:76:0x014e, B:77:0x0151, B:78:0x0152, B:29:0x005c, B:30:0x005f, B:31:0x006e, B:33:0x0074, B:38:0x0085, B:40:0x008b, B:41:0x008f, B:61:0x0117, B:62:0x011a, B:70:0x013b, B:69:0x0126, B:71:0x013c, B:72:0x0141, B:73:0x0142, B:36:0x007c, B:37:0x0081), top: B:91:0x000b, inners: #5 }] */
    @Override // com.google.android.gms.internal.auth.s0
    public Object zza() {
        zzdh zzdhVar;
        zzdh zzdhVarZzc;
        zzdh zzdhVarZzc2;
        Context contextCreateDeviceProtectedStorageContext = (Context) this.f1455a;
        Object obj = q0.f43694f;
        synchronized (g0.class) {
            try {
                zzdhVar = g0.f43645a;
                if (zzdhVar == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    if (!str.equals("eng") && !str.equals("userdebug")) {
                        zzdhVarZzc2 = zzdh.zzc();
                    } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                        UserManager userManager = com.google.android.gms.internal.auth.w.f43744a;
                        if ((Build.VERSION.SDK_INT >= 24) && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                        }
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                zzdhVarZzc = file.exists() ? zzdh.zzd(file) : zzdh.zzc();
                            } catch (RuntimeException unused) {
                                zzdhVarZzc = zzdh.zzc();
                            }
                            if (zzdhVarZzc.zzb()) {
                                Object objZza = zzdhVarZzc.zza();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) objZza)));
                                    try {
                                        androidx.collection.h hVar = new androidx.collection.h();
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
                                                    hVar.put(str3, new androidx.collection.h());
                                                }
                                                ((androidx.collection.h) hVar.get(str3)).put(strDecode, strDecode2);
                                            }
                                        }
                                        objZza.toString();
                                        contextCreateDeviceProtectedStorageContext.getPackageName();
                                        b0 b0Var = new b0(hVar);
                                        bufferedReader.close();
                                        zzdhVarZzc2 = zzdh.zzd(b0Var);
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
                                zzdhVarZzc2 = zzdh.zzc();
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } else {
                        zzdhVarZzc2 = zzdh.zzc();
                    }
                    zzdhVar = zzdhVarZzc2;
                    g0.f43645a = zzdhVar;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return zzdhVar;
    }

    public e() {
        this.f1455a = new HashMap();
    }
}
