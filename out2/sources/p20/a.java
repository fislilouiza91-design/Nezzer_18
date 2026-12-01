package p20;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.LinkageType;
import com.taobao.android.ultron.message.MessageChannel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a {
    @Deprecated
    public static String a(IGalaxyComponent iGalaxyComponent) {
        w20.b.a();
        return InitSecurityBridge.BLANK_STRING;
    }

    @Deprecated
    public static JSONObject b(IGalaxyComponent iGalaxyComponent) {
        w20.b.b("getEngineInfo()");
        return iGalaxyComponent.getEngineInfo();
    }

    @Deprecated
    public static String c(IGalaxyComponent iGalaxyComponent) {
        w20.b.b("getEngineType()");
        return iGalaxyComponent.getEngineType();
    }

    @Deprecated
    public static JSONObject d(IGalaxyComponent iGalaxyComponent) {
        w20.b.a();
        return new JSONObject();
    }

    @Deprecated
    public static JSONObject e(IGalaxyComponent iGalaxyComponent) {
        w20.b.a();
        return new JSONObject();
    }

    @Deprecated
    public static JSONObject f(IGalaxyComponent iGalaxyComponent) {
        w20.b.a();
        return new JSONObject();
    }

    @Deprecated
    public static String g(IGalaxyComponent iGalaxyComponent) {
        w20.b.a();
        return InitSecurityBridge.BLANK_STRING;
    }

    @Deprecated
    public static LinkageType h(IGalaxyComponent iGalaxyComponent) {
        w20.b.a();
        return LinkageType.REFRESH;
    }

    @Deprecated
    public static MessageChannel i(IGalaxyComponent iGalaxyComponent) {
        w20.b.a();
        return null;
    }

    @Deprecated
    public static String k(IGalaxyComponent iGalaxyComponent) {
        w20.b.b("getCompName()");
        return iGalaxyComponent.getCompName();
    }

    @Deprecated
    public static void l(IGalaxyComponent iGalaxyComponent, IDMComponent.CustomValidate customValidate) {
        w20.b.a();
    }

    @Deprecated
    public static void m(IGalaxyComponent iGalaxyComponent, MessageChannel messageChannel) {
        w20.b.a();
    }

    @Deprecated
    public static void o(IGalaxyComponent iGalaxyComponent, JSONObject jSONObject, boolean z) {
        w20.b.b("onReload(JSONObject)");
        iGalaxyComponent.onReload(jSONObject);
    }

    @Deprecated
    public static void p(IGalaxyComponent iGalaxyComponent, JSONObject jSONObject, boolean z) {
        w20.b.a();
    }
}
