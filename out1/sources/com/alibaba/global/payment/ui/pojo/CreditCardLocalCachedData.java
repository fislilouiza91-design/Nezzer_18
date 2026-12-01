package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CreditCardLocalCachedData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -229503960335763522L;
    public String birth;
    public String bizNo;
    public boolean bizNoChecked;
    public String cardCountry;
    public CardFocusKey cardFocusKey;
    public String cardHolderName;
    public String cardNo;
    public String cpf;
    public String cvv2;
    public String expireDate;
    public boolean isSaveCardChecked;
    public String password;

    public enum CardFocusKey {
        NO,
        CVV,
        NAME,
        EXPIRE_DATE,
        CPF,
        BIRTH,
        BIZNO,
        PASSWORD,
        NONE
    }

    public CreditCardLocalCachedData copy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218271606")) {
            return (CreditCardLocalCachedData) iSurgeon.surgeon$dispatch("218271606", new Object[]{this});
        }
        try {
            return (CreditCardLocalCachedData) ((JSONObject) JSON.toJSON(this)).toJavaObject(CreditCardLocalCachedData.class);
        } catch (Exception e10) {
            e10.printStackTrace();
            return this;
        }
    }
}
