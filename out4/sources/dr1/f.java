package dr1;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Toast.makeText((Context) i.g, (CharSequence) "动态部署已经成功,杀进程生效,在这期间不能再次操作", 1).show();
    }
}
