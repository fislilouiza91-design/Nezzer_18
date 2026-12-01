package com.alibaba.aliexpress.android.search.util.ahe;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.droid.ripper.c;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.service.IHomeService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/alibaba/aliexpress/android/search/util/ahe/AHEDataParserGetHomeDowngradeConfig;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "dinamicParams", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "module-search-util_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEDataParserGetHomeDowngradeConfig extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_GETHOMEDOWNGRADECONFIG = -6091370813020150064L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    @NotNull
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext dinamicParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277804419")) {
            return iSurgeon.surgeon$dispatch("1277804419", new Object[]{this, operationList, dinamicParams});
        }
        IHomeService serviceInstance = c.getServiceInstance(IHomeService.class);
        return serviceInstance != null ? Boolean.valueOf(serviceInstance.enableMTLFPSOpt()) : Boolean.FALSE;
    }
}
