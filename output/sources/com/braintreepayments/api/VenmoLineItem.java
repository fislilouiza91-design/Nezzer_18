package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VenmoLineItem implements Parcelable {
    public static final Parcelable.Creator<VenmoLineItem> CREATOR = new a();
    private static final String DESCRIPTION_KEY = "description";
    public static final String KIND_CREDIT = "CREDIT";
    public static final String KIND_DEBIT = "DEBIT";
    private static final String KIND_KEY = "type";
    private static final String NAME_KEY = "name";
    private static final String PRODUCT_CODE_KEY = "productCode";
    private static final String QUANTITY_KEY = "quantity";
    private static final String UNIT_AMOUNT_KEY = "unitAmount";
    private static final String UNIT_TAX_AMOUNT_KEY = "unitTaxAmount";
    private static final String URL_KEY = "url";
    private String description;
    private String kind;
    private String name;
    private String productCode;
    private Integer quantity;
    private String unitAmount;
    private String unitTaxAmount;
    private String url;

    public class a implements Parcelable.Creator<VenmoLineItem> {
        @Override // android.os.Parcelable.Creator
        public final VenmoLineItem createFromParcel(Parcel parcel) {
            return new VenmoLineItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final VenmoLineItem[] newArray(int i12) {
            return new VenmoLineItem[i12];
        }
    }

    public VenmoLineItem(@NonNull String str, @NonNull String str2, @NonNull Integer num, @NonNull String str3) {
        this.kind = str;
        this.name = str2;
        this.quantity = num;
        this.unitAmount = str3;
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
    public Integer getQuantity() {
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
    public String getUrl() {
        return this.url;
    }

    public void setDescription(@NonNull String str) {
        this.description = str;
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

    public void setQuantity(@NonNull Integer num) {
        this.quantity = num;
    }

    public void setUnitAmount(@NonNull String str) {
        this.unitAmount = str;
    }

    public void setUnitTaxAmount(@NonNull String str) {
        this.unitTaxAmount = str;
    }

    public void setUrl(@NonNull String str) {
        this.url = str;
    }

    public JSONObject toJson() {
        try {
            return new JSONObject().putOpt(DESCRIPTION_KEY, this.description).putOpt("type", this.kind).putOpt("name", this.name).putOpt(PRODUCT_CODE_KEY, this.productCode).putOpt("quantity", this.quantity).putOpt(UNIT_AMOUNT_KEY, this.unitAmount).putOpt(UNIT_TAX_AMOUNT_KEY, this.unitTaxAmount).putOpt("url", this.url);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeString(this.description);
        parcel.writeString(this.kind);
        parcel.writeString(this.name);
        parcel.writeString(this.productCode);
        parcel.writeInt(this.quantity.intValue());
        parcel.writeString(this.unitAmount);
        parcel.writeString(this.unitTaxAmount);
        parcel.writeString(this.url);
    }

    public VenmoLineItem(Parcel parcel) {
        this.description = parcel.readString();
        this.kind = parcel.readString();
        this.name = parcel.readString();
        this.productCode = parcel.readString();
        this.quantity = Integer.valueOf(parcel.readInt());
        this.unitAmount = parcel.readString();
        this.unitTaxAmount = parcel.readString();
        this.url = parcel.readString();
    }
}
