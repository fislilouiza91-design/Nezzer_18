package xi1;

import android.app.Activity;
import androidx.annotation.MainThread;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0 extends LifecycleCallback {
    public final ArrayList b;

    public a0(com.google.android.gms.common.api.internal.i iVar) {
        super(iVar);
        this.b = new ArrayList();
        iVar.v("TaskOnStopCallback", this);
    }

    public static a0 i(Activity activity) {
        a0 a0Var;
        com.google.android.gms.common.api.internal.i iVarB = LifecycleCallback.b(activity);
        synchronized (iVarB) {
            try {
                a0Var = (a0) iVarB.W(a0.class, "TaskOnStopCallback");
                if (a0Var == null) {
                    a0Var = new a0(iVarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a0Var;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    @MainThread
    public final void h() {
        synchronized (this.b) {
            try {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    w wVar = (w) ((WeakReference) it.next()).get();
                    if (wVar != null) {
                        wVar.zzc();
                    }
                }
                this.b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(w wVar) {
        synchronized (this.b) {
            this.b.add(new WeakReference(wVar));
        }
    }
}
