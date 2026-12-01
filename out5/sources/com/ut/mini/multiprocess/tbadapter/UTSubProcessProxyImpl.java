package com.ut.mini.multiprocess.tbadapter;

import android.content.Intent;
import com.alibaba.analytics.core.model.LogField;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.process.interaction.extension.ExtensionPoint;
import com.taobao.process.interaction.utils.ProcessUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTSubProcessProxyImpl implements IUTSubProcessProxy {
    private static final String TAG = "UTSubProcessProxyImpl";

    private int getPid() {
        return ProcessUtils.getPid();
    }

    private HashMap<String, String> transStringToMap(String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!m.e(next)) {
                    String string = jSONObject.getString(next);
                    if (m.e(string)) {
                        continue;
                    } else {
                        map.put(next, string);
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void pageAppear(int i, String str, boolean z, Intent intent) {
        e.f(TAG, new Object[]{"pageAppear pageObjectHashCode", Integer.valueOf(i), "customPageName", str, "isDoNotSkipFlag", Boolean.valueOf(z)});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).pageAppear(getPid(), i, str, z, intent);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void pageDisAppear(int i) {
        e.f(TAG, new Object[]{"pageDisAppear pageObjectHashCode", Integer.valueOf(i)});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).pageDisAppear(getPid(), i);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void send(Map<String, String> map) {
        if (map == null) {
            return;
        }
        try {
            if (Integer.valueOf(map.get(LogField.EVENTID.toString())).intValue() == 2001) {
                ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).sendUi(map);
            } else {
                ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).sendNormal(map);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void setH5Url(String str) {
        e.f(TAG, new Object[]{"setH5Url url", str});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).setH5Url(str);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void setPageStatusCode(int i, int i2) {
        e.f(TAG, new Object[]{"setPageStatusCode pageObjectHashCode", Integer.valueOf(i), "pageStatusCode", Integer.valueOf(i2)});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).setPageStatusCode(getPid(), i, i2);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void skipPage(int i) {
        e.f(TAG, new Object[]{"skipPage pageObjectHashCode", Integer.valueOf(i)});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).skipPage(getPid(), i);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void skipPageBack(int i) {
        e.f(TAG, new Object[]{"skipPageBack pageObjectHashCode", Integer.valueOf(i)});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).skipPageBack(getPid(), i);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void toUT(int i, String str) {
        e.f(TAG, new Object[]{"toUT pageObjectHashCode", Integer.valueOf(i), "params", str});
        HashMap<String, String> mapTransStringToMap = transStringToMap(str);
        if (mapTransStringToMap == null || mapTransStringToMap.size() == 0) {
            e.i(TAG, new Object[]{"dataMap is empty"});
            return;
        }
        String str2 = mapTransStringToMap.get("functype");
        if (str2 == null) {
            e.i(TAG, new Object[]{"funcType is null"});
        } else if (str2.equals("2001")) {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUTUi(getPid(), i, mapTransStringToMap);
        } else {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUTNormal(mapTransStringToMap);
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void toUT2(int i, String str) {
        e.f(TAG, new Object[]{"toUT2 pageObjectHashCode", Integer.valueOf(i), "params", str});
        HashMap<String, String> mapTransStringToMap = transStringToMap(str);
        if (mapTransStringToMap == null || mapTransStringToMap.size() == 0) {
            e.i(TAG, new Object[]{"dataMap is empty"});
            return;
        }
        String str2 = mapTransStringToMap.get("functype");
        if (str2 == null) {
            e.i(TAG, new Object[]{"funcType is null"});
        } else if (str2.equals("page")) {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUT2Ui(getPid(), i, mapTransStringToMap);
        } else if (str2.equals("ctrl")) {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUT2Normal(mapTransStringToMap);
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updateNextPageProperties(Map<String, String> map) {
        e.f(TAG, new Object[]{"updateNextPageProperties"});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updateNextPageProperties(map);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updateNextPageUtparam(String str) {
        e.f(TAG, new Object[]{"updateNextPageUtparam pageUtparam", str});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updateNextPageUtparam(str);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updateNextPageUtparamCnt(String str) {
        e.f(TAG, new Object[]{"updateNextPageUtparamCnt pageUtparamCnt", str});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updateNextPageUtparamCnt(str);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageName(int i, String str) {
        e.f(TAG, new Object[]{"updatePageName pageObjectHashCode", Integer.valueOf(i), "pageName", str});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageName(getPid(), i, str);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageProperties(int i, Map<String, String> map) {
        e.f(TAG, new Object[]{"updatePageProperties pageObjectHashCode", Integer.valueOf(i)});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageProperties(getPid(), i, map);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageStatus(int i, int i2) {
        e.f(TAG, new Object[]{"updatePageStatus pageObjectHashCode", Integer.valueOf(i), "pageStatus", Integer.valueOf(i2)});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageStatus(getPid(), i, i2);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageUrl(int i, String str) {
        e.f(TAG, new Object[]{"updatePageUrl pageObjectHashCode", Integer.valueOf(i), ANetBridge.KEY_URL, str});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageUrl(getPid(), i, str);
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageUtparam(int i, String str) {
        e.f(TAG, new Object[]{"updatePageUtparam pageObjectHashCode", Integer.valueOf(i), "pageUtparam", str});
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageUtparam(getPid(), i, str);
    }
}
