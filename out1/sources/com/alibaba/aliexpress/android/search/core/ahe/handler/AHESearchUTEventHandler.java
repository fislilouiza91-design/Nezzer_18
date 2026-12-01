package com.alibaba.aliexpress.android.search.core.ahe.handler;

import a9.j;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.aliexpress.android.search.core.ahe.handler.AHESearchUTEventHandler;
import com.alibaba.aliexpress.android.search.core.ahe.srp.SrpAHEViewHolder;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.e;
import d61.f;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;
import rb.d;
import w8.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/handler/AHESearchUTEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHESearchUTEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AEUT = 32695093923L;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.core.ahe.handler.AHESearchUTEventHandler$a, reason: from kotlin metadata */
    @SourceDebugExtension({"SMAP\nAHESearchUTEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHESearchUTEventHandler.kt\ncom/alibaba/aliexpress/android/search/core/ahe/handler/AHESearchUTEventHandler$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n1855#2,2:139\n1855#2,2:141\n*S KotlinDebug\n*F\n+ 1 AHESearchUTEventHandler.kt\ncom/alibaba/aliexpress/android/search/core/ahe/handler/AHESearchUTEventHandler$Companion\n*L\n120#1:139,2\n127#1:141,2\n*E\n"})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable c cVar, @NotNull Object[] objArr, @Nullable AHERuntimeContext aHERuntimeContext) {
            a<?> aVarJ0;
            b searchResult;
            l<d, kotlin.l> lVarB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1191546792")) {
                iSurgeon.surgeon$dispatch("-1191546792", new Object[]{this, cVar, objArr, aHERuntimeContext});
                return;
            }
            try {
                Object obj = objArr[0];
                String bizType = null;
                String string = obj != null ? obj.toString() : null;
                Object obj2 = objArr[1];
                String string2 = obj2 != null ? obj2.toString() : null;
                Object obj3 = objArr[2];
                String string3 = obj3 != null ? obj3.toString() : null;
                Object obj4 = objArr.length > 3 ? objArr[3] : null;
                if (aHERuntimeContext == null) {
                    return;
                }
                Object tag = aHERuntimeContext.T().getTag(2131365169);
                r0 r0VarA0 = aHERuntimeContext.a0();
                if ((r0VarA0 instanceof qb.a) && (lVarB = ((qb.a) r0VarA0).b()) != null) {
                    lVarB.invoke(new d(SearchEventType.AHE_UT_EVENT_HANDLER, null, null, tag, string3, string2, string, obj4));
                }
                if (ya.a.f17282a.c() && !j.f85a.c()) {
                    SrpAHEViewHolder srpAHEViewHolder = tag instanceof SrpAHEViewHolder ? (SrpAHEViewHolder) tag : null;
                    if (srpAHEViewHolder != null && (aVarJ0 = srpAHEViewHolder.j0()) != null && (searchResult = aVarJ0.getSearchResult()) != null) {
                        bizType = searchResult.getBizType();
                    }
                    if (i.a(bizType, "productList")) {
                        b(aHERuntimeContext, string, string2, string3, obj4);
                        return;
                    }
                }
                wb0.a.a(aHERuntimeContext, string, string2, string3, obj4);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }

        public final void b(@Nullable AHERuntimeContext aHERuntimeContext, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1379680959")) {
                iSurgeon.surgeon$dispatch("-1379680959", new Object[]{this, aHERuntimeContext, str, str2, str3, obj});
                return;
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if ((aHERuntimeContext != null ? aHERuntimeContext.a0() : null) instanceof com.aliexpress.component.ahe.event.a) {
                    com.aliexpress.component.ahe.event.a aVarA0 = aHERuntimeContext.a0();
                    i.d(aVarA0, "null cannot be cast to non-null type com.aliexpress.component.ahe.event.AHEAEUserContext");
                    Map mapD = aVarA0.d();
                    i.e(mapD, "userContext.utParam");
                    linkedHashMap.putAll(mapD);
                }
                if (obj instanceof JSONObject) {
                    Set<String> setKeySet = ((JSONObject) obj).keySet();
                    i.e(setKeySet, "params.keys");
                    for (String str4 : setKeySet) {
                        if (str4 != null && ((JSONObject) obj).get(str4) != null) {
                            linkedHashMap.put(str4, String.valueOf(((JSONObject) obj).get(str4)));
                        }
                    }
                }
                if (obj instanceof Map) {
                    for (Object obj2 : ((Map) obj).keySet()) {
                        if (obj2 != null && ((Map) obj).get(obj2) != null) {
                            linkedHashMap.put(obj2.toString(), String.valueOf(((Map) obj).get(obj2)));
                        }
                    }
                }
                j.f85a.d(str, str2, str3, linkedHashMap);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object handleEvent$lambda$0(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext, f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958291410")) {
            return iSurgeon.surgeon$dispatch("-958291410", new Object[]{cVar, objArr, aHERuntimeContext, bVar});
        }
        i.f(objArr, "$args");
        INSTANCE.a(cVar, objArr, aHERuntimeContext);
        return null;
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(@Nullable final c event, @NotNull final Object[] args, @Nullable final AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885428500")) {
            iSurgeon.surgeon$dispatch("1885428500", new Object[]{this, event, args, runtimeContext});
        } else {
            i.f(args, "args");
            e.b().b(new f.a() { // from class: p8.a
                public final Object run(f.b bVar) {
                    return AHESearchUTEventHandler.handleEvent$lambda$0(event, args, runtimeContext, (f.e) bVar);
                }
            });
        }
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void prepareBindEventWithArgs(@NotNull Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264046482")) {
            iSurgeon.surgeon$dispatch("-264046482", new Object[]{this, args, runtimeContext});
            return;
        }
        i.f(args, "args");
        i.f(runtimeContext, "runtimeContext");
        super.prepareBindEventWithArgs(args, runtimeContext);
    }
}
