package com.alibaba.aliexpresshd.push.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NSUpdateUserSettingV1 extends a<EdmSubscriptionsInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String data;

    public NSUpdateUserSettingV1() {
        super(yg.a.f17321c);
    }

    public boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991587180")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1991587180", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1471156802")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1471156802", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void setAppName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885009023")) {
            iSurgeon.surgeon$dispatch("885009023", new Object[]{this});
        } else {
            putRequest("appName", "AliExpress");
        }
    }

    public void setMemberSeq(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838048144")) {
            iSurgeon.surgeon$dispatch("1838048144", new Object[]{this, str});
        } else {
            putRequest("memberSeq", str);
        }
    }

    public void setNewStatus(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-75197597")) {
            iSurgeon.surgeon$dispatch("-75197597", new Object[]{this, str});
        } else {
            putRequest("newStatus", str);
        }
    }

    public void setSubCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958657320")) {
            iSurgeon.surgeon$dispatch("1958657320", new Object[]{this, str});
        } else {
            putRequest("subCode", str);
        }
    }
}
