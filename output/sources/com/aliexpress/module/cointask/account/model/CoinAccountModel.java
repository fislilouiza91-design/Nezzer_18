package com.aliexpress.module.cointask.account.model;

import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class CoinAccountModel {
    public final String actionUrl;
    public final String amountText;
    public final Long claimableCount;
    public final Long coinBalance;
    public final Long coinGrantAvailableTimeMs;
    public final Long coinNum;
    public final String errorCode;
    public final String iconUrl;
    public final LoginState loginState;
    public final Boolean showRedDot;
    public final DataStatus status;
    public final String subTitle;
    public final String title;
    public final long updatedAtMs;
    public final long version;

    public CoinAccountModel(LoginState loginState, DataStatus dataStatus, Long l12, String str, String str2, String str3, String str4, String str5, Long l13, long j12, long j13, String str6) {
        this(loginState, dataStatus, l12, null, Boolean.FALSE, str, str2, str3, str4, str5, l13, j12, j13, str6);
    }

    public static CoinAccountModel empty() {
        return new CoinAccountModel(LoginState.LOGGED_OUT, DataStatus.IDLE, null, null, null, null, null, null, null, 0L, 0L, null);
    }

    public boolean businessEquals(CoinAccountModel coinAccountModel) {
        return coinAccountModel != null && this.loginState == coinAccountModel.loginState && this.status == coinAccountModel.status && Objects.equals(this.claimableCount, coinAccountModel.claimableCount) && Objects.equals(this.coinBalance, coinAccountModel.coinBalance) && Objects.equals(this.coinNum, coinAccountModel.coinNum) && Objects.equals(this.showRedDot, coinAccountModel.showRedDot) && Objects.equals(this.amountText, coinAccountModel.amountText) && Objects.equals(this.title, coinAccountModel.title) && Objects.equals(this.subTitle, coinAccountModel.subTitle) && Objects.equals(this.iconUrl, coinAccountModel.iconUrl) && Objects.equals(this.actionUrl, coinAccountModel.actionUrl) && Objects.equals(this.coinGrantAvailableTimeMs, coinAccountModel.coinGrantAvailableTimeMs) && Objects.equals(this.errorCode, coinAccountModel.errorCode);
    }

    public CoinAccountModel withGrantAvailableTime(Long l12) {
        return new CoinAccountModel(this.loginState, this.status, this.claimableCount, this.coinBalance, this.coinNum, this.showRedDot, this.amountText, this.title, this.subTitle, this.iconUrl, this.actionUrl, l12, this.version, this.updatedAtMs, this.errorCode);
    }

    public CoinAccountModel withMeta(long j12, long j13) {
        return new CoinAccountModel(this.loginState, this.status, this.claimableCount, this.coinBalance, this.coinNum, this.showRedDot, this.amountText, this.title, this.subTitle, this.iconUrl, this.actionUrl, this.coinGrantAvailableTimeMs, j12, j13, this.errorCode);
    }

    public CoinAccountModel withStatus(DataStatus dataStatus, String str) {
        return new CoinAccountModel(this.loginState, dataStatus, this.claimableCount, this.coinBalance, this.coinNum, this.showRedDot, this.amountText, this.title, this.subTitle, this.iconUrl, this.actionUrl, this.coinGrantAvailableTimeMs, this.version, this.updatedAtMs, str);
    }

    public CoinAccountModel(LoginState loginState, DataStatus dataStatus, Long l12, Long l13, Boolean bool, String str, String str2, String str3, String str4, String str5, Long l14, long j12, long j13, String str6) {
        this(loginState, dataStatus, l12, l13, null, bool, str, str2, str3, str4, str5, l14, j12, j13, str6);
    }

    public CoinAccountModel(LoginState loginState, DataStatus dataStatus, Long l12, Long l13, Long l14, Boolean bool, String str, String str2, String str3, String str4, String str5, Long l15, long j12, long j13, String str6) {
        this.loginState = loginState;
        this.status = dataStatus;
        this.claimableCount = l12;
        this.coinBalance = l13;
        this.coinNum = l14;
        this.showRedDot = bool;
        this.amountText = str;
        this.title = str2;
        this.subTitle = str3;
        this.iconUrl = str4;
        this.actionUrl = str5;
        this.coinGrantAvailableTimeMs = l15;
        this.version = j12;
        this.updatedAtMs = j13;
        this.errorCode = str6;
    }
}
