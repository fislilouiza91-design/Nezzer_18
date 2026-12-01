package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ProfileVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.concurrent.futures.b<CompilationStatus> f3220a = new androidx.concurrent.futures.b<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3221b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static CompilationStatus f3222c = null;

    public static class CompilationStatus {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface ResultCode {
        }
    }

    @RequiresApi(33)
    public static class a {
        @DoNotInline
        public static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f3226d;

        public b(int i10, int i11, long j10, long j11) {
            this.f3223a = i10;
            this.f3224b = i11;
            this.f3225c = j10;
            this.f3226d = j11;
        }

        public static b a(@NonNull File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }

        public final void b(@NonNull File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f3223a);
                dataOutputStream.writeInt(this.f3224b);
                dataOutputStream.writeLong(this.f3225c);
                dataOutputStream.writeLong(this.f3226d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f3224b == bVar.f3224b && this.f3225c == bVar.f3225c && this.f3223a == bVar.f3223a && this.f3226d == bVar.f3226d) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f3224b), Long.valueOf(this.f3225c), Integer.valueOf(this.f3223a), Long.valueOf(this.f3226d));
        }
    }

    public static long a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static CompilationStatus b() {
        CompilationStatus compilationStatus = new CompilationStatus();
        f3222c = compilationStatus;
        f3220a.set(compilationStatus);
        return f3222c;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @WorkerThread
    public static void c(@NonNull Context context, boolean z10) {
        b bVarA;
        int i10;
        if (z10 || f3222c == null) {
            synchronized (f3221b) {
                if (!z10) {
                    try {
                        if (f3222c != null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28 && i11 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i12 = 0;
                    boolean z11 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z12 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                bVarA = b.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            bVarA = null;
                        }
                        if (bVarA != null && bVarA.f3225c == jA && (i10 = bVarA.f3224b) != 2) {
                            i12 = i10;
                        } else if (z11) {
                            i12 = 1;
                        } else if (z12) {
                            i12 = 2;
                        }
                        if (z10 && z12 && i12 != 1) {
                            i12 = 2;
                        }
                        b bVar = new b(1, (bVarA == null || bVarA.f3224b != 2 || i12 != 1 || length >= bVarA.f3226d) ? i12 : 3, jA, length2);
                        if (bVarA == null || !bVarA.equals(bVar)) {
                            try {
                                bVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
