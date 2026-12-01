package aa0;

import androidx.p003activity.ComponentActivity;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f466b;

    public /* synthetic */ y(Object obj, int i12) {
        this.f465a = i12;
        this.f466b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f465a) {
            case 0:
                z.c((WeakReference) this.f466b);
                break;
            case 1:
                ((ComponentActivity) this.f466b).invalidateMenu();
                break;
            case 2:
                MainActivity.F((MainActivity) this.f466b);
                break;
            default:
                KRHomeFragmentV5.o3((KRHomeFragmentV5) this.f466b);
                break;
        }
    }
}
