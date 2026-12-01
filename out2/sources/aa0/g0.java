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
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h0.f((WeakReference) this.b, (Bitmap) this.c);
                break;
            case 1:
                com.aliexpress.adc.ssr.chunk.g.d((com.aliexpress.adc.ssr.chunk.g) this.b, (ChunkCacheItem) this.c);
                break;
            case 2:
                KRHomeFragmentV5.k3((KRHomeFragmentV5) this.b, (View) this.c);
                break;
            case 3:
                ANCMyAEMixFragment.P2((ANCMyAEMixFragment) this.b, (IAncItemModel) this.c);
                break;
            case 4:
                SkyLoginOrRegisterFragment.g.a((SkyLoginOrRegisterFragment) this.b, (RegisterCheckRules) this.c);
                break;
            default:
                vg0.d dVar = (vg0.d) this.b;
                vg0.d.b bVar = (vg0.d.b) this.c;
                if (dVar.b != 0) {
                    bVar.a(dVar.n());
                } else {
                    bVar.b();
                }
                break;
        }
    }
}
