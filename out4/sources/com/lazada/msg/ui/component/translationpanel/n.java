package com.lazada.msg.ui.component.translationpanel;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.OpenKVStore;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public final Object b;
    public Context c;

    public class a implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [com.lazada.msg.ui.component.translationpanel.n$c, java.lang.Object] */
        public final void onResult(int i, Map<String, Object> map) {
            JSONObject object;
            JSONArray jSONArray;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1131843545")) {
                iSurgeon.surgeon$dispatch("1131843545", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            po1.a aVar = new po1.a();
            String langName = null;
            aVar.a = null;
            aVar.b = null;
            aVar.c = null;
            aVar.d = null;
            n nVar = n.this;
            if (200 == i) {
                if (map != null && !map.isEmpty()) {
                    String str = (String) map.get("responseData");
                    if (!TextUtils.isEmpty(str) && (object = JSON.parseObject(str)) != null) {
                        String string = object.getString("defaultSourceLangBreviary");
                        String string2 = object.getString("defaultTargetLangBreviary");
                        JSONArray jSONArray2 = object.getJSONArray("translationLangs");
                        if (jSONArray2 != null && !jSONArray2.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            String langName2 = null;
                            int i2 = 0;
                            while (i2 < jSONArray2.size()) {
                                JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                                LanguageBean languageBean = new LanguageBean();
                                ArrayList arrayList2 = new ArrayList();
                                languageBean.setBreviary(jSONObject.getString("breviary"));
                                languageBean.setLangName(jSONObject.getString("langName"));
                                if (TextUtils.equals(string, languageBean.getBreviary())) {
                                    langName = languageBean.getLangName();
                                }
                                if (TextUtils.isEmpty(languageBean.getBreviary()) || TextUtils.isEmpty(languageBean.getLangName())) {
                                    jSONArray = jSONArray2;
                                } else {
                                    JSONArray jSONArray3 = jSONObject.getJSONArray("targetList");
                                    if (jSONArray3 != null && !jSONArray3.isEmpty()) {
                                        int i3 = 0;
                                        while (i3 < jSONArray3.size()) {
                                            LanguageBean languageBean2 = new LanguageBean();
                                            JSONArray jSONArray4 = jSONArray2;
                                            languageBean2.setBreviary(jSONArray3.getJSONObject(i3).getString("breviary"));
                                            languageBean2.setLangName(jSONArray3.getJSONObject(i3).getString("langName"));
                                            arrayList2.add(languageBean2);
                                            if (TextUtils.equals(string2, languageBean2.getBreviary())) {
                                                langName2 = languageBean2.getLangName();
                                            }
                                            i3++;
                                            jSONArray2 = jSONArray4;
                                        }
                                    }
                                    jSONArray = jSONArray2;
                                    languageBean.setTargetList(arrayList2);
                                    arrayList.add(languageBean);
                                }
                                i2++;
                                jSONArray2 = jSONArray;
                            }
                            aVar.j(arrayList);
                            aVar.f(string);
                            aVar.g(langName);
                            aVar.h(string2);
                            aVar.i(langName2);
                            String strB = nVar.b();
                            String strD = nVar.d();
                            if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strD)) {
                                aVar.f(strB);
                                aVar.g(nVar.c());
                                aVar.h(strD);
                                aVar.i(nVar.e());
                            } else if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(langName) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(langName2)) {
                                nVar.h(string, langName);
                                nVar.i(string2, langName2);
                            }
                            n.a(nVar, aVar);
                        }
                    }
                }
            } else if (Env.isDebug() && map != null && !map.isEmpty()) {
                Toast.makeText(nVar.c, (String) map.get("retCode"), 0).show();
            }
            nVar.b.onGetRemoteLanguage(aVar);
        }
    }

    public class b implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        /* JADX WARN: Type inference failed for: r6v1, types: [com.lazada.msg.ui.component.translationpanel.n$c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v4, types: [com.lazada.msg.ui.component.translationpanel.n$c, java.lang.Object] */
        public final void onResult(int i, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1143159672")) {
                iSurgeon.surgeon$dispatch("1143159672", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            n nVar = n.this;
            if (200 == i) {
                nVar.b.onSetLanguageSuccess();
            } else {
                nVar.b.onSetLanguageFail();
                Toast.makeText(nVar.c, 2131888810, 1).show();
            }
        }
    }

    public interface c {
        void onGetRemoteLanguage(po1.a aVar);

        void onSetLanguageFail();

        void onSetLanguageSuccess();
    }

    public n(String str, c cVar) {
        this.a = str;
        this.b = cVar;
    }

    public static void a(n nVar, po1.a aVar) {
        List<LanguageBean> targetList;
        nVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582785972")) {
            iSurgeon.surgeon$dispatch("1582785972", new Object[]{nVar, aVar});
            return;
        }
        List<LanguageBean> listE = aVar.e();
        if (listE != null) {
            String strB = nVar.b();
            String strD = nVar.d();
            boolean z = false;
            for (int i = 0; i < listE.size(); i++) {
                if (TextUtils.equals(strB, listE.get(i).getBreviary()) && (targetList = listE.get(i).getTargetList()) != null && !targetList.isEmpty()) {
                    for (int i2 = 0; i2 < targetList.size(); i2++) {
                        if (TextUtils.equals(strD, targetList.get(i2).getBreviary())) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (z) {
                return;
            }
            nVar.i(nVar.c.getString(2131889097), nVar.c.getString(2131889098));
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226445479")) {
            return (String) iSurgeon.surgeon$dispatch("1226445479", new Object[]{this});
        }
        return OpenKVStore.getStringKV("sp_translation_source_breviary" + this.a);
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66569184")) {
            return (String) iSurgeon.surgeon$dispatch("66569184", new Object[]{this});
        }
        return OpenKVStore.getStringKV("sp_translation_source_language" + this.a);
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830555875")) {
            return (String) iSurgeon.surgeon$dispatch("-1830555875", new Object[]{this});
        }
        return OpenKVStore.getStringKV("sp_translation_target_breviary" + this.a);
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304535126")) {
            return (String) iSurgeon.surgeon$dispatch("1304535126", new Object[]{this});
        }
        return OpenKVStore.getStringKV("sp_translation_target_language" + this.a);
    }

    public final void f() {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762258210")) {
            iSurgeon.surgeon$dispatch("762258210", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        String str = (String) androidx.appcompat.graphics.drawable.a.b("translation_language_map_api_key");
        if (TextUtils.isEmpty(str)) {
            str = "mtop.aliexpress.im.user.translation.lang.map.get";
        }
        map.put("apiName", str);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put("needEcode", bool);
        map.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, km1.a.b().d());
        jSONObject.put("sourceUserId", ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        jSONObject.put("sourceUserType", Integer.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType((String) null)));
        jSONObject.put("targetUserId", this.a);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1401812164")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1401812164", new Object[]{this})).intValue();
        } else {
            int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType((String) null);
            if (accountType == 2) {
                iIntValue = 1;
            } else if (accountType == 1) {
                iIntValue = 2;
            } else {
                iIntValue = accountType == 11 ? 12 : 11;
            }
        }
        jSONObject.put("targetUserType", Integer.valueOf(iIntValue));
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new a());
    }

    /* JADX WARN: Type inference failed for: r6v7, types: [com.lazada.msg.ui.component.translationpanel.n$c, java.lang.Object] */
    public final void g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848472867")) {
            iSurgeon.surgeon$dispatch("848472867", new Object[]{this, str, str2});
            return;
        }
        if (km1.a.b().e()) {
            this.b.onSetLanguageSuccess();
            return;
        }
        HashMap map = new HashMap();
        String str3 = (String) androidx.appcompat.graphics.drawable.a.b("translation_update_setting");
        if (TextUtils.isEmpty(str3)) {
            str3 = "mtop.im.use.app.seller.mtopImSettingService.updateTransSetting";
        }
        map.put("apiName", str3);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put("needEcode", bool);
        map.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("translateSourceLanguage", str);
        jSONObject.put("translateTargetLanguage", str2);
        jSONObject.put(com.huawei.hms.support.feature.result.CommonConstant.KEY_ACCESS_TOKEN, com.lazada.msg.ui.util.e.d());
        jSONObject.put("accessKey", com.lazada.msg.ui.util.e.e());
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new b());
    }

    public final void h(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444682610")) {
            iSurgeon.surgeon$dispatch("-444682610", new Object[]{this, str, str2});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_source_breviary" + this.a, str);
        OpenKVStore.addStringKV("sp_translation_source_language" + this.a, str2);
    }

    public final void i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75339608")) {
            iSurgeon.surgeon$dispatch("75339608", new Object[]{this, str, str2});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_target_breviary" + this.a, str);
        OpenKVStore.addStringKV("sp_translation_target_language" + this.a, str2);
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024980316")) {
            iSurgeon.surgeon$dispatch("-2024980316", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final void k(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-964317835")) {
            iSurgeon.surgeon$dispatch("-964317835", new Object[]{this, context});
        } else {
            this.c = context;
        }
    }
}
