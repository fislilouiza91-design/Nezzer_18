package com.aliexpress.android.aehome.widget.dataparser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEDataParserAeStudioTime extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_AESTUDIOTIME = -7031056247156483111L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-964125756")) {
            return iSurgeon.surgeon$dispatch("-964125756", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        String[] strArrSplit = new SimpleDateFormat("MM-dd-HH:mm").format(new Date(((Long) objArr[0]).longValue())).split("-");
        return a.a.getResources().getString(2131886093).replace("{Mon}", strArrSplit[0]).replace("{DD}", strArrSplit[1]).replace("{00:00}", strArrSplit[2]);
    }
}
