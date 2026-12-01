package com.alibaba.aliexpress.gundam.ocean.mtop;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f7809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Map<String, String> f7810d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Properties f7811a = new Properties();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7812b = "route_api.properties";

    static {
        HashMap map = new HashMap();
        f7810d = map;
        map.put("redpiont.getRedPoint/100", "mtop.aliexpress.interlocution.redpiont.get/1.0");
        f7810d.put("MobilePlateCouponService.listAvailableCouponPromotion/100", "mtop.ae.marketing.coupon.listAvailableCouponPromotion/1.0");
        f7810d.put("mtop.aliexpress.buyer.popularemailsuffixes.get/100", "mtop.aliexpress.account.register.popularEmailSuffixes.get/1.0");
        f7810d.put("deviceInfo/101", "mtop.aliexpress.member.device.trace/1.0");
        f7810d.put("address.addressinfo/100", "mtop.aliexpress.address.addressinfo.get/1.0");
        f7810d.put("mailingAddress.placeDetail/100", "mtop.aliexpress.address.placeDetail.get/1.0");
        f7810d.put("bricks.getFloorData/100", "mtop.ae.bricks.channel.get/1.0");
        f7810d.put("preload.preloadCK/100", "mtop.aliexpress.member.preloadcookie.create/1.0");
        f7810d.put("dnslookup.listAkamaiEdgeIp/100", "mtop.aliexpress.art.dns.get/1.0");
        f7810d.put("MobileShoppingCouponService.obtainShoppingCoupon/100", "mtop.aliexpress.marketing.couponService.assignShoppingCouponCode/1.0");
        f7810d.put("devAtrInfo/101", "mtop.aliexpress.member.devAtr.trace/1.0");
        f7810d.put("CouponPromotionReadRemoteService.getAvailableCouponPromotionByPromotionCode4mtop/100", "mtop.ae.marketing.coupon.getAvailableCouponByCode/1.0");
    }

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313277474")) {
            return (a) iSurgeon.surgeon$dispatch("1313277474", new Object[0]);
        }
        if (f7809c == null) {
            synchronized (a.class) {
                try {
                    if (f7809c == null) {
                        f7809c = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7809c;
    }

    public static boolean f(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934231271")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-934231271", new Object[]{str, str2})).booleanValue();
        }
        return (str == null || !str.startsWith("mtop.") || str2 == null || TextUtils.isDigitsOnly(str2)) ? false : true;
    }

    public final String a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-175683795") ? (String) iSurgeon.surgeon$dispatch("-175683795", new Object[]{this, str, str2}) : com.aliexpress.framework.base.a.a(str, "/", str2);
    }

    public final String b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606279917")) {
            return (String) iSurgeon.surgeon$dispatch("606279917", new Object[]{this, str, str2});
        }
        String strA = a(str, str2);
        Map<String, String> map = f7810d;
        return map != null ? map.get(strA) : this.f7811a.getProperty(strA);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0088 A[Catch: Exception -> 0x0084, TRY_LEAVE, TryCatch #4 {Exception -> 0x0084, blocks: (B:41:0x0080, B:45:0x0088), top: B:53:0x0080 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.io.InputStream] */
    public final void d(AEApp aEApp) throws Throwable {
        Throwable th2;
        InputStreamReader inputStreamReader;
        IOException e10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "414556091")) {
            ((Boolean) iSurgeon.surgeon$dispatch("414556091", new Object[]{this, aEApp})).getClass();
            return;
        }
        ?? r6 = this.f7812b;
        if (r6 == 0) {
            return;
        }
        ?? assets = aEApp.getAssets();
        try {
            try {
                assets = assets.open(r6);
                try {
                    inputStreamReader = new InputStreamReader((InputStream) assets, Charset.defaultCharset());
                    try {
                        this.f7811a.load(inputStreamReader);
                        try {
                            inputStreamReader.close();
                            if (assets != 0) {
                                assets.close();
                            }
                        } catch (Exception e11) {
                            l.d(CodeInputView.EMPTY_TEXT, e11, new Object[0]);
                        }
                    } catch (IOException e12) {
                        e10 = e12;
                        l.b("Network.GdmApiEngineCfgBusiness", "load web page rule error", e10, new Object[0]);
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (Exception e13) {
                                l.d(CodeInputView.EMPTY_TEXT, e13, new Object[0]);
                                return;
                            }
                        }
                        if (assets != 0) {
                            assets.close();
                        }
                    }
                } catch (IOException e14) {
                    e10 = e14;
                    inputStreamReader = null;
                } catch (Throwable th3) {
                    th2 = th3;
                    r6 = 0;
                    if (r6 != 0) {
                        try {
                            r6.close();
                            if (assets != 0) {
                                assets.close();
                            }
                        } catch (Exception e15) {
                            l.d(CodeInputView.EMPTY_TEXT, e15, new Object[0]);
                            throw th2;
                        }
                    } else if (assets != 0) {
                        assets.close();
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (IOException e16) {
            inputStreamReader = null;
            e10 = e16;
            assets = 0;
        } catch (Throwable th5) {
            r6 = 0;
            th2 = th5;
            assets = 0;
        }
    }

    public final boolean e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806039358")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-806039358", new Object[]{this, str, str2})).booleanValue();
        }
        Map<String, String> map = f7810d;
        return map == null ? this.f7811a.getProperty(a(str, str2)) != null : map.get(a(str, str2)) != null;
    }

    public final void g(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "985663814")) {
            iSurgeon.surgeon$dispatch("985663814", new Object[]{this, map});
        } else if (map != null) {
            f7810d = map;
        }
    }
}
