package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\r\b\u0016\u0018\u0000 02\u00060\u0001j\u0002`\u00022\u00020\u0003:\u00011B\t\b\u0012¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nB\u0011\b\u0014\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R:\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010%2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010%8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010-\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0016R\u0016\u0010/\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0016¨\u00062"}, d2 = {"Lcom/braintreepayments/api/ErrorWithResponse;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Landroid/os/Parcelable;", "<init>", "()V", "", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "jsonString", "(ILjava/lang/String;)V", "Landroid/os/Parcel;", "inParcel", "(Landroid/os/Parcel;)V", "Lkotlin/l;", "parseJson", "(Ljava/lang/String;)V", "field", "Lcom/braintreepayments/api/BraintreeError;", "errorFor", "(Ljava/lang/String;)Lcom/braintreepayments/api/BraintreeError;", "toString", "()Ljava/lang/String;", "describeContents", "()I", "dest", Constants.KEY_FLAGS, "writeToParcel", "(Landroid/os/Parcel;I)V", "<set-?>", "I", "getStatusCode", "setStatusCode$BraintreeCore_release", "(I)V", "_message", "Ljava/lang/String;", "_originalResponse", "", ErrorWithResponse.FIELD_ERRORS_KEY, "Ljava/util/List;", "getFieldErrors", "()Ljava/util/List;", "setFieldErrors$BraintreeCore_release", "(Ljava/util/List;)V", "getMessage", "message", "getErrorResponse", "errorResponse", "Companion", "b", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class ErrorWithResponse extends Exception implements Parcelable {

    @NotNull
    private static final String ERROR_KEY = "error";

    @NotNull
    private static final String FIELD_ERRORS_KEY = "fieldErrors";
    private static final int GRAPHQL_ERROR_CODE = 422;

    @NotNull
    private static final String MESSAGE_KEY = "message";

    @Nullable
    private String _message;

    @Nullable
    private String _originalResponse;

    @Nullable
    private List<? extends BraintreeError> fieldErrors;
    private int statusCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ErrorWithResponse> CREATOR = new a();

    public static final class a implements Parcelable.Creator<ErrorWithResponse> {
        @Override // android.os.Parcelable.Creator
        public final ErrorWithResponse createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.i.f(parcel, "source");
            return new ErrorWithResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ErrorWithResponse[] newArray(int i) {
            return new ErrorWithResponse[i];
        }
    }

    /* JADX INFO: renamed from: com.braintreepayments.api.ErrorWithResponse$b, reason: from kotlin metadata */
    public static final class Companion {
    }

    public /* synthetic */ ErrorWithResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public static final ErrorWithResponse fromJson(@Nullable String str) throws JSONException {
        INSTANCE.getClass();
        ErrorWithResponse errorWithResponse = new ErrorWithResponse((DefaultConstructorMarker) null);
        errorWithResponse._originalResponse = str;
        errorWithResponse.parseJson(str);
        return errorWithResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseJson(String jsonString) throws JSONException {
        if (jsonString != null) {
            JSONObject jSONObject = new JSONObject(jsonString);
            this._message = jSONObject.getJSONObject("error").getString("message");
            BraintreeError.Companion companion = BraintreeError.INSTANCE;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FIELD_ERRORS_KEY);
            companion.getClass();
            setFieldErrors$BraintreeCore_release(BraintreeError.Companion.d(jSONArrayOptJSONArray));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final BraintreeError errorFor(@NotNull String field) {
        BraintreeError braintreeErrorErrorFor;
        kotlin.jvm.internal.i.f(field, "field");
        if (getFieldErrors() == null) {
            return null;
        }
        List<BraintreeError> fieldErrors = getFieldErrors();
        kotlin.jvm.internal.i.c(fieldErrors);
        for (BraintreeError braintreeError : fieldErrors) {
            if (kotlin.jvm.internal.i.a(braintreeError.getField(), field)) {
                return braintreeError;
            }
            if (braintreeError.getFieldErrors() != null && (braintreeErrorErrorFor = braintreeError.errorFor(field)) != null) {
                return braintreeErrorErrorFor;
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getErrorResponse, reason: from getter */
    public String get_originalResponse() {
        return this._originalResponse;
    }

    @Nullable
    public List<BraintreeError> getFieldErrors() {
        return this.fieldErrors;
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        return this._message;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setFieldErrors$BraintreeCore_release(@Nullable List<? extends BraintreeError> list) {
        this.fieldErrors = list;
    }

    public void setStatusCode$BraintreeCore_release(int i) {
        this.statusCode = i;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return kotlin.text.p.b("\n            ErrorWithResponse (" + getStatusCode() + "): " + getMessage() + "\n            " + getFieldErrors() + "\n        ");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        kotlin.jvm.internal.i.f(dest, "dest");
        dest.writeInt(getStatusCode());
        dest.writeString(getMessage());
        dest.writeString(this._originalResponse);
        dest.writeTypedList(getFieldErrors());
    }

    private ErrorWithResponse() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ErrorWithResponse(int i, @Nullable String str) {
        setStatusCode$BraintreeCore_release(i);
        this._originalResponse = str;
        try {
            parseJson(str);
        } catch (JSONException unused) {
            this._message = "Parsing error response failed";
            setFieldErrors$BraintreeCore_release(new ArrayList());
        }
    }

    public ErrorWithResponse(@NotNull Parcel parcel) {
        kotlin.jvm.internal.i.f(parcel, "inParcel");
        setStatusCode$BraintreeCore_release(parcel.readInt());
        this._message = parcel.readString();
        this._originalResponse = parcel.readString();
        setFieldErrors$BraintreeCore_release(parcel.createTypedArrayList(BraintreeError.CREATOR));
    }
}
