package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PayPalCheckoutRequest extends PayPalRequest implements Parcelable {
    public static final Parcelable.Creator<PayPalCheckoutRequest> CREATOR = new a();
    public static final String USER_ACTION_COMMIT = "commit";
    public static final String USER_ACTION_DEFAULT = "";
    private final String amount;
    private String currencyCode;
    private String intent;
    private boolean shouldOfferPayLater;
    private boolean shouldRequestBillingAgreement;
    private String userAction;

    public class a implements Parcelable.Creator<PayPalCheckoutRequest> {
        @Override // android.os.Parcelable.Creator
        public final PayPalCheckoutRequest createFromParcel(Parcel parcel) {
            return new PayPalCheckoutRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PayPalCheckoutRequest[] newArray(int i) {
            return new PayPalCheckoutRequest[i];
        }
    }

    @Deprecated
    public PayPalCheckoutRequest(@NonNull String str) {
        this(str, false);
    }

    @Override // com.braintreepayments.api.PayPalRequest
    public String createRequestBody(o0 o0Var, n nVar, String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("return_url", str).put("cancel_url", str2).put("offer_pay_later", this.shouldOfferPayLater);
        if (nVar instanceof n0) {
            jSONObjectPut.put("authorization_fingerprint", ((n0) nVar).c);
        } else {
            jSONObjectPut.put("client_key", nVar.a());
        }
        if (this.shouldRequestBillingAgreement) {
            jSONObjectPut.put("request_billing_agreement", true);
        }
        String billingAgreementDescription = getBillingAgreementDescription();
        if (this.shouldRequestBillingAgreement && !TextUtils.isEmpty(billingAgreementDescription)) {
            jSONObjectPut.put("billing_agreement_details", new JSONObject().put("description", billingAgreementDescription));
        }
        String str3 = this.userAuthenticationEmail;
        if (str3 != null && !str3.isEmpty()) {
            jSONObjectPut.put("payer_email", this.userAuthenticationEmail);
        }
        String currencyCode = getCurrencyCode();
        if (currencyCode == null) {
            currencyCode = o0Var.g;
        }
        jSONObjectPut.put("amount", this.amount).put("currency_iso_code", currencyCode).put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, this.intent);
        if (!getLineItems().isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<PayPalLineItem> it = getLineItems().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            jSONObjectPut.put("line_items", jSONArray);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("no_shipping", !isShippingAddressRequired());
        jSONObject.put("landing_page_type", getLandingPageType());
        String displayName = getDisplayName();
        if (TextUtils.isEmpty(displayName)) {
            displayName = o0Var.h;
        }
        jSONObject.put("brand_name", displayName);
        if (getLocaleCode() != null) {
            jSONObject.put("locale_code", getLocaleCode());
        }
        if (getUserAction() != "") {
            jSONObject.put("user_action", getUserAction());
        }
        if (getShippingAddressOverride() != null) {
            jSONObject.put("address_override", !isShippingAddressEditable());
            PostalAddress shippingAddressOverride = getShippingAddressOverride();
            jSONObjectPut.put("line1", shippingAddressOverride.getStreetAddress());
            jSONObjectPut.put("line2", shippingAddressOverride.getExtendedAddress());
            jSONObjectPut.put("city", shippingAddressOverride.getLocality());
            jSONObjectPut.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, shippingAddressOverride.getRegion());
            jSONObjectPut.put("postal_code", shippingAddressOverride.getPostalCode());
            jSONObjectPut.put("country_code", shippingAddressOverride.getCountryCodeAlpha2());
            jSONObjectPut.put("recipient_name", shippingAddressOverride.getRecipientName());
        } else {
            jSONObject.put("address_override", false);
        }
        if (getMerchantAccountId() != null) {
            jSONObjectPut.put("merchant_account_id", getMerchantAccountId());
        }
        if (getRiskCorrelationId() != null) {
            jSONObjectPut.put("correlation_id", getRiskCorrelationId());
        }
        jSONObjectPut.put("experience_profile", jSONObject);
        return jSONObjectPut.toString();
    }

    @Override // com.braintreepayments.api.PayPalRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String getAmount() {
        return this.amount;
    }

    @Nullable
    public String getCurrencyCode() {
        return this.currencyCode;
    }

    @NonNull
    public String getIntent() {
        return this.intent;
    }

    public boolean getShouldOfferPayLater() {
        return this.shouldOfferPayLater;
    }

    public boolean getShouldRequestBillingAgreement() {
        return this.shouldRequestBillingAgreement;
    }

    @NonNull
    public String getUserAction() {
        return this.userAction;
    }

    public void setCurrencyCode(@Nullable String str) {
        this.currencyCode = str;
    }

    public void setIntent(@NonNull String str) {
        this.intent = str;
    }

    public void setShouldOfferPayLater(boolean z) {
        this.shouldOfferPayLater = z;
    }

    public void setShouldRequestBillingAgreement(boolean z) {
        this.shouldRequestBillingAgreement = z;
    }

    public void setUserAction(@NonNull String str) {
        this.userAction = str;
    }

    @Override // com.braintreepayments.api.PayPalRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.intent);
        parcel.writeString(this.userAction);
        parcel.writeString(this.amount);
        parcel.writeString(this.currencyCode);
        parcel.writeByte(this.shouldRequestBillingAgreement ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.shouldOfferPayLater ? (byte) 1 : (byte) 0);
    }

    public PayPalCheckoutRequest(@NonNull String str, boolean z) {
        super(z);
        this.intent = PayPalPaymentIntent.AUTHORIZE;
        this.userAction = "";
        this.amount = str;
    }

    public PayPalCheckoutRequest(Parcel parcel) {
        super(parcel);
        this.intent = PayPalPaymentIntent.AUTHORIZE;
        this.userAction = "";
        this.intent = parcel.readString();
        this.userAction = parcel.readString();
        this.amount = parcel.readString();
        this.currencyCode = parcel.readString();
        this.shouldRequestBillingAgreement = parcel.readByte() != 0;
        this.shouldOfferPayLater = parcel.readByte() != 0;
    }
}
