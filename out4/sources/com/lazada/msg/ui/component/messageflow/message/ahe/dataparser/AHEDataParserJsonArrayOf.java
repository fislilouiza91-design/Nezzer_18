package com.lazada.msg.ui.component.messageflow.message.ahe.dataparser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/dataparser/AHEDataParserJsonArrayOf;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", "", "", "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "", "getAHEFunctionName", "()Ljava/lang/String;", "Companion", "a", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEDataParserJsonArrayOf extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_JSONARRAYOF = 7680446905348446841L;

    @NotNull
    private static final String NAME = "jsonArrayOf";

    @NotNull
    public Object evalWithArgs(@Nullable Object[] operationList, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795678138")) {
            return iSurgeon.surgeon$dispatch("795678138", new Object[]{this, operationList, runtimeContext});
        }
        i.f(runtimeContext, "runtimeContext");
        JSONArray jSONArray = new JSONArray();
        if (operationList != null && operationList.length != 0) {
            for (Object obj : operationList) {
                if (obj != null) {
                    jSONArray.add(obj);
                }
            }
        }
        return jSONArray;
    }

    @NotNull
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1806540519") ? (String) iSurgeon.surgeon$dispatch("1806540519", new Object[]{this}) : NAME;
    }
}
