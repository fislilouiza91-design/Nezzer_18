package com.taobao.tao.powermsg.managers;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.powermsg.common.IPowerMsgDispatcher;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BizManager {
    public static final String DEF_BIZ_TAG = "_default";
    public static final String DEF_CHANNEL = "_default";
    public static final int MODE_CACHE = 10001;
    public static final int MODE_NOTIFY = 10000;
    private static HashMap<Integer, HashMap<String, WeakReference<IPowerMsgDispatcher>>> dispatchers = new HashMap<>();
    private static Map<String, Config> configs = new HashMap();

    public static class Config {
        public int msgFetchMode;
        public int msgMode;
        public int subscribeMode;
    }

    @NonNull
    public static Config checkFirst(@Nullable String str, @Nullable String str2) {
        Config config = getConfig(str, str2);
        if (config != null) {
            return config;
        }
        Config config2 = new Config();
        configs.put(str + "+" + str2, config2);
        return config2;
    }

    @Nullable
    public static Config getConfig(@Nullable String str, @Nullable String str2) {
        return configs.get(str + "+" + str2);
    }

    @Nullable
    public static HashMap<String, WeakReference<IPowerMsgDispatcher>> getDispatcher(int i12) {
        return dispatchers.get(Integer.valueOf(i12));
    }

    public static int getMsgFetchMode(@Nullable String str, @Nullable String str2) {
        Config config = configs.get(str + "+" + str2);
        if (config == null) {
            return 3;
        }
        return config.msgFetchMode;
    }

    public static int getMsgMode(@Nullable String str, @Nullable String str2) {
        Config config = configs.get(str + "+" + str2);
        if (config == null) {
            return 10000;
        }
        return config.msgMode;
    }

    public static int registerDispatcher(int i12, @Nullable String str, @Nullable IPowerMsgDispatcher iPowerMsgDispatcher) {
        if (TextUtils.isEmpty(str)) {
            str = "_default";
        }
        HashMap<String, WeakReference<IPowerMsgDispatcher>> map = dispatchers.get(Integer.valueOf(i12));
        if (map == null) {
            HashMap<Integer, HashMap<String, WeakReference<IPowerMsgDispatcher>>> map2 = dispatchers;
            Integer numValueOf = Integer.valueOf(i12);
            HashMap<String, WeakReference<IPowerMsgDispatcher>> map3 = new HashMap<>();
            map2.put(numValueOf, map3);
            map = map3;
        }
        return map.put(str, new WeakReference<>(iPowerMsgDispatcher)) != null ? -1 : 1;
    }

    public static void setMsgFetchMode(@Nullable String str, @Nullable String str2, int i12) {
        checkFirst(str, str2).msgFetchMode = i12;
    }

    public static void setSubscribeMode(@Nullable String str, @Nullable String str2, int i12) {
        checkFirst(str, str2).subscribeMode = i12;
    }
}
