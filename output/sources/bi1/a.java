package bi1;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5948c;

    @KeepForSdk
    public a(@NonNull String str, @NonNull String... strArr) {
        String string;
        int i12 = 2;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f5947b = string;
        this.f5946a = str;
        Object[] objArr = {str, 23};
        if (!(str.length() <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        while (i12 <= 7 && !Log.isLoggable(this.f5946a, i12)) {
            i12++;
        }
        this.f5948c = i12;
    }

    @NonNull
    @KeepForSdk
    public final void a(@NonNull String str, @NonNull Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        this.f5947b.concat(str);
    }
}
