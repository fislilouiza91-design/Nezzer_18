package com.iap.ac.android.common.container.js.plugin;

import android.text.TextUtils;
import com.iap.ac.android.common.container.IContainerPresenter;
import com.iap.ac.android.common.container.js.AlipayJSAPI;
import com.iap.ac.android.common.container.js.ContainerBridgeContext;
import com.iap.ac.android.common.container.js.model.JSBridgeMessageToNative;
import com.iap.ac.android.common.json.JsonUtils;
import com.iap.ac.android.common.log.ACLog;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseJSPlugin {
    private static final String TAG = "BaseJSPlugin";
    private HashMap<String, Method> jsMethods = new HashMap<>();
    private List<String> jsApiList = new ArrayList();

    public BaseJSPlugin() {
        addJSAPIMethods();
    }

    public void addJSAPIMethods() {
        for (Method method : getJSPluginClass().getDeclaredMethods()) {
            AlipayJSAPI alipayJSAPI = (AlipayJSAPI) method.getAnnotation(AlipayJSAPI.class);
            if (alipayJSAPI != null) {
                this.jsMethods.put(alipayJSAPI.api(), method);
                this.jsApiList.add(alipayJSAPI.api());
            }
        }
    }

    public boolean checkContainerPresenterExist(Map<String, String> map, IContainerPresenter iContainerPresenter) {
        if (iContainerPresenter != null) {
            return true;
        }
        if (map == null) {
            return false;
        }
        map.put("success", "false");
        map.put("msg", "ACContainer is not running.");
        return false;
    }

    public abstract Class<? extends BaseJSPlugin> getJSPluginClass();

    public List<String> getJsApiList() {
        return this.jsApiList;
    }

    public JSONObject onJSEvent(JSBridgeMessageToNative jSBridgeMessageToNative, IContainerPresenter iContainerPresenter, ContainerBridgeContext containerBridgeContext) throws IllegalAccessException, InvocationTargetException {
        HashMap map = new HashMap();
        if (jSBridgeMessageToNative == null || TextUtils.isEmpty(jSBridgeMessageToNative.func)) {
            return setResultFail(map, "jsBridgeMessage is empty");
        }
        Method method = this.jsMethods.get(jSBridgeMessageToNative.func);
        if (method == null) {
            return setResultFail(map, "JSAPI method is null");
        }
        if (containerBridgeContext != null) {
            containerBridgeContext.setToNativeMsg(jSBridgeMessageToNative);
        }
        Object objInvoke = method.invoke(this, JsonUtils.fromJson(jSBridgeMessageToNative.param, method.getParameterTypes()[0]), iContainerPresenter, containerBridgeContext);
        if (objInvoke == null) {
            return null;
        }
        try {
            return new JSONObject(JsonUtils.toJson(objInvoke));
        } catch (Exception e12) {
            ACLog.e(TAG, "onJSEvent: convert result to JsonObject error: ", e12);
            return setResultFail(map, "Convert result to JsonObject error!");
        }
    }

    public JSONObject setResultFail(Map<String, String> map, String str) {
        map.put("success", "false");
        map.put("msg", str);
        return new JSONObject(map);
    }

    public void setResultSuccess(Map<String, String> map) {
        map.put("success", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        map.put("msg", "success");
    }
}
