package tj1;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class h {
    public final i a;
    public final IntentFilter b;
    public final Context c;
    public final HashSet d = new HashSet();

    @Nullable
    public f e = null;

    public h(i iVar, IntentFilter intentFilter, Context context) {
        this.a = iVar;
        this.b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext != null ? applicationContext : context;
    }

    public final synchronized void a(uj1.a aVar) {
        this.a.c("registerListener", new Object[0]);
        this.d.add(aVar);
        c();
    }

    public final synchronized void b(uj1.a aVar) {
        this.a.c("unregisterListener", new Object[0]);
        this.d.remove(aVar);
        c();
    }

    public final void c() {
        f fVar;
        HashSet hashSet = this.d;
        boolean zIsEmpty = hashSet.isEmpty();
        Context context = this.c;
        if (!zIsEmpty && this.e == null) {
            f fVar2 = new f(this);
            this.e = fVar2;
            int i = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.b;
            if (i >= 33) {
                context.registerReceiver(fVar2, intentFilter, 2);
            } else {
                context.registerReceiver(fVar2, intentFilter);
            }
        }
        if (!hashSet.isEmpty() || (fVar = this.e) == null) {
            return;
        }
        context.unregisterReceiver(fVar);
        this.e = null;
    }
}
