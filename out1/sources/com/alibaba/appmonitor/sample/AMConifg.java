package com.alibaba.appmonitor.sample;

import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.Ingore;
import com.alibaba.appmonitor.offline.TempEvent;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import hh.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AMConifg extends b implements Cloneable {

    @Column(TempEvent.TAG_MODULE)
    protected String module;

    @Column("mp")
    protected String monitorPoint;

    @Column("offline")
    protected String offline;

    @Ingore
    private HashMap<String, AMConifg> relationMap;

    @Column("cp")
    private int sampling;

    private boolean checkSelfOffline() {
        return "1".equalsIgnoreCase(this.offline);
    }

    private boolean sampling(int i10, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return checkSelfSampling(i10);
        }
        String strRemove = arrayList.remove(0);
        return isContains(strRemove) ? this.relationMap.get(strRemove).sampling(i10, arrayList) : checkSelfSampling(i10);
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
                e.m("config object order errror", "config:", aMConifg + CodeInputView.EMPTY_TEXT);
            }
            this.relationMap.put(str, aMConifg);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean checkSelfSampling(int i10) {
        e.f("AMConifg", "sampling module", this.module, "monitorPoint", this.monitorPoint, "samplingSeed", Integer.valueOf(i10), "sampling", Integer.valueOf(this.sampling));
        return i10 < this.sampling;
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
        CloneNotSupportedException e10;
        next = getNext(str);
        if (next == null) {
            try {
                aMConifg = (AMConifg) clone();
                try {
                    aMConifg.module = str;
                } catch (CloneNotSupportedException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                }
            } catch (CloneNotSupportedException e12) {
                aMConifg = next;
                e10 = e12;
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

    public boolean isSampled(int i10, String str, String str2, Map<String, String> map) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return sampling(i10, arrayList);
    }

    public void setSampling(int i10) {
        this.sampling = i10;
    }

    @Deprecated
    public void enableOffline(boolean z10) {
        if (z10) {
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
