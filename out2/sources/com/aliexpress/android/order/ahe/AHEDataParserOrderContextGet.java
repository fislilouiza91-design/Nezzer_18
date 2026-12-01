package com.aliexpress.android.order.ahe;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR4\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/order/ahe/AHEDataParserOrderContextGet;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "localValueMap", "Ljava/util/HashMap;", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEDataParserOrderContextGet extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_ORDERCONTEXTGET = -6167380366141689040L;

    @NotNull
    private static final String KEY_GET_VALUE = "getValue";

    @NotNull
    private static final String KEY_SET_VALUE = "setValue";

    @NotNull
    private final HashMap<String, Object> localValueMap = new HashMap<>();

    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext runtimeContext) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999261362")) {
            return iSurgeon.surgeon$dispatch("-1999261362", new Object[]{this, operationList, runtimeContext});
        }
        if (operationList != null && operationList.length != 0) {
            try {
                Object obj = operationList[0];
                String str2 = obj instanceof String ? (String) obj : null;
                if (operationList.length > 1) {
                    Object obj2 = operationList[1];
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (!i.a(str2, KEY_SET_VALUE)) {
                    if (i.a(str2, KEY_GET_VALUE)) {
                        if (str != null && str.length() != 0) {
                            return this.localValueMap.get(str);
                        }
                    }
                    Result.constructor-impl(l.a);
                    return null;
                }
                if (str != null && str.length() != 0) {
                    this.localValueMap.put(str, operationList.length > 2 ? operationList[2] : null);
                    Result.constructor-impl(l.a);
                    return null;
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return null;
    }
}
