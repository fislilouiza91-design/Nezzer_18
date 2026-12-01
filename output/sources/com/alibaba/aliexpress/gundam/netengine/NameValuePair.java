package com.alibaba.aliexpress.gundam.netengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NameValuePair implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String name;
    private String value;

    public NameValuePair() {
        this(null, null);
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857903349")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1857903349", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (getClass().equals(obj.getClass())) {
            NameValuePair nameValuePair = (NameValuePair) obj;
            String str = this.name;
            if (str != null ? str.equals(nameValuePair.name) : nameValuePair.name == null) {
                String str2 = this.value;
                String str3 = nameValuePair.value;
                if (str2 != null ? str2.equals(str3) : str3 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1249062795") ? (String) iSurgeon.surgeon$dispatch("1249062795", new Object[]{this}) : this.name;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1447821145") ? (String) iSurgeon.surgeon$dispatch("-1447821145", new Object[]{this}) : this.value;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989865812")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-989865812", new Object[]{this})).intValue();
        }
        int iHashCode = getClass().hashCode();
        String str = this.name;
        int iHashCode2 = iHashCode ^ (str == null ? 0 : str.hashCode());
        String str2 = this.value;
        return (str2 != null ? str2.hashCode() : 0) ^ iHashCode2;
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-226515789")) {
            iSurgeon.surgeon$dispatch("-226515789", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558585007")) {
            iSurgeon.surgeon$dispatch("558585007", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422862120")) {
            return (String) iSurgeon.surgeon$dispatch("-1422862120", new Object[]{this});
        }
        return "name=" + this.name + ", value=" + this.value;
    }

    public NameValuePair(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
