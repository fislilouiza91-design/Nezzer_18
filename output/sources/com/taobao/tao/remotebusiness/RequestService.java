package com.taobao.tao.remotebusiness;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RequestService {
    private static IRequestManager sRequestManager;

    public static IRequestManager getRequestManager() {
        return sRequestManager;
    }

    public static void registerRequestManager(IRequestManager iRequestManager) {
        sRequestManager = iRequestManager;
    }
}
