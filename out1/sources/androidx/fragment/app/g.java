package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import com.aliexpress.android.moduleaisku.ui.AISkuNPAncScaleImageHeaderVH;
import com.taobao.tao.log.interceptor.RealTimeLogMtopUploader;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2591c;

    public /* synthetic */ g(v0 v0Var, View view, Rect rect) {
        this.f2589a = 0;
        this.f2590b = view;
        this.f2591c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2589a) {
            case 0:
                v0.g((View) this.f2590b, (Rect) this.f2591c);
                break;
            case 1:
                AISkuNPAncScaleImageHeaderVH.X((AISkuNPAncScaleImageHeaderVH) this.f2590b, (List) this.f2591c);
                break;
            default:
                RealTimeLogMtopUploader.c((RealTimeLogMtopUploader) this.f2590b, (String) this.f2591c);
                break;
        }
    }

    public /* synthetic */ g(Object obj, Object obj2, int i10) {
        this.f2589a = i10;
        this.f2590b = obj;
        this.f2591c = obj2;
    }
}
