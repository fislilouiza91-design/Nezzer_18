package d0;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import c1.d;
import c1.n;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.securityjni.tools.DataContext;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import x.f;
import z.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z.a f12689a;

    @Override // z.c
    public final String a(z.a aVar) {
        this.f12689a = aVar;
        c();
        String str = "http://api." + y.a.f16947l.getValue() + ".taobao.com/rest/api3.do";
        if (str == null || str.length() <= 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String path = uri.getPath();
        if (path == null || path.length() == 0) {
            builderBuildUpon.appendPath(CodeInputView.EMPTY_TEXT);
        }
        for (Map.Entry entry : this.f12689a.f17359a.entrySet()) {
            builderBuildUpon = builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderBuildUpon.toString();
    }

    @Override // z.c
    public final String b(z.a aVar) {
        this.f12689a = aVar;
        c();
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        for (Map.Entry entry : this.f12689a.f17359a.entrySet()) {
            if (z10) {
                sb2.append("&");
            } else {
                z10 = true;
            }
            sb2.append(Uri.encode((String) entry.getKey()));
            sb2.append("=");
            sb2.append(Uri.encode((String) entry.getValue()));
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e2  */
    public final void c() {
        String sign;
        String strB;
        String securityBodyData;
        ISecurityBodyComponent securityBodyComp;
        this.f12689a.a("ttid", y.a.a().f16951a);
        y.a.a().getClass();
        String str = TextUtils.isEmpty(null) ? "111111111111111" : null;
        y.a.a().getClass();
        String str2 = TextUtils.isEmpty(null) ? "111111111111111" : null;
        this.f12689a.a("imei", str);
        this.f12689a.a("imsi", str2);
        y.a.a().getClass();
        if (!TextUtils.isEmpty(null)) {
            y.a.a().getClass();
        }
        if (this.f12689a.f17360b.size() > 0) {
            this.f12689a.a(AHEScrollableLayout.MSG_PROPERTY_data, new JSONObject(this.f12689a.f17360b).toString());
        }
        if (!this.f12689a.f17359a.containsKey("t")) {
            int i10 = f.f16838a;
            this.f12689a.a("t", String.valueOf(System.currentTimeMillis() / 1000));
        }
        this.f12689a.a("appKey", y.a.a().f16952b);
        z.a aVar = this.f12689a;
        if (aVar.f17361c) {
            Application application = y.a.f16949n;
            e0.a aVarA = e0.a.a();
            String str3 = (String) this.f12689a.f17359a.get("t");
            String str4 = (String) this.f12689a.f17359a.get("appKey");
            if (!aVarA.f12972b || str4 == null || TextUtils.isEmpty(str3)) {
                securityBodyData = null;
            } else {
                try {
                    SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(application);
                    if (securityGuardManager == null || (securityBodyComp = securityGuardManager.getSecurityBodyComp()) == null || !securityBodyComp.initSecurityBody(str4)) {
                        securityBodyData = null;
                    } else {
                        securityBodyData = securityBodyComp.getSecurityBodyData(str3, str4);
                    }
                } catch (Throwable unused) {
                }
            }
            aVar.a("wua", securityBodyData);
        }
        y.a.a().getClass();
        e0.a aVarA2 = e0.a.a();
        HashMap map = this.f12689a.f17359a;
        String str5 = (String) map.get("appKey");
        boolean z10 = aVarA2.f12972b;
        if (z10 && z10 && map != null && str5 != null) {
            HashMap map2 = new HashMap();
            if (!TextUtils.isEmpty((CharSequence) map.get(AHECanIUseDataParser.AHE_API_TYPE))) {
                map2.put("API", map.get(AHECanIUseDataParser.AHE_API_TYPE));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get(AHEScrollableLayout.MSG_PROPERTY_data))) {
                map2.put("DATA", map.get(AHEScrollableLayout.MSG_PROPERTY_data));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("ecode"))) {
                map2.put("ECODE", map.get("ecode"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("imei"))) {
                map2.put("IMEI", map.get("imei"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("imsi"))) {
                map2.put("IMSI", map.get("imsi"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("t"))) {
                map2.put("TIME", map.get("t"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("v"))) {
                map2.put("V", map.get("v"));
            }
            DataContext dataContext = new DataContext();
            dataContext.extData = str5.getBytes();
            sign = aVarA2.f12971a.getSign(map2, dataContext);
        } else {
            sign = null;
        }
        if (n.e()) {
            Objects.toString(this.f12689a.f17359a);
            n.a();
        }
        if (sign == null) {
            n.h();
            HashMap map3 = this.f12689a.f17359a;
            try {
                String str6 = (String) map3.get("appKey");
                String str7 = (String) map3.get("appSecret");
                String str8 = (String) map3.get(AHECanIUseDataParser.AHE_API_TYPE);
                String str9 = (String) map3.get("v");
                String str10 = (String) map3.get("imei");
                String str11 = (String) map3.get("imsi");
                String str12 = (String) map3.get(AHEScrollableLayout.MSG_PROPERTY_data);
                String str13 = (String) map3.get("t");
                String str14 = (String) map3.get("ecode");
                if (str9 == null || CodeInputView.EMPTY_TEXT.equals(str9)) {
                    str9 = "*";
                }
                if (str12 == null) {
                    str12 = CodeInputView.EMPTY_TEXT;
                }
                String strB2 = d.b(str6);
                StringBuilder sb2 = new StringBuilder();
                if (str14 != null) {
                    sb2.append(str14);
                    sb2.append("&");
                }
                sb2.append(str7);
                sb2.append("&");
                sb2.append(strB2);
                sb2.append("&");
                sb2.append(str8);
                sb2.append("&");
                sb2.append(str9);
                sb2.append("&");
                sb2.append(str10);
                sb2.append("&");
                sb2.append(str11);
                sb2.append("&");
                sb2.append(d.b(str12));
                sb2.append("&");
                sb2.append(str13);
                strB = d.b(sb2.toString());
            } catch (Exception e10) {
                e10.toString();
                n.g();
                strB = null;
            }
            sign = strB;
        }
        this.f12689a.a("sign", sign);
        if (!this.f12689a.f17359a.containsKey("v")) {
            this.f12689a.a("v", "*");
        }
        if (this.f12689a.f17359a.containsKey("appSecret")) {
            this.f12689a.f17359a.remove("appSecret");
        }
        if (this.f12689a.f17359a.containsKey("ecode")) {
            this.f12689a.f17359a.remove("ecode");
        }
    }
}
