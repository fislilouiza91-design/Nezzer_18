package bn0;

import android.graphics.drawable.AnimationDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f6006a;

    public h(i iVar) {
        this.f6006a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f6006a;
        iVar.f6016j = (AnimationDrawable) iVar.f6007a.getDrawable();
        iVar.f6016j.stop();
        iVar.f6016j.start();
    }
}
