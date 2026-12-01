package com.alibaba.global.payment.ui.pojo;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExchangeTokenInfoV2 implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String REQUIRED_KEY_AGH_CACHED_CARD_URL = "aghCacheCardUrl";
    public static final String REQUIRED_KEY_AGH_RSA_PUBLIC_KEY = "aghRsaPublicKey";
    public static final String REQUIRED_KEY_ASSERT_TYPE = "assetType";
    public static final String REQUIRED_KEY_CACHED_CARD_URL = "cacheCardUrl";
    public static final String REQUIRED_KEY_CLIENT_ID = "clientId";
    public static final String REQUIRED_KEY_RSA_PUBLIC_KEY = "rsaPublicKey";
    private static final long serialVersionUID = 7451035058178004008L;
    public String aghCacheCardUrl;
    public String aghRsaPublicKey;
    public String assetType;
    public String cacheCardUrl;
    public String clientId;
    public String rsaPublicKey;

    public boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535319052")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1535319052", new Object[]{this})).booleanValue();
        }
        return (TextUtils.isEmpty(this.cacheCardUrl) || TextUtils.isEmpty(this.rsaPublicKey) || TextUtils.isEmpty(this.clientId)) ? false : true;
    }

    public boolean isValidForAgh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459950459")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("459950459", new Object[]{this})).booleanValue();
        }
        return (TextUtils.isEmpty(this.aghCacheCardUrl) || TextUtils.isEmpty(this.aghRsaPublicKey) || TextUtils.isEmpty(this.clientId)) ? false : true;
    }

    public void parse(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-302063740")) {
            iSurgeon.surgeon$dispatch("-302063740", new Object[]{this, map});
            return;
        }
        if (map != null) {
            this.cacheCardUrl = map.get(REQUIRED_KEY_CACHED_CARD_URL);
            this.rsaPublicKey = map.get(REQUIRED_KEY_RSA_PUBLIC_KEY);
            this.clientId = map.get(REQUIRED_KEY_CLIENT_ID);
            this.assetType = map.get(REQUIRED_KEY_ASSERT_TYPE);
            this.aghCacheCardUrl = map.get(REQUIRED_KEY_AGH_CACHED_CARD_URL);
            this.aghRsaPublicKey = map.get(REQUIRED_KEY_AGH_RSA_PUBLIC_KEY);
        }
    }
}
