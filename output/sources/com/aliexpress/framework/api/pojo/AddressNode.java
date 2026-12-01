package com.aliexpress.framework.api.pojo;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import ie.a;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AddressNode";
    public static final int VERSION = 2;
    public List<AddressNode> children;
    public String code;
    public AddressI18nMap i18nMap;
    public Long id;
    public String language;
    public String name;
    public String phoneAreaCode;
    public AddressType type;
    public byte level = 0;
    public boolean hasChildren = false;

    public List<AddressNode> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-217599625") ? (List) iSurgeon.surgeon$dispatch("-217599625", new Object[]{this}) : this.children;
    }

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-568621122") ? (String) iSurgeon.surgeon$dispatch("-568621122", new Object[]{this}) : this.code;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2118235361") ? (Long) iSurgeon.surgeon$dispatch("2118235361", new Object[]{this}) : this.id;
    }

    public String getLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "665441961") ? (String) iSurgeon.surgeon$dispatch("665441961", new Object[]{this}) : this.language;
    }

    public byte getLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1061556765") ? ((Byte) iSurgeon.surgeon$dispatch("-1061556765", new Object[]{this})).byteValue() : this.level;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1579800924") ? (String) iSurgeon.surgeon$dispatch("1579800924", new Object[]{this}) : this.name;
    }

    public String getPhoneAreaCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1432230829") ? (String) iSurgeon.surgeon$dispatch("1432230829", new Object[]{this}) : this.phoneAreaCode;
    }

    public AddressType getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2037817298") ? (AddressType) iSurgeon.surgeon$dispatch("-2037817298", new Object[]{this}) : this.type;
    }

    public boolean isHasChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "693320922") ? ((Boolean) iSurgeon.surgeon$dispatch("693320922", new Object[]{this})).booleanValue() : this.hasChildren;
    }

    public void setChildren(List<AddressNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354800949")) {
            iSurgeon.surgeon$dispatch("1354800949", new Object[]{this, list});
        } else {
            this.children = list;
        }
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740142368")) {
            iSurgeon.surgeon$dispatch("-740142368", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setHasChildren(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158833766")) {
            iSurgeon.surgeon$dispatch("1158833766", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.hasChildren = z12;
        }
    }

    public void setId(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198092903")) {
            iSurgeon.surgeon$dispatch("198092903", new Object[]{this, l12});
        } else {
            this.id = l12;
        }
    }

    public void setLanguage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728463531")) {
            iSurgeon.surgeon$dispatch("-728463531", new Object[]{this, str});
        } else {
            this.language = str;
        }
    }

    public void setLevel(byte b12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294472679")) {
            iSurgeon.surgeon$dispatch("-1294472679", new Object[]{this, Byte.valueOf(b12)});
        } else {
            this.level = b12;
        }
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436431618")) {
            iSurgeon.surgeon$dispatch("1436431618", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public void setPhoneAreaCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419180951")) {
            iSurgeon.surgeon$dispatch("-419180951", new Object[]{this, str});
        } else {
            this.phoneAreaCode = str;
        }
    }

    public void setType(AddressType addressType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269503808")) {
            iSurgeon.surgeon$dispatch("1269503808", new Object[]{this, addressType});
        } else {
            this.type = addressType;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240085287")) {
            return (String) iSurgeon.surgeon$dispatch("240085287", new Object[]{this});
        }
        try {
            int i12 = a.f55925a;
            return JSON.toJSONString(this);
        } catch (Exception e12) {
            l.d(TAG, e12, new Object[0]);
            return "";
        }
    }
}
