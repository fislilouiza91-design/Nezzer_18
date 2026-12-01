package aa0;

import android.graphics.Bitmap;
import android.view.View;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.aliexpress.adc.ssr.chunk.ChunkCacheItem;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f405c;

    public /* synthetic */ g0(Object obj, Object obj2, int i12) {
        this.f403a = i12;
        this.f404b = obj;
        this.f405c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f403a) {
            case 0:
                h0.f((WeakReference) this.f404b, (Bitmap) this.f405c);
                break;
            case 1:
                com.aliexpress.adc.ssr.chunk.g.d((com.aliexpress.adc.ssr.chunk.g) this.f404b, (ChunkCacheItem) this.f405c);
                break;
            case 2:
                KRHomeFragmentV5.k3((KRHomeFragmentV5) this.f404b, (View) this.f405c);
                break;
            case 3:
                ANCMyAEMixFragment.P2((ANCMyAEMixFragment) this.f404b, (IAncItemModel) this.f405c);
                break;
            case 4:
                SkyLoginOrRegisterFragment.g.a((SkyLoginOrRegisterFragment) this.f404b, (RegisterCheckRules) this.f405c);
                break;
            default:
                vg0.d dVar = (vg0.d) this.f404b;
                vg0.d.b bVar = (vg0.d.b) this.f405c;
                if (dVar.f71482b != 0) {
                    bVar.a(dVar.n());
                } else {
                    bVar.b();
                }
                break;
        }
    }
}
