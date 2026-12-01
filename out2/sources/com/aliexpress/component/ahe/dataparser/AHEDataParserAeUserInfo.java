package com.aliexpress.component.ahe.dataparser;

import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import j61.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeUserInfo.DX_PARSER_AEUSERINFO)
public class AHEDataParserAeUserInfo extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_AEUSERINFO = 6675593257555118075L;

    public static JSONObject getUserInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857780230")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1857780230", new Object[0]);
        }
        try {
            LoginInfo loginInfoC = a.b().c();
            if (loginInfoC == null) {
                return null;
            }
            JSONObject object = JSON.parseObject(JSON.toJSONString(loginInfoC));
            object.remove("accessToken");
            object.remove("refreshToken");
            String string = object.getString("portraitUrl");
            if (TextUtils.isEmpty(string)) {
                object.put("avatorPath", string);
            }
            object.put("isLogin", Boolean.valueOf(a.b().k()));
            return object;
        } catch (SkyNeedLoginException unused) {
            return null;
        }
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1528210891") ? iSurgeon.surgeon$dispatch("1528210891", new Object[]{this, objArr, aHERuntimeContext}) : getUserInfo();
    }
}
