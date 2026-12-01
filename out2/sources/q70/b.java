package q70;

import android.app.Activity;
import androidx.lifecycle.e0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends e0<i<? extends AISkuAddToShopcartResultPdpExtend>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AtomicBoolean l = new AtomicBoolean(false);

    @NotNull
    public final WeakReference<Activity> m;

    @NotNull
    public final a.C0186a n;
    public final /* synthetic */ String o;
    public final /* synthetic */ int p;
    public final /* synthetic */ GalaxySKUInfo q;
    public final /* synthetic */ String r;
    public final /* synthetic */ Map<String, String> s;
    public final /* synthetic */ a t;
    public final /* synthetic */ Map<String, i70.a.C0141a> u;

    public b(Activity activity, String str, int i, GalaxySKUInfo galaxySKUInfo, String str2, Map map, a aVar, Map map2) {
        this.o = str;
        this.p = i;
        this.q = galaxySKUInfo;
        this.r = str2;
        this.s = map;
        this.t = aVar;
        this.u = map2;
        this.m = new WeakReference<>(activity);
        this.n = new a.C0186a(map, this);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382623062")) {
            iSurgeon.surgeon$dispatch("1382623062", new Object[]{this});
            return;
        }
        if (this.l.compareAndSet(false, true)) {
            IShoppingCartDIService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
            if (serviceInstance != null && serviceInstance.addToCartNeedLogin() && !j61.a.b().k()) {
                GdmBaseException aeNeedLoginException = new AeNeedLoginException("NeedLogin");
                com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                m(new i(com.alibaba.arch.h.a.a("NotLogin", aeNeedLoginException), (Object) null));
                return;
            }
            if (!z.a.l1()) {
                gd0.e.a.a().p("SKU", false);
            }
            System.currentTimeMillis();
            this.t.a.b(this.o, String.valueOf(this.p), this.q, this.r, this.s, this.n, this.m.get(), this.u);
        }
    }
}
