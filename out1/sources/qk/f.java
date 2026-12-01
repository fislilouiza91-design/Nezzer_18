package qk;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.aliexpress.service.utils.l;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.Param;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f15538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f15539b;

    public f(Ref.ObjectRef objectRef, d dVar) {
        this.f15538a = objectRef;
        this.f15539b = dVar;
    }

    public final void onDownloadError(@Nullable String str, int i10, @Nullable String str2) {
        l.a("resourcePatch", android.taobao.windvane.embed.a.c("download error = ", str2), new Object[0]);
        b.a("download", str2);
        g.f15543d = false;
    }

    public final void onDownloadFinish(@Nullable String str, @Nullable String str2) {
        this.f15538a.element = str2;
        l.a("resourcePatch", android.taobao.windvane.embed.a.c("download finish, filePath = ", str2), new Object[0]);
    }

    public final void onFinish(boolean z10) {
        l.a("resourcePatch", androidx.p004work.impl.utils.d.a("download finish = ", z10), new Object[0]);
        if (!z10 || TextUtils.isEmpty((String) this.f15538a.element)) {
            b.a("download", "download");
        } else {
            AppMonitor.Alarm.commitSuccess("resourcePatch", "download", CodeInputView.EMPTY_TEXT);
            d dVar = this.f15539b;
            dVar.f15532b = (String) this.f15538a.element;
            g.f15544e.c(dVar);
        }
        g.f15543d = false;
    }

    public final void onDownloadProgress(int i10) {
    }

    public final void onDownloadStateChange(@Nullable String str, boolean z10) {
    }

    public final void onNetworkLimit(int i10, @Nullable Param param, @Nullable DownloadListener.NetworkLimitCallback networkLimitCallback) {
    }
}
