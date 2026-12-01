package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.b;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/ahe/android/hybridengine/expression/parser/AHEQueryAeEventDataParser;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsCustomEventAEHybridDataParser;", "<init>", "()V", "Lp4/c;", "event", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEQueryAeEventDataParser extends AHEAbsCustomEventAEHybridDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_QUERYAEEVENT = 6004563756166232810L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsCustomEventAEHybridDataParser
    @Nullable
    public Object evalWithArgs(@NotNull c event, @Nullable Object[] operationList, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494589877")) {
            return iSurgeon.surgeon$dispatch("-1494589877", new Object[]{this, event, operationList, runtimeContext});
        }
        i.f(event, "event");
        i.f(runtimeContext, "runtimeContext");
        if (operationList == null || operationList.length == 0) {
            b bVar = event instanceof b ? (b) event : null;
            if (bVar != null) {
                return bVar.g();
            }
        } else {
            try {
                Object obj = operationList[0];
                String str = obj instanceof String ? (String) obj : null;
                String string = str == null ? null : w.X(str).toString();
                b bVar2 = event instanceof b ? (b) event : null;
                if (!i.a(bVar2 == null ? null : bVar2.f(), string)) {
                    return runtimeContext.j0(string);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "custom_event");
                b bVar3 = event instanceof b ? (b) event : null;
                jSONObject.put("params", bVar3 == null ? null : bVar3.g());
                return jSONObject;
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
