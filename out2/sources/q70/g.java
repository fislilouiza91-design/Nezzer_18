package q70;

import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuBuyNowCaseServiceParamUtil;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();

    @NotNull
    public String a;

    @NotNull
    public final String b;
    public final boolean c;

    @NotNull
    public final LinkedHashMap<String, String> d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1222999993")) {
                return (String) iSurgeon.surgeon$dispatch("-1222999993", new Object[]{this, str});
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sourceType", str);
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "extraJson.toJSONString()");
            return jSONString;
        }
    }

    public g() {
        this(false, "https://m.aliexpress.com/app/place_order_one_click.html");
    }

    @NotNull
    public final void a(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265261419")) {
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        if (this.c) {
            LinkedHashMap<String, String> linkedHashMap = this.d;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, str2);
            }
        }
        String str3 = this.a;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        String strB = s.b(str3, str, str2);
        i.e(strB, "addParamToUrl(confirmOrd…ommand, key, value ?: \"\")");
        this.a = strB;
    }

    @NotNull
    public final void b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256285958")) {
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        if (this.c) {
            LinkedHashMap<String, String> linkedHashMap = this.d;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, Uri.encode(str2 == null ? InitSecurityBridge.BLANK_STRING : str2));
            }
        }
        String str3 = this.a;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        String strB = s.b(str3, str, Uri.encode(str2));
        i.e(strB, "addParamToUrl(confirmOrd… Uri.encode(value ?: \"\"))");
        this.a = strB;
    }

    @NotNull
    public final String c() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070104915")) {
            return (String) iSurgeon.surgeon$dispatch("-1070104915", new Object[]{this});
        }
        if (!this.c) {
            return this.a;
        }
        String str = this.b;
        String strConcat = t.l(str, "?", false) ? str : str.concat("?");
        StringBuilder sb = new StringBuilder(strConcat);
        boolean z = true;
        for (Map.Entry<String, String> entry : this.d.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (z) {
                StringBuilder sbB = q.b(key, '=');
                if (value == null) {
                    value = InitSecurityBridge.BLANK_STRING;
                }
                sbB.append(value);
                string = sbB.toString();
            } else {
                StringBuilder sb2 = new StringBuilder("&");
                sb2.append(key);
                sb2.append('=');
                if (value == null) {
                    value = InitSecurityBridge.BLANK_STRING;
                }
                sb2.append(value);
                string = sb2.toString();
            }
            sb.append(string);
            z = false;
        }
        String string2 = sb.toString();
        i.e(string2, "sb.toString()");
        try {
            if (!TextUtils.equals(this.a, string2) && (!TextUtils.equals(string2, strConcat) || !TextUtils.equals(this.a, str))) {
                AISkuBuyNowCaseServiceParamUtil.a aVar = AISkuBuyNowCaseServiceParamUtil.a;
                ke.i.u("placeOrderUrlNewBuilder", i0.i(new Pair[]{new Pair("old", this.a), new Pair("new", string2), new Pair("diffList", JSON.toJSONString(aVar.a(aVar.b(this.a), aVar.b(string2)).getDiffListIgnoreNull()))}));
            }
            Result.constructor-impl(l.a);
            return string2;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return string2;
        }
    }

    public g(boolean z, @NotNull String str) {
        this.a = z ? str : "aliexpress://order/orderConfirm?";
        this.b = z ? str : "aliexpress://order/orderConfirm?";
        this.c = z.a.Q0();
        this.d = new LinkedHashMap<>();
    }
}
