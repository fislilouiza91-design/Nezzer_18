package com.uc.webview.export.extension;

import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface IUrlDownloader {

    @Api
    public static class Client {
        public void onFailed(String str, Throwable th2) {
        }

        public void onProgressChanged(int i12) {
        }

        public boolean onStart() {
            return true;
        }

        public void onSuccess(String str, long j12, long j13) {
        }
    }

    void delete();

    boolean start(String str, String str2, Client client);

    void stop();
}
