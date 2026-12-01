package com.alibaba.global.payment.sdk.viewmodel.base.page;

import com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.common.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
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
    public static final Companion f13291a = new Companion();

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final <T> void a(@NotNull final Iterator<? extends T> iterator, @NotNull final Map<String, Object> collectMap, @NotNull final l<? super Map<String, ? extends Object>, kotlin.l> nextAction, @NotNull final l<Object, kotlin.l> errorAction) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "714670022")) {
                iSurgeon.surgeon$dispatch("714670022", new Object[]{this, iterator, collectMap, nextAction, errorAction});
                return;
            }
            i.f(iterator, "iterator");
            i.f(collectMap, "collectMap");
            i.f(nextAction, "nextAction");
            i.f(errorAction, "errorAction");
            if (!iterator.hasNext()) {
                nextAction.invoke(collectMap);
                return;
            }
            final T next = iterator.next();
            if (next instanceof c) {
                ((c) next).X(new p<Boolean, Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kv1.p
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ kotlin.l mo0invoke(Boolean bool, Map<String, ? extends Object> map) {
                        invoke(bool.booleanValue(), map);
                        return kotlin.l.f58020a;
                    }

                    public final void invoke(boolean z12, @Nullable Map<String, ? extends Object> map) {
                        String str;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1849945720")) {
                            iSurgeon2.surgeon$dispatch("-1849945720", new Object[]{this, Boolean.valueOf(z12), map});
                            return;
                        }
                        if (!z12) {
                            UnifyLog.e(PaymentPageViewModel.Y.a(), androidx.core.util.c.a(new StringBuilder(Constants.KEY_MODEL), " collectData fail", next));
                            errorAction.invoke(null);
                            return;
                        }
                        if (map != null) {
                            LinkedHashMap linkedHashMapS = i0.s(map);
                            Map<String, Object> map2 = collectMap;
                            Object obj = linkedHashMapS.get("collectParams");
                            if (obj != null) {
                                if (obj instanceof Map) {
                                    Object linkedHashMap = map2.get("collectParams");
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        map2.put("collectParams", linkedHashMap);
                                    }
                                    kotlin.jvm.internal.p.c(linkedHashMap).putAll((Map) obj);
                                }
                                linkedHashMapS.remove("collectParams");
                            }
                            Object obj2 = linkedHashMapS.get("foldTitle");
                            if (obj2 != null) {
                                if (obj2 instanceof String) {
                                    Object obj3 = map2.get("foldTitle");
                                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                                    if (str2 == null || w.E(str2)) {
                                        str = (String) obj2;
                                    } else {
                                        str = str2 + AVFSCacheConstants.COMMA_SEP + obj2;
                                    }
                                    map2.put("foldTitle", str);
                                }
                                linkedHashMapS.remove("foldTitle");
                            }
                            map2.putAll(linkedHashMapS);
                        }
                        BasePageViewModel.f13291a.a(iterator, collectMap, nextAction, errorAction);
                    }
                });
            } else {
                a(iterator, collectMap, nextAction, errorAction);
            }
        }

        public final <T> void b(@NotNull final Iterator<? extends T> iterator, @NotNull final a<kotlin.l> nextAction, @NotNull final l<Object, kotlin.l> errorAction) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1435514354")) {
                iSurgeon.surgeon$dispatch("-1435514354", new Object[]{this, iterator, nextAction, errorAction});
                return;
            }
            i.f(iterator, "iterator");
            i.f(nextAction, "nextAction");
            i.f(errorAction, "errorAction");
            if (!iterator.hasNext()) {
                nextAction.invoke();
                return;
            }
            T next = iterator.next();
            if (next instanceof c) {
                ((c) next).V(new p<Boolean, Object, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteValidate$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kv1.p
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ kotlin.l mo0invoke(Boolean bool, Object obj) {
                        invoke(bool.booleanValue(), obj);
                        return kotlin.l.f58020a;
                    }

                    public final void invoke(boolean z12, @Nullable Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-670643159")) {
                            iSurgeon2.surgeon$dispatch("-670643159", new Object[]{this, Boolean.valueOf(z12), obj});
                        } else if (z12) {
                            BasePageViewModel.f13291a.b(iterator, nextAction, errorAction);
                        } else {
                            errorAction.invoke(obj);
                        }
                    }
                });
            } else {
                b(iterator, nextAction, errorAction);
            }
        }
    }
}
