package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import androidx.credentials.d1;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.common.Constants;
import com.taobao.accs.data.Message;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\"\n\u0002\b\u000e\u0018\u0000 V2\u00020\u0001:\u0001WB\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0087\u0002\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0018\u0012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u001fB\u0011\b\u0010\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\u0005\u0010\"J\u001f\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0019H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0019H\u0016¢\u0006\u0004\b1\u0010.J\u000f\u00102\u001a\u00020\u0002H\u0007¢\u0006\u0004\b2\u00100J\u000f\u00106\u001a\u000203H\u0001¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020*2\u0006\u00107\u001a\u0002032\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b8\u00109R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010:\u001a\u0004\b;\u00100R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b<\u00100R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b=\u00100R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b>\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\bB\u0010AR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\bC\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\bD\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\bE\u00100R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010:\u001a\u0004\bF\u00100R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\bG\u00100R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010:\u001a\u0004\bH\u00100R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010:\u001a\u0004\bI\u00100R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010J8\u0006¢\u0006\f\n\u0004\b\u0016\u0010K\u001a\u0004\bL\u0010MR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010:\u001a\u0004\bN\u00100R%\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010O\u001a\u0004\bP\u0010QR%\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001b\u0010O\u001a\u0004\bR\u0010QR%\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001c\u0010O\u001a\u0004\bS\u0010QR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010:\u001a\u0004\bT\u00100R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010:\u001a\u0004\bU\u00100¨\u0006X"}, d2 = {"Lcom/facebook/AuthenticationTokenClaims;", "Landroid/os/Parcelable;", "", "encodedClaims", "expectedNonce", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", AuthenticationTokenClaims.JSON_KEY_JIT, AuthenticationTokenClaims.JSON_KEY_ISS, AuthenticationTokenClaims.JSON_KEY_AUD, AuthenticationTokenClaims.JSON_KEY_NONCE, "", AuthenticationTokenClaims.JSON_KEY_EXP, AuthenticationTokenClaims.JSON_KEY_IAT, AuthenticationTokenClaims.JSON_KEY_SUB, AuthenticationTokenClaims.JSON_KEY_NAME, CommonConstant.KEY_GIVEN_NAME, "middleName", CommonConstant.KEY_FAMILY_NAME, "email", "picture", "", "userFriends", "userBirthday", "", "", "userAgeRange", "userHometown", "userLocation", "userGender", "userLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Collection;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "dest", Constants.KEY_FLAGS, "Lkotlin/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "describeContents", "toEnCodedString", "Lorg/json/JSONObject;", "toJSONObject$facebook_core_release", "()Lorg/json/JSONObject;", "toJSONObject", "claimsJson", "isValidClaims", "(Lorg/json/JSONObject;Ljava/lang/String;)Z", "Ljava/lang/String;", "getJti", "getIss", "getAud", "getNonce", "J", "getExp", "()J", "getIat", "getSub", "getName", "getGivenName", "getMiddleName", "getFamilyName", "getEmail", "getPicture", "", "Ljava/util/Set;", "getUserFriends", "()Ljava/util/Set;", "getUserBirthday", "Ljava/util/Map;", "getUserAgeRange", "()Ljava/util/Map;", "getUserHometown", "getUserLocation", "getUserGender", "getUserLink", "Companion", "b", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AuthenticationTokenClaims implements Parcelable {

    @NotNull
    public static final String JSON_KEY_AUD = "aud";

    @NotNull
    public static final String JSON_KEY_EMAIL = "email";

    @NotNull
    public static final String JSON_KEY_EXP = "exp";

    @NotNull
    public static final String JSON_KEY_FAMILY_NAME = "family_name";

    @NotNull
    public static final String JSON_KEY_GIVEN_NAME = "given_name";

    @NotNull
    public static final String JSON_KEY_IAT = "iat";

    @NotNull
    public static final String JSON_KEY_ISS = "iss";

    @NotNull
    public static final String JSON_KEY_JIT = "jti";

    @NotNull
    public static final String JSON_KEY_MIDDLE_NAME = "middle_name";

    @NotNull
    public static final String JSON_KEY_NAME = "name";

    @NotNull
    public static final String JSON_KEY_NONCE = "nonce";

    @NotNull
    public static final String JSON_KEY_PICTURE = "picture";

    @NotNull
    public static final String JSON_KEY_SUB = "sub";

    @NotNull
    public static final String JSON_KEY_USER_AGE_RANGE = "user_age_range";

    @NotNull
    public static final String JSON_KEY_USER_BIRTHDAY = "user_birthday";

    @NotNull
    public static final String JSON_KEY_USER_FRIENDS = "user_friends";

    @NotNull
    public static final String JSON_KEY_USER_GENDER = "user_gender";

    @NotNull
    public static final String JSON_KEY_USER_HOMETOWN = "user_hometown";

    @NotNull
    public static final String JSON_KEY_USER_LINK = "user_link";

    @NotNull
    public static final String JSON_KEY_USER_LOCATION = "user_location";
    public static final long MAX_TIME_SINCE_TOKEN_ISSUED = 600000;

    @NotNull
    private final String aud;

    @Nullable
    private final String email;
    private final long exp;

    @Nullable
    private final String familyName;

    @Nullable
    private final String givenName;
    private final long iat;

    @NotNull
    private final String iss;

    @NotNull
    private final String jti;

    @Nullable
    private final String middleName;

    @Nullable
    private final String name;

    @NotNull
    private final String nonce;

    @Nullable
    private final String picture;

    @NotNull
    private final String sub;

    @Nullable
    private final Map<String, Integer> userAgeRange;

    @Nullable
    private final String userBirthday;

    @Nullable
    private final Set<String> userFriends;

    @Nullable
    private final String userGender;

    @Nullable
    private final Map<String, String> userHometown;

    @Nullable
    private final String userLink;

    @Nullable
    private final Map<String, String> userLocation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new a();

    public static final class a implements Parcelable.Creator<AuthenticationTokenClaims> {
        @Override // android.os.Parcelable.Creator
        public final AuthenticationTokenClaims createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.i.f(parcel, "source");
            return new AuthenticationTokenClaims(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final AuthenticationTokenClaims[] newArray(int i) {
            return new AuthenticationTokenClaims[i];
        }
    }

    /* JADX INFO: renamed from: com.facebook.AuthenticationTokenClaims$b, reason: from kotlin metadata */
    public static final class Companion {
        @JvmStatic
        @NotNull
        public static AuthenticationTokenClaims a(@NotNull JSONObject jSONObject) throws JSONException {
            kotlin.jvm.internal.i.f(jSONObject, "jsonObject");
            String string = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_JIT);
            String string2 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_ISS);
            String string3 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_AUD);
            String string4 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_NONCE);
            long j = jSONObject.getLong(AuthenticationTokenClaims.JSON_KEY_EXP);
            long j2 = jSONObject.getLong(AuthenticationTokenClaims.JSON_KEY_IAT);
            String string5 = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_SUB);
            String strB = b(AuthenticationTokenClaims.JSON_KEY_NAME, jSONObject);
            String strB2 = b(AuthenticationTokenClaims.JSON_KEY_GIVEN_NAME, jSONObject);
            String strB3 = b(AuthenticationTokenClaims.JSON_KEY_MIDDLE_NAME, jSONObject);
            String strB4 = b(AuthenticationTokenClaims.JSON_KEY_FAMILY_NAME, jSONObject);
            String strB5 = b("email", jSONObject);
            String strB6 = b("picture", jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AuthenticationTokenClaims.JSON_KEY_USER_FRIENDS);
            String strB7 = b(AuthenticationTokenClaims.JSON_KEY_USER_BIRTHDAY, jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_AGE_RANGE);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_HOMETOWN);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_LOCATION);
            String strB8 = b(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, jSONObject);
            String strB9 = b(AuthenticationTokenClaims.JSON_KEY_USER_LINK, jSONObject);
            kotlin.jvm.internal.i.e(string, AuthenticationTokenClaims.JSON_KEY_JIT);
            kotlin.jvm.internal.i.e(string2, AuthenticationTokenClaims.JSON_KEY_ISS);
            kotlin.jvm.internal.i.e(string3, AuthenticationTokenClaims.JSON_KEY_AUD);
            kotlin.jvm.internal.i.e(string4, AuthenticationTokenClaims.JSON_KEY_NONCE);
            kotlin.jvm.internal.i.e(string5, AuthenticationTokenClaims.JSON_KEY_SUB);
            return new AuthenticationTokenClaims(string, string2, string3, string4, j, j2, string5, strB, strB2, strB3, strB4, strB5, strB6, jSONArrayOptJSONArray == null ? null : p0.C(jSONArrayOptJSONArray), strB7, jSONObjectOptJSONObject == null ? null : p0.h(jSONObjectOptJSONObject), jSONObjectOptJSONObject2 == null ? null : p0.i(jSONObjectOptJSONObject2), jSONObjectOptJSONObject3 != null ? p0.i(jSONObjectOptJSONObject3) : null, strB8, strB9);
        }

        @Nullable
        public static String b(@NotNull String str, @NotNull JSONObject jSONObject) {
            kotlin.jvm.internal.i.f(jSONObject, "<this>");
            if (jSONObject.has(str)) {
                return jSONObject.getString(str);
            }
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5) {
        this(str, str2, str3, str4, j, j2, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048448, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    @JvmStatic
    @NotNull
    public static final AuthenticationTokenClaims createFromJSONObject$facebook_core_release(@NotNull JSONObject jSONObject) throws JSONException {
        INSTANCE.getClass();
        return Companion.a(jSONObject);
    }

    private final boolean isValidClaims(JSONObject claimsJson, String expectedNonce) {
        if (claimsJson == null) {
            return false;
        }
        String strOptString = claimsJson.optString(JSON_KEY_JIT);
        kotlin.jvm.internal.i.e(strOptString, JSON_KEY_JIT);
        if (strOptString.length() == 0) {
            return false;
        }
        try {
            String strOptString2 = claimsJson.optString(JSON_KEY_ISS);
            kotlin.jvm.internal.i.e(strOptString2, JSON_KEY_ISS);
            if (strOptString2.length() != 0 && (kotlin.jvm.internal.i.a(new URL(strOptString2).getHost(), "facebook.com") || kotlin.jvm.internal.i.a(new URL(strOptString2).getHost(), "www.facebook.com"))) {
                String strOptString3 = claimsJson.optString(JSON_KEY_AUD);
                kotlin.jvm.internal.i.e(strOptString3, JSON_KEY_AUD);
                if (strOptString3.length() == 0 || !strOptString3.equals(p.b())) {
                    return false;
                }
                long j = 1000;
                if (new Date().after(new Date(claimsJson.optLong(JSON_KEY_EXP) * j))) {
                    return false;
                }
                if (new Date().after(new Date((claimsJson.optLong(JSON_KEY_IAT) * j) + MAX_TIME_SINCE_TOKEN_ISSUED))) {
                    return false;
                }
                String strOptString4 = claimsJson.optString(JSON_KEY_SUB);
                kotlin.jvm.internal.i.e(strOptString4, JSON_KEY_SUB);
                if (strOptString4.length() == 0) {
                    return false;
                }
                String strOptString5 = claimsJson.optString(JSON_KEY_NONCE);
                kotlin.jvm.internal.i.e(strOptString5, JSON_KEY_NONCE);
                return strOptString5.length() != 0 && strOptString5.equals(expectedNonce);
            }
            return false;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) other;
        return kotlin.jvm.internal.i.a(this.jti, authenticationTokenClaims.jti) && kotlin.jvm.internal.i.a(this.iss, authenticationTokenClaims.iss) && kotlin.jvm.internal.i.a(this.aud, authenticationTokenClaims.aud) && kotlin.jvm.internal.i.a(this.nonce, authenticationTokenClaims.nonce) && this.exp == authenticationTokenClaims.exp && this.iat == authenticationTokenClaims.iat && kotlin.jvm.internal.i.a(this.sub, authenticationTokenClaims.sub) && kotlin.jvm.internal.i.a(this.name, authenticationTokenClaims.name) && kotlin.jvm.internal.i.a(this.givenName, authenticationTokenClaims.givenName) && kotlin.jvm.internal.i.a(this.middleName, authenticationTokenClaims.middleName) && kotlin.jvm.internal.i.a(this.familyName, authenticationTokenClaims.familyName) && kotlin.jvm.internal.i.a(this.email, authenticationTokenClaims.email) && kotlin.jvm.internal.i.a(this.picture, authenticationTokenClaims.picture) && kotlin.jvm.internal.i.a(this.userFriends, authenticationTokenClaims.userFriends) && kotlin.jvm.internal.i.a(this.userBirthday, authenticationTokenClaims.userBirthday) && kotlin.jvm.internal.i.a(this.userAgeRange, authenticationTokenClaims.userAgeRange) && kotlin.jvm.internal.i.a(this.userHometown, authenticationTokenClaims.userHometown) && kotlin.jvm.internal.i.a(this.userLocation, authenticationTokenClaims.userLocation) && kotlin.jvm.internal.i.a(this.userGender, authenticationTokenClaims.userGender) && kotlin.jvm.internal.i.a(this.userLink, authenticationTokenClaims.userLink);
    }

    @NotNull
    public final String getAud() {
        return this.aud;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public final long getExp() {
        return this.exp;
    }

    @Nullable
    public final String getFamilyName() {
        return this.familyName;
    }

    @Nullable
    public final String getGivenName() {
        return this.givenName;
    }

    public final long getIat() {
        return this.iat;
    }

    @NotNull
    public final String getIss() {
        return this.iss;
    }

    @NotNull
    public final String getJti() {
        return this.jti;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @Nullable
    public final String getPicture() {
        return this.picture;
    }

    @NotNull
    public final String getSub() {
        return this.sub;
    }

    @Nullable
    public final Map<String, Integer> getUserAgeRange() {
        return this.userAgeRange;
    }

    @Nullable
    public final String getUserBirthday() {
        return this.userBirthday;
    }

    @Nullable
    public final Set<String> getUserFriends() {
        return this.userFriends;
    }

    @Nullable
    public final String getUserGender() {
        return this.userGender;
    }

    @Nullable
    public final Map<String, String> getUserHometown() {
        return this.userHometown;
    }

    @Nullable
    public final String getUserLink() {
        return this.userLink;
    }

    @Nullable
    public final Map<String, String> getUserLocation() {
        return this.userLocation;
    }

    public int hashCode() {
        int iA = d1.a(d1.a(d1.a(d1.a(527, 31, this.jti), 31, this.iss), 31, this.aud), 31, this.nonce);
        long j = this.exp;
        int i = (iA + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.iat;
        int iA2 = d1.a((i + ((int) (j2 ^ (j2 >>> 32)))) * 31, 31, this.sub);
        String str = this.name;
        int iHashCode = (iA2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.givenName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.middleName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.familyName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.email;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.picture;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Set<String> set = this.userFriends;
        int iHashCode7 = (iHashCode6 + (set == null ? 0 : set.hashCode())) * 31;
        String str7 = this.userBirthday;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, Integer> map = this.userAgeRange;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.userHometown;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.userLocation;
        int iHashCode11 = (iHashCode10 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str8 = this.userGender;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.userLink;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final String toEnCodedString() {
        String string = toString();
        Charset charset = kotlin.text.d.b;
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = string.getBytes(charset);
        kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 8);
        kotlin.jvm.internal.i.e(strEncodeToString, "encodeToString(claimsJsonString.toByteArray(), Base64.URL_SAFE)");
        return strEncodeToString;
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(JSON_KEY_JIT, this.jti);
        jSONObject.put(JSON_KEY_ISS, this.iss);
        jSONObject.put(JSON_KEY_AUD, this.aud);
        jSONObject.put(JSON_KEY_NONCE, this.nonce);
        jSONObject.put(JSON_KEY_EXP, this.exp);
        jSONObject.put(JSON_KEY_IAT, this.iat);
        String str = this.sub;
        if (str != null) {
            jSONObject.put(JSON_KEY_SUB, str);
        }
        String str2 = this.name;
        if (str2 != null) {
            jSONObject.put(JSON_KEY_NAME, str2);
        }
        String str3 = this.givenName;
        if (str3 != null) {
            jSONObject.put(JSON_KEY_GIVEN_NAME, str3);
        }
        String str4 = this.middleName;
        if (str4 != null) {
            jSONObject.put(JSON_KEY_MIDDLE_NAME, str4);
        }
        String str5 = this.familyName;
        if (str5 != null) {
            jSONObject.put(JSON_KEY_FAMILY_NAME, str5);
        }
        String str6 = this.email;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.picture;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        if (this.userFriends != null) {
            jSONObject.put(JSON_KEY_USER_FRIENDS, new JSONArray((Collection) this.userFriends));
        }
        String str8 = this.userBirthday;
        if (str8 != null) {
            jSONObject.put(JSON_KEY_USER_BIRTHDAY, str8);
        }
        if (this.userAgeRange != null) {
            jSONObject.put(JSON_KEY_USER_AGE_RANGE, new JSONObject(this.userAgeRange));
        }
        if (this.userHometown != null) {
            jSONObject.put(JSON_KEY_USER_HOMETOWN, new JSONObject(this.userHometown));
        }
        if (this.userLocation != null) {
            jSONObject.put(JSON_KEY_USER_LOCATION, new JSONObject(this.userLocation));
        }
        String str9 = this.userGender;
        if (str9 != null) {
            jSONObject.put(JSON_KEY_USER_GENDER, str9);
        }
        String str10 = this.userLink;
        if (str10 != null) {
            jSONObject.put(JSON_KEY_USER_LINK, str10);
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        String string = toJSONObject$facebook_core_release().toString();
        kotlin.jvm.internal.i.e(string, "claimsJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        kotlin.jvm.internal.i.f(dest, "dest");
        dest.writeString(this.jti);
        dest.writeString(this.iss);
        dest.writeString(this.aud);
        dest.writeString(this.nonce);
        dest.writeLong(this.exp);
        dest.writeLong(this.iat);
        dest.writeString(this.sub);
        dest.writeString(this.name);
        dest.writeString(this.givenName);
        dest.writeString(this.middleName);
        dest.writeString(this.familyName);
        dest.writeString(this.email);
        dest.writeString(this.picture);
        if (this.userFriends == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(this.userFriends));
        }
        dest.writeString(this.userBirthday);
        dest.writeMap(this.userAgeRange);
        dest.writeMap(this.userHometown);
        dest.writeMap(this.userLocation);
        dest.writeString(this.userGender);
        dest.writeString(this.userLink);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6) {
        this(str, str2, str3, str4, j, j2, str5, str6, null, null, null, null, null, null, null, null, null, null, null, null, 1048320, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, null, null, null, null, null, null, null, null, null, null, null, 1048064, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, null, null, null, null, null, null, null, null, null, null, 1047552, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, null, null, null, null, null, null, null, null, null, 1046528, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, null, null, null, null, null, null, null, null, 1044480, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, str11, null, null, null, null, null, null, null, 1040384, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, str11, collection, null, null, null, null, null, null, 1032192, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection, @Nullable String str12) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, str11, collection, str12, null, null, null, null, null, 1015808, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection, @Nullable String str12, @Nullable Map<String, Integer> map) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, str11, collection, str12, map, null, null, null, null, 983040, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection, @Nullable String str12, @Nullable Map<String, Integer> map, @Nullable Map<String, String> map2) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, str11, collection, str12, map, map2, null, null, null, 917504, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection, @Nullable String str12, @Nullable Map<String, Integer> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, str11, collection, str12, map, map2, map3, null, null, 786432, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection, @Nullable String str12, @Nullable Map<String, Integer> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable String str13) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, str11, collection, str12, map, map2, map3, str13, null, 524288, null);
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
    }

    @JvmOverloads
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2) throws JSONException {
        Set<String> setUnmodifiableSet;
        kotlin.jvm.internal.i.f(str, "encodedClaims");
        kotlin.jvm.internal.i.f(str2, "expectedNonce");
        q0.c(str, "encodedClaims");
        byte[] bArrDecode = Base64.decode(str, 8);
        kotlin.jvm.internal.i.e(bArrDecode, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(bArrDecode, kotlin.text.d.b));
        if (isValidClaims(jSONObject, str2)) {
            String string = jSONObject.getString(JSON_KEY_JIT);
            kotlin.jvm.internal.i.e(string, "jsonObj.getString(JSON_KEY_JIT)");
            this.jti = string;
            String string2 = jSONObject.getString(JSON_KEY_ISS);
            kotlin.jvm.internal.i.e(string2, "jsonObj.getString(JSON_KEY_ISS)");
            this.iss = string2;
            String string3 = jSONObject.getString(JSON_KEY_AUD);
            kotlin.jvm.internal.i.e(string3, "jsonObj.getString(JSON_KEY_AUD)");
            this.aud = string3;
            String string4 = jSONObject.getString(JSON_KEY_NONCE);
            kotlin.jvm.internal.i.e(string4, "jsonObj.getString(JSON_KEY_NONCE)");
            this.nonce = string4;
            this.exp = jSONObject.getLong(JSON_KEY_EXP);
            this.iat = jSONObject.getLong(JSON_KEY_IAT);
            String string5 = jSONObject.getString(JSON_KEY_SUB);
            kotlin.jvm.internal.i.e(string5, "jsonObj.getString(JSON_KEY_SUB)");
            this.sub = string5;
            INSTANCE.getClass();
            this.name = Companion.b(JSON_KEY_NAME, jSONObject);
            this.givenName = Companion.b(JSON_KEY_GIVEN_NAME, jSONObject);
            this.middleName = Companion.b(JSON_KEY_MIDDLE_NAME, jSONObject);
            this.familyName = Companion.b(JSON_KEY_FAMILY_NAME, jSONObject);
            this.email = Companion.b("email", jSONObject);
            this.picture = Companion.b("picture", jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(JSON_KEY_USER_FRIENDS);
            if (jSONArrayOptJSONArray == null) {
                setUnmodifiableSet = null;
            } else {
                p0 p0Var = p0.a;
                HashSet hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        String string6 = jSONArrayOptJSONArray.getString(i);
                        kotlin.jvm.internal.i.e(string6, "jsonArray.getString(i)");
                        hashSet.add(string6);
                        if (i2 >= length) {
                            break;
                        } else {
                            i = i2;
                        }
                    }
                }
                setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            }
            this.userFriends = setUnmodifiableSet;
            INSTANCE.getClass();
            this.userBirthday = Companion.b(JSON_KEY_USER_BIRTHDAY, jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(JSON_KEY_USER_AGE_RANGE);
            this.userAgeRange = jSONObjectOptJSONObject == null ? null : Collections.unmodifiableMap(p0.h(jSONObjectOptJSONObject));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(JSON_KEY_USER_HOMETOWN);
            this.userHometown = jSONObjectOptJSONObject2 == null ? null : Collections.unmodifiableMap(p0.i(jSONObjectOptJSONObject2));
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(JSON_KEY_USER_LOCATION);
            this.userLocation = jSONObjectOptJSONObject3 != null ? Collections.unmodifiableMap(p0.i(jSONObjectOptJSONObject3)) : null;
            this.userGender = Companion.b(JSON_KEY_USER_GENDER, jSONObject);
            this.userLink = Companion.b(JSON_KEY_USER_LINK, jSONObject);
            return;
        }
        throw new IllegalArgumentException("Invalid claims");
    }

    public /* synthetic */ AuthenticationTokenClaims(String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Collection collection, String str12, Map map, Map map2, Map map3, String str13, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j, j2, str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & Message.FLAG_RET) != 0 ? null : str10, (i & Message.FLAG_ERR) != 0 ? null : str11, (i & Message.FLAG_REQ_BIT2) != 0 ? null : collection, (i & Message.FLAG_REQ_BIT1) != 0 ? null : str12, (32768 & i) != 0 ? null : map, (65536 & i) != 0 ? null : map2, (131072 & i) != 0 ? null : map3, (262144 & i) != 0 ? null : str13, (i & 524288) != 0 ? null : str14);
    }

    @JvmOverloads
    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection, @Nullable String str12, @Nullable Map<String, Integer> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable String str13, @Nullable String str14) {
        kotlin.jvm.internal.i.f(str, JSON_KEY_JIT);
        kotlin.jvm.internal.i.f(str2, JSON_KEY_ISS);
        kotlin.jvm.internal.i.f(str3, JSON_KEY_AUD);
        kotlin.jvm.internal.i.f(str4, JSON_KEY_NONCE);
        kotlin.jvm.internal.i.f(str5, JSON_KEY_SUB);
        q0.c(str, JSON_KEY_JIT);
        q0.c(str2, JSON_KEY_ISS);
        q0.c(str3, JSON_KEY_AUD);
        q0.c(str4, JSON_KEY_NONCE);
        q0.c(str5, JSON_KEY_SUB);
        this.jti = str;
        this.iss = str2;
        this.aud = str3;
        this.nonce = str4;
        this.exp = j;
        this.iat = j2;
        this.sub = str5;
        this.name = str6;
        this.givenName = str7;
        this.middleName = str8;
        this.familyName = str9;
        this.email = str10;
        this.picture = str11;
        this.userFriends = collection != null ? Collections.unmodifiableSet(new HashSet(collection)) : null;
        this.userBirthday = str12;
        this.userAgeRange = map != null ? Collections.unmodifiableMap(new HashMap(map)) : null;
        this.userHometown = map2 != null ? Collections.unmodifiableMap(new HashMap(map2)) : null;
        this.userLocation = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
        this.userGender = str13;
        this.userLink = str14;
    }

    public AuthenticationTokenClaims(@NotNull Parcel parcel) {
        kotlin.jvm.internal.i.f(parcel, "parcel");
        String string = parcel.readString();
        q0.f(string, JSON_KEY_JIT);
        this.jti = string;
        String string2 = parcel.readString();
        q0.f(string2, JSON_KEY_ISS);
        this.iss = string2;
        String string3 = parcel.readString();
        q0.f(string3, JSON_KEY_AUD);
        this.aud = string3;
        String string4 = parcel.readString();
        q0.f(string4, JSON_KEY_NONCE);
        this.nonce = string4;
        this.exp = parcel.readLong();
        this.iat = parcel.readLong();
        String string5 = parcel.readString();
        q0.f(string5, JSON_KEY_SUB);
        this.sub = string5;
        this.name = parcel.readString();
        this.givenName = parcel.readString();
        this.middleName = parcel.readString();
        this.familyName = parcel.readString();
        this.email = parcel.readString();
        this.picture = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.userFriends = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.userBirthday = parcel.readString();
        HashMap hashMap = parcel.readHashMap(kotlin.jvm.internal.h.class.getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.userAgeRange = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        HashMap hashMap2 = parcel.readHashMap(kotlin.jvm.internal.o.class.getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.userHometown = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(kotlin.jvm.internal.o.class.getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.userLocation = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.userGender = parcel.readString();
        this.userLink = parcel.readString();
    }
}
