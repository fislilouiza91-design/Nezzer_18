package com.alibaba.appmonitor.sample;

import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.Ingore;
import com.iap.ac.android.common.utils.NetworkUtils;
import hh.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AMConifg extends b implements Cloneable {

    @Column("module")
    protected String module;

    @Column("mp")
    protected String monitorPoint;

    @Column(NetworkUtils.NETWORK_TYPE_OFFLINE_STR)
    protected String offline;

    @Ingore
    private HashMap<String, AMConifg> relationMap;

    @Column("cp")
    private int sampling;

    private boolean checkSelfOffline() {
        return "1".equalsIgnoreCase(this.offline);
    }

    private boolean sampling(int i12, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return checkSelfSampling(i12);
        }
        String strRemove = arrayList.remove(0);
        return isContains(strRemove) ? this.relationMap.get(strRemove).sampling(i12, arrayList) : checkSelfSampling(i12);
    }

    public synchronized void add(String str, AMConifg aMConifg) {
        HashMap<String, AMConifg> map;
        HashMap<String, AMConifg> map2;
        try {
            if (this.relationMap == null) {
                this.relationMap = new HashMap<>();
            }
            if (isContains(str)) {
                AMConifg aMConifg2 = this.relationMap.get(str);
                if (aMConifg2 != null && (map = aMConifg2.relationMap) != null && (map2 = aMConifg.relationMap) != null) {
                    map2.putAll(map);
                }
                e.m("config object order errror", "config:", aMConifg + "");
            }
            this.relationMap.put(str, aMConifg);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean checkSelfSampling(int i12) {
        e.f("AMConifg", "sampling module", this.module, "monitorPoint", this.monitorPoint, "samplingSeed", Integer.valueOf(i12), "sampling", Integer.valueOf(this.sampling));
        return i12 < this.sampling;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void enableOffline() {
        this.offline = "1";
    }

    public String getModule() {
        return this.module;
    }

    public synchronized AMConifg getNext(String str) {
        try {
            if (this.relationMap == null) {
                this.relationMap = new HashMap<>();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.relationMap.get(str);
    }

    public synchronized AMConifg getOrBulidNext(String str) {
        AMConifg next;
        AMConifg aMConifg;
        CloneNotSupportedException e12;
        next = getNext(str);
        if (next == null) {
            try {
                aMConifg = (AMConifg) clone();
                try {
                    aMConifg.module = str;
                } catch (CloneNotSupportedException e13) {
                    e12 = e13;
                    e12.printStackTrace();
                }
            } catch (CloneNotSupportedException e14) {
                aMConifg = next;
                e12 = e14;
            }
            next = aMConifg;
        }
        this.relationMap.put(str, next);
        return next;
    }

    public synchronized boolean isContains(String str) {
        HashMap<String, AMConifg> map = this.relationMap;
        if (map == null) {
            return false;
        }
        return map.containsKey(str);
    }

    public boolean isOffline(String str, String str2) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return isOffline(arrayList);
    }

    public boolean isSampled(int i12, String str, String str2, Map<String, String> map) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return sampling(i12, arrayList);
    }

    public void setSampling(int i12) {
        this.sampling = i12;
    }

    @Deprecated
    public void enableOffline(boolean z12) {
        if (z12) {
            this.offline = "1";
        } else {
            this.offline = null;
        }
    }

    private boolean isOffline(ArrayList<String> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            String strRemove = arrayList.remove(0);
            if (isContains(strRemove)) {
                return this.relationMap.get(strRemove).isOffline(arrayList);
            }
            return checkSelfOffline();
        }
        return checkSelfOffline();
    }
}
