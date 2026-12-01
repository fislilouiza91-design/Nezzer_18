package com.alibaba.global.payment.ui.utils;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.pojo.AghBodyInputModel;
import com.alibaba.global.payment.sdk.util.AesUtil;
import com.alibaba.global.payment.sdk.util.RsaUtil;
import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PaymentUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f11338a = new HashMap(5);

        public final void a(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1291120367")) {
            } else {
                this.f11338a.put(str, str2);
            }
        }

        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1470273639")) {
                return (String) iSurgeon.surgeon$dispatch("-1470273639", new Object[]{this, "=", ","});
            }
            HashMap map = this.f11338a;
            if (map.isEmpty() || TextUtils.isEmpty(",") || TextUtils.isEmpty("=")) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str : map.keySet()) {
                String str2 = (String) map.get(str);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    com.lazada.msg.ui.component.translationpanel.i.b(sb2, str, "=", str2, ",");
                }
            }
            if (sb2.length() > 0 && sb2.length() >= 1) {
                sb2.delete(sb2.length() - 1, sb2.length());
            }
            return sb2.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f11340b;
    }

    static {
        new HashMap<String, Integer>() { // from class: com.alibaba.global.payment.ui.utils.PaymentUtils.1
            {
                put("VISA", 2131233710);
                put("MAESTRO", 2131233696);
                put("MASTERCARD", 2131233695);
                put("AMEX", 2131233666);
                put("QW_EBANK", 2131233702);
                put("QW_FAST", 2131233702);
                put("ST_SMS", 2131233708);
                put("BALANCE", 2131232742);
                put("BOLETO", 2131233669);
                put("PPRO_IDEAL", 2131233688);
                put("MORE_PAY_METHOD", 2131232757);
                put("JCB", 2131233689);
                put("DINERS", 2131233673);
                put("DISCOVER", 2131233674);
                put("pmnt.paypal", 2131233700);
                put("MIR", 2131233697);
                put("HIPERCARD", 2131233687);
                put("ELO", 2131233685);
                put("TT", 2131233712);
                put("TROY", 2131233709);
                put("PPRO_PRZELEWY24", 2131233699);
                put("PAYU", 2131233701);
                put("WM_EBANK", 2131233711);
                put("MP_EBANK", 2131233698);
                put("DK_EBANK", 2131233684);
                put("KLARNA", 2131233691);
                put("MPESA", 2131233692);
                put("COD", 2131233672);
                put("DOKU_WALLET", 2131233683);
                put("VA", 2131233677);
                put("OTC", 2131233681);
                put("STONE_IPP", 2131233671);
                put("PPRO_SOFORT_DE", 2131233707);
                put("PPRO_BANCONTACT", 2131233667);
                put("EPS", 2131233686);
                put("WALLET_KAKAOPAY", 2131233690);
                put("BLIKCODE", 2131233668);
            }
        };
    }

    public static void a(AghBodyInputModel aghBodyInputModel, ExchangeTokenInfoV2 exchangeTokenInfoV2, tj.i iVar) {
        String jSONString;
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        String strEncode = null;
        if (InstrumentAPI.support(iSurgeon, "-2055094593")) {
            return;
        }
        if (aghBodyInputModel == null || exchangeTokenInfoV2 == null || !exchangeTokenInfoV2.isValidForAgh()) {
            iVar.a("agh info is null");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-707527071")) {
            bVar = (b) iSurgeon2.surgeon$dispatch("-707527071", new Object[]{aghBodyInputModel, exchangeTokenInfoV2});
        } else {
            try {
                jSONString = JSON.toJSONString(aghBodyInputModel);
            } catch (Exception e10) {
                e10.printStackTrace();
                jSONString = null;
            }
            if (TextUtils.isEmpty(jSONString)) {
                bVar = null;
            } else {
                try {
                    byte[] bytes = UUID.randomUUID().toString().replaceAll("-", CodeInputView.EMPTY_TEXT).getBytes();
                    String strB = com.alibaba.global.payment.sdk.util.i.b(AesUtil.a(jSONString.getBytes(StandardCharsets.UTF_8), com.alibaba.global.payment.sdk.util.i.b(bytes), AesUtil.AES_CIPHER.ECB_PKCS5PADDING));
                    String strB2 = com.alibaba.global.payment.sdk.util.i.b(RsaUtil.b(bytes, exchangeTokenInfoV2.aghRsaPublicKey, RsaUtil.RSA_CIPHER.ECB_PKCS1PADDING));
                    b bVar2 = new b();
                    bVar2.f11339a = strB;
                    bVar2.f11340b = strB2;
                    bVar = bVar2;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    bVar = null;
                }
            }
        }
        if (bVar == null || TextUtils.isEmpty(bVar.f11339a) || TextUtils.isEmpty(bVar.f11340b)) {
            iVar.a("encryptedContent or rsaEncryptedSymmetricKey is null");
            return;
        }
        try {
            strEncode = URLEncoder.encode(bVar.f11340b, "UTF-8");
        } catch (UnsupportedEncodingException e12) {
            e12.printStackTrace();
        }
        if (TextUtils.isEmpty(strEncode)) {
            iVar.a("urlEncodedRsaEncryptedSymmetricKey is null");
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ENGLISH);
        Date date = new Date();
        String str = exchangeTokenInfoV2.aghCacheCardUrl;
        HashMap mapB = androidx.appcompat.widget.k.b("Content-Type", "application/json");
        mapB.put("client-Id", exchangeTokenInfoV2.clientId);
        dp0.d dVar = yj.a.f17349c;
        if (dVar != null && dVar.a() != null && yj.a.f17349c.a().equals("ONLINE")) {
            mapB.put("original_host", "open-na.alipay.com");
        }
        mapB.put("Signature", "algorithm=RSA256, keyVersion=2, signature=testing_signature");
        mapB.put("cache-control", "no-cache");
        mapB.put("request-time", simpleDateFormat.format(date));
        a aVar = new a();
        aVar.a("algorithm", "RSA_AES");
        aVar.a("keyVersion", "1");
        aVar.a("symmetricKey", strEncode);
        mapB.put("Encrypt", aVar.b());
        com.alibaba.global.payment.sdk.util.g.a(bVar.f11339a, str, mapB, iVar);
    }
}
