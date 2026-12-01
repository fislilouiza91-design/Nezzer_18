package gi1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import ei1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f53727a;

    public b(@NonNull Context context) {
        this.f53727a = context;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public final ApplicationInfo a(int i12, @NonNull String str) throws PackageManager.NameNotFoundException {
        return this.f53727a.getPackageManager().getApplicationInfo(str, i12);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public final PackageInfo b(int i12, @NonNull String str) throws PackageManager.NameNotFoundException {
        return this.f53727a.getPackageManager().getPackageInfo(str, i12);
    }

    @KeepForSdk
    public final boolean c() {
        String nameForUid;
        int callingUid = Binder.getCallingUid();
        int iMyUid = Process.myUid();
        Context context = this.f53727a;
        if (callingUid == iMyUid) {
            return a.a(context);
        }
        if (!i.a() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }
}
