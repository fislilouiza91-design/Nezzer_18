package com.aliexpress.android.globalhouyiadapter.view.ahetool;

import androidx.core.app.z;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEDataParserGetSystemPushStatus extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_GETSYSTEMPUSHSTATUS = 8393949117233756924L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1332897221")) {
            return iSurgeon.surgeon$dispatch("-1332897221", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(new z(a.a).a());
    }
}
