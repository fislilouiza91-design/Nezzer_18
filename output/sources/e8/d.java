package e8;

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.os.Parcelable;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Parcelable f51966c;

    public /* synthetic */ d(Object obj, Parcelable parcelable, int i12) {
        this.f51964a = i12;
        this.f51965b = obj;
        this.f51966c = parcelable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Parcelable parcelable = this.f51966c;
        Object obj = this.f51965b;
        switch (this.f51964a) {
            case 0:
                ActivateSearchBarLayoutV2.f.b((ActivateSearchBarLayoutV2) obj, (Bitmap) parcelable);
                break;
            default:
                int i12 = JobInfoSchedulerService.f43005a;
                ((JobInfoSchedulerService) obj).jobFinished((JobParameters) parcelable, false);
                break;
        }
    }
}
