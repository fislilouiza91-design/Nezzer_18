package com.lazada.msg.ui.component.messageflow.message.ahe.dataparser;

import androidx.appcompat.widget.k;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/dataparser/AHEDataParserGetIMColor;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", "", "", "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEDataParserGetIMColor extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_GETIMCOLOR = -1440823785568948769L;

    @NotNull
    private static final String DEFAULT_COLOR = "#00000000";

    @NotNull
    private static final HashMap<String, String> sColorNameMap = k.b("cardbackground", "#FFFFFFFF");

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994581239")) {
            return iSurgeon.surgeon$dispatch("-994581239", new Object[]{this, operationList, runtimeContext});
        }
        i.f(runtimeContext, "runtimeContext");
        String str = DEFAULT_COLOR;
        if (operationList != null && operationList.length != 0) {
            Object obj = operationList[0];
            String str2 = obj instanceof String ? (String) obj : null;
            Object objP = o.p(1, operationList);
            String str3 = objP instanceof String ? (String) objP : null;
            if (str3 != null && str3.length() != 0) {
                str = str3;
            }
            if (str2 != null && str2.length() != 0) {
                String str4 = sColorNameMap.get(str2);
                return str4 == null ? str : str4;
            }
        }
        return str;
    }
}
