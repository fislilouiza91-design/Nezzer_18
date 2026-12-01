package c3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.g;
import anet.channel.strategy.n;
import anet.channel.strategy.p;
import anet.channel.util.ALog;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.ArrayList;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements OrangeConfigListenerV1 {
    public final void onConfigUpdate(String str, boolean z10) {
        ALog.f("awcn.OrangeConfigImpl", "onConfigUpdate", null, "namespace", str);
        if ("networkSdk".equals(str)) {
            b.c(str);
            return;
        }
        try {
            if (!"amdc".equals(str)) {
                if ("amdc_domain_version_config".equals(str)) {
                    String strA = b.a(str, "domain_version", null);
                    if (TextUtils.isEmpty(strA)) {
                        return;
                    }
                    ((p) n.a()).w(strA);
                    return;
                }
                return;
            }
            try {
                String strA2 = b.a(str, "amdc_control_mode", null);
                String strA3 = b.a(str, "amdc_control_list", null);
                if (!TextUtils.isEmpty(strA2) && !TextUtils.isEmpty(strA3)) {
                    int iIntValue = Integer.valueOf(strA2).intValue();
                    JSONArray jSONArray = new JSONArray(strA3);
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        arrayList.add(jSONArray.getString(i10));
                    }
                    r3.a.i(iIntValue, arrayList);
                }
            } catch (Exception e10) {
                ALog.d("awcn.OrangeConfigImpl", "[updateAmdcConfig]", null, e10, new Object[0]);
            }
            try {
                String strA4 = b.a(str, "amdc_update_mode_enable_switch", null);
                if (!TextUtils.isEmpty(strA4)) {
                    r3.a.k(Boolean.parseBoolean(strA4));
                }
            } catch (Exception unused) {
            }
            try {
                String strA5 = b.a(str, "amdc_protocol_degraded_switch", null);
                SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
                if (TextUtils.isEmpty(strA5)) {
                    editorEdit.remove("amdc_protocol_degraded");
                } else {
                    editorEdit.putBoolean("amdc_protocol_degraded", Boolean.valueOf(strA5).booleanValue());
                }
                editorEdit.apply();
            } catch (Exception unused2) {
            }
            try {
                SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
                String strA6 = b.a(str, "amdc_request_optimize", null);
                if (TextUtils.isEmpty(strA6)) {
                    editorEdit2.remove("amdc_request_optimize");
                } else {
                    boolean zBooleanValue = Boolean.valueOf(strA6).booleanValue();
                    anet.channel.b.D1(zBooleanValue);
                    editorEdit2.putBoolean("amdc_request_optimize", zBooleanValue);
                }
                editorEdit2.apply();
            } catch (Exception unused3) {
            }
            try {
                SharedPreferences.Editor editorEdit3 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
                String strA7 = b.a(str, "amdc_request_optv2", null);
                if (TextUtils.isEmpty(strA7)) {
                    editorEdit3.remove("amdc_request_optv2");
                } else {
                    boolean zBooleanValue2 = Boolean.valueOf(strA7).booleanValue();
                    anet.channel.b.B1(zBooleanValue2);
                    editorEdit3.putBoolean("amdc_request_optv2", zBooleanValue2);
                }
                editorEdit3.apply();
            } catch (Exception unused4) {
            }
            SharedPreferences.Editor editorEdit4 = PreferenceManager.getDefaultSharedPreferences(g.d()).edit();
            String strA8 = b.a(str, "amdc_secdata_enable", null);
            if (TextUtils.isEmpty(strA8)) {
                editorEdit4.remove("amdc_secdata_enable");
            } else {
                boolean zBooleanValue3 = Boolean.valueOf(strA8).booleanValue();
                anet.channel.b.E1(zBooleanValue3);
                editorEdit4.putBoolean("amdc_secdata_enable", zBooleanValue3);
            }
            editorEdit4.apply();
        } catch (Exception unused5) {
        }
    }
}
