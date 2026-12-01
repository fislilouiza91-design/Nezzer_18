package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PayPalVaultRequest extends PayPalRequest implements Parcelable {
    public static final Parcelable.Creator<PayPalVaultRequest> CREATOR = new a();
    private boolean shouldOfferCredit;

    public class a implements Parcelable.Creator<PayPalVaultRequest> {
        @Override // android.os.Parcelable.Creator
        public final PayPalVaultRequest createFromParcel(Parcel parcel) {
            return new PayPalVaultRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PayPalVaultRequest[] newArray(int i) {
            return new PayPalVaultRequest[i];
        }
    }

    @Deprecated
    public PayPalVaultRequest() {
        super(false);
    }

    @Override // com.braintreepayments.api.PayPalRequest
    public String createRequestBody(o0 o0Var, n nVar, String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("return_url", str).put("cancel_url", str2).put("offer_paypal_credit", this.shouldOfferCredit);
        if (nVar instanceof n0) {
            jSONObjectPut.put("authorization_fingerprint", ((n0) nVar).c);
        } else {
            jSONObjectPut.put("client_key", nVar.a());
        }
        String billingAgreementDescription = getBillingAgreementDescription();
        if (!TextUtils.isEmpty(billingAgreementDescription)) {
            jSONObjectPut.put("description", billingAgreementDescription);
        }
        jSONObjectPut.putOpt("payer_email", this.userAuthenticationEmail);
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
        if (getShippingAddressOverride() != null) {
            jSONObject.put("address_override", !isShippingAddressEditable());
            JSONObject jSONObject2 = new JSONObject();
            jSONObjectPut.put("shipping_address", jSONObject2);
            PostalAddress shippingAddressOverride = getShippingAddressOverride();
            jSONObject2.put("line1", shippingAddressOverride.getStreetAddress());
            jSONObject2.put("line2", shippingAddressOverride.getExtendedAddress());
            jSONObject2.put("city", shippingAddressOverride.getLocality());
            jSONObject2.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, shippingAddressOverride.getRegion());
            jSONObject2.put("postal_code", shippingAddressOverride.getPostalCode());
            jSONObject2.put("country_code", shippingAddressOverride.getCountryCodeAlpha2());
            jSONObject2.put("recipient_name", shippingAddressOverride.getRecipientName());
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

    public boolean getShouldOfferCredit() {
        return this.shouldOfferCredit;
    }

    public void setShouldOfferCredit(boolean z) {
        this.shouldOfferCredit = z;
    }

    @Override // com.braintreepayments.api.PayPalRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.shouldOfferCredit ? (byte) 1 : (byte) 0);
    }

    public PayPalVaultRequest(boolean z) {
        super(z);
    }

    public PayPalVaultRequest(Parcel parcel) {
        super(parcel);
        this.shouldOfferCredit = parcel.readByte() != 0;
    }
}
