package com.ut.mini.module.trackerlistener;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.analytics.core.config.i;
import com.alibaba.fastjson.JSON;
import com.ut.mini.UTEvent;
import com.ut.mini.UTTracker;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTTrackerListenerMgr {
    private static final String TAG = "UTTrackerListenerMgr";
    private static UTTrackerListenerMgr mInstance;
    private UTTrackerListenerConfig listenerConfig = null;
    private Map<String, UTTrackerListener> allTrackerListenerMap = new ConcurrentHashMap();
    private Map<String, UTTrackerListener> openTrackerListenerMap = new ConcurrentHashMap();

    private UTTrackerListenerMgr() {
        i.c().e(new i.b() { // from class: com.ut.mini.module.trackerlistener.UTTrackerListenerMgr.1
            public String getKey() {
                return "trackerListener";
            }

            public void onChange(String str) {
                UTTrackerListenerMgr.this.parseListenerConfig(str);
            }
        });
    }

    public static UTTrackerListenerMgr getInstance() {
        if (mInstance == null) {
            synchronized (UTTrackerListenerMgr.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTTrackerListenerMgr();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    private boolean isEventIDInRange(int[] iArr, int i) {
        if (iArr != null) {
            if (iArr[0] == -1) {
                return true;
            }
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isOpen(String str) {
        UTTrackerListenerConfig uTTrackerListenerConfig = this.listenerConfig;
        if (uTTrackerListenerConfig == null) {
            return true;
        }
        List<String> open = uTTrackerListenerConfig.getOpen();
        if (open != null && open.contains(str)) {
            return true;
        }
        List<String> close = this.listenerConfig.getClose();
        if (close != null && close.contains(str)) {
            return false;
        }
        String other = this.listenerConfig.getOther();
        return TextUtils.isEmpty(other) || !other.equals("close");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void parseListenerConfig(String str) {
        try {
            this.listenerConfig = (UTTrackerListenerConfig) JSON.parseObject(str, UTTrackerListenerConfig.class);
        } catch (Exception unused) {
            this.listenerConfig = null;
        }
        try {
            for (Map.Entry<String, UTTrackerListener> entry : this.allTrackerListenerMap.entrySet()) {
                String key = entry.getKey();
                if (!isOpen(key)) {
                    this.openTrackerListenerMap.remove(key);
                } else if (!this.openTrackerListenerMap.containsKey(key)) {
                    this.openTrackerListenerMap.put(key, entry.getValue());
                }
            }
        } catch (Throwable unused2) {
            e.i(TAG, new Object[0]);
        }
    }

    public void addExposureViewToCommit(String str, String str2, String str3, String str4, Map<String, String> map) {
        String str5;
        String str6;
        String str7;
        String str8;
        Map<String, String> map2;
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    str5 = str;
                    str6 = str2;
                    str7 = str3;
                    str8 = str4;
                    map2 = map;
                    value.addExposureViewToCommit(str5, str6, str7, str8, map2);
                } else {
                    str5 = str;
                    str6 = str2;
                    str7 = str3;
                    str8 = str4;
                    map2 = map;
                }
                str = str5;
                str2 = str6;
                str3 = str7;
                str4 = str8;
                map = map2;
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void beginEvent(UTEvent uTEvent) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.beginEvent(uTEvent);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void beginScene(String str, Map<String, String> map) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.beginScene(str, map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void endEvent(UTEvent uTEvent) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.endEvent(uTEvent);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void endScene(String str, Map<String, String> map) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.endScene(str, map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void pageAppear(UTTracker uTTracker, Object obj, String str, boolean z) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.pageAppear(uTTracker, obj, str, z);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void pageDisAppear(UTTracker uTTracker, Object obj) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.pageDisAppear(uTTracker, obj);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void pageDisAppearEnd(UTTracker uTTracker, Object obj, Map<String, String> map) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.pageDisAppearEnd(uTTracker, obj, map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public synchronized void registerListener(UTTrackerListener uTTrackerListener) {
        if (uTTrackerListener != null) {
            String strTrackerListenerName = uTTrackerListener.trackerListenerName();
            if (!TextUtils.isEmpty(strTrackerListenerName) && !this.allTrackerListenerMap.containsKey(strTrackerListenerName)) {
                this.allTrackerListenerMap.put(strTrackerListenerName, uTTrackerListener);
                if (isOpen(strTrackerListenerName)) {
                    this.openTrackerListenerMap.put(strTrackerListenerName, uTTrackerListener);
                }
            }
        }
    }

    public void send(UTTracker uTTracker, Map<String, String> map) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.send(uTTracker, map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void sendEvent(Map<String, String> map, int i) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null && isEventIDInRange(value.getAttentionEventIdsForSendEvent(), i)) {
                    value.sendEvent(map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void sessionTimeout() {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.sessionTimeout();
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void skipPage(Object obj) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.skipPage(obj);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public synchronized void unregisterListener(UTTrackerListener uTTrackerListener) {
        if (uTTrackerListener != null) {
            String strTrackerListenerName = uTTrackerListener.trackerListenerName();
            if (!TextUtils.isEmpty(strTrackerListenerName)) {
                this.allTrackerListenerMap.remove(strTrackerListenerName);
                this.openTrackerListenerMap.remove(strTrackerListenerName);
            }
        }
    }

    public void updateEvent(UTEvent uTEvent) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updateEvent(uTEvent);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updateEventPageName(UTEvent uTEvent) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updateEventPageName(uTEvent);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updateNextPageProperties(UTTracker uTTracker, Map<String, String> map) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updateNextPageProperties(uTTracker, map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updateNextPageUtparam(String str) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updateNextPageUtparam(str);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updatePageName(UTTracker uTTracker, Object obj, String str) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updatePageName(uTTracker, obj, str);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updatePageProperties(UTTracker uTTracker, Object obj, Map<String, String> map) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updatePageProperties(uTTracker, obj, map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updatePagePropertiesEnd(UTTracker uTTracker, Object obj) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updatePagePropertiesEnd(uTTracker, obj);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updatePageStatus(Object obj) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updatePageStatus(obj);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updatePageUrl(Object obj, Uri uri) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    if (uri != null) {
                        value.updatePageUrl(obj, uri.toString());
                    } else {
                        value.updatePageUrl(obj, "");
                    }
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updatePageUtparam(Object obj, String str) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updatePageUtparam(obj, str);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void updateScene(String str, Map<String, String> map) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.updateScene(str, map);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }

    public void viewBecomeVisible(String str, String str2, String str3) {
        try {
            Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
            while (it.hasNext()) {
                UTTrackerListener value = it.next().getValue();
                if (value != null) {
                    value.viewBecomeVisible(str, str2, str3);
                }
            }
        } catch (Throwable unused) {
            e.i(TAG, new Object[0]);
        }
    }
}
