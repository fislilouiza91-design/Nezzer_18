package com.taobao.android.tcrash.extra;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ServiceConnection;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import androidx.annotation.Nullable;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.utils.ObjectInvoker;
import com.taobao.android.tcrash.utils.ThrowableUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ReceiverServiceExtra implements JvmUncaughtCrashListener {
    private final Context mContext;

    public ReceiverServiceExtra(Context context) {
        this.mContext = context;
    }

    private String getLoadedApkInfo() {
        StringBuilder sb = new StringBuilder();
        Context context = this.mContext;
        ObjectInvoker objectInvoker = ObjectInvoker.wrap(context instanceof Application ? (Application) context : (Application) context.getApplicationContext()).get("mLoadedApk");
        try {
            sb.append(loadedReceivers(objectInvoker));
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
        try {
            sb.append(loadedServices(objectInvoker));
        } catch (Exception e2) {
            Logger.printThrowable(e2);
        }
        return sb.toString();
    }

    private String loadedReceivers(ObjectInvoker objectInvoker) {
        StringBuilder sb = new StringBuilder();
        Map map = (Map) objectInvoker.get("mReceivers").toObject();
        HashMap map2 = new HashMap();
        synchronized (map) {
            map2.putAll(map);
        }
        HashMap map3 = new HashMap();
        Iterator it = map2.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) it.next()).keySet().iterator();
            while (it2.hasNext()) {
                String name = ((BroadcastReceiver) it2.next()).getClass().getName();
                Integer num = (Integer) map3.get(name);
                if (num != null) {
                    map3.put(name, Integer.valueOf(num.intValue() + 1));
                } else {
                    map3.put(name, 1);
                }
            }
        }
        sb.append("receivers:");
        sb.append(map3);
        sb.append("\n");
        return sb.toString();
    }

    private String loadedServices(ObjectInvoker objectInvoker) {
        StringBuilder sb = new StringBuilder();
        Map map = (Map) objectInvoker.get("mServices").toObject();
        HashMap map2 = new HashMap();
        synchronized (map) {
            map2.putAll(map);
        }
        HashMap map3 = new HashMap();
        for (Map map4 : map2.values()) {
            for (int i = 0; i < map4.size(); i++) {
                Iterator it = map4.keySet().iterator();
                while (it.hasNext()) {
                    String name = ((ServiceConnection) it.next()).getClass().getName();
                    Integer num = (Integer) map3.get(name);
                    if (num != null) {
                        map3.put(name, Integer.valueOf(num.intValue() + 1));
                    } else {
                        map3.put(name, 1);
                    }
                }
            }
        }
        sb.append("services:");
        sb.append(map3.toString());
        sb.append("\n");
        return sb.toString();
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th) {
        Throwable cause = ThrowableUtils.getCause(th);
        if (!(cause instanceof AndroidRuntimeException) && !(cause instanceof IllegalArgumentException)) {
            return null;
        }
        String message = cause.getMessage();
        if (!"can't deliver broadcast".equals(message) && !"regist too many Broadcast Receivers".equals(message)) {
            return null;
        }
        try {
            String loadedApkInfo = getLoadedApkInfo();
            if (TextUtils.isEmpty(loadedApkInfo)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("receivers&services", loadedApkInfo);
            return map;
        } catch (Exception e) {
            Logger.printThrowable(e);
            return null;
        }
    }
}
