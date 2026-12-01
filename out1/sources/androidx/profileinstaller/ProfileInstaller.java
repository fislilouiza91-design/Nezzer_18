package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ProfileInstaller {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3219a = new a();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface DiagnosticCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ResultCode {
    }

    public class b implements c {
        @Override // androidx.profileinstaller.ProfileInstaller.c
        public final void a(@Nullable Serializable serializable, int i10) {
            if (i10 == 6 || i10 == 7 || i10 == 8) {
            }
        }
    }

    public interface c {
        void a(@Nullable Serializable serializable, int i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void a(@NonNull PackageInfo packageInfo, @NonNull File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0161 A[Catch: all -> 0x015e, TRY_ENTER, TryCatch #30 {all -> 0x015e, blocks: (B:90:0x013c, B:92:0x0148, B:103:0x0161, B:104:0x0166), top: B:248:0x013c }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0172 A[Catch: IllegalStateException -> 0x0157, IOException -> 0x0159, FileNotFoundException -> 0x015c, TRY_LEAVE, TryCatch #26 {FileNotFoundException -> 0x015c, IOException -> 0x0159, IllegalStateException -> 0x0157, blocks: (B:88:0x0134, B:93:0x0152, B:111:0x0172, B:109:0x016f, B:108:0x016c), top: B:256:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0188  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ab A[Catch: all -> 0x01ba, TRY_LEAVE, TryCatch #17 {all -> 0x01ba, blocks: (B:127:0x019f, B:129:0x01ab, B:138:0x01bd), top: B:239:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01bd A[Catch: all -> 0x01ba, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x01ba, blocks: (B:127:0x019f, B:129:0x01ab, B:138:0x01bd), top: B:239:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:149:0x01da  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:162:0x0202 A[Catch: all -> 0x0225, TRY_LEAVE, TryCatch #3 {all -> 0x0225, blocks: (B:159:0x01fa, B:160:0x01fc, B:162:0x0202), top: B:220:0x01fa }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0252  */
    /* JADX WARN: Code duplicated, block: B:208:0x025c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0266  */
    /* JADX WARN: Code duplicated, block: B:248:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0148 A[Catch: all -> 0x015e, TRY_LEAVE, TryCatch #30 {all -> 0x015e, blocks: (B:90:0x013c, B:92:0x0148, B:103:0x0161, B:104:0x0166), top: B:248:0x013c }] */
    @WorkerThread
    public static void b(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar, boolean z10) {
        FileInputStream fileInputStreamA;
        e[] eVarArrG;
        c cVar2;
        e[] eVarArr;
        byte[] bArr;
        boolean z11;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th2;
        byte[] bArr2;
        int i10;
        boolean z12;
        byte[] bArr3;
        ByteArrayOutputStream byteArrayOutputStream;
        int i11;
        d dVar;
        FileInputStream fileInputStreamA2;
        boolean z13;
        boolean z14;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z10) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j10 = dataInputStream.readLong();
                            dataInputStream.close();
                            z14 = j10 == packageInfo.lastUpdateTime;
                            if (z14) {
                                cVar.a(null, 2);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z14 = false;
                    }
                } else {
                    z14 = false;
                }
                if (z14) {
                    context.getPackageName();
                    ProfileVerifier.c(context, false);
                    return;
                }
            }
            context.getPackageName();
            int i12 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            d dVar2 = new d(assets, executor, cVar, name, file2);
            byte[] bArr4 = dVar2.f3232c;
            if (bArr4 != null) {
                if (file2.canWrite()) {
                    dVar2.f3235f = true;
                    byte[] bArr5 = k.f3253a;
                    try {
                        fileInputStreamA = dVar2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e10) {
                        cVar.a(e10, 6);
                        fileInputStreamA = null;
                    } catch (IOException e11) {
                        cVar.a(e11, 7);
                        fileInputStreamA = null;
                    }
                    try {
                        try {
                            if (fileInputStreamA != null) {
                                try {
                                    if (!Arrays.equals(bArr5, f.b(fileInputStreamA, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    eVarArrG = k.g(fileInputStreamA, f.b(fileInputStreamA, 4), dVar2.f3234e);
                                    try {
                                        fileInputStreamA.close();
                                    } catch (IOException e12) {
                                        cVar.a(e12, 7);
                                    }
                                    dVar2.f3236g = eVarArrG;
                                } catch (IOException e13) {
                                    cVar.a(e13, 7);
                                    fileInputStreamA.close();
                                    eVarArrG = null;
                                } catch (IllegalStateException e14) {
                                    cVar.a(e14, 8);
                                    fileInputStreamA.close();
                                    eVarArrG = null;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                fileInputStreamA.close();
                                throw th5;
                            } catch (IOException e15) {
                                cVar.a(e15, 7);
                                throw th5;
                            }
                        }
                    } catch (IOException e16) {
                        cVar.a(e16, 7);
                    }
                    e[] eVarArr2 = dVar2.f3236g;
                    if (eVarArr2 != null && (i11 = Build.VERSION.SDK_INT) >= 24 && i11 <= 33) {
                        if (i11 != 24 && i11 != 25) {
                            switch (i11) {
                                case 31:
                                case 32:
                                case 33:
                                    fileInputStreamA2 = dVar2.a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamA2 == null) {
                                        if (fileInputStreamA2 != null) {
                                            fileInputStreamA2.close();
                                        }
                                        dVar = null;
                                    } else {
                                        if (Arrays.equals(k.f3254b, f.b(fileInputStreamA2, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        dVar2.f3236g = k.d(fileInputStreamA2, f.b(fileInputStreamA2, 4), bArr4, eVarArr2);
                                        fileInputStreamA2.close();
                                        dVar = dVar2;
                                    }
                                    if (dVar != null) {
                                        dVar2 = dVar;
                                        break;
                                    }
                                default:
                                    cVar2 = dVar2.f3231b;
                                    eVarArr = dVar2.f3236g;
                                    if (eVarArr != null && (bArr3 = dVar2.f3232c) != null) {
                                        if (dVar2.f3235f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                byteArrayOutputStream.write(bArr5);
                                                byteArrayOutputStream.write(bArr3);
                                                if (k.i(byteArrayOutputStream, bArr3, eVarArr)) {
                                                    dVar2.f3237h = byteArrayOutputStream.toByteArray();
                                                    byteArrayOutputStream.close();
                                                    dVar2.f3236g = null;
                                                } else {
                                                    cVar2.a(null, 5);
                                                    dVar2.f3236g = null;
                                                    byteArrayOutputStream.close();
                                                }
                                            } catch (Throwable th6) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                    throw th6;
                                                } catch (Throwable th7) {
                                                    th6.addSuppressed(th7);
                                                    throw th6;
                                                }
                                            }
                                        } catch (IOException e17) {
                                            cVar2.a(e17, 7);
                                        } catch (IllegalStateException e18) {
                                            cVar2.a(e18, 8);
                                        }
                                    }
                                    bArr = dVar2.f3237h;
                                    if (bArr != null) {
                                        z11 = false;
                                    } else {
                                        try {
                                            if (dVar2.f3235f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                try {
                                                    byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                    try {
                                                        fileOutputStream = new FileOutputStream(dVar2.f3233d);
                                                        try {
                                                            try {
                                                                bArr2 = new byte[512];
                                                                while (true) {
                                                                    i10 = byteArrayInputStream.read(bArr2);
                                                                    if (i10 > 0) {
                                                                        fileOutputStream.write(bArr2, 0, i10);
                                                                    } else {
                                                                        try {
                                                                            dVar2.b(null, 1);
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            dVar2.f3237h = null;
                                                                            dVar2.f3236g = null;
                                                                            z11 = true;
                                                                        } catch (Throwable th8) {
                                                                            th = th8;
                                                                        }
                                                                    }
                                                                    th2 = th;
                                                                    try {
                                                                        fileOutputStream.close();
                                                                        throw th2;
                                                                    } catch (Throwable th9) {
                                                                        th2.addSuppressed(th9);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            Throwable th12 = th;
                                                            try {
                                                                byteArrayInputStream.close();
                                                                throw th12;
                                                            } catch (Throwable th13) {
                                                                th12.addSuppressed(th13);
                                                                throw th12;
                                                            }
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                    }
                                                } catch (FileNotFoundException e19) {
                                                    e = e19;
                                                    dVar2.b(e, 6);
                                                    dVar2.f3237h = null;
                                                    dVar2.f3236g = null;
                                                    z11 = false;
                                                } catch (IOException e20) {
                                                    e = e20;
                                                    dVar2.b(e, 7);
                                                    dVar2.f3237h = null;
                                                    dVar2.f3236g = null;
                                                    z11 = false;
                                                }
                                            } catch (FileNotFoundException e21) {
                                                e = e21;
                                                dVar2.b(e, 6);
                                                dVar2.f3237h = null;
                                                dVar2.f3236g = null;
                                                z11 = false;
                                            } catch (IOException e22) {
                                                e = e22;
                                                dVar2.b(e, 7);
                                                dVar2.f3237h = null;
                                                dVar2.f3236g = null;
                                                z11 = false;
                                            }
                                        } catch (Throwable th15) {
                                            dVar2.f3237h = null;
                                            dVar2.f3236g = null;
                                            throw th15;
                                        }
                                    }
                                    if (z11) {
                                        a(packageInfo, filesDir);
                                    }
                                    z12 = z11;
                                    break;
                            }
                        } else {
                            try {
                                fileInputStreamA2 = dVar2.a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamA2 == null) {
                                    try {
                                        if (Arrays.equals(k.f3254b, f.b(fileInputStreamA2, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        dVar2.f3236g = k.d(fileInputStreamA2, f.b(fileInputStreamA2, 4), bArr4, eVarArr2);
                                        fileInputStreamA2.close();
                                        dVar = dVar2;
                                    } catch (Throwable th16) {
                                        try {
                                            fileInputStreamA2.close();
                                            throw th16;
                                        } catch (Throwable th17) {
                                            th16.addSuppressed(th17);
                                            throw th16;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamA2 != null) {
                                        fileInputStreamA2.close();
                                    }
                                    dVar = null;
                                }
                            } catch (FileNotFoundException e23) {
                                cVar.a(e23, 9);
                            } catch (IOException e24) {
                                cVar.a(e24, 7);
                            } catch (IllegalStateException e25) {
                                dVar2.f3236g = null;
                                cVar.a(e25, 8);
                            }
                            if (dVar != null) {
                                dVar2 = dVar;
                            }
                        }
                    }
                    cVar2 = dVar2.f3231b;
                    eVarArr = dVar2.f3236g;
                    if (eVarArr != null) {
                        if (dVar2.f3235f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        byteArrayOutputStream.write(bArr5);
                        byteArrayOutputStream.write(bArr3);
                        if (k.i(byteArrayOutputStream, bArr3, eVarArr)) {
                            cVar2.a(null, 5);
                            dVar2.f3236g = null;
                            byteArrayOutputStream.close();
                        } else {
                            dVar2.f3237h = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            dVar2.f3236g = null;
                        }
                    }
                    bArr = dVar2.f3237h;
                    if (bArr != null) {
                        if (dVar2.f3235f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayInputStream = new ByteArrayInputStream(bArr);
                        fileOutputStream = new FileOutputStream(dVar2.f3233d);
                        bArr2 = new byte[512];
                        while (true) {
                            i10 = byteArrayInputStream.read(bArr2);
                            if (i10 > 0) {
                                fileOutputStream.write(bArr2, 0, i10);
                            } else {
                                dVar2.b(null, 1);
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                dVar2.f3237h = null;
                                dVar2.f3236g = null;
                                z11 = true;
                            }
                            th2 = th;
                            fileOutputStream.close();
                            throw th2;
                        }
                    }
                    z11 = false;
                    if (z11) {
                        a(packageInfo, filesDir);
                    }
                    z12 = z11;
                } else {
                    dVar2.b(null, 4);
                }
                if (z12 || !z10) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                ProfileVerifier.c(context, z13);
            }
            dVar2.b(Integer.valueOf(i12), 3);
            z12 = false;
            if (z12) {
                z13 = false;
            } else {
                z13 = false;
            }
            ProfileVerifier.c(context, z13);
        } catch (PackageManager.NameNotFoundException e26) {
            cVar.a(e26, 7);
            ProfileVerifier.c(context, false);
        }
    }

    public class a implements c {
        @Override // androidx.profileinstaller.ProfileInstaller.c
        public final void a(@Nullable Serializable serializable, int i10) {
        }
    }
}
