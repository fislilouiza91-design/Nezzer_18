package com.aliexpress.android.moduleaisku.util.event.ahe;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.v;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/moduleaisku/util/event/ahe/AISkuAHEDataParserGetTextLengthFromHtmlText;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", InitSecurityBridge.BLANK_STRING, "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Integer;", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAHEDataParserGetTextLengthFromHtmlText extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_GETTEXTLENGTHFROMHTMLTEXT = 3699233786119044654L;

    @Nullable
    /* JADX INFO: renamed from: evalWithArgs, reason: merged with bridge method [inline-methods] */
    public Integer m819evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext runtimeContext) {
        Context contextQ;
        int length = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615210523")) {
            return (Integer) iSurgeon.surgeon$dispatch("1615210523", new Object[]{this, operationList, runtimeContext});
        }
        if (operationList == null || operationList.length == 0) {
            return null;
        }
        Object obj = operationList[0];
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return 0;
        }
        if (runtimeContext != null && (contextQ = runtimeContext.q()) != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str));
            TextView textView = new TextView(contextQ);
            textView.setText(v.a.a(spannableStringBuilder));
            length = textView.getText().length();
        }
        return Integer.valueOf(length);
    }
}
