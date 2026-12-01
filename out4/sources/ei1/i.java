package ei1;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class i {
    @ChecksSdkIntAtLeast(api = 26)
    @KeepForSdk
    public static boolean a() {
        return Build.VERSION.SDK_INT >= 26;
    }
}
