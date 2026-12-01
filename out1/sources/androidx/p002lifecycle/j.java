package androidx.p002lifecycle;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import c10.d;
import c10.e;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayout;
import com.aliexpress.android.aehome.modules.floorList.FloorListModule;
import com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import com.aliexpress.service.utils.l;
import i40.c;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import xv.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2915c;

    public /* synthetic */ j(Object obj, Object obj2, int i10) {
        this.f2913a = i10;
        this.f2914b = obj;
        this.f2915c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2913a) {
            case 0:
                k kVar = (k) this.f2914b;
                i.f(kVar, "this$0");
                Runnable runnable = (Runnable) this.f2915c;
                i.f(runnable, "$runnable");
                if (!kVar.f2929d.offer(runnable)) {
                    throw new IllegalStateException("cannot enqueue any more runnables");
                }
                kVar.a();
                return;
            case 1:
                d.b((d) this.f2914b, (e) this.f2915c);
                return;
            case 2:
                FloorListModule.r((FloorListModule) this.f2914b, (a) this.f2915c);
                return;
            case 3:
                ActivateSearchBarLayout activateSearchBarLayout = ActivateSearchBarLayout.this;
                if (activateSearchBarLayout.f6753o) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable((Bitmap) this.f2915c);
                    try {
                        int i10 = Integer.parseInt(activateSearchBarLayout.f6752n.width);
                        int i11 = Integer.parseInt(activateSearchBarLayout.f6752n.height);
                        int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 16.0f);
                        bitmapDrawable.setBounds(0, 0, (i10 * iA) / i11, iA);
                        activateSearchBarLayout.f6740b.setCompoundDrawables(bitmapDrawable, null, null, null);
                        return;
                    } catch (Exception e10) {
                        l.d("AESearchViewV2", e10, new Object[0]);
                        return;
                    }
                }
                return;
            case 4:
                c.b((c) this.f2914b, (ArrayList) this.f2915c);
                return;
            default:
                ItemAHEDelegate.ItemAHEHolder.S((AHESnapshotImageView) this.f2914b, (ItemAHEDelegate.ItemAHEHolder) this.f2915c);
                return;
        }
    }
}
