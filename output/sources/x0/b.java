package x0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import android.taobao.windvane.runtimepermission.PermissionActivity;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f72617a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f72618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String[] f72619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Runnable f72620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Runnable f72621d;

        public final void a() {
            if (Build.VERSION.SDK_INT < 23) {
                if (ContextCompat.a(this.f72618a, this.f72619b[0]) == 0) {
                    this.f72620c.run();
                    return;
                } else {
                    this.f72621d.run();
                    return;
                }
            }
            String[] strArr = this.f72619b;
            if (strArr.length == 1 && strArr[0].equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                if (Settings.canDrawOverlays(this.f72618a)) {
                    this.f72620c.run();
                    return;
                }
                Intent intent = new Intent();
                intent.setClass(this.f72618a, PermissionActivity.class);
                intent.putExtra("permissions", this.f72619b);
                b.f72617a = this;
                this.f72618a.startActivity(intent);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : this.f72619b) {
                try {
                    if (ContextCompat.a(this.f72618a, str) != 0) {
                        arrayList.add(str);
                    }
                } catch (Throwable unused) {
                    this.f72620c.run();
                    return;
                }
            }
            if (arrayList.size() == 0) {
                this.f72620c.run();
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClass(this.f72618a, PermissionActivity.class);
            if (!(this.f72618a instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            intent2.putExtra("permissions", this.f72619b);
            intent2.putExtra("explain", (String) null);
            b.f72617a = this;
            this.f72618a.startActivity(intent2);
        }
    }

    public static synchronized a a(Context context, String[] strArr) {
        a aVar;
        try {
            if (context == null) {
                throw new NullPointerException("context can not be null");
            }
            if (strArr.length == 0) {
                throw new NullPointerException("permissions can not be null");
            }
            aVar = new a();
            aVar.f72618a = context;
            aVar.f72619b = strArr;
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar;
    }
}
