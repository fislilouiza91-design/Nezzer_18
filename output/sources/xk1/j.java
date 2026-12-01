package xk1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f73209b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f73210c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static j f73211d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bl1.a f73212a;

    public j(bl1.a aVar) {
        this.f73212a = aVar;
    }

    public final boolean a(@NonNull com.google.firebase.installations.local.a aVar) {
        if (TextUtils.isEmpty(aVar.f46535d)) {
            return true;
        }
        long j12 = aVar.f46537f + aVar.f46538g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f73212a.getClass();
        return j12 < timeUnit.toSeconds(System.currentTimeMillis()) + f73209b;
    }
}
