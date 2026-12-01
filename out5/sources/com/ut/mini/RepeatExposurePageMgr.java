package com.ut.mini;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.analytics.core.config.i;
import com.alibaba.fastjson.JSON;
import fh.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ph.e;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class RepeatExposurePageMgr {
    private static final String PAGE_ALL = "a";
    private static final String PAGE_BLACK = "b";
    private static final String PAGE_WHITE = "w";
    private static final String PAGE_WHITE_HTTP_HEAD = "http";
    private static final String REPEAT_EXPOSURE_KEY = "repeatExposure";
    private static final String SP_REPEAT_EXPOSURE_KEY = "repeatExposure";
    private static final String SP_REPEAT_EXPOSURE_NAME = "ut_repeatExposure";
    private static final String TAG = "RepeatExposurePageMgr";
    private static RepeatExposurePageMgr mInstance;
    private List<String> mRepeatExposurePageBlackList;
    private List<String> mRepeatExposurePageWhiteList;
    private boolean mAllBlack = false;
    private boolean mInit = false;
    private boolean mGetConfigFromServer = false;

    private RepeatExposurePageMgr() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeConfig(String str) {
        int size;
        int i = 0;
        try {
            reset();
            HashMap map = (HashMap) JSON.parseObject(str, Map.class);
            List<String> list = (List) map.get(PAGE_BLACK);
            this.mRepeatExposurePageBlackList = list;
            size = list != null ? list.size() : 0;
            try {
                this.mRepeatExposurePageWhiteList = (List) map.get(PAGE_WHITE);
                List list2 = (List) map.get(PAGE_ALL);
                if (list2 != null && list2.size() == 1 && PAGE_BLACK.equalsIgnoreCase((String) list2.get(0))) {
                    this.mAllBlack = true;
                } else {
                    this.mAllBlack = false;
                }
            } catch (Exception unused) {
                i = size;
                reset();
                size = i;
            }
        } catch (Exception unused2) {
        }
        if (size >= 1 || this.mAllBlack) {
            RepeatExposureQueueMgr.getInstance().start();
        } else {
            RepeatExposureQueueMgr.getInstance().stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getConfigFromSp() {
        Context context = a.a().a;
        if (context == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SP_REPEAT_EXPOSURE_NAME, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString("repeatExposure", null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static RepeatExposurePageMgr getInstance() {
        if (mInstance == null) {
            synchronized (RepeatExposurePageMgr.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new RepeatExposurePageMgr();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putConfigToSp(String str) {
        SharedPreferences.Editor editorEdit;
        Context context = a.a().a;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SP_REPEAT_EXPOSURE_NAME, 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                return;
            }
            editorEdit.putString("repeatExposure", str);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    private void reset() {
        try {
            List<String> list = this.mRepeatExposurePageBlackList;
            if (list != null) {
                list.clear();
            }
            List<String> list2 = this.mRepeatExposurePageWhiteList;
            if (list2 != null) {
                list2.clear();
            }
        } catch (Exception unused) {
        }
        this.mAllBlack = false;
    }

    public void init() {
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        o oVarB = o.b();
        Runnable runnable = new Runnable() { // from class: com.ut.mini.RepeatExposurePageMgr.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (RepeatExposurePageMgr.this) {
                    try {
                        if (RepeatExposurePageMgr.this.mGetConfigFromServer) {
                            return;
                        }
                        String configFromSp = RepeatExposurePageMgr.this.getConfigFromSp();
                        e.f(RepeatExposurePageMgr.TAG, new Object[]{"getConfigFromSp", configFromSp});
                        RepeatExposurePageMgr.this.changeConfig(configFromSp);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        oVarB.getClass();
        o.d(runnable);
        i.c().e(new i.b() { // from class: com.ut.mini.RepeatExposurePageMgr.2
            public String getKey() {
                return "repeatExposure";
            }

            public void onChange(String str) {
                synchronized (RepeatExposurePageMgr.this) {
                    RepeatExposurePageMgr.this.mGetConfigFromServer = true;
                    e.f(RepeatExposurePageMgr.TAG, new Object[]{"getConfigFromServer", str});
                    RepeatExposurePageMgr.this.changeConfig(str);
                    RepeatExposurePageMgr.this.putConfigToSp(str);
                }
            }
        });
    }

    public boolean isRepeatExposurePage(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("http")) {
            try {
                List<String> list = this.mRepeatExposurePageBlackList;
                if (list != null && list.contains(str)) {
                    return true;
                }
                List<String> list2 = this.mRepeatExposurePageWhiteList;
                if (list2 == null || !list2.contains(str)) {
                    return this.mAllBlack;
                }
                return false;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
