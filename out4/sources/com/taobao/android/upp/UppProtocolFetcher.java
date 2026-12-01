package com.taobao.android.upp;

import com.taobao.android.ObjectFetcher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UppProtocolFetcher {

    public static class Holder {
        private static final UppProtocol INSTANCE = (UppProtocol) ObjectFetcher.getObjectFromClassName(UppProtocol.class, "com.taobao.android.upp.UppProtocolImpl");

        private Holder() {
        }
    }

    public static UppProtocol fetch() {
        return Holder.INSTANCE;
    }
}
