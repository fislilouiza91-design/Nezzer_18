package com.ut.mini.behavior;

import android.text.TextUtils;
import com.ut.mini.UTEvent;
import com.ut.mini.UTEventTracker;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class UTScrollTracker {
    private static final String TAG = "UTScrollTracker";
    private String mScrollKey = "";

    public static class SingletonHolder {
        private static UTScrollTracker instance = new UTScrollTracker();

        private SingletonHolder() {
        }
    }

    private synchronized void endScroll() {
        e.f(TAG, "endScroll scrollKey", this.mScrollKey);
        if (TextUtils.isEmpty(this.mScrollKey)) {
            return;
        }
        UTEventTracker.getInstance().endEvent(UTEventTracker.getInstance().getEventByKey(this.mScrollKey));
        this.mScrollKey = "";
    }

    public static UTScrollTracker getInstance() {
        return SingletonHolder.instance;
    }

    public synchronized void beginScroll(String str, int i12, int i13, Map<String, String> map) {
        e.f(TAG, "beginScroll scrollKey", str, "scrollX", Integer.valueOf(i12), "scrollY", Integer.valueOf(i13), "properties", map);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(this.mScrollKey)) {
            if (this.mScrollKey.equals(str)) {
                e.m(TAG, "repeat beginScroll", str);
                return;
            }
            endScroll();
        }
        this.mScrollKey = str;
        UTEvent eventByKey = UTEventTracker.getInstance().getEventByKey(str);
        eventByKey.setEventId(UTEventId.SCROLL.getEventId());
        eventByKey.setPageName(str);
        eventByKey.setScrollPosition(i12, i13);
        eventByKey.updateProperties(map);
        eventByKey.setToLog(false);
        UTEventTracker.getInstance().beginEvent(eventByKey);
    }

    public synchronized void endScroll(String str, int i12, int i13) {
        e.f(TAG, "endScroll scrollKey", str, "scrollX", Integer.valueOf(i12), "scrollY", Integer.valueOf(i13));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!str.equals(this.mScrollKey)) {
            e.m(TAG, "miss beginScroll scrollKey", str);
            return;
        }
        UTEvent eventByKey = UTEventTracker.getInstance().getEventByKey(this.mScrollKey);
        eventByKey.setScrollPosition(i12, i13);
        UTEventTracker.getInstance().endEvent(eventByKey);
        this.mScrollKey = "";
    }
}
