package com.taobao.accs.net;

import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import anet.channel.k;
import com.taobao.accs.connection.ConnectionServiceManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AccsSessionCenter {
    private static final String TAG = "AccsSessionCenter";

    public static k get(SessionCenter sessionCenter, String str, long j) {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.get(str, j);
        }
        return null;
    }

    public static k getThrowsException(SessionCenter sessionCenter, String str, long j) throws Exception {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.getThrowsException(str, j);
        }
        return null;
    }

    public static k get(SessionCenter sessionCenter, String str, ConnType.TypeLevel typeLevel, long j) {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.get(str, typeLevel, j);
        }
        return null;
    }

    public static k getThrowsException(SessionCenter sessionCenter, String str, ConnType.TypeLevel typeLevel, long j) throws Exception {
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            return sessionCenter.getThrowsException(str, typeLevel, j);
        }
        return null;
    }
}
