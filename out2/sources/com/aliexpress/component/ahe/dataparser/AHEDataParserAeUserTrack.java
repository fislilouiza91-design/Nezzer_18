package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ut.mini.UTAnalytics;
import java.util.HashMap;
import ke.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeUserTrack.DX_PARSER_AEUSERTRACK)
public class AHEDataParserAeUserTrack extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_AEUSERTRACK = 1311495048468114533L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199851888")) {
            return iSurgeon.surgeon$dispatch("1199851888", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            HashMap map = new HashMap();
            e eVarQ = aHERuntimeContext.q();
            if (eVarQ instanceof e) {
                for (Object obj : objArr) {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        str.getClass();
                        switch (str) {
                            case "pageTrackParams":
                                map.putAll(eVarQ.getKvMap());
                                break;
                            case "pageTrackName":
                                map.put("pageTrackName", eVarQ.getPage());
                                break;
                            case "pageProperties":
                                map.putAll(UTAnalytics.getInstance().getDefaultTracker().getPageProperties(eVarQ));
                                break;
                        }
                    }
                }
            }
            if (map.size() > 0) {
                return map;
            }
        }
        return null;
    }
}
