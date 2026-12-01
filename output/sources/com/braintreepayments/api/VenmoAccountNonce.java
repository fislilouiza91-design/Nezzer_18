package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VenmoAccountNonce extends PaymentMethodNonce {
    private static final String API_RESOURCE_KEY = "venmoAccounts";
    public static final Parcelable.Creator<VenmoAccountNonce> CREATOR = new a();
    private static final String PAYMENT_METHOD_DEFAULT_KEY = "default";
    private static final String PAYMENT_METHOD_NONCE_KEY = "nonce";
    private static final String VENMO_BILLING_ADDRESS_KEY = "billingAddress";
    private static final String VENMO_DETAILS_KEY = "details";
    private static final String VENMO_EMAIL_KEY = "email";
    private static final String VENMO_EXTERNAL_ID_KEY = "externalId";
    private static final String VENMO_FIRST_NAME_KEY = "firstName";
    private static final String VENMO_LAST_NAME_KEY = "lastName";
    private static final String VENMO_PAYER_INFO_KEY = "payerInfo";
    private static final String VENMO_PAYMENT_METHOD_ID_KEY = "paymentMethodId";
    private static final String VENMO_PAYMENT_METHOD_USERNAME_KEY = "userName";
    private static final String VENMO_PHONE_NUMBER_KEY = "phoneNumber";
    private static final String VENMO_SHIPPING_ADDRESS_KEY = "shippingAddress";
    private static final String VENMO_USERNAME_KEY = "username";
    private PostalAddress billingAddress;
    private String email;
    private String externalId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private PostalAddress shippingAddress;
    private String username;

    public class a implements Parcelable.Creator<VenmoAccountNonce> {
        @Override // android.os.Parcelable.Creator
        public final VenmoAccountNonce createFromParcel(Parcel parcel) {
            return new VenmoAccountNonce(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final VenmoAccountNonce[] newArray(int i12) {
            return new VenmoAccountNonce[i12];
        }
    }

    public /* synthetic */ VenmoAccountNonce(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static VenmoAccountNonce fromJSON(JSONObject jSONObject) throws JSONException {
        String string;
        String string2;
        boolean zOptBoolean = false;
        if (jSONObject.has(API_RESOURCE_KEY)) {
            jSONObject = jSONObject.getJSONArray(API_RESOURCE_KEY).getJSONObject(0);
        }
        if (jSONObject.has(VENMO_PAYMENT_METHOD_ID_KEY)) {
            string = jSONObject.getString(VENMO_PAYMENT_METHOD_ID_KEY);
            string2 = jSONObject.getString("userName");
        } else {
            string = jSONObject.getString("nonce");
            zOptBoolean = jSONObject.optBoolean("default", false);
            string2 = jSONObject.getJSONObject(VENMO_DETAILS_KEY).getString("username");
        }
        return new VenmoAccountNonce(string, string2, zOptBoolean, jSONObject);
    }

    @NonNull
    public PostalAddress getBillingAddress() {
        return this.billingAddress;
    }

    @Nullable
    public String getEmail() {
        return this.email;
    }

    @Nullable
    public String getExternalId() {
        return this.externalId;
    }

    @Nullable
    public String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public String getLastName() {
        return this.lastName;
    }

    @Nullable
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NonNull
    public PostalAddress getShippingAddress() {
        return this.shippingAddress;
    }

    @NonNull
    public String getUsername() {
        return this.username;
    }

    @Override // com.braintreepayments.api.PaymentMethodNonce, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        super.writeToParcel(parcel, i12);
        parcel.writeString(this.email);
        parcel.writeString(this.externalId);
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.username);
        parcel.writeParcelable(this.billingAddress, i12);
        parcel.writeParcelable(this.shippingAddress, i12);
    }

    public VenmoAccountNonce(String str, String str2, boolean z12, JSONObject jSONObject) {
        super(str, z12);
        this.username = str2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(VENMO_PAYER_INFO_KEY);
        if (jSONObjectOptJSONObject != null) {
            this.email = jSONObjectOptJSONObject.optString("email");
            this.externalId = jSONObjectOptJSONObject.optString(VENMO_EXTERNAL_ID_KEY);
            this.firstName = jSONObjectOptJSONObject.optString(VENMO_FIRST_NAME_KEY);
            this.lastName = jSONObjectOptJSONObject.optString(VENMO_LAST_NAME_KEY);
            this.phoneNumber = jSONObjectOptJSONObject.optString(VENMO_PHONE_NUMBER_KEY);
            this.billingAddress = d2.a(jSONObjectOptJSONObject.optJSONObject(VENMO_BILLING_ADDRESS_KEY));
            this.shippingAddress = d2.a(jSONObjectOptJSONObject.optJSONObject(VENMO_SHIPPING_ADDRESS_KEY));
        }
    }

    public VenmoAccountNonce(String str, String str2, boolean z12) {
        super(str, z12);
        this.username = str2;
    }

    private VenmoAccountNonce(Parcel parcel) {
        super(parcel);
        this.email = parcel.readString();
        this.externalId = parcel.readString();
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.phoneNumber = parcel.readString();
        this.username = parcel.readString();
        this.billingAddress = (PostalAddress) parcel.readParcelable(PostalAddress.class.getClassLoader());
        this.shippingAddress = (PostalAddress) parcel.readParcelable(PostalAddress.class.getClassLoader());
    }
}
