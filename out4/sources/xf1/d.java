package xf1;

import android.widget.Toast;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ String a;

    public d(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast.makeText(am1.d.b.a(), this.a, 0).show();
    }
}
