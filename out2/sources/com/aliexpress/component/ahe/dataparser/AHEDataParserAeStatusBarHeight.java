package com.aliexpress.component.ahe.dataparser;

import android.content.Context;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.a;
import com.aliexpress.service.utils.l;
import d8.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeStatusBarHeight.DX_PARSER_AESTATUSBARHEIGHT)
public class AHEDataParserAeStatusBarHeight extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_AESTATUSBARHEIGHT = -123544555174459959L;
    private static final String STATUS_BAR_HEIGHT_TAG = "choice==";

    public static int getNeedOffsetHeight(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1091603735") ? ((Integer) iSurgeon.surgeon$dispatch("-1091603735", new Object[]{context})).intValue() : getStatusBarHeight(context);
    }

    private static int getStatusBarHeight(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2125423899") ? ((Integer) iSurgeon.surgeon$dispatch("2125423899", new Object[]{context})).intValue() : context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757142248")) {
            return iSurgeon.surgeon$dispatch("757142248", new Object[]{this, objArr, aHERuntimeContext});
        }
        try {
            return Float.valueOf(a.v(getNeedOffsetHeight(aHERuntimeContext.q()), aHERuntimeContext.q()));
        } catch (Throwable th) {
            l.c(STATUS_BAR_HEIGHT_TAG, b.a(InitSecurityBridge.BLANK_STRING, th), new Object[0]);
            return Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
    }
}
