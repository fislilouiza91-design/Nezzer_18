package com.braintreepayments.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u000e\b\u0016\u0018\u0000 )2\u00020\u0001:\u0001*B\t\b\u0010¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0019R.\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u0019R:\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u001d2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u001d8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010$\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/braintreepayments/api/BraintreeError;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "inParcel", "(Landroid/os/Parcel;)V", "", BraintreeError.FIELD_KEY, "errorFor", "(Ljava/lang/String;)Lcom/braintreepayments/api/BraintreeError;", "toString", "()Ljava/lang/String;", "", "describeContents", "()I", "dest", Constants.KEY_FLAGS, "Lkotlin/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "<set-?>", "Ljava/lang/String;", "getField", "setField$BraintreeCore_release", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage$BraintreeCore_release", "", BraintreeError.FIELD_ERRORS_KEY, "Ljava/util/List;", "getFieldErrors", "()Ljava/util/List;", "setFieldErrors$BraintreeCore_release", "(Ljava/util/List;)V", "code", "I", "getCode", "setCode$BraintreeCore_release", "(I)V", "Companion", "b", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BraintreeError implements Parcelable {

    @NotNull
    private static final String CODE_KEY = "code";

    @NotNull
    private static final String FIELD_ERRORS_KEY = "fieldErrors";

    @NotNull
    private static final String FIELD_KEY = "field";

    @NotNull
    private static final String MESSAGE_KEY = "message";
    private static final int UNKNOWN_CODE = -1;
    private int code;

    @Nullable
    private String field;

    @Nullable
    private List<BraintreeError> fieldErrors;

    @Nullable
    private String message;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    public static final Parcelable.Creator<BraintreeError> CREATOR = new a();

    public static final class a implements Parcelable.Creator<BraintreeError> {
        @Override // android.os.Parcelable.Creator
        public final BraintreeError createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.i.f(parcel, "source");
            return new BraintreeError(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BraintreeError[] newArray(int i) {
            return new BraintreeError[i];
        }
    }

    /* JADX INFO: renamed from: com.braintreepayments.api.BraintreeError$b, reason: from kotlin metadata */
    public static final class Companion {
        public static void a(List list, JSONObject jSONObject, List list2) throws JSONException {
            BraintreeError braintreeError;
            String str = (String) list.get(0);
            if (list.size() == 1) {
                BraintreeError braintreeError2 = new BraintreeError();
                braintreeError2.setField$BraintreeCore_release(str);
                braintreeError2.setMessage$BraintreeCore_release(jSONObject.getString("message"));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extensions");
                if (jSONObjectOptJSONObject != null) {
                    braintreeError2.setCode$BraintreeCore_release(jSONObjectOptJSONObject.optInt("legacyCode", -1));
                }
                braintreeError2.setFieldErrors$BraintreeCore_release(new ArrayList());
                if (list2 != null) {
                    list2.add(braintreeError2);
                    return;
                }
                return;
            }
            List listSubList = list.subList(1, list.size());
            if (list2 != null) {
                Iterator it = list2.iterator();
                braintreeError = null;
                while (it.hasNext()) {
                    BraintreeError braintreeError3 = (BraintreeError) it.next();
                    if (kotlin.jvm.internal.i.a(braintreeError3.getField(), str)) {
                        braintreeError = braintreeError3;
                    }
                }
                if (braintreeError == null) {
                    braintreeError = new BraintreeError();
                    braintreeError.setField$BraintreeCore_release(str);
                    braintreeError.setFieldErrors$BraintreeCore_release(new ArrayList());
                    list2.add(braintreeError);
                }
            } else {
                braintreeError = null;
            }
            a(listSubList, jSONObject, braintreeError != null ? braintreeError.getFieldErrors() : null);
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @NotNull
        public static ArrayList b(@Nullable JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extensions");
                        if (kotlin.jvm.internal.i.a(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("errorType") : null, "user_error")) {
                            ArrayList arrayList2 = new ArrayList();
                            JSONArray jSONArray2 = jSONObjectOptJSONObject.getJSONArray("inputPath");
                            int length2 = jSONArray2.length();
                            for (int i2 = 1; i2 < length2; i2++) {
                                arrayList2.add(jSONArray2.getString(i2));
                            }
                            a(arrayList2, jSONObject, arrayList);
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
            return arrayList;
        }

        @NotNull
        public static BraintreeError c(@NotNull JSONObject jSONObject) {
            BraintreeError braintreeError = new BraintreeError();
            braintreeError.setField$BraintreeCore_release(i1.a(BraintreeError.FIELD_KEY, null, jSONObject));
            braintreeError.setMessage$BraintreeCore_release(i1.a("message", null, jSONObject));
            braintreeError.setCode$BraintreeCore_release(jSONObject.optInt("code", -1));
            Companion companion = BraintreeError.INSTANCE;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BraintreeError.FIELD_ERRORS_KEY);
            companion.getClass();
            braintreeError.setFieldErrors$BraintreeCore_release(d(jSONArrayOptJSONArray));
            return braintreeError;
        }

        @NotNull
        public static ArrayList d(@Nullable JSONArray jSONArray) {
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    kotlin.jvm.internal.i.e(jSONObject, "json.getJSONObject(i)");
                    arrayList.add(c(jSONObject));
                } catch (JSONException unused) {
                }
            }
            return arrayList;
        }
    }

    public BraintreeError() {
        this.code = -1;
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public static final List<BraintreeError> fromGraphQLJsonArray(@Nullable JSONArray jSONArray) {
        INSTANCE.getClass();
        return Companion.b(jSONArray);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public BraintreeError errorFor(@NotNull String field) {
        BraintreeError braintreeErrorErrorFor;
        kotlin.jvm.internal.i.f(field, FIELD_KEY);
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

    public int getCode() {
        return this.code;
    }

    @Nullable
    public String getField() {
        return this.field;
    }

    @Nullable
    public List<BraintreeError> getFieldErrors() {
        return this.fieldErrors;
    }

    @Nullable
    public String getMessage() {
        return this.message;
    }

    public void setCode$BraintreeCore_release(int i) {
        this.code = i;
    }

    public void setField$BraintreeCore_release(@Nullable String str) {
        this.field = str;
    }

    public void setFieldErrors$BraintreeCore_release(@Nullable List<BraintreeError> list) {
        this.fieldErrors = list;
    }

    public void setMessage$BraintreeCore_release(@Nullable String str) {
        this.message = str;
    }

    @NotNull
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder("BraintreeError for ");
        sb.append(getField());
        sb.append(": ");
        sb.append(getMessage());
        sb.append(" -> ");
        List<BraintreeError> fieldErrors = getFieldErrors();
        if (fieldErrors == null || (string = fieldErrors.toString()) == null) {
            string = "";
        }
        sb.append(string);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        kotlin.jvm.internal.i.f(dest, "dest");
        dest.writeString(getField());
        dest.writeString(getMessage());
        dest.writeTypedList(getFieldErrors());
    }

    public BraintreeError(@NotNull Parcel parcel) {
        kotlin.jvm.internal.i.f(parcel, "inParcel");
        this.code = -1;
        setField$BraintreeCore_release(parcel.readString());
        setMessage$BraintreeCore_release(parcel.readString());
        setFieldErrors$BraintreeCore_release(parcel.createTypedArrayList(CREATOR));
    }
}
