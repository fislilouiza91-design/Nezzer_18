package com.aliexpress.adc.utils;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nCookieUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CookieUtil.kt\ncom/aliexpress/adc/utils/CookieUtil\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,54:1\n151#2,6:55\n*S KotlinDebug\n*F\n+ 1 CookieUtil.kt\ncom/aliexpress/adc/utils/CookieUtil\n*L\n30#1:55,6\n*E\n"})
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final String a(@Nullable String str) {
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2956288")) {
            return (String) iSurgeon.surgeon$dispatch("-2956288", new Object[]{str, "aep_usuc_f"});
        }
        if (str.length() == 0 || (mapB = b(str)) == null) {
            return null;
        }
        return mapB.get("aep_usuc_f");
    }

    @JvmStatic
    @Nullable
    public static final Map<String, String> b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816469866")) {
            return (Map) iSurgeon.surgeon$dispatch("1816469866", new Object[]{str});
        }
        if (str != null && str.length() != 0) {
            try {
                String cookie = CookieManager.getInstance().getCookie(str);
                if (TextUtils.isEmpty(cookie)) {
                    Result.constructor-impl(kotlin.l.a);
                    return null;
                }
                kotlin.jvm.internal.i.e(cookie, "cookies");
                List listM = kotlin.text.w.M(kotlin.text.t.p(cookie, "\"", "\\\\\""), new String[]{";"}, 0, 6);
                HashMap map = new HashMap();
                int size = listM.size();
                for (int i = 0; i < size; i++) {
                    String str2 = (String) listM.get(i);
                    if (AdcConfigManager.a.e("adc_cookie_get_fix", true)) {
                        int length = str2.length();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                i2 = -1;
                                break;
                            }
                            if (str2.charAt(i2) == '=') {
                                break;
                            }
                            i2++;
                        }
                        if (i2 > 0 && i2 < str2.length() - 1) {
                            String strSubstring = str2.substring(0, i2);
                            kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            String string = kotlin.text.w.X(strSubstring).toString();
                            String strSubstring2 = str2.substring(i2 + 1);
                            kotlin.jvm.internal.i.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                            map.put(string, kotlin.text.w.X(strSubstring2).toString());
                        }
                    } else {
                        List listM2 = kotlin.text.w.M(str2, new String[]{"="}, 0, 6);
                        if (listM2.size() > 1) {
                            map.put(kotlin.text.w.X((String) listM2.get(0)).toString(), kotlin.text.w.X((String) listM2.get(1)).toString());
                        }
                    }
                }
                return map;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return null;
    }
}
