package com.alibaba.global.payment.sdk.viewmodel.base.page;

import com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import hk.c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.a;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class BasePageViewModel<Param> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f11180a = new Companion();

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final <T> void a(@NotNull final Iterator<? extends T> it, @NotNull final Map<String, Object> map, @NotNull final l<? super Map<String, ? extends Object>, kotlin.l> lVar, @NotNull final l<Object, kotlin.l> lVar2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "714670022")) {
                iSurgeon.surgeon$dispatch("714670022", new Object[]{this, it, map, lVar, lVar2});
                return;
            }
            i.f(it, "iterator");
            i.f(map, "collectMap");
            i.f(lVar, "nextAction");
            i.f(lVar2, "errorAction");
            if (!it.hasNext()) {
                lVar.invoke(map);
                return;
            }
            final T next = it.next();
            if (next instanceof c) {
                ((c) next).X(new p<Boolean, Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke(((Boolean) obj).booleanValue(), (Map<String, ? extends Object>) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(boolean z10, @Nullable Map<String, ? extends Object> map2) {
                        String str;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1849945720")) {
                            iSurgeon2.surgeon$dispatch("-1849945720", new Object[]{this, Boolean.valueOf(z10), map2});
                            return;
                        }
                        if (!z10) {
                            UnifyLog.e(PaymentPageViewModel.Y.a(), new String[]{androidx.core.util.c.a(new StringBuilder("model"), " collectData fail", next)});
                            lVar2.invoke((Object) null);
                            return;
                        }
                        if (map2 != null) {
                            LinkedHashMap linkedHashMapS = i0.s(map2);
                            Map<String, Object> map3 = map;
                            Object obj = linkedHashMapS.get("collectParams");
                            if (obj != null) {
                                if (obj instanceof Map) {
                                    Object linkedHashMap = map3.get("collectParams");
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        map3.put("collectParams", linkedHashMap);
                                    }
                                    kotlin.jvm.internal.p.c(linkedHashMap).putAll((Map) obj);
                                }
                                linkedHashMapS.remove("collectParams");
                            }
                            Object obj2 = linkedHashMapS.get("foldTitle");
                            if (obj2 != null) {
                                if (obj2 instanceof String) {
                                    Object obj3 = map3.get("foldTitle");
                                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                                    if (str2 == null || w.E(str2)) {
                                        str = (String) obj2;
                                    } else {
                                        str = str2 + ", " + obj2;
                                    }
                                    map3.put("foldTitle", str);
                                }
                                linkedHashMapS.remove("foldTitle");
                            }
                            map3.putAll(linkedHashMapS);
                        }
                        BasePageViewModel.f11180a.a(it, map, lVar, lVar2);
                    }
                });
            } else {
                a(it, map, lVar, lVar2);
            }
        }

        public final <T> void b(@NotNull final Iterator<? extends T> it, @NotNull final a<kotlin.l> aVar, @NotNull final l<Object, kotlin.l> lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1435514354")) {
                iSurgeon.surgeon$dispatch("-1435514354", new Object[]{this, it, aVar, lVar});
                return;
            }
            i.f(it, "iterator");
            i.f(aVar, "nextAction");
            i.f(lVar, "errorAction");
            if (!it.hasNext()) {
                aVar.invoke();
                return;
            }
            T next = it.next();
            if (next instanceof c) {
                ((c) next).V(new p<Boolean, Object, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteValidate$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke(((Boolean) obj).booleanValue(), obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(boolean z10, @Nullable Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-670643159")) {
                            iSurgeon2.surgeon$dispatch("-670643159", new Object[]{this, Boolean.valueOf(z10), obj});
                        } else if (z10) {
                            BasePageViewModel.f11180a.b(it, aVar, lVar);
                        } else {
                            lVar.invoke(obj);
                        }
                    }
                });
            } else {
                b(it, aVar, lVar);
            }
        }
    }
}
