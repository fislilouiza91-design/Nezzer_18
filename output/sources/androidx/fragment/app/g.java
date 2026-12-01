package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import com.aliexpress.android.moduleaisku.ui.AISkuNPAncScaleImageHeaderVH;
import com.taobao.tao.log.interceptor.RealTimeLogMtopUploader;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3119c;

    public /* synthetic */ g(v0 v0Var, View view, Rect rect) {
        this.f3117a = 0;
        this.f3118b = view;
        this.f3119c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3117a) {
            case 0:
                v0.g((View) this.f3118b, (Rect) this.f3119c);
                break;
            case 1:
                AISkuNPAncScaleImageHeaderVH.X((AISkuNPAncScaleImageHeaderVH) this.f3118b, (List) this.f3119c);
                break;
            default:
                ((RealTimeLogMtopUploader) this.f3118b).lambda$onUpload$0((String) this.f3119c);
                break;
        }
    }

    public /* synthetic */ g(Object obj, Object obj2, int i12) {
        this.f3117a = i12;
        this.f3118b = obj;
        this.f3119c = obj2;
    }
}
