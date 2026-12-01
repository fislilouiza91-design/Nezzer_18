package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class PayPalRequest implements Parcelable {
    static final String ADDRESS_OVERRIDE_KEY = "address_override";
    static final String AMOUNT_KEY = "amount";
    static final String AUTHORIZATION_FINGERPRINT_KEY = "authorization_fingerprint";
    static final String BILLING_AGREEMENT_DETAILS_KEY = "billing_agreement_details";
    static final String CANCEL_URL_KEY = "cancel_url";
    static final String CORRELATION_ID_KEY = "correlation_id";
    static final String CURRENCY_ISO_CODE_KEY = "currency_iso_code";
    static final String DESCRIPTION_KEY = "description";
    static final String DISPLAY_NAME_KEY = "brand_name";
    static final String EXPERIENCE_PROFILE_KEY = "experience_profile";
    static final String INTENT_KEY = "intent";
    public static final String LANDING_PAGE_TYPE_BILLING = "billing";
    static final String LANDING_PAGE_TYPE_KEY = "landing_page_type";
    public static final String LANDING_PAGE_TYPE_LOGIN = "login";
    static final String LINE_ITEMS_KEY = "line_items";
    static final String LOCALE_CODE_KEY = "locale_code";
    static final String MERCHANT_ACCOUNT_ID = "merchant_account_id";
    static final String NO_SHIPPING_KEY = "no_shipping";
    static final String OFFER_CREDIT_KEY = "offer_paypal_credit";
    static final String OFFER_PAY_LATER_KEY = "offer_pay_later";
    static final String PAYER_EMAIL_KEY = "payer_email";
    static final String REQUEST_BILLING_AGREEMENT_KEY = "request_billing_agreement";
    static final String RETURN_URL_KEY = "return_url";
    static final String SHIPPING_ADDRESS_KEY = "shipping_address";
    static final String TOKENIZATION_KEY = "client_key";
    static final String USER_ACTION_KEY = "user_action";
    private boolean appLinkEnabled;
    private String billingAgreementDescription;
    private String displayName;
    private final boolean hasUserLocationConsent;
    private String landingPageType;
    private final ArrayList<PayPalLineItem> lineItems;
    private String localeCode;
    private String merchantAccountId;
    private String riskCorrelationId;
    private boolean shippingAddressEditable;
    private PostalAddress shippingAddressOverride;
    private boolean shippingAddressRequired;
    protected String userAuthenticationEmail;

    @Deprecated
    public PayPalRequest() {
        this.shippingAddressEditable = false;
        this.shippingAddressRequired = false;
        this.lineItems = new ArrayList<>();
        this.hasUserLocationConsent = false;
    }

    public abstract String createRequestBody(o0 o0Var, n nVar, String str, String str2) throws JSONException;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public String getBillingAgreementDescription() {
        return this.billingAgreementDescription;
    }

    @Nullable
    public String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public String getLandingPageType() {
        return this.landingPageType;
    }

    @NonNull
    public ArrayList<PayPalLineItem> getLineItems() {
        return this.lineItems;
    }

    @Nullable
    public String getLocaleCode() {
        return this.localeCode;
    }

    @Nullable
    public String getMerchantAccountId() {
        return this.merchantAccountId;
    }

    @Nullable
    public String getRiskCorrelationId() {
        return this.riskCorrelationId;
    }

    @Nullable
    public PostalAddress getShippingAddressOverride() {
        return this.shippingAddressOverride;
    }

    @Nullable
    public String getUserAuthenticationEmail() {
        return this.userAuthenticationEmail;
    }

    public boolean hasUserLocationConsent() {
        return this.hasUserLocationConsent;
    }

    public boolean isAppLinkEnabled() {
        return this.appLinkEnabled;
    }

    public boolean isShippingAddressEditable() {
        return this.shippingAddressEditable;
    }

    public boolean isShippingAddressRequired() {
        return this.shippingAddressRequired;
    }

    public void setAppLinkEnabled(boolean z12) {
        this.appLinkEnabled = z12;
    }

    public void setBillingAgreementDescription(@Nullable String str) {
        this.billingAgreementDescription = str;
    }

    public void setDisplayName(@Nullable String str) {
        this.displayName = str;
    }

    public void setLandingPageType(@Nullable String str) {
        this.landingPageType = str;
    }

    public void setLineItems(@NonNull Collection<PayPalLineItem> collection) {
        this.lineItems.clear();
        this.lineItems.addAll(collection);
    }

    public void setLocaleCode(@Nullable String str) {
        this.localeCode = str;
    }

    public void setMerchantAccountId(@Nullable String str) {
        this.merchantAccountId = str;
    }

    public void setRiskCorrelationId(@Nullable String str) {
        this.riskCorrelationId = str;
    }

    public void setShippingAddressEditable(boolean z12) {
        this.shippingAddressEditable = z12;
    }

    public void setShippingAddressOverride(@Nullable PostalAddress postalAddress) {
        this.shippingAddressOverride = postalAddress;
    }

    public void setShippingAddressRequired(boolean z12) {
        this.shippingAddressRequired = z12;
    }

    public void setUserAuthenticationEmail(@Nullable String str) {
        this.userAuthenticationEmail = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeString(this.localeCode);
        parcel.writeString(this.billingAgreementDescription);
        parcel.writeByte(this.shippingAddressRequired ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.shippingAddressEditable ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.shippingAddressOverride, i12);
        parcel.writeString(this.landingPageType);
        parcel.writeString(this.displayName);
        parcel.writeString(this.merchantAccountId);
        parcel.writeString(this.riskCorrelationId);
        parcel.writeTypedList(this.lineItems);
        parcel.writeByte(this.hasUserLocationConsent ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.appLinkEnabled ? (byte) 1 : (byte) 0);
    }

    public PayPalRequest(boolean z12) {
        this.shippingAddressEditable = false;
        this.shippingAddressRequired = false;
        this.lineItems = new ArrayList<>();
        this.hasUserLocationConsent = z12;
    }

    public PayPalRequest(Parcel parcel) {
        this.shippingAddressEditable = false;
        this.localeCode = parcel.readString();
        this.billingAgreementDescription = parcel.readString();
        this.shippingAddressRequired = parcel.readByte() != 0;
        this.shippingAddressEditable = parcel.readByte() != 0;
        this.shippingAddressOverride = (PostalAddress) parcel.readParcelable(PostalAddress.class.getClassLoader());
        this.landingPageType = parcel.readString();
        this.displayName = parcel.readString();
        this.merchantAccountId = parcel.readString();
        this.riskCorrelationId = parcel.readString();
        this.lineItems = parcel.createTypedArrayList(PayPalLineItem.CREATOR);
        this.hasUserLocationConsent = parcel.readByte() != 0;
        this.appLinkEnabled = parcel.readByte() != 0;
    }
}
