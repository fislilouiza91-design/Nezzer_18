package tj1;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f69360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IntentFilter f69361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f69362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f69363d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public f f69364e = null;

    public h(i iVar, IntentFilter intentFilter, Context context) {
        this.f69360a = iVar;
        this.f69361b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.f69362c = applicationContext != null ? applicationContext : context;
    }

    public final synchronized void a(uj1.a aVar) {
        this.f69360a.c("registerListener", new Object[0]);
        this.f69363d.add(aVar);
        c();
    }

    public final synchronized void b(uj1.a aVar) {
        this.f69360a.c("unregisterListener", new Object[0]);
        this.f69363d.remove(aVar);
        c();
    }

    public final void c() {
        f fVar;
        HashSet hashSet = this.f69363d;
        boolean zIsEmpty = hashSet.isEmpty();
        Context context = this.f69362c;
        if (!zIsEmpty && this.f69364e == null) {
            f fVar2 = new f(this);
            this.f69364e = fVar2;
            int i12 = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.f69361b;
            if (i12 >= 33) {
                context.registerReceiver(fVar2, intentFilter, 2);
            } else {
                context.registerReceiver(fVar2, intentFilter);
            }
        }
        if (!hashSet.isEmpty() || (fVar = this.f69364e) == null) {
            return;
        }
        context.unregisterReceiver(fVar);
        this.f69364e = null;
    }
}
