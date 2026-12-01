package com.taobao.message.ripple.network.fetchstoresaleinfo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Env;
import java.util.List;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchStoreSaleInfoRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    List<Long> sellerIdList;
    String shipToCountry;
    private String API_NAME = "mtop.global.im.app.buyer.shoptag.get";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();
    String lang = ConfigManager.getInstance().getMultiLanguageProvider().getCurLanguageCode();

    public FetchStoreSaleInfoRequest(List<Long> list, String str) {
        this.sellerIdList = null;
        this.shipToCountry = "";
        this.sellerIdList = list;
        this.shipToCountry = str;
    }

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-445672901") ? (String) iSurgeon.surgeon$dispatch("-445672901", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1996424646") ? (String) iSurgeon.surgeon$dispatch("1996424646", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1448737120") ? (String) iSurgeon.surgeon$dispatch("1448737120", new Object[]{this}) : this.accessToken;
    }

    public int getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721663475")) {
            return ((Integer) iSurgeon.surgeon$dispatch("721663475", new Object[]{this})).intValue();
        }
        return 100;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "539424707") ? (String) iSurgeon.surgeon$dispatch("539424707", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-766153840") ? ((Boolean) iSurgeon.surgeon$dispatch("-766153840", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-650046452") ? ((Boolean) iSurgeon.surgeon$dispatch("-650046452", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813285885")) {
            iSurgeon.surgeon$dispatch("-813285885", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205582992")) {
            iSurgeon.surgeon$dispatch("-205582992", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338773482")) {
            iSurgeon.surgeon$dispatch("-338773482", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568286484")) {
            iSurgeon.surgeon$dispatch("1568286484", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902193432")) {
            iSurgeon.surgeon$dispatch("1902193432", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073956845")) {
            iSurgeon.surgeon$dispatch("-2073956845", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
