package com.taobao.tao.powermsg.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.powermsg.PowerMsgRouter;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PowerMsgService {
    private static IPowerMsgService instance;

    public static void countValue(int i, @NonNull String str, @NonNull Map<String, Double> map, boolean z, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().countValue(i, str, map, z, iPowerMsgCallback, objArr);
    }

    public static synchronized IPowerMsgService getImpl() {
        if (instance == null) {
            try {
                instance = (IPowerMsgService) PowerMsgRouter.class.newInstance();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return instance;
    }

    @Deprecated
    public static void getStashMessages(int i, @NonNull String str) {
        getImpl().getStashMessages(i, str);
    }

    public static void pullMessages(int i, @NonNull String str, int i2, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().pullMessages(i, str, i2, iPowerMsgCallback, objArr);
    }

    public static int registerDispatcher(int i, @NonNull IPowerMsgDispatcher iPowerMsgDispatcher) {
        return getImpl().registerDispatcher(i, null, iPowerMsgDispatcher);
    }

    @Deprecated
    public static void report(int i, @Nullable PowerMessage powerMessage, int i2) {
        getImpl().report(i, powerMessage, i2);
    }

    public static void sendMessage(int i, @NonNull PowerMessage powerMessage, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().sendMessage(i, powerMessage, iPowerMsgCallback, objArr);
    }

    public static void sendRequest(int i, @NonNull String str, int i2, int i3, int i4, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().sendRequest(i, str, i2, i3, i4, iPowerMsgCallback, objArr);
    }

    public static void sendText(int i, @NonNull TextPowerMessage textPowerMessage, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().sendText(i, textPowerMessage, iPowerMsgCallback, objArr);
    }

    public static void setMsgFetchMode(int i, @NonNull String str, int i2) {
        getImpl().setMsgFetchMode(i, str, i2);
    }

    @Deprecated
    public static void setSubscribeMode(int i, String str, int i2) {
        getImpl().setSubscribeMode(i, str, i2);
    }

    public static void subscribe(int i, @NonNull String str, String str2, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().subscribe(i, str, str2, null, iPowerMsgCallback, objArr);
    }

    @Deprecated
    public static void subscribeDirectly(int i, @NonNull String str, String str2, String str3, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().subscribeDirectly(i, str, str2, str3, iPowerMsgCallback, objArr);
    }

    public static void unSubscribe(int i, @NonNull String str, String str2, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().unSubscribe(i, str, str2, null, iPowerMsgCallback, objArr);
    }

    public static int registerDispatcher(int i, @Nullable String str, IPowerMsgDispatcher iPowerMsgDispatcher) {
        return getImpl().registerDispatcher(i, str, iPowerMsgDispatcher);
    }

    public static void subscribe(int i, @NonNull String str, String str2, String str3, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().subscribe(i, str, str2, str3, iPowerMsgCallback, objArr);
    }

    public static void unSubscribe(int i, @NonNull String str, String str2, String str3, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().unSubscribe(i, str, str2, str3, iPowerMsgCallback, objArr);
    }

    public static void subscribe(int i, @NonNull String str, @NonNull String str2, String str3, String str4, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().subscribe(i, str, str2, str3, str4, iPowerMsgCallback, objArr);
    }

    public static void unSubscribe(int i, @NonNull String str, @NonNull String str2, String str3, String str4, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        getImpl().unSubscribe(i, str, str2, str3, str4, iPowerMsgCallback, objArr);
    }
}
