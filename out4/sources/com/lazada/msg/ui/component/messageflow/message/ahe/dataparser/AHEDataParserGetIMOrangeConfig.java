package com.lazada.msg.ui.component.messageflow.message.ahe.dataparser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.f0;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import kotlin.text.j;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u0004\u0018\u00010\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/dataparser/AHEDataParserGetIMOrangeConfig;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", "", "namespace", "key", "buildSpKey", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", ProtocolConst.KEY_INPUT, "camelToSnakeCase", "(Ljava/lang/String;)Ljava/lang/String;", "", "", "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEDataParserGetIMOrangeConfig extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_GETIMORANGECONFIG = -3567999830700812647L;

    private final String buildSpKey(String namespace, String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004326238")) {
            return (String) iSurgeon.surgeon$dispatch("2004326238", new Object[]{this, namespace, key});
        }
        return camelToSnakeCase(namespace) + '_' + camelToSnakeCase(key);
    }

    private final String camelToSnakeCase(String input) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825880525")) {
            return (String) iSurgeon.surgeon$dispatch("-825880525", new Object[]{this, input});
        }
        String lowerCase = new Regex("([a-z])([A-Z])").replace(input, new l<j, CharSequence>() { // from class: com.lazada.msg.ui.component.messageflow.message.ahe.dataparser.AHEDataParserGetIMOrangeConfig.camelToSnakeCase.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull j jVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-415373723")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("-415373723", new Object[]{this, jVar});
                }
                i.f(jVar, "it");
                StringBuilder sb = new StringBuilder();
                sb.append((String) jVar.b().get(1));
                sb.append('_');
                String lowerCase2 = ((String) jVar.b().get(2)).toLowerCase(Locale.ROOT);
                i.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                sb.append(lowerCase2);
                return sb.toString();
            }
        }).toLowerCase(Locale.ROOT);
        i.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-649338408")) {
            return iSurgeon.surgeon$dispatch("-649338408", new Object[]{this, operationList, runtimeContext});
        }
        i.f(runtimeContext, "runtimeContext");
        if (operationList != null && operationList.length >= 2) {
            Object obj = operationList[0];
            String str = obj instanceof String ? (String) obj : null;
            if (str != null && str.length() != 0) {
                Object obj2 = operationList[1];
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 != null && str2.length() != 0) {
                    Object objP = o.p(2, operationList);
                    String str3 = objP instanceof String ? (String) objP : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    return f0.a().b(buildSpKey(str, str2), str3, str, str2);
                }
            }
        }
        return null;
    }
}
