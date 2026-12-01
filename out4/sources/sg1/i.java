package sg1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.annotation.RestrictTo;
import com.facebook.internal.FeatureManager;
import com.facebook.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class i {

    @NotNull
    public static final i a = new i();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @JvmStatic
    public static final void a() {
        if (dh1.a.b(i.class)) {
            return;
        }
        try {
            if (b.get()) {
                if (a.b()) {
                    FeatureManager featureManager = FeatureManager.a;
                    if (FeatureManager.b(FeatureManager.Feature.IapLoggingLib2)) {
                        e eVar = e.a;
                        e.b(p.a());
                        return;
                    }
                }
                d.b();
            }
        } catch (Throwable th) {
            dh1.a.a(i.class, th);
        }
    }

    public final boolean b() {
        if (!dh1.a.b(this)) {
            try {
                Context contextA = p.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                kotlin.jvm.internal.i.e(applicationInfo, "context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)");
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string != null && Integer.parseInt((String) w.M(string, new String[]{"."}, 3, 2).get(0)) >= 2) {
                    return true;
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
        return false;
    }
}
