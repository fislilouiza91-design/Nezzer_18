package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PayPalLineItem implements Parcelable {
    public static final Parcelable.Creator<PayPalLineItem> CREATOR = new a();
    private static final String DESCRIPTION_KEY = "description";
    private static final String IMAGE_URL_KEY = "image_url";
    public static final String KIND_CREDIT = "credit";
    public static final String KIND_DEBIT = "debit";
    private static final String KIND_KEY = "kind";
    private static final String NAME_KEY = "name";
    private static final String PRODUCT_CODE_KEY = "product_code";
    private static final String QUANTITY_KEY = "quantity";
    private static final String UNIT_AMOUNT_KEY = "unit_amount";
    private static final String UNIT_TAX_AMOUNT_KEY = "unit_tax_amount";
    private static final String UPC_CODE_KEY = "upc_code";
    public static final String UPC_TYPE_2 = "UPC-2";
    public static final String UPC_TYPE_5 = "UPC-5";
    public static final String UPC_TYPE_A = "UPC-A";
    public static final String UPC_TYPE_B = "UPC-B";
    public static final String UPC_TYPE_C = "UPC-C";
    public static final String UPC_TYPE_D = "UPC-D";
    public static final String UPC_TYPE_E = "UPC-E";
    private static final String UPC_TYPE_KEY = "upc_type";
    private static final String URL_KEY = "url";
    private String description;
    private String imageUrl;
    private String kind;
    private String name;
    private String productCode;
    private String quantity;
    private String unitAmount;
    private String unitTaxAmount;
    private String upcCode;
    private String upcType;
    private String url;

    public class a implements Parcelable.Creator<PayPalLineItem> {
        @Override // android.os.Parcelable.Creator
        public final PayPalLineItem createFromParcel(Parcel parcel) {
            return new PayPalLineItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PayPalLineItem[] newArray(int i12) {
            return new PayPalLineItem[i12];
        }
    }

    public PayPalLineItem(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        this.kind = str;
        this.name = str2;
        this.quantity = str3;
        this.unitAmount = str4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public String getKind() {
        return this.kind;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @Nullable
    public String getProductCode() {
        return this.productCode;
    }

    @Nullable
    public String getQuantity() {
        return this.quantity;
    }

    @Nullable
    public String getUnitAmount() {
        return this.unitAmount;
    }

    @Nullable
    public String getUnitTaxAmount() {
        return this.unitTaxAmount;
    }

    @Nullable
    public String getUpcCode() {
        return this.upcCode;
    }

    @Nullable
    public String getUpcType() {
        return this.upcType;
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }

    public void setDescription(@NonNull String str) {
        this.description = str;
    }

    public void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    public void setKind(@NonNull String str) {
        this.kind = str;
    }

    public void setName(@NonNull String str) {
        this.name = str;
    }

    public void setProductCode(@NonNull String str) {
        this.productCode = str;
    }

    public void setQuantity(@NonNull String str) {
        this.quantity = str;
    }

    public void setUnitAmount(@NonNull String str) {
        this.unitAmount = str;
    }

    public void setUnitTaxAmount(@NonNull String str) {
        this.unitTaxAmount = str;
    }

    public void setUpcCode(@Nullable String str) {
        this.upcCode = str;
    }

    public void setUpcType(@Nullable String str) {
        this.upcType = str;
    }

    public void setUrl(@NonNull String str) {
        this.url = str;
    }

    public JSONObject toJson() {
        try {
            return new JSONObject().putOpt(DESCRIPTION_KEY, this.description).putOpt(IMAGE_URL_KEY, this.imageUrl).putOpt(KIND_KEY, this.kind).putOpt("name", this.name).putOpt(PRODUCT_CODE_KEY, this.productCode).putOpt("quantity", this.quantity).putOpt(UNIT_AMOUNT_KEY, this.unitAmount).putOpt(UNIT_TAX_AMOUNT_KEY, this.unitTaxAmount).putOpt(UPC_CODE_KEY, this.upcCode).putOpt(UPC_TYPE_KEY, this.upcType).putOpt("url", this.url);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeString(this.description);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.kind);
        parcel.writeString(this.name);
        parcel.writeString(this.productCode);
        parcel.writeString(this.quantity);
        parcel.writeString(this.unitAmount);
        parcel.writeString(this.unitTaxAmount);
        parcel.writeString(this.upcCode);
        parcel.writeString(this.upcType);
        parcel.writeString(this.url);
    }

    public PayPalLineItem(Parcel parcel) {
        this.description = parcel.readString();
        this.imageUrl = parcel.readString();
        this.kind = parcel.readString();
        this.name = parcel.readString();
        this.productCode = parcel.readString();
        this.quantity = parcel.readString();
        this.unitAmount = parcel.readString();
        this.unitTaxAmount = parcel.readString();
        this.upcCode = parcel.readString();
        this.upcType = parcel.readString();
        this.url = parcel.readString();
    }
}
