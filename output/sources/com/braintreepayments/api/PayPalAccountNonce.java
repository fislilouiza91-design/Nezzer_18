package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PayPalAccountNonce extends PaymentMethodNonce {
    private static final String ACCOUNT_ADDRESS_KEY = "accountAddress";
    static final String API_RESOURCE_KEY = "paypalAccounts";
    private static final String BILLING_ADDRESS_KEY = "billingAddress";
    private static final String CLIENT_METADATA_ID_KEY = "correlationId";
    public static final Parcelable.Creator<PayPalAccountNonce> CREATOR = new a();
    private static final String CREDIT_FINANCING_KEY = "creditFinancingOffered";
    private static final String DETAILS_KEY = "details";
    private static final String EMAIL_KEY = "email";
    private static final String FIRST_NAME_KEY = "firstName";
    private static final String LAST_NAME_KEY = "lastName";
    private static final String PAYER_ID_KEY = "payerId";
    private static final String PAYER_INFO_KEY = "payerInfo";
    private static final String PAYMENT_METHOD_DATA_KEY = "paymentMethodData";
    private static final String PAYMENT_METHOD_DEFAULT_KEY = "default";
    private static final String PAYMENT_METHOD_NONCE_KEY = "nonce";
    private static final String PHONE_KEY = "phone";
    private static final String SHIPPING_ADDRESS_KEY = "shippingAddress";
    private static final String TOKENIZATION_DATA_KEY = "tokenizationData";
    private static final String TOKEN_KEY = "token";
    private final String authenticateUrl;
    private final PostalAddress billingAddress;
    private final String clientMetadataId;
    private final PayPalCreditFinancing creditFinancing;
    private final String email;
    private final String firstName;
    private final String lastName;
    private final String payerId;
    private final String phone;
    private final PostalAddress shippingAddress;

    public class a implements Parcelable.Creator<PayPalAccountNonce> {
        @Override // android.os.Parcelable.Creator
        public final PayPalAccountNonce createFromParcel(Parcel parcel) {
            return new PayPalAccountNonce(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final PayPalAccountNonce[] newArray(int i12) {
            return new PayPalAccountNonce[i12];
        }
    }

    public /* synthetic */ PayPalAccountNonce(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0071 A[Catch: JSONException -> 0x007a, TRY_LEAVE, TryCatch #2 {JSONException -> 0x007a, blocks: (B:10:0x006b, B:12:0x0071), top: B:45:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0080  */
    /* JADX WARN: Code duplicated, block: B:18:0x0093 A[Catch: JSONException -> 0x0098, TryCatch #1 {JSONException -> 0x0098, blocks: (B:16:0x0081, B:18:0x0093, B:22:0x009e), top: B:43:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static PayPalAccountNonce fromJSON(JSONObject jSONObject) throws JSONException {
        boolean z12;
        PayPalCreditFinancing payPalCreditFinancing;
        JSONObject jSONObject2;
        String strA;
        String strA2;
        String strA3;
        String strA4;
        String strA5;
        PostalAddress postalAddress;
        PostalAddress postalAddress2;
        PayPalCreditFinancing payPalCreditFinancing2;
        JSONObject jSONObjectOptJSONObject;
        PayPalCreditFinancing payPalCreditFinancingFromJson;
        JSONObject jSONObject3;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject4 = jSONObject;
        try {
            try {
                try {
                    try {
                        try {
                            if (!jSONObject4.has(API_RESOURCE_KEY)) {
                                if (jSONObject4.has(PAYMENT_METHOD_DATA_KEY)) {
                                    jSONObject4 = new JSONObject(jSONObject4.getJSONObject(PAYMENT_METHOD_DATA_KEY).getJSONObject(TOKENIZATION_DATA_KEY).getString("token")).getJSONArray(API_RESOURCE_KEY).getJSONObject(0);
                                    z12 = true;
                                }
                                String string = jSONObject4.getString("nonce");
                                boolean zOptBoolean = jSONObject4.optBoolean("default", false);
                                payPalCreditFinancing = null;
                                String strA6 = i1.a("authenticateUrl", null, jSONObject4);
                                jSONObject2 = jSONObject4.getJSONObject(DETAILS_KEY);
                                strA = i1.a("email", null, jSONObject2);
                                String strA7 = i1.a(CLIENT_METADATA_ID_KEY, null, jSONObject2);
                                if (jSONObject2.has(CREDIT_FINANCING_KEY)) {
                                    payPalCreditFinancingFromJson = PayPalCreditFinancing.fromJson(jSONObject2.getJSONObject(CREDIT_FINANCING_KEY));
                                } else {
                                    payPalCreditFinancingFromJson = null;
                                }
                                jSONObject3 = jSONObject2.getJSONObject(PAYER_INFO_KEY);
                                jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(BILLING_ADDRESS_KEY);
                                if (jSONObject3.has(ACCOUNT_ADDRESS_KEY)) {
                                    jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(ACCOUNT_ADDRESS_KEY);
                                }
                                postalAddress2 = d2.a(jSONObject3.optJSONObject(SHIPPING_ADDRESS_KEY));
                                postalAddress = d2.a(jSONObjectOptJSONObject2);
                                strA3 = i1.a(FIRST_NAME_KEY, "", jSONObject3);
                                strA4 = i1.a(LAST_NAME_KEY, "", jSONObject3);
                                strA5 = i1.a(PHONE_KEY, "", jSONObject3);
                                strA2 = i1.a(PAYER_ID_KEY, "", jSONObject3);
                                if (strA == null) {
                                    try {
                                        strA = i1.a("email", null, jSONObject3);
                                    } catch (JSONException unused) {
                                        payPalCreditFinancing = payPalCreditFinancingFromJson;
                                        postalAddress = new PostalAddress();
                                        postalAddress2 = new PostalAddress();
                                        payPalCreditFinancing2 = payPalCreditFinancing;
                                    }
                                }
                                payPalCreditFinancing2 = payPalCreditFinancingFromJson;
                                String str = strA2;
                                String str2 = strA;
                                if (z12 && (jSONObjectOptJSONObject = jSONObject4.optJSONObject(SHIPPING_ADDRESS_KEY)) != null) {
                                    postalAddress2 = d2.a(jSONObjectOptJSONObject);
                                }
                                return new PayPalAccountNonce(strA7, postalAddress, postalAddress2, strA3, strA4, strA5, str2, str, payPalCreditFinancing2, strA6, string, zOptBoolean);
                            }
                            jSONObject4 = jSONObject4.getJSONArray(API_RESOURCE_KEY).getJSONObject(0);
                            strA2 = i1.a(PAYER_ID_KEY, "", jSONObject3);
                            if (strA == null) {
                                strA = i1.a("email", null, jSONObject3);
                            }
                            payPalCreditFinancing2 = payPalCreditFinancingFromJson;
                        } catch (JSONException unused2) {
                            strA2 = null;
                        }
                        strA5 = i1.a(PHONE_KEY, "", jSONObject3);
                    } catch (JSONException unused3) {
                        strA2 = null;
                        strA5 = null;
                    }
                    strA4 = i1.a(LAST_NAME_KEY, "", jSONObject3);
                } catch (JSONException unused4) {
                    strA2 = null;
                    strA4 = null;
                    strA5 = strA4;
                    payPalCreditFinancing = payPalCreditFinancingFromJson;
                    postalAddress = new PostalAddress();
                    postalAddress2 = new PostalAddress();
                    payPalCreditFinancing2 = payPalCreditFinancing;
                    String str3 = strA2;
                    String str4 = strA;
                    if (z12) {
                        postalAddress2 = d2.a(jSONObjectOptJSONObject);
                    }
                    return new PayPalAccountNonce(strA7, postalAddress, postalAddress2, strA3, strA4, strA5, str4, str3, payPalCreditFinancing2, strA6, string, zOptBoolean);
                }
                jSONObject3 = jSONObject2.getJSONObject(PAYER_INFO_KEY);
                jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(BILLING_ADDRESS_KEY);
                if (jSONObject3.has(ACCOUNT_ADDRESS_KEY)) {
                    jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(ACCOUNT_ADDRESS_KEY);
                }
                postalAddress2 = d2.a(jSONObject3.optJSONObject(SHIPPING_ADDRESS_KEY));
                postalAddress = d2.a(jSONObjectOptJSONObject2);
                strA3 = i1.a(FIRST_NAME_KEY, "", jSONObject3);
            } catch (JSONException unused5) {
                strA2 = null;
                strA3 = null;
                strA4 = null;
            }
            if (jSONObject2.has(CREDIT_FINANCING_KEY)) {
                payPalCreditFinancingFromJson = PayPalCreditFinancing.fromJson(jSONObject2.getJSONObject(CREDIT_FINANCING_KEY));
            } else {
                payPalCreditFinancingFromJson = null;
            }
        } catch (JSONException unused6) {
            strA2 = null;
            strA3 = null;
            strA4 = null;
            strA5 = null;
        }
        z12 = false;
        String string2 = jSONObject4.getString("nonce");
        boolean zOptBoolean2 = jSONObject4.optBoolean("default", false);
        payPalCreditFinancing = null;
        String strA8 = i1.a("authenticateUrl", null, jSONObject4);
        jSONObject2 = jSONObject4.getJSONObject(DETAILS_KEY);
        strA = i1.a("email", null, jSONObject2);
        String strA9 = i1.a(CLIENT_METADATA_ID_KEY, null, jSONObject2);
        String str5 = strA2;
        String str6 = strA;
        if (z12) {
            postalAddress2 = d2.a(jSONObjectOptJSONObject);
        }
        return new PayPalAccountNonce(strA9, postalAddress, postalAddress2, strA3, strA4, strA5, str6, str5, payPalCreditFinancing2, strA8, string2, zOptBoolean2);
    }

    @Nullable
    public String getAuthenticateUrl() {
        return this.authenticateUrl;
    }

    @NonNull
    public PostalAddress getBillingAddress() {
        return this.billingAddress;
    }

    @Nullable
    public String getClientMetadataId() {
        return this.clientMetadataId;
    }

    @Nullable
    public PayPalCreditFinancing getCreditFinancing() {
        return this.creditFinancing;
    }

    @Nullable
    public String getEmail() {
        return this.email;
    }

    @NonNull
    public String getFirstName() {
        return this.firstName;
    }

    @NonNull
    public String getLastName() {
        return this.lastName;
    }

    @NonNull
    public String getPayerId() {
        return this.payerId;
    }

    @NonNull
    public String getPhone() {
        return this.phone;
    }

    @NonNull
    public PostalAddress getShippingAddress() {
        return this.shippingAddress;
    }

    @Override // com.braintreepayments.api.PaymentMethodNonce, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        super.writeToParcel(parcel, i12);
        parcel.writeString(this.clientMetadataId);
        parcel.writeParcelable(this.billingAddress, i12);
        parcel.writeParcelable(this.shippingAddress, i12);
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.email);
        parcel.writeString(this.phone);
        parcel.writeString(this.payerId);
        parcel.writeParcelable(this.creditFinancing, i12);
        parcel.writeString(this.authenticateUrl);
    }

    private PayPalAccountNonce(String str, PostalAddress postalAddress, PostalAddress postalAddress2, String str2, String str3, String str4, String str5, String str6, PayPalCreditFinancing payPalCreditFinancing, String str7, String str8, boolean z12) {
        super(str8, z12);
        this.clientMetadataId = str;
        this.billingAddress = postalAddress;
        this.shippingAddress = postalAddress2;
        this.firstName = str2;
        this.lastName = str3;
        this.phone = str4;
        this.email = str5;
        this.payerId = str6;
        this.creditFinancing = payPalCreditFinancing;
        this.authenticateUrl = str7;
    }

    private PayPalAccountNonce(Parcel parcel) {
        super(parcel);
        this.clientMetadataId = parcel.readString();
        this.billingAddress = (PostalAddress) parcel.readParcelable(PostalAddress.class.getClassLoader());
        this.shippingAddress = (PostalAddress) parcel.readParcelable(PostalAddress.class.getClassLoader());
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.email = parcel.readString();
        this.phone = parcel.readString();
        this.payerId = parcel.readString();
        this.creditFinancing = (PayPalCreditFinancing) parcel.readParcelable(PayPalCreditFinancing.class.getClassLoader());
        this.authenticateUrl = parcel.readString();
    }
}
