package com.aliexpress.component.ahe.dataparser;

import android.net.Uri;
import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserBuildUrl.DX_PARSER_BUILDURL)
public class AHEDataParserBuildUrl extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_BUILDURL = 1468626324903427915L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2143285497")) {
            return iSurgeon.surgeon$dispatch("-2143285497", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        if (objArr.length % 2 != 0 && objArr.length != 1) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                try {
                    Uri uri = Uri.parse((String) obj);
                    if (uri != null && !TextUtils.isEmpty(uri.getHost())) {
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        HashMap map = new HashMap();
                        for (String str : queryParameterNames) {
                            if (uri.getQueryParameter(str) != null) {
                                map.put(str, uri.getQueryParameter(str));
                            }
                        }
                        for (int i = 1; i < objArr.length; i += 2) {
                            map.put((String) objArr[i], String.valueOf(objArr[i + 1]));
                        }
                        builderBuildUpon.clearQuery();
                        for (String str2 : map.keySet()) {
                            builderBuildUpon.appendQueryParameter(str2, (String) map.get(str2));
                        }
                        return builderBuildUpon.toString();
                    }
                } catch (Exception unused) {
                }
                AppMonitor.Alarm.commitFail("dxDataParser", "DXDataParserBuildUrl", "0", objArr[0].toString());
                Uri.Builder builderBuildUpon2 = Uri.parse((String) objArr[0]).buildUpon();
                for (int i2 = 1; i2 < objArr.length; i2 += 2) {
                    builderBuildUpon2.appendQueryParameter((String) objArr[i2], String.valueOf(objArr[i2 + 1]));
                }
                return builderBuildUpon2.toString();
            }
        }
        return objArr[0];
    }
}
