package com.t.u.instant.flow;

import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.Param;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f48860b = ze1.a.a("xiziU8oZbqXSQ6wK");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.t.u.instant.a f48861a;

    /* JADX INFO: renamed from: com.t.u.instant.flow.a$a, reason: collision with other inner class name */
    public class C0400a implements DownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f48862a;

        public C0400a(CountDownLatch countDownLatch) {
            this.f48862a = countDownLatch;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadError(String str, int i12, String str2) {
            com.t.u.instant.a aVar = a.this.f48861a;
            aVar.f60293a = false;
            aVar.f60295c = str2;
            aVar.f60294b = i12;
            CountDownLatch countDownLatch = this.f48862a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadFinish(String str, String str2) {
            a.this.f48861a.f48857e = str2;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadProgress(int i12) {
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadStateChange(String str, boolean z12) {
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onFinish(boolean z12) {
            CountDownLatch countDownLatch = this.f48862a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            a.this.f48861a.f60293a = z12;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onNetworkLimit(int i12, Param param, DownloadListener.NetworkLimitCallback networkLimitCallback) {
        }
    }
}
