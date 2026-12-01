package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000 22\u00020\u0001:\u00013B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u0016R$\u0010 \u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\t\"\u0004\b\"\u0010\u0016R$\u0010#\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010\t\"\u0004\b%\u0010\u0016R$\u0010&\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0013\u001a\u0004\b'\u0010\t\"\u0004\b(\u0010\u0016R$\u0010)\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0013\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u0016R$\u0010,\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0013\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u0016R\u0014\u00100\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/braintreepayments/api/PostalAddress;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "toString", "()Ljava/lang/String;", "", "describeContents", "()I", "dest", Constants.KEY_FLAGS, "Lkotlin/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "recipientName", "Ljava/lang/String;", "getRecipientName", "setRecipientName", "(Ljava/lang/String;)V", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "streetAddress", "getStreetAddress", "setStreetAddress", "extendedAddress", "getExtendedAddress", "setExtendedAddress", "locality", "getLocality", "setLocality", "region", "getRegion", "setRegion", "postalCode", "getPostalCode", "setPostalCode", "sortingCode", "getSortingCode", "setSortingCode", "countryCodeAlpha2", "getCountryCodeAlpha2", "setCountryCodeAlpha2", "", "isEmpty", "()Z", "Companion", "b", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PostalAddress implements Parcelable {

    @Nullable
    private String countryCodeAlpha2;

    @Nullable
    private String extendedAddress;

    @Nullable
    private String locality;

    @Nullable
    private String phoneNumber;

    @Nullable
    private String postalCode;

    @Nullable
    private String recipientName;

    @Nullable
    private String region;

    @Nullable
    private String sortingCode;

    @Nullable
    private String streetAddress;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<PostalAddress> CREATOR = new a();

    public static final class a implements Parcelable.Creator<PostalAddress> {
        @Override // android.os.Parcelable.Creator
        public final PostalAddress createFromParcel(Parcel source) {
            kotlin.jvm.internal.i.f(source, "source");
            return new PostalAddress(source, null);
        }

        @Override // android.os.Parcelable.Creator
        public final PostalAddress[] newArray(int i12) {
            return new PostalAddress[i12];
        }
    }

    public /* synthetic */ PostalAddress(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public String getCountryCodeAlpha2() {
        return this.countryCodeAlpha2;
    }

    @Nullable
    public String getExtendedAddress() {
        return this.extendedAddress;
    }

    @Nullable
    public String getLocality() {
        return this.locality;
    }

    @Nullable
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Nullable
    public String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public String getRecipientName() {
        return this.recipientName;
    }

    @Nullable
    public String getRegion() {
        return this.region;
    }

    @Nullable
    public String getSortingCode() {
        return this.sortingCode;
    }

    @Nullable
    public String getStreetAddress() {
        return this.streetAddress;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(getCountryCodeAlpha2());
    }

    public void setCountryCodeAlpha2(@Nullable String str) {
        this.countryCodeAlpha2 = str;
    }

    public void setExtendedAddress(@Nullable String str) {
        this.extendedAddress = str;
    }

    public void setLocality(@Nullable String str) {
        this.locality = str;
    }

    public void setPhoneNumber(@Nullable String str) {
        this.phoneNumber = str;
    }

    public void setPostalCode(@Nullable String str) {
        this.postalCode = str;
    }

    public void setRecipientName(@Nullable String str) {
        this.recipientName = str;
    }

    public void setRegion(@Nullable String str) {
        this.region = str;
    }

    public void setSortingCode(@Nullable String str) {
        this.sortingCode = str;
    }

    public void setStreetAddress(@Nullable String str) {
        this.streetAddress = str;
    }

    @NotNull
    public String toString() {
        return getRecipientName() + '\n' + getStreetAddress() + '\n' + getExtendedAddress() + '\n' + getLocality() + AVFSCacheConstants.COMMA_SEP + getRegion() + '\n' + getPostalCode() + ' ' + getCountryCodeAlpha2();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        kotlin.jvm.internal.i.f(dest, "dest");
        dest.writeString(getStreetAddress());
        dest.writeString(getExtendedAddress());
        dest.writeString(getLocality());
        dest.writeString(getRegion());
        dest.writeString(getPostalCode());
        dest.writeString(getCountryCodeAlpha2());
        dest.writeString(getRecipientName());
        dest.writeString(getPhoneNumber());
        dest.writeString(getSortingCode());
    }

    public PostalAddress() {
    }

    private PostalAddress(Parcel parcel) {
        setStreetAddress(parcel.readString());
        setExtendedAddress(parcel.readString());
        setLocality(parcel.readString());
        setRegion(parcel.readString());
        setPostalCode(parcel.readString());
        setCountryCodeAlpha2(parcel.readString());
        setRecipientName(parcel.readString());
        setPhoneNumber(parcel.readString());
        setSortingCode(parcel.readString());
    }
}
