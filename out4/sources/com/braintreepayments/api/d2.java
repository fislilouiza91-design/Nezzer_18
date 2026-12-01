package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import com.facebook.AuthenticationTokenClaims;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d2 {
    @JvmStatic
    @NotNull
    public static final PostalAddress a(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return new PostalAddress();
        }
        String strA = i1.a("street1", null, jSONObject);
        String strA2 = i1.a("street2", null, jSONObject);
        String strA3 = i1.a("country", null, jSONObject);
        if (strA == null) {
            strA = i1.a("line1", null, jSONObject);
        }
        if (strA2 == null) {
            strA2 = i1.a("line2", null, jSONObject);
        }
        if (strA3 == null) {
            strA3 = i1.a(CommonConstant.KEY_COUNTRY_CODE, null, jSONObject);
        }
        if (strA == null) {
            strA = i1.a("addressLine1", null, jSONObject);
        }
        if (strA2 == null) {
            strA2 = i1.a("addressLine2", null, jSONObject);
        }
        if (strA == null && i1.a(AuthenticationTokenClaims.JSON_KEY_NAME, null, jSONObject) != null) {
            PostalAddress postalAddress = new PostalAddress();
            postalAddress.setRecipientName(i1.a(AuthenticationTokenClaims.JSON_KEY_NAME, "", jSONObject));
            postalAddress.setPhoneNumber(i1.a("phoneNumber", "", jSONObject));
            postalAddress.setStreetAddress(i1.a("address1", "", jSONObject));
            postalAddress.setExtendedAddress(kotlin.text.w.X(i1.a("address2", "", jSONObject) + '\n' + i1.a("address3", "", jSONObject) + '\n' + i1.a("address4", "", jSONObject) + '\n' + i1.a("address5", "", jSONObject)).toString());
            postalAddress.setLocality(i1.a("locality", "", jSONObject));
            postalAddress.setRegion(i1.a("administrativeArea", "", jSONObject));
            postalAddress.setCountryCodeAlpha2(i1.a(CommonConstant.KEY_COUNTRY_CODE, "", jSONObject));
            postalAddress.setPostalCode(i1.a("postalCode", "", jSONObject));
            postalAddress.setSortingCode(i1.a("sortingCode", "", jSONObject));
            return postalAddress;
        }
        PostalAddress postalAddress2 = new PostalAddress();
        postalAddress2.setRecipientName(i1.a("recipientName", null, jSONObject));
        postalAddress2.setStreetAddress(strA);
        postalAddress2.setExtendedAddress(strA2);
        postalAddress2.setLocality(i1.a("city", null, jSONObject));
        postalAddress2.setRegion(i1.a(com.huawei.hms.support.api.entity.common.CommonConstant.ReqAccessTokenParam.STATE_LABEL, null, jSONObject));
        postalAddress2.setPostalCode(i1.a("postalCode", null, jSONObject));
        postalAddress2.setCountryCodeAlpha2(strA3);
        String recipientName = postalAddress2.getRecipientName();
        if (recipientName == null) {
            recipientName = i1.a("fullName", null, jSONObject);
        }
        postalAddress2.setRecipientName(recipientName);
        String locality = postalAddress2.getLocality();
        if (locality == null) {
            locality = i1.a("adminArea2", null, jSONObject);
        }
        postalAddress2.setLocality(locality);
        String region = postalAddress2.getRegion();
        if (region == null) {
            region = i1.a("adminArea1", null, jSONObject);
        }
        postalAddress2.setRegion(region);
        return postalAddress2;
    }
}
