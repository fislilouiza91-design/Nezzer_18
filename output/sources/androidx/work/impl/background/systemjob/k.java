package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.net.Uri;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k {
    public static /* synthetic */ JobInfo.TriggerContentUri a(int i12, Uri uri) {
        return new JobInfo.TriggerContentUri(uri, i12);
    }
}
