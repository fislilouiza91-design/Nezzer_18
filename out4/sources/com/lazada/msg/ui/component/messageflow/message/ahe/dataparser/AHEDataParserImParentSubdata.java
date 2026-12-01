package com.lazada.msg.ui.component.messageflow.message.ahe.dataparser;

import b5.a;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEParentSubDataParser;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.AuthenticationTokenClaims;
import com.taobao.accs.common.Constants;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/dataparser/AHEDataParserImParentSubdata;", "Lcom/ahe/android/hybridengine/expression/parser/AHEParentSubDataParser;", "<init>", "()V", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "", "getParentData", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", Constants.KEY_TARGET, "", AuthenticationTokenClaims.JSON_KEY_NAME, "getValue", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "", "operationList", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "getAHEFunctionName", "()Ljava/lang/String;", "Companion", "a", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEDataParserImParentSubdata extends AHEParentSubDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_IMPARENTSUBDATA = -897126317161620717L;

    @NotNull
    private static final String DELIMITER = " .[]";

    @NotNull
    private static final String NAME = "imParentSubdata";

    private final Object getParentData(AHERuntimeContext runtimeContext) {
        AHEWidgetNode aHEWidgetNodeB0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627648522")) {
            return iSurgeon.surgeon$dispatch("-1627648522", new Object[]{this, runtimeContext});
        }
        if (runtimeContext == null || (aHEWidgetNodeB0 = runtimeContext.b0()) == null) {
            return null;
        }
        AHELayout parentWidget = aHEWidgetNodeB0.getParentWidget();
        AHELayout aHELayout = parentWidget instanceof AHELayout ? parentWidget : null;
        if (aHELayout == null) {
            return null;
        }
        return aHELayout.isHandleListData() ? aHELayout.getAHERuntimeContext().X() : getParentData(aHELayout.getAHERuntimeContext());
    }

    private final Object getValue(Object target, String name) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742827369")) {
            return iSurgeon.surgeon$dispatch("-742827369", new Object[]{this, target, name});
        }
        if (target != null && name != null) {
            if (target instanceof JSONObject) {
                return ((JSONObject) target).get(name);
            }
            if (target instanceof JSONArray) {
                try {
                    return ((JSONArray) target).get(Integer.parseInt(name));
                } catch (Exception unused) {
                    a.p("AHEExpressionParser list index is not number");
                }
            }
        }
        return null;
    }

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904036058")) {
            return iSurgeon.surgeon$dispatch("-1904036058", new Object[]{this, operationList, runtimeContext});
        }
        i.f(runtimeContext, "runtimeContext");
        Object parentData = getParentData(runtimeContext);
        if (parentData == null) {
            return null;
        }
        if (operationList != null && operationList.length != 0) {
            if (operationList.length > 1) {
                return null;
            }
            Object obj = operationList[0];
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, " .[]", false);
            while (stringTokenizer.hasMoreTokens()) {
                parentData = getValue(parentData, stringTokenizer.nextToken());
            }
        }
        return parentData;
    }

    @NotNull
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-568584709") ? (String) iSurgeon.surgeon$dispatch("-568584709", new Object[]{this}) : NAME;
    }
}
