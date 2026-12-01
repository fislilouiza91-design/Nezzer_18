package com.aliexpress.framework.api.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class DTO4WalletInfo implements Serializable {
    public boolean isBeta;
    public Status walletStatus;

    public static final class Status implements Serializable {
        public String alipayUserId;
        public boolean opened;
        public boolean openedBalance;
        public String walletCountryCode;
    }
}
