package tj1;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class j implements Runnable {

    @Nullable
    public final xi1.h a;

    public j() {
        this.a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            xi1.h hVar = this.a;
            if (hVar != null) {
                hVar.c(e);
            }
        }
    }

    public j(@Nullable xi1.h hVar) {
        this.a = hVar;
    }
}
