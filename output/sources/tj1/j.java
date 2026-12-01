package tj1;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final xi1.h f69366a;

    public j() {
        this.f69366a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e12) {
            xi1.h hVar = this.f69366a;
            if (hVar != null) {
                hVar.c(e12);
            }
        }
    }

    public j(@Nullable xi1.h hVar) {
        this.f69366a = hVar;
    }
}
