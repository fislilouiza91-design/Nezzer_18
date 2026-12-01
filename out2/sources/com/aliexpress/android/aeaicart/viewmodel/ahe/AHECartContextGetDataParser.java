package com.aliexpress.android.aeaicart.viewmodel.ahe;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.repo.repository.a;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import ke.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import lu.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wu.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\f\u001a\u0004\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R4\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0011j\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b`\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/ahe/AHECartContextGetDataParser;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "Ljava/lang/ref/WeakReference;", "Lcom/aliexpress/android/aeaicart/viewmodel/PageViewModel;", "viewModelRef", "<init>", "(Ljava/lang/ref/WeakReference;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeParam", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Ljava/lang/ref/WeakReference;", "getViewModelRef", "()Ljava/lang/ref/WeakReference;", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "getLocalValueMap", "()Ljava/util/HashMap;", "localValueMap", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHECartContextGetDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_CART_CONTEXT_GET = -8885090984851685443L;

    @NotNull
    private static final String KEY_ASYNC_WAITING = "asyncWaiting";

    @NotNull
    private static final String KEY_CART_EDIT_MODE = "cartEditMode";

    @NotNull
    private static final String KEY_CART_TRACE_ID = "cart_trace_id";

    @NotNull
    private static final String KEY_FILTER_TYPE = "filter_type";

    @NotNull
    private static final String KEY_GET_VALUE = "getValue";

    @NotNull
    private static final String KEY_GLOBAL_GET = "globalGet";

    @NotNull
    private static final String KEY_IS_SEARCH_RESULT = "is_search_result";

    @NotNull
    private static final String KEY_LOCAL_PRICE_CONFIG = "localPriceConfig";

    @NotNull
    private static final String KEY_SET_VALUE = "setValue";

    @NotNull
    private static final String TAG = "AICART-ContextGet";

    @NotNull
    private final WeakReference<PageViewModel> viewModelRef;

    public AHECartContextGetDataParser(@NotNull WeakReference<PageViewModel> weakReference) {
        i.f(weakReference, "viewModelRef");
        this.viewModelRef = weakReference;
    }

    private final HashMap<String, Object> getLocalValueMap() {
        b bVarB;
        HashMap<String, Object> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107906617")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-2107906617", new Object[]{this});
        }
        PageViewModel pageViewModel = this.viewModelRef.get();
        return (pageViewModel == null || (bVarB = pageViewModel.B()) == null || (mapA = bVarB.a()) == null) ? new HashMap<>() : mapA;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext runtimeParam) {
        b bVarB;
        String strD;
        b bVarB2;
        CartScene cartSceneL;
        b bVarB3;
        String str;
        JSONObject rawGlobal;
        b bVarB4;
        String str2;
        String str3;
        b bVarB5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66296038")) {
            return iSurgeon.surgeon$dispatch("-66296038", new Object[]{this, operationList, runtimeParam});
        }
        if (operationList != null && operationList.length != 0) {
            StringBuilder sb = new StringBuilder("[evalWithArgs] operationList=");
            ArrayList arrayList = new ArrayList(operationList.length);
            int length = operationList.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                arrayList.add("[" + i2 + "]=" + operationList[i]);
                i++;
                i2++;
            }
            sb.append(arrayList);
            l.a(TAG, sb.toString(), new Object[0]);
            try {
                Object obj = operationList[0];
                String str4 = obj instanceof String ? (String) obj : null;
                if (str4 != null) {
                    PageViewModel pageViewModel = this.viewModelRef.get();
                    switch (str4.hashCode()) {
                        case -1160458880:
                            if (str4.equals(KEY_LOCAL_PRICE_CONFIG)) {
                                return wu.i.a.a();
                            }
                            Result.constructor-impl(kotlin.l.a);
                            return null;
                        case -1083849203:
                            if (str4.equals(KEY_CART_EDIT_MODE)) {
                                return Boolean.FALSE;
                            }
                            Result.constructor-impl(kotlin.l.a);
                            return null;
                        case -889919583:
                            if (str4.equals(KEY_FILTER_TYPE)) {
                                return (pageViewModel == null || (bVarB = pageViewModel.B()) == null || (strD = bVarB.d()) == null) ? InitSecurityBridge.BLANK_STRING : strD;
                            }
                            Result.constructor-impl(kotlin.l.a);
                            return null;
                        case -889149391:
                            if (!str4.equals(KEY_ASYNC_WAITING)) {
                                Result.constructor-impl(kotlin.l.a);
                                return null;
                            }
                            if (pageViewModel != null && (bVarB2 = pageViewModel.B()) != null && (cartSceneL = bVarB2.l()) != null) {
                                return Boolean.valueOf(a.a.m(cartSceneL));
                            }
                            return Boolean.FALSE;
                        case 145735743:
                            if (!str4.equals(KEY_IS_SEARCH_RESULT)) {
                                Result.constructor-impl(kotlin.l.a);
                                return null;
                            }
                            f fVarH = (pageViewModel == null || (bVarB3 = pageViewModel.B()) == null) ? null : bVarB3.h();
                            boolean zE = fVarH != null ? d.a.e(fVarH) : false;
                            l.a(TAG, "[is_search_result] isSearch=" + zE, new Object[0]);
                            return zE ? "true" : "false";
                        case 387927219:
                            if (str4.equals(KEY_GLOBAL_GET)) {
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
                                PageConfig pageConfigG = (pageViewModel == null || (bVarB4 = pageViewModel.B()) == null) ? null : bVarB4.g();
                                if (!(pageConfigG != null)) {
                                    pageConfigG = null;
                                }
                                if (pageConfigG != null && (rawGlobal = pageConfigG.getRawGlobal()) != null) {
                                    if (str != null && str.length() != 0) {
                                        return rawGlobal.get(str);
                                    }
                                    return rawGlobal;
                                }
                            }
                            Result.constructor-impl(kotlin.l.a);
                            return null;
                        case 1406685743:
                            if (str4.equals(KEY_SET_VALUE)) {
                                if (operationList.length > 1) {
                                    Object obj3 = operationList[1];
                                    if (obj3 instanceof String) {
                                        str2 = (String) obj3;
                                    } else {
                                        str2 = null;
                                    }
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null && str2.length() != 0) {
                                    Object obj4 = operationList.length > 2 ? operationList[2] : null;
                                    if (obj4 != null && (!(obj4 instanceof String) || ((CharSequence) obj4).length() != 0)) {
                                        getLocalValueMap().put(str2, obj4);
                                        l.a(TAG, "[setValue] key=" + str2 + ", value=" + obj4 + ", cacheSize=" + getLocalValueMap().size(), new Object[0]);
                                    }
                                }
                            }
                            Result.constructor-impl(kotlin.l.a);
                            return null;
                        case 1967798203:
                            if (!str4.equals(KEY_GET_VALUE)) {
                                Result.constructor-impl(kotlin.l.a);
                                return null;
                            }
                            if (operationList.length > 1) {
                                Object obj5 = operationList[1];
                                if (obj5 instanceof String) {
                                    str3 = (String) obj5;
                                } else {
                                    str3 = null;
                                }
                            } else {
                                str3 = null;
                            }
                            if (str3 != null && str3.length() != 0) {
                                Object obj6 = getLocalValueMap().get(str3);
                                l.a(TAG, "[getValue] key=" + str3 + ", result=" + obj6 + ", allKeys=" + getLocalValueMap().keySet(), new Object[0]);
                                return obj6;
                            }
                            break;
                        case 2000058516:
                            if (!str4.equals(KEY_CART_TRACE_ID)) {
                                Result.constructor-impl(kotlin.l.a);
                                return null;
                            }
                            f fVarH2 = (pageViewModel == null || (bVarB5 = pageViewModel.B()) == null) ? null : bVarB5.h();
                            String strC = fVarH2 != null ? d.a.c(fVarH2) : null;
                            l.a(TAG, "[cart_trace_id] traceId=" + strC, new Object[0]);
                            return strC;
                        default:
                            Result.constructor-impl(kotlin.l.a);
                            return null;
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return null;
    }

    @NotNull
    public final WeakReference<PageViewModel> getViewModelRef() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1653148945") ? (WeakReference) iSurgeon.surgeon$dispatch("-1653148945", new Object[]{this}) : this.viewModelRef;
    }
}
