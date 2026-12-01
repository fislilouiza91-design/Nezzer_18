package com.taobao.tao.powermsg.managers;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.core.util.Pair;
import com.taobao.tao.messagekit.base.ConfigManager;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.Constant;
import com.taobao.tao.powermsg.Utils;
import com.taobao.tao.powermsg.managers.pull.PullManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StateManager {
    static final String TAG = "StateManager";
    private static a<String, a<String, SubscribeItem>> mSubscribes = new a<>();

    public static class SubscribeItem {
        public int status;
        public String topic = "";
        public String bizTag = "";
        public int role = 1;
        public int period = 3;
        public a<String, String> bind = new a<>();
        public ArrayList<MultiSubscribeManager.SubscribeCallback> subCall = new ArrayList<>();
        public ArrayList<MultiSubscribeManager.SubscribeCallback> unSubCall = new ArrayList<>();

        public static String key(int i, String str) {
            return i + "c:" + str;
        }

        public boolean equalBizTag(@Nullable String str) {
            String str2 = this.bizTag;
            if (str == null) {
                str = "";
            }
            return str2.equals(str);
        }

        public void setBizTag(@Nullable String str) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.bizTag = str;
        }
    }

    public static int canSubscribe(int i, @NonNull String str, @Nullable String str2, String str3) {
        SubscribeItem subscribeItem;
        a aVar = (a) mSubscribes.get(str);
        if (mSubscribes.size() > 1) {
            MsgMonitor.commitCount(Constant.MONITOR_MODULE, "sub_err_together", "" + mSubscribes.size(), 1.0d);
        }
        if (mSubscribes.size() >= 3) {
            return com.taobao.tao.powermsg.common.Constant.Code.SUB_TOPIC_LMT;
        }
        if (aVar == null || (subscribeItem = (SubscribeItem) aVar.get(Utils.safeBizTag(str2))) == null) {
            return 1000;
        }
        if (!subscribeItem.equalBizTag(str2)) {
            return com.taobao.tao.powermsg.common.Constant.Code.SUB_TAG_LMT;
        }
        a<String, String> aVar2 = subscribeItem.bind;
        if (TextUtils.isEmpty(str3)) {
            str3 = "_default";
        }
        if (aVar2.get(SubscribeItem.key(i, str3)) != null) {
            return com.taobao.tao.powermsg.common.Constant.Code.SUB_TAG_LMT;
        }
        return 1000;
    }

    public static boolean canUnSubscribe(int i, @NonNull String str, @Nullable String str2, String str3) {
        SubscribeItem subscribeItem;
        a aVar = (a) mSubscribes.get(str);
        if (aVar == null || (subscribeItem = (SubscribeItem) aVar.get(Utils.safeBizTag(str2))) == null) {
            return true;
        }
        return subscribeItem.equalBizTag(str2);
    }

    @NonNull
    public static synchronized List<SubscribeItem> getAllSubItems() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = mSubscribes.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((a) it.next()).values());
        }
        return arrayList;
    }

    @NonNull
    public static synchronized Pair<Integer, Integer> getRoleAPeriod(String str, String str2) {
        SubscribeItem subItem = getSubItem(str, Utils.safeBizTag(str2));
        if (subItem != null) {
            return new Pair<>(Integer.valueOf(subItem.role), Integer.valueOf(subItem.period));
        }
        return new Pair<>(1, 3);
    }

    @Nullable
    public static SubscribeItem getSubItem(String str, String str2) {
        a aVar = (a) mSubscribes.get(str);
        if (aVar != null) {
            return (SubscribeItem) aVar.get(str2);
        }
        return null;
    }

    public static boolean isSubscribed(int i, @NonNull String str, @Nullable String str2, String str3) {
        SubscribeItem subItem = getSubItem(str, Utils.safeBizTag(str2));
        if (subItem == null) {
            return false;
        }
        a<String, String> aVar = subItem.bind;
        if (TextUtils.isEmpty(str3)) {
            str3 = "_default";
        }
        return aVar.get(SubscribeItem.key(i, str3)) != null;
    }

    @NonNull
    public static synchronized SubscribeItem putSubItem(String str, String str2, String str3) {
        a aVar;
        SubscribeItem subscribeItem;
        try {
            a aVar2 = (a) mSubscribes.get(str);
            if (aVar2 == null) {
                a<String, a<String, SubscribeItem>> aVar3 = mSubscribes;
                aVar = new a();
                aVar3.put(str, aVar);
                subscribeItem = null;
            } else {
                aVar = aVar2;
                subscribeItem = (SubscribeItem) aVar2.get(str2);
            }
            if (subscribeItem == null) {
                subscribeItem = new SubscribeItem();
                subscribeItem.topic = str;
                subscribeItem.setBizTag(str3);
                aVar.put(str2, subscribeItem);
            }
        } catch (Throwable th) {
            throw th;
        }
        return subscribeItem;
    }

    public static synchronized void removeSubItem(String str, String str2) {
        a aVar = (a) mSubscribes.get(str);
        if (aVar != null) {
            aVar.remove(str2);
            if (aVar.size() < 1) {
                mSubscribes.remove(str);
            }
        }
    }

    public static synchronized void setRoleAPeriod(String str, String str2, int i, int i2) {
        try {
            SubscribeItem subscribeItemPutSubItem = putSubItem(str, Utils.safeBizTag(str2), str2);
            if (i2 <= 0) {
                i2 = PullManager.Mode3Or5(i) ? ConfigManager.getRemoteInt(Constant.PUSH_ASIDE_PULL_DURATION, 3) : ConfigManager.getRemoteInt(Constant.PULL_DURATION, 1);
            }
            if (i > 0 && i2 > 0 && (subscribeItemPutSubItem.role != i || subscribeItemPutSubItem.period != i2)) {
                MsgLog.i(TAG, "set role >", Integer.valueOf(i), "duration:", Integer.valueOf(i2), "topic:", str, str2);
                subscribeItemPutSubItem.role = i;
                subscribeItemPutSubItem.period = i2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized int unbind(int i, @NonNull String str, @Nullable String str2, String str3) {
        try {
            SubscribeItem subItem = getSubItem(str, Utils.safeBizTag(str2));
            if (subItem == null) {
                return 0;
            }
            a<String, String> aVar = subItem.bind;
            if (TextUtils.isEmpty(str3)) {
                str3 = "_default";
            }
            aVar.remove(SubscribeItem.key(i, str3));
            return subItem.bind.size();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean isSubscribed(@NonNull String str, @Nullable String str2) {
        SubscribeItem subItem = getSubItem(str, Utils.safeBizTag(str2));
        if (subItem == null) {
            return false;
        }
        int i = subItem.status;
        return i == 2 || i == 3;
    }
}
