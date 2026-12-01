package com.etao.feimagesearch.result;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.RectF;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.etao.feimagesearch.model.IrpParamModel;
import com.etao.feimagesearch.model.ModelConstant;
import com.etao.feimagesearch.model.PhotoFrom;
import com.google.android.gms.internal.fido.k0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.ut.device.UTDevice;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IrpJsBridge extends WVApiPlugin {
    private static final String LOG_TAG = "IrpJsBridge";
    public static final String NAME = "TBSImageSearchBridge";

    @Nullable
    private IrpPresenter c() {
        Object obj = ((WVApiPlugin) this).mContext;
        if (obj instanceof b) {
            return ((b) obj).getPresenter();
        }
        return null;
    }

    private String parseUTArgs(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        Iterator<String> itKeys = jSONObject.keys();
        StringBuilder sb = new StringBuilder();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            sb.append(Constants.Symbol.COMMA);
            sb.append(next);
            sb.append("=");
            sb.append(strOptString);
        }
        String string = sb.toString();
        return (TextUtils.isEmpty(string) || string.length() <= 1) ? "" : string.substring(1);
    }

    private void utItemClick(String str, String str2, IrpParamModel irpParamModel) {
        StringBuilder sb = new StringBuilder("pssource=" + irpParamModel.getPssource());
        sb.append(",utdid=" + UTDevice.getUtdid(((WVApiPlugin) this).mContext));
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        xf1.f.a.g(n.d, str2, new String[]{sb.toString()});
    }

    public void backHandled(com.alibaba.fastjson.JSONObject jSONObject) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        if ((jSONObject == null || !jSONObject.containsKey(CommonConstant.KEY_STATUS)) ? true : jSONObject.getBooleanValue(CommonConstant.KEY_STATUS)) {
            return;
        }
        irpPresenterC.s.removeCallbacks(irpPresenterC.q);
    }

    public void contentReachTop(com.alibaba.fastjson.JSONObject jSONObject) {
        Boolean bool;
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        boolean zBooleanValue = true;
        if (jSONObject != null && jSONObject.containsKey(CommonConstant.KEY_STATUS) && (bool = jSONObject.getBoolean(CommonConstant.KEY_STATUS)) != null) {
            zBooleanValue = bool.booleanValue();
        }
        ig1.a aVar = irpPresenterC.v.o;
        if (aVar != null) {
            aVar.h = zBooleanValue;
        }
    }

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        com.alibaba.fastjson.JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = JSON.parseObject(str2);
        } catch (Exception e) {
            e.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new com.alibaba.fastjson.JSONObject();
        }
        str.getClass();
        switch (str) {
            case "updateTopbarStyle":
                updateTopbarStyle(jSONObject);
                return true;
            case "updateTextSearchStatus":
                updateTextSearchStatus(jSONObject);
                return true;
            case "backHandled":
                backHandled(jSONObject);
                return true;
            case "updateContext":
                updateContext(jSONObject);
                return true;
            case "initSearchParams":
                initSearchParams(jSONObject, wVCallBackContext);
                return true;
            case "scrollTo":
                scrollTo(jSONObject);
                return true;
            case "utCtrlClick":
                onUTCtrlClicked(jSONObject);
                return true;
            case "utCtrlEvent":
                onUTEvent(jSONObject);
                return true;
            case "loadFinished":
                loadFinished(jSONObject);
                return true;
            case "hideKeyboard":
                hideKeyboard(jSONObject);
                return true;
            case "contentReachTop":
                contentReachTop(jSONObject);
                return true;
            case "stickyToTop":
                stickyToTop(jSONObject);
                return true;
            default:
                return false;
        }
    }

    public void hideKeyboard(com.alibaba.fastjson.JSONObject jSONObject) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        try {
            Activity activityB = irpPresenterC.c.b();
            ((InputMethodManager) activityB.getSystemService("input_method")).hideSoftInputFromWindow(activityB.getWindow().getDecorView().getWindowToken(), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initSearchParams(com.alibaba.fastjson.JSONObject jSONObject, WVCallBackContext wVCallBackContext) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        irpPresenterC.m = true;
        String str = irpPresenterC.j;
        if (!TextUtils.isEmpty(str)) {
            irpPresenterC.n = true;
        }
        com.alibaba.fastjson.JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("tfskey", str);
        if (irpPresenterC.e.getJsExtraParams() != null) {
            jSONObjectA.putAll(irpPresenterC.e.getJsExtraParams());
        }
        bg1.a aVar = irpPresenterC.v.q.c;
        xf1.e.a("initSearchParams extra: %s", jSONObjectA);
        wVCallBackContext.success(jSONObjectA.toString());
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0099 A[Catch: JSONException -> 0x0095, TryCatch #3 {JSONException -> 0x0095, blocks: (B:22:0x006b, B:24:0x007c, B:26:0x0080, B:35:0x0099, B:36:0x00a1, B:31:0x008c, B:37:0x00ab, B:38:0x00b4, B:40:0x00ba, B:41:0x00c8, B:29:0x0087), top: B:100:0x006b, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1 A[Catch: JSONException -> 0x0095, TryCatch #3 {JSONException -> 0x0095, blocks: (B:22:0x006b, B:24:0x007c, B:26:0x0080, B:35:0x0099, B:36:0x00a1, B:31:0x008c, B:37:0x00ab, B:38:0x00b4, B:40:0x00ba, B:41:0x00c8, B:29:0x0087), top: B:100:0x006b, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:57:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x013d  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x0155  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x018a  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d4  */
    public void loadFinished(com.alibaba.fastjson.JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        boolean zEquals;
        int i;
        int color;
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        String str = "";
        String jSONString = jSONObject == null ? "" : jSONObject.toJSONString();
        if (irpPresenterC.l) {
            return;
        }
        eg1.k kVar = irpPresenterC.r;
        kVar.getClass();
        kVar.c.post(new eg1.g(kVar, System.currentTimeMillis()));
        eg1.k kVar2 = irpPresenterC.r;
        if (!kVar2.h) {
            kVar2.c.post(new eg1.j(kVar2, 0));
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONString);
            strOptString5 = jSONObject2.optString("cat");
            try {
                strOptString4 = jSONObject2.optString("ret");
                try {
                    strOptString = jSONObject2.optString("error");
                    try {
                        strOptString2 = jSONObject2.optString("result_height");
                        try {
                            strOptString3 = jSONObject2.optString("result_style");
                            try {
                                jSONObject2.optBoolean("image_editor", true);
                                String strOptString6 = jSONObject2.optString("bg_color", "");
                                if (!TextUtils.isEmpty(strOptString6)) {
                                    k kVar3 = irpPresenterC.v;
                                    if (strOptString6 == null || strOptString6.length() == 0) {
                                        color = 0;
                                        if (color == 0) {
                                            kVar3.f.setVisibility(8);
                                        } else {
                                            kVar3.f.setVisibility(0);
                                            kVar3.f.setBackgroundColor(color);
                                        }
                                    } else {
                                        try {
                                            color = Color.parseColor(strOptString6);
                                        } catch (Exception unused) {
                                            xf1.e.b("ParseUtil", "error while parsing ".concat(strOptString6));
                                            color = 0;
                                        }
                                        if (color == 0) {
                                            kVar3.f.setVisibility(8);
                                        } else {
                                            kVar3.f.setVisibility(0);
                                            kVar3.f.setBackgroundColor(color);
                                        }
                                    }
                                    n nVar = irpPresenterC.d;
                                    zEquals = TextUtils.equals(strOptString4, ConnectionServiceManager.TYPE_NONE);
                                    nVar.getClass();
                                    if (zEquals) {
                                        xf1.f.a.c();
                                    } else {
                                        k0.a("js-error", "loadfinish ret is 0", strOptString);
                                    }
                                    eg1.a.b("SrpLoad");
                                    eg1.a.b("Strike");
                                    irpPresenterC.f.a = strOptString5;
                                    irpPresenterC.l = true;
                                    irpPresenterC.v.getClass();
                                    irpPresenterC.q(0);
                                    if (irpPresenterC.k == null) {
                                        if (!ConnectionServiceManager.TYPE_NONE.equals(strOptString3) || "1".equals(strOptString3)) {
                                            irpPresenterC.k = IrpPresenter.ShowType.FULL;
                                        } else if ("2".equals(strOptString3)) {
                                            irpPresenterC.k = IrpPresenter.ShowType.HALF;
                                        }
                                        if (!TextUtils.isEmpty(strOptString2)) {
                                            if (strOptString2 != null || strOptString2.length() == 0) {
                                                i = -1;
                                            } else {
                                                try {
                                                    i = Integer.parseInt(strOptString2);
                                                } catch (Exception unused2) {
                                                    xf1.e.b("ParseUtil", "error while parsing ".concat(strOptString2));
                                                    i = -1;
                                                }
                                            }
                                            if (i > 0) {
                                                irpPresenterC.v.m.setDownContentHeight((am1.d.c(irpPresenterC.c.b()) * i) / 750);
                                            }
                                        }
                                        k kVar4 = irpPresenterC.v;
                                        kVar4.m.appearAnim(irpPresenterC.k != IrpPresenter.ShowType.HALF);
                                        kVar4.d();
                                        if (irpPresenterC.e.getJsExtraParams().containsKey("certain_item_id")) {
                                            xf1.f.a.g(n.d, "itemreclayer", xf1.f.a(new String[0]));
                                        }
                                        if (irpPresenterC.e.isGarbageRecognize()) {
                                            xf1.f.a.g(n.d, "GarbageResultPageShowed", xf1.f.a(new String[]{ModelConstant.KEY_PSSOURCE, irpPresenterC.e.getPssource()}));
                                        } else {
                                            xf1.f.a.g(n.d, "ResultPageShowed", xf1.f.a(new String[0]));
                                        }
                                        if (irpPresenterC.e.getPhotoFrom() == PhotoFrom.Values.CAPTURE_DETECT) {
                                            xf1.f.a.g(n.d, "captureDetectResultPage", xf1.f.a(new String[0]));
                                        }
                                    }
                                }
                                HashMap map = new HashMap();
                                Iterator<String> itKeys = jSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, jSONObject2.getString(next));
                                }
                                irpPresenterC.m(map);
                            } catch (JSONException unused3) {
                                str = strOptString5;
                                strOptString5 = str;
                            }
                        } catch (JSONException unused4) {
                            strOptString3 = "";
                        }
                    } catch (JSONException unused5) {
                        strOptString2 = "";
                        strOptString3 = strOptString2;
                        str = strOptString5;
                        strOptString5 = str;
                        n nVar2 = irpPresenterC.d;
                        zEquals = TextUtils.equals(strOptString4, ConnectionServiceManager.TYPE_NONE);
                        nVar2.getClass();
                        if (zEquals) {
                            xf1.f.a.c();
                        } else {
                            k0.a("js-error", "loadfinish ret is 0", strOptString);
                        }
                        eg1.a.b("SrpLoad");
                        eg1.a.b("Strike");
                        irpPresenterC.f.a = strOptString5;
                        irpPresenterC.l = true;
                        irpPresenterC.v.getClass();
                        irpPresenterC.q(0);
                        if (irpPresenterC.k == null) {
                            if (!ConnectionServiceManager.TYPE_NONE.equals(strOptString3)) {
                                irpPresenterC.k = IrpPresenter.ShowType.FULL;
                            } else if ("2".equals(strOptString3)) {
                                irpPresenterC.k = IrpPresenter.ShowType.HALF;
                            }
                            if (!TextUtils.isEmpty(strOptString2)) {
                                if (strOptString2 != null) {
                                    i = -1;
                                } else {
                                    i = -1;
                                }
                                if (i > 0) {
                                    irpPresenterC.v.m.setDownContentHeight((am1.d.c(irpPresenterC.c.b()) * i) / 750);
                                }
                            }
                            k kVar5 = irpPresenterC.v;
                            kVar5.m.appearAnim(irpPresenterC.k != IrpPresenter.ShowType.HALF);
                            kVar5.d();
                            if (irpPresenterC.e.getJsExtraParams().containsKey("certain_item_id")) {
                                xf1.f.a.g(n.d, "itemreclayer", xf1.f.a(new String[0]));
                            }
                            if (irpPresenterC.e.isGarbageRecognize()) {
                                xf1.f.a.g(n.d, "ResultPageShowed", xf1.f.a(new String[0]));
                            } else {
                                xf1.f.a.g(n.d, "GarbageResultPageShowed", xf1.f.a(new String[]{ModelConstant.KEY_PSSOURCE, irpPresenterC.e.getPssource()}));
                            }
                            if (irpPresenterC.e.getPhotoFrom() == PhotoFrom.Values.CAPTURE_DETECT) {
                                xf1.f.a.g(n.d, "captureDetectResultPage", xf1.f.a(new String[0]));
                            }
                        }
                    }
                } catch (JSONException unused6) {
                    strOptString = "";
                    strOptString2 = strOptString;
                }
            } catch (JSONException unused7) {
                strOptString = "";
                strOptString2 = strOptString;
                strOptString3 = strOptString2;
                str = strOptString5;
                strOptString4 = ConnectionServiceManager.TYPE_NONE;
                strOptString5 = str;
                n nVar3 = irpPresenterC.d;
                zEquals = TextUtils.equals(strOptString4, ConnectionServiceManager.TYPE_NONE);
                nVar3.getClass();
                if (zEquals) {
                    xf1.f.a.c();
                } else {
                    k0.a("js-error", "loadfinish ret is 0", strOptString);
                }
                eg1.a.b("SrpLoad");
                eg1.a.b("Strike");
                irpPresenterC.f.a = strOptString5;
                irpPresenterC.l = true;
                irpPresenterC.v.getClass();
                irpPresenterC.q(0);
                if (irpPresenterC.k == null) {
                    if (!ConnectionServiceManager.TYPE_NONE.equals(strOptString3)) {
                        irpPresenterC.k = IrpPresenter.ShowType.FULL;
                    } else if ("2".equals(strOptString3)) {
                        irpPresenterC.k = IrpPresenter.ShowType.HALF;
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        if (strOptString2 != null) {
                            i = -1;
                        } else {
                            i = -1;
                        }
                        if (i > 0) {
                            irpPresenterC.v.m.setDownContentHeight((am1.d.c(irpPresenterC.c.b()) * i) / 750);
                        }
                    }
                    k kVar6 = irpPresenterC.v;
                    kVar6.m.appearAnim(irpPresenterC.k != IrpPresenter.ShowType.HALF);
                    kVar6.d();
                    if (irpPresenterC.e.getJsExtraParams().containsKey("certain_item_id")) {
                        xf1.f.a.g(n.d, "itemreclayer", xf1.f.a(new String[0]));
                    }
                    if (irpPresenterC.e.isGarbageRecognize()) {
                        xf1.f.a.g(n.d, "ResultPageShowed", xf1.f.a(new String[0]));
                    } else {
                        xf1.f.a.g(n.d, "GarbageResultPageShowed", xf1.f.a(new String[]{ModelConstant.KEY_PSSOURCE, irpPresenterC.e.getPssource()}));
                    }
                    if (irpPresenterC.e.getPhotoFrom() == PhotoFrom.Values.CAPTURE_DETECT) {
                        xf1.f.a.g(n.d, "captureDetectResultPage", xf1.f.a(new String[0]));
                    }
                }
            }
        } catch (JSONException unused8) {
            strOptString = "";
            strOptString2 = strOptString;
            strOptString3 = strOptString2;
        }
        n nVar4 = irpPresenterC.d;
        zEquals = TextUtils.equals(strOptString4, ConnectionServiceManager.TYPE_NONE);
        nVar4.getClass();
        if (zEquals) {
            xf1.f.a.c();
        } else {
            k0.a("js-error", "loadfinish ret is 0", strOptString);
        }
        eg1.a.b("SrpLoad");
        eg1.a.b("Strike");
        irpPresenterC.f.a = strOptString5;
        irpPresenterC.l = true;
        irpPresenterC.v.getClass();
        irpPresenterC.q(0);
        if (irpPresenterC.k == null) {
            if (!ConnectionServiceManager.TYPE_NONE.equals(strOptString3)) {
                irpPresenterC.k = IrpPresenter.ShowType.FULL;
            } else if ("2".equals(strOptString3)) {
                irpPresenterC.k = IrpPresenter.ShowType.HALF;
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                if (strOptString2 != null) {
                    i = -1;
                } else {
                    i = -1;
                }
                if (i > 0) {
                    irpPresenterC.v.m.setDownContentHeight((am1.d.c(irpPresenterC.c.b()) * i) / 750);
                }
            }
            k kVar7 = irpPresenterC.v;
            kVar7.m.appearAnim(irpPresenterC.k != IrpPresenter.ShowType.HALF);
            kVar7.d();
            if (irpPresenterC.e.getJsExtraParams().containsKey("certain_item_id")) {
                xf1.f.a.g(n.d, "itemreclayer", xf1.f.a(new String[0]));
            }
            if (irpPresenterC.e.isGarbageRecognize()) {
                xf1.f.a.g(n.d, "ResultPageShowed", xf1.f.a(new String[0]));
            } else {
                xf1.f.a.g(n.d, "GarbageResultPageShowed", xf1.f.a(new String[]{ModelConstant.KEY_PSSOURCE, irpPresenterC.e.getPssource()}));
            }
            if (irpPresenterC.e.getPhotoFrom() == PhotoFrom.Values.CAPTURE_DETECT) {
                xf1.f.a.g(n.d, "captureDetectResultPage", xf1.f.a(new String[0]));
            }
        }
    }

    public final void onUTCtrlClicked(com.alibaba.fastjson.JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            String strOptString = jSONObject2.optString("Page");
            String strOptString2 = jSONObject2.optString("Ctrl");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("Args");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = n.d;
            }
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = "unknown";
            }
            String uTArgs = parseUTArgs(jSONObjectOptJSONObject);
            if ("ItemClick".equals(strOptString2) && (((WVApiPlugin) this).mContext instanceof b)) {
                utItemClick(Constants.Symbol.COMMA + uTArgs, "ItemClick", ((b) ((WVApiPlugin) this).mContext).getParam());
            } else if (TextUtils.isEmpty(uTArgs)) {
                xf1.f.a.g(strOptString, strOptString2, new String[0]);
            } else {
                xf1.f.a.g(strOptString, strOptString2, new String[]{uTArgs});
            }
        } catch (Exception unused) {
        }
    }

    public final void onUTEvent(com.alibaba.fastjson.JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            String strOptString = jSONObject2.optString("Page");
            String strOptString2 = jSONObject2.optString("Ctrl");
            int iOptInt = jSONObject2.optInt(ProtocolConst.KEY_ID, 0);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("Args");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = n.d;
            }
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = "unknown";
            }
            if (jSONObjectOptJSONObject != null) {
                xf1.f.a.f(iOptInt, strOptString, strOptString2, jSONObjectOptJSONObject.toString());
            }
        } catch (Exception unused) {
        }
    }

    public void scrollTo(com.alibaba.fastjson.JSONObject jSONObject) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC != null && ProtocolConst.VAL_CORNER_TYPE_TOP.equals(jSONObject.getString(ProtocolConst.KEY_POSITION))) {
            irpPresenterC.v.m.flyChildTo(0);
        }
    }

    public void stickyToTop(com.alibaba.fastjson.JSONObject jSONObject) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        irpPresenterC.v.r = (jSONObject == null || !jSONObject.containsKey("sticky")) ? false : jSONObject.getBooleanValue("sticky");
    }

    public void updateContext(com.alibaba.fastjson.JSONObject jSONObject) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null || jSONObject == null) {
            return;
        }
        jSONObject.toJSONString();
        String string = jSONObject.getString("region");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        String[] strArrSplit = string.split(Constants.Symbol.COMMA);
        if (strArrSplit.length != 4) {
            return;
        }
        try {
            irpPresenterC.n(new RectF(Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[3])));
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    public void updateTextSearchStatus(com.alibaba.fastjson.JSONObject jSONObject) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        if (jSONObject != null && jSONObject.containsKey(CommonConstant.KEY_STATUS)) {
            jSONObject.getBooleanValue(CommonConstant.KEY_STATUS);
        }
        irpPresenterC.v.getClass();
    }

    public void updateTopbarStyle(com.alibaba.fastjson.JSONObject jSONObject) {
        IrpPresenter irpPresenterC = c();
        if (irpPresenterC == null) {
            return;
        }
        if (FirebaseAnalytics.Event.SEARCH.equals(jSONObject.getString("style"))) {
            irpPresenterC.v.n.getClass();
        } else {
            irpPresenterC.v.n.getClass();
        }
    }
}
