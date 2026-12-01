package sj;

import aa0.z0;
import android.content.Context;
import android.text.TextUtils;
import androidx.credentials.d1;
import androidx.room.j;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.AlipayCacheCardTokenRequestBody;
import com.alibaba.global.payment.sdk.pojo.AlipayCardBinQueryRequestBody;
import com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData;
import com.alibaba.global.payment.sdk.util.AesUtil;
import com.alibaba.global.payment.sdk.util.QueryCardBinType;
import com.alibaba.global.payment.sdk.util.RsaUtil;
import com.alibaba.global.payment.sdk.util.g;
import com.alibaba.global.payment.sdk.util.m;
import com.alibaba.global.payment.sdk.util.s;
import com.alibaba.global.payment.sdk.util.w;
import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$queryCardBin$1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.Regex;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f15901a = new c();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f15902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f15903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f15904c;

        public a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            this.f15902a = str;
            this.f15903b = str2;
            this.f15904c = str3;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "983411991") ? (String) iSurgeon.surgeon$dispatch("983411991", new Object[]{this}) : this.f15902a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1903841198") ? (String) iSurgeon.surgeon$dispatch("1903841198", new Object[]{this}) : this.f15903b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-108377993")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-108377993", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.f15902a, aVar.f15902a) && i.a(this.f15903b, aVar.f15903b) && i.a(this.f15904c, aVar.f15904c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1846282798") ? ((Integer) iSurgeon.surgeon$dispatch("1846282798", new Object[]{this})).intValue() : this.f15904c.hashCode() + d1.a(this.f15902a.hashCode() * 31, 31, this.f15903b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2046925718")) {
                return (String) iSurgeon.surgeon$dispatch("2046925718", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("EncryptedInfo(encryptedContent=");
            sb2.append(this.f15902a);
            sb2.append(", rsaEncryptedSymmetricKey=");
            sb2.append(this.f15903b);
            sb2.append(", originalContent=");
            return z0.b(sb2, this.f15904c, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Lambda f15905a;

        public b(p<? super Boolean, ? super String, l> pVar) {
            this.f15905a = (Lambda) pVar;
        }

        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2121464406")) {
                iSurgeon.surgeon$dispatch("2121464406", new Object[]{this, str});
            } else {
                UnifyLog.e("PaymentHelper", new String[]{"executeImpl exchangeCardToken failed : "});
                this.f15905a.invoke(Boolean.FALSE, str);
            }
        }

        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1831401209")) {
                iSurgeon.surgeon$dispatch("-1831401209", new Object[]{this, str});
                return;
            }
            i.f(str, "tempToken");
            UnifyLog.e("PaymentHelper", new String[]{"executeImpl exchangeCardToken suc : "});
            this.f15905a.invoke(Boolean.TRUE, str);
        }
    }

    /* JADX INFO: renamed from: sj.c$c, reason: collision with other inner class name */
    public static final class C0191c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Lambda f15906a;

        public C0191c(p<? super Boolean, ? super String, l> pVar) {
            this.f15906a = (Lambda) pVar;
        }

        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1253840030")) {
                iSurgeon.surgeon$dispatch("1253840030", new Object[]{this, str});
            } else {
                UnifyLog.e("PaymentHelper", new String[]{"executeImpl exchangeCardToken failed : "});
                this.f15906a.invoke(Boolean.FALSE, str);
            }
        }

        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2115999297")) {
                iSurgeon.surgeon$dispatch("-2115999297", new Object[]{this, str});
                return;
            }
            i.f(str, "tempToken");
            UnifyLog.e("PaymentHelper", new String[]{"executeImpl exchangeCardToken suc : "});
            this.f15906a.invoke(Boolean.TRUE, str);
        }
    }

    public static String a(long j10, String str, String str2, ek.f.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "58821195") ? (String) iSurgeon.surgeon$dispatch("58821195", new Object[]{Long.valueOf(j10), str, str2, dVar}) : s.a().c(j10, str, str2);
    }

    @JvmStatic
    public static final void b(@NotNull Context context, @NotNull CreditCardUserInputData creditCardUserInputData, @NotNull JSONObject jSONObject, @NotNull p<? super Boolean, ? super String, l> pVar) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "746983462")) {
            iSurgeon.surgeon$dispatch("746983462", new Object[]{context, creditCardUserInputData, jSONObject, pVar});
            return;
        }
        i.f(context, "context");
        String string = jSONObject.getString(ExchangeTokenInfoV2.REQUIRED_KEY_CLIENT_ID);
        String string2 = jSONObject.getString("tokenServerUrl");
        String string3 = jSONObject.getString(ExchangeTokenInfoV2.REQUIRED_KEY_RSA_PUBLIC_KEY);
        if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            UnifyLog.e("PaymentHelper", new String[]{"executeImpl: parseCreditCardUserInputData failed, tokenServerUrl or rsaPublicKey is null"});
            pVar.invoke(Boolean.FALSE, "executeImpl: parseCreditCardUserInputData failed, tokenServerUrl or rsaPublicKey is null");
            return;
        }
        String strB2 = null;
        try {
            String jSONString = JSON.toJSONString(creditCardUserInputData);
            i.e(jSONString, "creditInfoJsonString");
            Charset charsetForName = Charset.forName("utf-8");
            i.e(charsetForName, "forName(charsetName)");
            byte[] bytes = jSONString.getBytes(charsetForName);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            strB = com.alibaba.global.payment.sdk.util.i.b(RsaUtil.a(bytes, string3));
        } catch (Exception e10) {
            UnifyLog.e("PaymentHelper", new String[]{ah1.d.a(e10, jc.a.a("executeImpl: parseCreditCardUserInputData failed, encryptCreditCardInfo error, errMsg:", e10))});
            pVar.invoke(Boolean.FALSE, "executeImpl: parseCreditCardUserInputData failed, encryptCreditCardInfo error");
            strB = null;
        }
        if (TextUtils.isEmpty(strB)) {
            UnifyLog.e("PaymentHelper", new String[]{"executeImpl: parseCreditCardUserInputData failed, encryptCreditCardInfoStr is null"});
            pVar.invoke(Boolean.FALSE, "executeImpl: parseCreditCardUserInputData failed, encryptCreditCardInfoStr is null");
            return;
        }
        AlipayCacheCardTokenRequestBody alipayCacheCardTokenRequestBody = new AlipayCacheCardTokenRequestBody();
        AlipayCacheCardTokenRequestBody.RequestPart requestPart = new AlipayCacheCardTokenRequestBody.RequestPart();
        alipayCacheCardTokenRequestBody.request = requestPart;
        requestPart.body = strB;
        requestPart.head = new AlipayCacheCardTokenRequestBody.HeadPart();
        AlipayCacheCardTokenRequestBody.HeadPart headPart = alipayCacheCardTokenRequestBody.request.head;
        headPart.version = "3.0.1";
        headPart.clientId = string;
        headPart.function = "alipay.intl.user.asset.cacheCard";
        headPart.reqMsgId = w.a(context);
        alipayCacheCardTokenRequestBody.request.head.reqTime = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ENGLISH).format(new Date());
        alipayCacheCardTokenRequestBody.request.head.reverse = "{}";
        try {
            strB2 = m.b(alipayCacheCardTokenRequestBody);
        } catch (Exception e11) {
            UnifyLog.e("PaymentHelper", new String[]{ah1.d.a(e11, new StringBuilder("executeImpl: parseCreditCardUserInputData failed, tokenRequestBody pojo2json exception, errMsg:"))});
            e11.printStackTrace();
            pVar.invoke(Boolean.FALSE, "executeImpl: parseCreditCardUserInputData failed, tokenRequestBody pojo2json exception, errMsg:");
        }
        if (TextUtils.isEmpty(strB2)) {
            UnifyLog.e("PaymentHelper", new String[]{"executeImpl: parseCreditCardUserInputData failed, tokenRequestStr is null: "});
            pVar.invoke(Boolean.FALSE, "executeImpl: parseCreditCardUserInputData failed, tokenRequestStr is null: ");
        } else {
            UnifyLog.e("PaymentHelper", new String[]{"executeImpl mark exchangeCardToken : "});
            g.c(strB2, string2, new b(pVar));
        }
    }

    @JvmStatic
    public static final void e(@Nullable Context context, @NotNull String str, @Nullable final String str2, @Nullable String str3, @Nullable String str4, long j10, @NotNull String str5, @NotNull PaymentAddCardViewModel$queryCardBin$1 paymentAddCardViewModel$queryCardBin$1) {
        char c10;
        final String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080650217")) {
            iSurgeon.surgeon$dispatch("-2080650217", new Object[]{context, str, str2, str3, str4, Long.valueOf(j10), str5, paymentAddCardViewModel$queryCardBin$1});
            return;
        }
        QueryCardBinType queryCardBinType = QueryCardBinType.LOCAL;
        QueryCardBinType queryCardBinType2 = QueryCardBinType.parse(str);
        c cVar = f15901a;
        if (queryCardBinType == queryCardBinType2) {
            cVar.c(paymentAddCardViewModel$queryCardBin$1, "executeImpl: localQueryCardBinType, useLocal:");
            return;
        }
        UnifyLog.e("PaymentHelper", new String[]{"executeImpl: localQueryCardBinType, userRemote:"});
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            cVar.c(paymentAddCardViewModel$queryCardBin$1, "executeImpl: addCardData queryCardBinUrl or rsaPublicKey is null, useLocal:");
            return;
        }
        CreditCardUserInputData creditCardUserInputData = new CreditCardUserInputData();
        try {
            Charset charsetForName = Charset.forName("utf-8");
            c10 = 4;
            try {
                i.e(charsetForName, "forName(charsetName)");
                byte[] bytes = str5.getBytes(charsetForName);
                i.e(bytes, "this as java.lang.String).getBytes(charset)");
                creditCardUserInputData.cardNo = com.alibaba.global.payment.sdk.util.i.b(RsaUtil.a(bytes, str3));
            } catch (Exception e10) {
                e = e10;
                StringBuilder sbA = jc.a.a("executeImpl: encrypt2Base64 exception, errMsg:", e);
                sbA.append(e.getMessage());
                sbA.append(':');
                UnifyLog.e("PaymentHelper", new String[]{sbA.toString()});
            }
        } catch (Exception e11) {
            e = e11;
            c10 = 4;
        }
        if (TextUtils.isEmpty(creditCardUserInputData.cardNo)) {
            cVar.c(paymentAddCardViewModel$queryCardBin$1, "executeImpl: cardNo is empty, useLocal:");
            return;
        }
        AlipayCardBinQueryRequestBody alipayCardBinQueryRequestBody = new AlipayCardBinQueryRequestBody();
        AlipayCardBinQueryRequestBody.RequestPart requestPart = new AlipayCardBinQueryRequestBody.RequestPart();
        alipayCardBinQueryRequestBody.request = requestPart;
        requestPart.body = creditCardUserInputData;
        requestPart.head = new AlipayCardBinQueryRequestBody.HeadPart();
        AlipayCardBinQueryRequestBody.HeadPart headPart = alipayCardBinQueryRequestBody.request.head;
        headPart.version = "3.0.1";
        headPart.clientId = str4;
        headPart.function = "alipay.intl.user.card.queryCardBinInfo";
        headPart.reqMsgId = w.a(context);
        alipayCardBinQueryRequestBody.request.head.reqTime = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ENGLISH).format(new Date());
        alipayCardBinQueryRequestBody.request.head.reverse = "{}";
        try {
            strB = m.b(alipayCardBinQueryRequestBody);
        } catch (Exception e12) {
            StringBuilder sbA2 = jc.a.a("executeImpl: cardBinRequestBody pojo2json exception, errMsg:", e12);
            sbA2.append(e12.getMessage());
            sbA2.append(':');
            UnifyLog.e("PaymentHelper", new String[]{sbA2.toString()});
            strB = null;
        }
        if (TextUtils.isEmpty(strB)) {
            cVar.c(paymentAddCardViewModel$queryCardBin$1, "executeImpl: cardBinRequestStr is empty, useLocal:");
            return;
        }
        UnifyLog.e("PaymentHelper", new String[]{j.c(',', "executeImpl: queryCardBinInfoFromAlipay: queryCardBinUrl:", str2)});
        if (strB == null) {
            return;
        }
        final long j11 = 1000 * j10;
        d dVar = new d(paymentAddCardViewModel$queryCardBin$1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-318768274")) {
            if (j11 <= 0) {
                j11 = 4000;
            }
            ek.e.a().a(new ek.f.a() { // from class: sj.b
                @Override // ek.f.a
                public final Object a(ek.f.d dVar2) {
                    return c.a(j11, strB, str2, dVar2);
                }
            }, new e(dVar), true);
            return;
        }
        Long lValueOf = Long.valueOf(j11);
        Object[] objArr = new Object[5];
        objArr[0] = cVar;
        objArr[1] = lValueOf;
        objArr[2] = strB;
        objArr[3] = str2;
        objArr[c10] = dVar;
        iSurgeon2.surgeon$dispatch("-318768274", objArr);
    }

    public final void c(PaymentAddCardViewModel$queryCardBin$1 paymentAddCardViewModel$queryCardBin$1, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896902127")) {
            iSurgeon.surgeon$dispatch("1896902127", new Object[]{this, paymentAddCardViewModel$queryCardBin$1, str});
        } else {
            UnifyLog.e("PaymentHelper", new String[]{str});
            paymentAddCardViewModel$queryCardBin$1.invoke(Boolean.FALSE, (Object) null, str);
        }
    }

    public final void d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Map<String, ? extends Object> map, @NotNull p<? super Boolean, ? super String, l> pVar) {
        String jSONString;
        char c10;
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "884394160")) {
            iSurgeon.surgeon$dispatch("884394160", new Object[]{this, str, str2, str3, str4, map, pVar});
            return;
        }
        i.f(map, "cardData");
        if (str == null || str2 == null || str3 == null) {
            pVar.invoke(Boolean.FALSE, "arguments illegal");
            return;
        }
        UnifyLog.e("PaymentHelper", new String[]{">>>>>>>>>>>> handleAghExchangeToken START"});
        Map mapI = i0.i(new Pair[]{new Pair("paymentMethodDetail", i0.i(new Pair[]{new Pair("paymentMethodDetailType", "card"), new Pair("card", map)})), new Pair("customerId", str4 == null ? CodeInputView.EMPTY_TEXT : str4)});
        ISurgeon iSurgeon2 = $surgeonFlag;
        String strEncode = null;
        if (!InstrumentAPI.support(iSurgeon2, "-734638813")) {
            try {
                jSONString = JSON.toJSONString(mapI);
                i.e(jSONString, "toJSONString(inputModel)");
            } catch (Exception e10) {
                e10.printStackTrace();
                jSONString = CodeInputView.EMPTY_TEXT;
            }
            if (TextUtils.isEmpty(jSONString)) {
                aVar = null;
            } else {
                UnifyLog.e("PaymentHelper", new String[]{"buildAghEncryptedContent originalContent: ".concat(jSONString)});
                try {
                    String string = UUID.randomUUID().toString();
                    i.e(string, "randomUUID().toString()");
                    c10 = 3;
                    try {
                        String strReplace = new Regex("-").replace(string, CodeInputView.EMPTY_TEXT);
                        Charset charset = kotlin.text.d.b;
                        byte[] bytes = strReplace.getBytes(charset);
                        i.e(bytes, "this as java.lang.String).getBytes(charset)");
                        String strB = com.alibaba.global.payment.sdk.util.i.b(bytes);
                        i.e(strB, "encrypt2Base64(aesSymmet…          Base64.NO_WRAP)");
                        UnifyLog.e("PaymentHelper", new String[]{"buildAghEncryptedContent base64SymmetricKey: ".concat(strB)});
                        byte[] bytes2 = jSONString.getBytes(charset);
                        i.e(bytes2, "this as java.lang.String).getBytes(charset)");
                        byte[] bArrA = AesUtil.a(bytes2, strB, AesUtil.AES_CIPHER.ECB_PKCS5PADDING);
                        i.e(bArrA, "encryptContent(content.t…_CIPHER.ECB_PKCS5PADDING)");
                        String strB2 = com.alibaba.global.payment.sdk.util.i.b(bArrA);
                        i.e(strB2, "encrypt2Base64(\n        …entBytes, Base64.NO_WRAP)");
                        UnifyLog.e("PaymentHelper", new String[]{"buildAghEncryptedContent base64EncodedEncryptedMessageBody: ".concat(strB2)});
                        byte[] bArrB = RsaUtil.b(bytes, str3, RsaUtil.RSA_CIPHER.ECB_PKCS1PADDING);
                        i.e(bArrB, "encryptByPublishKey(aesS…_CIPHER.ECB_PKCS1PADDING)");
                        String strB3 = com.alibaba.global.payment.sdk.util.i.b(bArrB);
                        i.e(strB3, "encrypt2Base64(rsaEncryp…ymmetric, Base64.NO_WRAP)");
                        UnifyLog.e("PaymentHelper", new String[]{"buildAghEncryptedContent base64EncodedEncryptedSymmetricKey: ".concat(strB3)});
                        aVar = new a(strB2, strB3, jSONString);
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        aVar = null;
                    }
                } catch (Exception e12) {
                    e = e12;
                    c10 = 3;
                }
            }
            if (aVar != null || TextUtils.isEmpty(aVar.a()) || TextUtils.isEmpty(aVar.b())) {
                UnifyLog.e("PaymentHelper", new String[]{"handleAghExchangeToken buildCreditInfoJsonString isEmpty"});
                pVar.invoke(Boolean.FALSE, "handleAghExchangeToken buildCreditInfoJsonString isEmpty");
            }
            try {
                strEncode = URLEncoder.encode(aVar.b(), "UTF-8");
            } catch (UnsupportedEncodingException e13) {
                UnifyLog.e("PaymentHelper", new String[]{"handleAghExchangeToken URLEncoder.encode error: " + e13});
                e13.printStackTrace();
                pVar.invoke(Boolean.FALSE, "handleAghExchangeToken URLEncoder.encode error: " + e13);
            }
            String str5 = strEncode;
            if (TextUtils.isEmpty(str5)) {
                UnifyLog.e("PaymentHelper", new String[]{"handleAghExchangeToken urlEncodedRsaEncryptedSymmetricKey is empty, callback fail"});
                pVar.invoke(Boolean.FALSE, "handleAghExchangeToken urlEncodedRsaEncryptedSymmetricKey is empty, callback fail");
                return;
            }
            UnifyLog.e("PaymentHelper", new String[]{android.taobao.windvane.embed.a.c("handleAghExchangeToken urlEncodedRsaEncryptedSymmetricKey: ", str5)});
            Pair pair = new Pair("Content-Type", "application/json");
            Pair pair2 = new Pair("client-Id", str2);
            Pair pair3 = new Pair("original_host", "open-na.alipay.com");
            Pair pair4 = new Pair("Signature", "algorithm=RSA256, keyVersion=2, signature=testing_signature");
            Pair pair5 = new Pair("cache-control", "no-cache");
            Pair pair6 = new Pair("request-time", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ENGLISH).format(new Date()));
            Pair pair7 = new Pair("Encrypt", android.taobao.windvane.extra.uc.i.b("keyVersion=1,symmetricKey=", str5, ",algorithm=RSA_AES"));
            Pair[] pairArr = new Pair[7];
            pairArr[0] = pair;
            pairArr[1] = pair2;
            pairArr[2] = pair3;
            pairArr[c10] = pair4;
            pairArr[4] = pair5;
            pairArr[5] = pair6;
            pairArr[6] = pair7;
            Map mapI2 = i0.i(pairArr);
            UnifyLog.e("PaymentHelper", new String[]{"<<<<<<<<<<<<<< handleAghExchangeToken END"});
            g.b(aVar.a(), str, mapI2, new C0191c(pVar));
            return;
        }
        aVar = (a) iSurgeon2.surgeon$dispatch("-734638813", new Object[]{this, mapI, str3});
        c10 = 3;
        if (aVar != null) {
        }
        UnifyLog.e("PaymentHelper", new String[]{"handleAghExchangeToken buildCreditInfoJsonString isEmpty"});
        pVar.invoke(Boolean.FALSE, "handleAghExchangeToken buildCreditInfoJsonString isEmpty");
    }
}
