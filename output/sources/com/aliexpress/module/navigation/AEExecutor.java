package com.aliexpress.module.navigation;

import android.app.Activity;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.ability.result.ExecuteError;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.JsonHashMap;
import com.aliexpress.module.windvane.plugin.AEPop;
import com.aliexpress.service.nav.Nav;
import com.taobao.message.kit.monitor.utim.IMUTConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class AEExecutor extends kg0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f32895a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f32896b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f32897c = new HashMap();

    public static class NavExecutor extends com.aliexpress.module.navigation.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1220142949") ? (String) iSurgeon.surgeon$dispatch("1220142949", new Object[]{this}) : "";
        }

        @Override // com.aliexpress.module.navigation.a
        public final void run(android.taobao.windvane.webview.h hVar, Activity activity, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-888143317")) {
                iSurgeon.surgeon$dispatch("-888143317", new Object[]{this, hVar, activity, str});
            } else {
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                Nav.d(activity).C(AEExecutor.g(com.aliexpress.common.util.j.c(str))).z(a());
            }
        }
    }

    public static class a implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.taobao.windvane.webview.h f32898a;

        public static String a(JsonHashMap jsonHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "915430741")) {
                return (String) iSurgeon.surgeon$dispatch("915430741", new Object[]{"EVENT_LOGIN", jsonHashMap});
            }
            try {
                int i12 = ie.a.f55925a;
                return "javascript:window['Hawe'].nativeTrigger(\"EVENT_LOGIN\"," + JSON.toJSONString(jsonHashMap) + ")";
            } catch (Exception e12) {
                eu0.i.a("toNatvieTriggerString_result_url", e12);
                com.aliexpress.service.utils.l.d("Route.AEExecutor", e12, new Object[0]);
                return null;
            }
        }

        @Override // bg0.c
        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1683575837")) {
                iSurgeon.surgeon$dispatch("1683575837", new Object[]{this});
                return;
            }
            com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback onLoginCancel", new Object[0]);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "266357492")) {
                iSurgeon2.surgeon$dispatch("266357492", new Object[]{this});
            }
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0105 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x0107 A[Catch: Exception -> 0x007c, TRY_ENTER, TryCatch #1 {Exception -> 0x007c, blocks: (B:10:0x0039, B:13:0x005e, B:14:0x0068, B:15:0x006a, B:16:0x0072, B:34:0x00b6, B:38:0x0107, B:40:0x0115, B:39:0x010d, B:32:0x0092), top: B:46:0x0039 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x010d A[Catch: Exception -> 0x007c, TryCatch #1 {Exception -> 0x007c, blocks: (B:10:0x0039, B:13:0x005e, B:14:0x0068, B:15:0x006a, B:16:0x0072, B:34:0x00b6, B:38:0x0107, B:40:0x0115, B:39:0x010d, B:32:0x0092), top: B:46:0x0039 }] */
        /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // bg0.c
        public final void onLoginSuccess() {
            String str;
            String str2;
            String str3;
            String strG;
            String str4;
            String strA;
            android.taobao.windvane.webview.h hVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1969704080")) {
                iSurgeon.surgeon$dispatch("-1969704080", new Object[]{this});
                return;
            }
            com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback onLoginSuccess", new Object[0]);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1341167481")) {
                iSurgeon2.surgeon$dispatch("1341167481", new Object[]{this});
                return;
            }
            try {
                com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback notify javascript native login success", new Object[0]);
                boolean zK = j61.a.b().k();
                JsonHashMap jsonHashMap = new JsonHashMap();
                JsonHashMap jsonHashMap2 = new JsonHashMap();
                JsonHashMap jsonHashMap3 = new JsonHashMap();
                String str5 = IMUTConstant.PROGRESS_STEP200;
                String str6 = "success";
                String str7 = "";
                if (zK) {
                    try {
                        LoginInfo loginInfoC = j61.a.b().c();
                        str2 = loginInfoC.firstName;
                        try {
                            str3 = loginInfoC.lastName;
                            try {
                                strG = tg0.e.q().g();
                                try {
                                    str = loginInfoC.adminSeq;
                                    str4 = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
                                    str7 = str2;
                                } catch (SkyNeedLoginException e12) {
                                    e = e12;
                                    str = "";
                                    eu0.i.a("WebViewLoginCallback_notifyH5LoginSuccess_NeedLogin", e);
                                    com.aliexpress.service.utils.l.c("Route.AEExecutor", e.toString(), new Object[0]);
                                    str5 = ExecuteError.abilityInternalError;
                                    str4 = "";
                                    str7 = str2;
                                    str6 = "error";
                                }
                            } catch (SkyNeedLoginException e13) {
                                e = e13;
                                str = "";
                                strG = str;
                            }
                        } catch (SkyNeedLoginException e14) {
                            e = e14;
                            str = "";
                            str3 = str;
                            strG = str3;
                            eu0.i.a("WebViewLoginCallback_notifyH5LoginSuccess_NeedLogin", e);
                            com.aliexpress.service.utils.l.c("Route.AEExecutor", e.toString(), new Object[0]);
                            str5 = ExecuteError.abilityInternalError;
                            str4 = "";
                            str7 = str2;
                            str6 = "error";
                            jsonHashMap2.put("code", str5);
                            jsonHashMap2.put("apiName", str6);
                            jsonHashMap3.put("firstName", str7);
                            jsonHashMap3.put("lastName", str3);
                            jsonHashMap3.put("country", strG);
                            jsonHashMap3.put(AEPop.POP_MEMBERSEQ, str);
                            jsonHashMap3.put("isLoggedIn", str4);
                            jsonHashMap.put("head", jsonHashMap2);
                            jsonHashMap.put("body", jsonHashMap3);
                            strA = a(jsonHashMap);
                            com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback javascript callback url: " + strA, new Object[0]);
                            hVar = this.f32898a;
                            if (hVar != null) {
                                if (zK) {
                                    com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback notify javascript native login success", new Object[0]);
                                } else {
                                    com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback notify javascript native login cancel", new Object[0]);
                                }
                                hVar.loadUrl(strA);
                            }
                        }
                    } catch (SkyNeedLoginException e15) {
                        e = e15;
                        str = "";
                        str2 = str;
                        str3 = str2;
                    }
                } else {
                    str4 = "false";
                    str = "";
                    str3 = str;
                    strG = str3;
                }
                jsonHashMap2.put("code", str5);
                jsonHashMap2.put("apiName", str6);
                jsonHashMap3.put("firstName", str7);
                jsonHashMap3.put("lastName", str3);
                jsonHashMap3.put("country", strG);
                jsonHashMap3.put(AEPop.POP_MEMBERSEQ, str);
                jsonHashMap3.put("isLoggedIn", str4);
                jsonHashMap.put("head", jsonHashMap2);
                jsonHashMap.put("body", jsonHashMap3);
                strA = a(jsonHashMap);
                com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback javascript callback url: " + strA, new Object[0]);
                hVar = this.f32898a;
                if (hVar != null) {
                    if (zK) {
                        com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback notify javascript native login success", new Object[0]);
                    } else {
                        com.aliexpress.service.utils.l.e("Route.AEExecutor", "WebViewLoginCallback notify javascript native login cancel", new Object[0]);
                    }
                    hVar.loadUrl(strA);
                }
            } catch (Exception e16) {
                com.aliexpress.service.utils.l.d("Route.AEExecutor", e16, new Object[0]);
            }
        }
    }

    @Deprecated
    public static void d(android.taobao.windvane.webview.h hVar, Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608764975")) {
            iSurgeon.surgeon$dispatch("1608764975", new Object[]{hVar, activity, str});
            return;
        }
        com.aliexpress.service.utils.l.a("Router.AEExecutor", str, new Object[0]);
        try {
            String strF = f(str);
            com.aliexpress.module.navigation.a aVarE = (com.aliexpress.module.navigation.a) f32895a.get(strF);
            if (aVarE == null) {
                aVarE = e(strF);
            }
            if (aVarE != null) {
                aVarE.run(hVar, activity, str);
                return;
            }
            if (str == null || strF == null || !FeatureLoadingActivity.intercept(activity, strF, str)) {
                try {
                    HashMap map = new HashMap();
                    if (TextUtils.isEmpty(str)) {
                        map.put("url", "emptyUrl");
                    } else {
                        map.put("url", str);
                    }
                    aj1.j.e("DISPATCHER_URL_FAILED", map);
                } catch (Exception e12) {
                    com.aliexpress.service.utils.l.d("", e12, new Object[0]);
                    eu0.i.a("AEExecutor_execute", e12);
                }
            }
        } catch (Exception e13) {
            eu0.i.a("AEExecutor_execute", e13);
            com.aliexpress.service.utils.l.d("Route.AEExecutor", e13, new Object[0]);
        }
    }

    public static com.aliexpress.module.navigation.a e(String str) {
        com.aliexpress.module.navigation.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778692318")) {
            return (com.aliexpress.module.navigation.a) iSurgeon.surgeon$dispatch("1778692318", new Object[]{str});
        }
        synchronized (com.aliexpress.module.navigation.a.class) {
            try {
                try {
                    aVar = (com.aliexpress.module.navigation.a) Class.forName((String) f32896b.get(str)).newInstance();
                    f32895a.put(str, aVar);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    HashMap map = new HashMap();
                    map.put("prefix", str);
                    map.put("errorMsg", th2.getMessage());
                    ke.i.u("GetAEDispatcherFromClazzMap_error", map);
                    return null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return aVar;
    }

    public static String f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234717146")) {
            return (String) iSurgeon.surgeon$dispatch("1234717146", new Object[]{str});
        }
        if (str != null && str.contains("://")) {
            try {
                return str.substring(str.indexOf("://") + 3, str.contains(WVUtils.URL_DATA_CHAR) ? str.indexOf(WVUtils.URL_DATA_CHAR) : str.length());
            } catch (Exception e12) {
                com.aliexpress.service.utils.l.d("getPrefix error ,url : ".concat(str), e12, new Object[0]);
                eu0.i.a("AEExecutor_getPrefix", e12);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static Bundle g(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081588770")) {
            return (Bundle) iSurgeon.surgeon$dispatch("-2081588770", new Object[]{map});
        }
        Bundle bundle = new Bundle();
        if (map != null && !map.keySet().isEmpty()) {
            for (String str : map.keySet()) {
                bundle.putString(str, (String) map.get(str));
            }
        }
        return bundle;
    }

    public static void h(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707517009")) {
            iSurgeon.surgeon$dispatch("1707517009", new Object[]{map});
        } else {
            f32897c.putAll(map);
        }
    }

    @Deprecated
    public static void i(@NonNull String str, @NonNull com.aliexpress.module.navigation.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747607010")) {
            iSurgeon.surgeon$dispatch("1747607010", new Object[]{str, aVar});
        } else {
            f32895a.put(str, aVar);
        }
    }

    public static void j(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597992407")) {
            iSurgeon.surgeon$dispatch("597992407", new Object[]{str, str2});
        } else {
            f32896b.put(str, str2);
        }
    }

    public static String k(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656539336")) {
            return (String) iSurgeon.surgeon$dispatch("1656539336", new Object[]{str, str2});
        }
        HashMap<String, String> mapC = com.aliexpress.common.util.j.c(str);
        return android.taobao.windvane.extra.uc.m.a("javascript:window['Hawe'].nativecb(", mapC != null ? mapC.get("_tag") : "", ",", str2, ")");
    }

    public static String l(String str, HashMap<String, Map<String, String>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141174565")) {
            return (String) iSurgeon.surgeon$dispatch("-2141174565", new Object[]{str, map});
        }
        HashMap<String, String> mapC = com.aliexpress.common.util.j.c(str);
        String str2 = mapC != null ? mapC.get("_tag") : "";
        try {
            StringBuilder sb2 = new StringBuilder("javascript:window['Hawe'].nativecb(");
            sb2.append(str2);
            sb2.append(",");
            int i12 = ie.a.f55925a;
            sb2.append(JSON.toJSONString(map));
            sb2.append(")");
            return sb2.toString();
        } catch (Exception e12) {
            eu0.i.a("toNativecbString_result_url_error", e12);
            com.aliexpress.service.utils.l.d("Route.AEExecutor", e12, new Object[0]);
            return null;
        }
    }

    public static String m(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597349315")) {
            return (String) iSurgeon.surgeon$dispatch("1597349315", new Object[]{str, map, Boolean.TRUE});
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map3.put("code", IMUTConstant.PROGRESS_STEP200);
        map3.put("message", "success");
        map4.putAll(map);
        map2.put("head", map3);
        map2.put("body", map4);
        try {
            return l(str, map2);
        } catch (Exception e12) {
            eu0.i.a("toNativecbString_toNativecbString", e12);
            com.aliexpress.service.utils.l.d("Route.AEExecutor", e12, new Object[0]);
            return null;
        }
    }
}
