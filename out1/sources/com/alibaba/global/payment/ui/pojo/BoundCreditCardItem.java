package com.alibaba.global.payment.ui.pojo;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BoundCreditCardItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Boolean available;
    public String cardBin;
    public String cardBinCountry;
    public String cardIndex;
    public String cardType;
    public String changedAmount;
    public String changedAmtStr;
    public String changedCurrency;
    public boolean cpfRequired;
    public ArrayList<String> currencyList;
    public String echoCardNo;
    public String errorMessage;
    public HashMap<String, String> extAttributes;
    public boolean isExpired;
    public boolean isSecurityCodeRequired;
    public boolean needCachePay;
    public boolean needChangeCurrency;
    public boolean needRefreshTokenForUpdatedCardFields;
    public String payPromotionId;
    public String payPromotionMessage;
    public String paymentGateway;
    public String tempToken;
    public String updatedCvv;
    public String updatedExpiredMonth;
    public String updatedExpiredYear;

    public String getLogoUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038178048")) {
            return (String) iSurgeon.surgeon$dispatch("2038178048", new Object[]{this});
        }
        HashMap<String, String> map = this.extAttributes;
        return map != null ? map.get(SubPaymentMethodItem.SUB_PAYMENT_METHOD_ICON) : CodeInputView.EMPTY_TEXT;
    }
}
