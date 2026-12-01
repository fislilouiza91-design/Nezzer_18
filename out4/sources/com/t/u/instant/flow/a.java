package com.t.u.instant.flow;

import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.Param;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final String b = ze1.a.a("xiziU8oZbqXSQ6wK");
    public com.t.u.instant.a a;

    /* JADX INFO: renamed from: com.t.u.instant.flow.a$a, reason: collision with other inner class name */
    public class C0055a implements DownloadListener {
        public final CountDownLatch a;

        public C0055a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadError(String str, int i, String str2) {
            com.t.u.instant.a aVar = a.this.a;
            aVar.a = false;
            aVar.c = str2;
            aVar.b = i;
            CountDownLatch countDownLatch = this.a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadFinish(String str, String str2) {
            a.this.a.e = str2;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadProgress(int i) {
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onDownloadStateChange(String str, boolean z) {
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onFinish(boolean z) {
            CountDownLatch countDownLatch = this.a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            a.this.a.a = z;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public final void onNetworkLimit(int i, Param param, DownloadListener.NetworkLimitCallback networkLimitCallback) {
        }
    }
}
