package r30;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.HashMap;
import java.util.List;
import t30.f;
import t30.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a a = new a();

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1047322914") ? (a) iSurgeon.surgeon$dispatch("-1047322914", new Object[0]) : a;
    }

    public final BaseConfigItem b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638354541")) {
            return (BaseConfigItem) iSurgeon.surgeon$dispatch("-1638354541", new Object[]{this, str});
        }
        BaseConfigItem baseConfigItem = (BaseConfigItem) JSON.parseObject(str, BaseConfigItem.class);
        if (baseConfigItem != null && TextUtils.isEmpty(baseConfigItem.type) && TextUtils.isEmpty(baseConfigItem.params)) {
            if (TextUtils.isEmpty(z20.a.c().b())) {
                baseConfigItem.type = IGlobalHouyiService.Constant.TYPE_WEBVIEW;
            } else {
                baseConfigItem.type = z20.a.c().b();
            }
            HashMap map = new HashMap();
            map.put(DialogData.ActionBtn.ACTION_URL, baseConfigItem.url);
            map.put("enableHardwareAcceleration", Boolean.valueOf(baseConfigItem.enableHardwareAcceleration));
            baseConfigItem.params = JSON.toJSONString(map);
        }
        if (baseConfigItem != null) {
            baseConfigItem.parseTimeStamps();
            baseConfigItem.pageInfo = c(str, baseConfigItem.uuid);
            baseConfigItem.parseConfigParams();
        }
        return baseConfigItem;
    }

    public final BaseConfigItem.PageInfo c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519443571")) {
            return (BaseConfigItem.PageInfo) iSurgeon.surgeon$dispatch("519443571", new Object[]{this, str, str2});
        }
        BaseConfigItem.PageInfo pageInfo = new BaseConfigItem.PageInfo();
        try {
            JSONObject object = JSON.parseObject(str);
            pageInfo.uri = object.getString("uri");
            String string = object.getString("uris");
            if (!TextUtils.isEmpty(string)) {
                List array = JSON.parseArray(string, String.class);
                pageInfo.uris = (String[]) array.toArray(new String[array.size()]);
            }
            pageInfo.paramContains = object.getString("paramContains");
            pageInfo.uuid = str2;
            return pageInfo;
        } catch (Throwable th) {
            f.b("DefaultConfigManager.parseConfig.error:currentUUID:" + str2);
            j.b("DefaultConfigManager_parsePageInfo_error", th);
            return pageInfo;
        }
    }
}
