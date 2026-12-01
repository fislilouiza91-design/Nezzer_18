package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.AuthenticationTokenClaims;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0014\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/braintreepayments/api/PaymentMethodNonce;", "Landroid/os/Parcelable;", "", AuthenticationTokenClaims.JSON_KEY_NONCE, "", "isDefault", "<init>", "(Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "inParcel", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "dest", Constants.KEY_FLAGS, "Lkotlin/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "string", "Ljava/lang/String;", "getString", "()Ljava/lang/String;", "Z", "()Z", "Companion", "b", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PaymentMethodNonce implements Parcelable {
    private final boolean isDefault;

    @NotNull
    private final String string;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<PaymentMethodNonce> CREATOR = new a();

    public static final class a implements Parcelable.Creator<PaymentMethodNonce> {
        @Override // android.os.Parcelable.Creator
        public final PaymentMethodNonce createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.i.f(parcel, "in");
            return new PaymentMethodNonce(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PaymentMethodNonce[] newArray(int i) {
            return new PaymentMethodNonce[i];
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public PaymentMethodNonce(@NotNull String str, boolean z) {
        kotlin.jvm.internal.i.f(str, AuthenticationTokenClaims.JSON_KEY_NONCE);
        this.string = str;
        this.isDefault = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public String getString() {
        return this.string;
    }

    /* JADX INFO: renamed from: isDefault, reason: from getter */
    public boolean getIsDefault() {
        return this.isDefault;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        kotlin.jvm.internal.i.f(dest, "dest");
        dest.writeString(getString());
        dest.writeByte(getIsDefault() ? (byte) 1 : (byte) 0);
    }

    public PaymentMethodNonce(@NotNull Parcel parcel) {
        kotlin.jvm.internal.i.f(parcel, "inParcel");
        String string = parcel.readString();
        this.string = string == null ? "" : string;
        this.isDefault = parcel.readByte() > 0;
    }
}
