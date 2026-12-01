package com.alibaba.aliexpress.android.search.recommend.core;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.skeleton.SearchSkeletonDelegate;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001SB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018Jc\u0010$\u001a\u00020\u000b2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010\"2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\u000fJ\u0017\u0010)\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010+¢\u0006\u0004\b,\u0010\rJ\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\u000fJ\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100.¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b5\u00104J\u0015\u00106\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b6\u00107J\u001b\u00108\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\b8\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR8\u0010J\u001a&\u0012\f\u0012\n H*\u0004\u0018\u00010\u00100\u0010 H*\u0012\u0012\f\u0012\n H*\u0004\u0018\u00010\u00100\u0010\u0018\u00010I0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/alibaba/aliexpress/android/search/recommend/core/RecommendDAICacheHelper;", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, AHESnapshotModel.KEY_BIZ_TYPE, "Ll8/a;", "searchAdapter", "<init>", "(Ljava/lang/String;Ll8/a;)V", CodeInputView.EMPTY_TEXT, "Lr8/c;", "cells", "Lkotlin/l;", "filterRepeatedCell", "(Ljava/util/List;)V", "removeCellInPageIndex", "()V", "Lw9/a;", "cell", "getProductId", "(Lw9/a;)Ljava/lang/String;", "newCellProductId", "isRepeated", "(Ljava/lang/String;)Lw9/a;", "findRepeatCells", "(Lw9/a;)Lw9/a;", CodeInputView.EMPTY_TEXT, "params", CodeInputView.EMPTY_TEXT, "page", "Lcom/aliexpress/service/utils/concurrent/FixedSizeBlockingDeque;", "Llb0/b;", "qpClickItemQueue", "Lja/a;", "exposureItemQueue", "Lcom/aliexpress/anc/core/container/ANCContainerView;", "ancContainerView", "start", "(Ljava/util/Map;ILcom/aliexpress/service/utils/concurrent/FixedSizeBlockingDeque;Lcom/aliexpress/service/utils/concurrent/FixedSizeBlockingDeque;Lcom/aliexpress/anc/core/container/ANCContainerView;Ljava/util/List;)V", "destroy", "Lia/d;", "result", "requestResult", "(Lia/d;)V", CodeInputView.EMPTY_TEXT, "reset", "clear", CodeInputView.EMPTY_TEXT, "getCacheCells", "()Ljava/util/Collection;", "key", "value", "addExtraParam", "(Ljava/lang/String;Ljava/lang/String;)V", "addTppParam", "removeCell", "(Lw9/a;)V", "mergeCell", "Ljava/lang/String;", "getBizType", "()Ljava/lang/String;", "Ll8/a;", "getSearchAdapter", "()Ll8/a;", CodeInputView.EMPTY_TEXT, "needRefresh", "Z", "MAX_SIZE", "I", "Lm9/a;", "cacheDatasource", "Lm9/a;", CodeInputView.EMPTY_TEXT, "kotlin.jvm.PlatformType", CodeInputView.EMPTY_TEXT, "cacheSet", "Ljava/util/Set;", "Lcom/alibaba/aliexpress/android/search/recommend/net/b;", "mSearchParser$delegate", "Lkotlin/e;", "getMSearchParser", "()Lcom/alibaba/aliexpress/android/search/recommend/net/b;", "mSearchParser", "Companion", "a", "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendDAICacheHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendDAICacheHelper.kt\ncom/alibaba/aliexpress/android/search/recommend/core/RecommendDAICacheHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n1855#2,2:373\n1855#2,2:375\n*S KotlinDebug\n*F\n+ 1 RecommendDAICacheHelper.kt\ncom/alibaba/aliexpress/android/search/recommend/core/RecommendDAICacheHelper\n*L\n307#1:373,2\n327#1:375,2\n*E\n"})
public final class RecommendDAICacheHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String FROM_DAI_REQUEST = "fromDaiRequest";
    private final int MAX_SIZE;

    @NotNull
    private final String bizType;

    @NotNull
    private final m9.a cacheDatasource;
    private final Set<w9.a> cacheSet;

    /* JADX INFO: renamed from: mSearchParser$delegate, reason: from kotlin metadata */
    @NotNull
    private final kotlin.e mSearchParser;
    private boolean needRefresh;

    @NotNull
    private final l8.a searchAdapter;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.recommend.core.RecommendDAICacheHelper$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<w9.a> a(@Nullable ANCContainerView aNCContainerView, @NotNull List<? extends w9.a> list) {
            int i10;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "460371777")) {
                return (List) iSurgeon.surgeon$dispatch("460371777", new Object[]{this, aNCContainerView, list});
            }
            ArrayList arrayList = new ArrayList();
            if (aNCContainerView != null) {
                try {
                    int iFindLastVisibleItemPos = aNCContainerView.findLastVisibleItemPos();
                    aNCContainerView.getAdapterHelper().g().s().size();
                    int iIndexOf = list.indexOf((dt.a) aNCContainerView.getAdapterHelper().g().s().get(iFindLastVisibleItemPos));
                    if (iIndexOf > 0 && (i10 = iIndexOf + 1) < list.size()) {
                        int size = list.size();
                        for (i10 = iIndexOf + 1; i10 < size; i10++) {
                            w9.a aVar = list.get(i10);
                            if (aVar instanceof SearchSkeletonDelegate.a) {
                                break;
                            }
                            arrayList.add(aVar);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return arrayList;
        }

        @NotNull
        public final String b(@NotNull List<? extends w9.a> list) {
            JSONObject model;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1693783459")) {
                return (String) iSurgeon.surgeon$dispatch("-1693783459", new Object[]{this, list});
            }
            kotlin.jvm.internal.i.f(list, "unExposureCells");
            StringBuilder sb2 = new StringBuilder();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                w9.a aVar = list.get(i10);
                if (!(aVar instanceof r8.c) || (aVar instanceof SearchSkeletonDelegate.a)) {
                    break;
                }
                if (i10 != 0) {
                    sb2.append(";");
                }
                r8.c cVar = (r8.c) aVar;
                String string = null;
                if (cVar.N0() != null) {
                    AHEListBean aHEListBeanN0 = cVar.N0();
                    if (aHEListBeanN0 != null && (model = aHEListBeanN0.getModel()) != null) {
                        string = model.getString("productId");
                    }
                    if (string == null) {
                        string = CodeInputView.EMPTY_TEXT;
                    }
                    sb2.append(string);
                } else {
                    AHEListBean aHEListBeanN1 = cVar.N0();
                    if ((aHEListBeanN1 != null ? aHEListBeanN1.getItemId() : null) != null) {
                        AHEListBean aHEListBeanN2 = cVar.N0();
                        sb2.append(aHEListBeanN2 != null ? aHEListBeanN2.getItemId() : null);
                    }
                }
            }
            String string2 = sb2.toString();
            kotlin.jvm.internal.i.e(string2, "builder.toString()");
            return string2;
        }
    }

    public static final class b implements u9.b<ia.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1604169377")) {
                iSurgeon.surgeon$dispatch("-1604169377", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
                return;
            }
            if (jSONObject != null) {
                jSONObject.put(RecommendDAICacheHelper.FROM_DAI_REQUEST, "true");
            }
            RecommendDAICacheHelper recommendDAICacheHelper = RecommendDAICacheHelper.this;
            recommendDAICacheHelper.requestResult(recommendDAICacheHelper.getMSearchParser().h(jSONObject));
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            ia.d dVar = (ia.d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1351920553")) {
                iSurgeon.surgeon$dispatch("1351920553", new Object[]{this, dVar});
            } else {
                u9.b.a.c(this, dVar);
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "990621882")) {
                iSurgeon.surgeon$dispatch("990621882", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    public RecommendDAICacheHelper(@NotNull String str, @NotNull l8.a aVar) {
        kotlin.jvm.internal.i.f(str, AHESnapshotModel.KEY_BIZ_TYPE);
        kotlin.jvm.internal.i.f(aVar, "searchAdapter");
        this.bizType = str;
        this.searchAdapter = aVar;
        this.needRefresh = true;
        this.MAX_SIZE = 40;
        m9.a aVar2 = new m9.a();
        aVar2.f14691t = new HashMap();
        aVar2.f14692u = new HashMap();
        aVar2.f14696y = 0;
        aVar2.f14689r = str;
        this.cacheDatasource = aVar2;
        this.cacheSet = Collections.synchronizedSet(new HashSet());
        this.mSearchParser = kotlin.f.b(new kv1.a<com.alibaba.aliexpress.android.search.recommend.net.b>() { // from class: com.alibaba.aliexpress.android.search.recommend.core.RecommendDAICacheHelper$mSearchParser$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.alibaba.aliexpress.android.search.recommend.net.b m147invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-929965584") ? (com.alibaba.aliexpress.android.search.recommend.net.b) iSurgeon.surgeon$dispatch("-929965584", new Object[]{this}) : new com.alibaba.aliexpress.android.search.recommend.net.b(new mb.b(this.this$0.getSearchAdapter()), null, this.this$0.getBizType(), null, null, this.this$0.getSearchAdapter());
            }
        });
    }

    private final void filterRepeatedCell(List<? extends r8.c> cells) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35168620")) {
            iSurgeon.surgeon$dispatch("-35168620", new Object[]{this, cells});
            return;
        }
        List<? extends r8.c> list = cells;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.cacheSet.isEmpty()) {
            this.cacheSet.addAll(list);
            return;
        }
        for (r8.c cVar : cells) {
            if (cVar != null) {
                String productId = getProductId(cVar);
                if (!TextUtils.isEmpty(productId)) {
                    w9.a aVarIsRepeated = isRepeated(productId);
                    if (aVarIsRepeated != null) {
                        this.cacheSet.remove(aVarIsRepeated);
                    }
                    if (this.cacheSet.size() >= this.MAX_SIZE) {
                        removeCellInPageIndex();
                    }
                    if (this.cacheSet.size() < this.MAX_SIZE) {
                        this.cacheSet.add(cVar);
                    }
                }
            }
        }
    }

    private final w9.a findRepeatCells(w9.a cell) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448133952")) {
            return (w9.a) iSurgeon.surgeon$dispatch("1448133952", new Object[]{this, cell});
        }
        String productId = getProductId(cell);
        if (TextUtils.isEmpty(productId)) {
            return null;
        }
        Set<w9.a> set = this.cacheSet;
        kotlin.jvm.internal.i.e(set, "cacheSet");
        for (w9.a aVar : set) {
            kotlin.jvm.internal.i.e(aVar, "cacheCell");
            if (productId.equals(getProductId(aVar))) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.alibaba.aliexpress.android.search.recommend.net.b getMSearchParser() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1846054568") ? (com.alibaba.aliexpress.android.search.recommend.net.b) iSurgeon.surgeon$dispatch("-1846054568", new Object[]{this}) : (com.alibaba.aliexpress.android.search.recommend.net.b) this.mSearchParser.getValue();
    }

    private final String getProductId(w9.a cell) {
        JSONObject model;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2057587511")) {
            return (String) iSurgeon.surgeon$dispatch("2057587511", new Object[]{this, cell});
        }
        if (!(cell.getBean() instanceof AHEListBean)) {
            return CodeInputView.EMPTY_TEXT;
        }
        BaseSearchBean bean = cell.getBean();
        String string = null;
        AHEListBean aHEListBean = bean instanceof AHEListBean ? (AHEListBean) bean : null;
        if (aHEListBean != null && (model = aHEListBean.getModel()) != null) {
            string = model.getString("productId");
        }
        return string == null ? CodeInputView.EMPTY_TEXT : string;
    }

    private final w9.a isRepeated(String newCellProductId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102553727")) {
            return (w9.a) iSurgeon.surgeon$dispatch("2102553727", new Object[]{this, newCellProductId});
        }
        for (w9.a aVar : this.cacheSet) {
            kotlin.jvm.internal.i.e(aVar, "cell");
            String productId = getProductId(aVar);
            if (!TextUtils.isEmpty(productId) && kotlin.jvm.internal.i.a(newCellProductId, productId)) {
                return aVar;
            }
        }
        return null;
    }

    private final void removeCellInPageIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407725317")) {
            iSurgeon.surgeon$dispatch("-1407725317", new Object[]{this});
            return;
        }
        w9.a aVar = null;
        for (w9.a aVar2 : this.cacheSet) {
            if (aVar != null) {
                if ((aVar2 instanceof r8.c) && (aVar instanceof r8.c)) {
                    AHEListBean aHEListBeanN0 = ((r8.c) aVar2).N0();
                    int pageNo = aHEListBeanN0 != null ? aHEListBeanN0.getPageNo() : 0;
                    r8.c cVar = (r8.c) aVar;
                    AHEListBean aHEListBeanN1 = cVar.N0();
                    int pageNo2 = aHEListBeanN1 != null ? aHEListBeanN1.getPageNo() : 0;
                    AHEListBean aHEListBeanN2 = cVar.N0();
                    int pagePos = aHEListBeanN2 != null ? aHEListBeanN2.getPagePos() : 0;
                    AHEListBean aHEListBeanN3 = cVar.N0();
                    int pagePos2 = aHEListBeanN3 != null ? aHEListBeanN3.getPagePos() : 0;
                    if (pageNo > pageNo2 || (pageNo == pageNo2 && pagePos >= pagePos2)) {
                    }
                }
            }
            aVar = aVar2;
        }
        if (aVar != null) {
            this.cacheSet.remove(aVar);
        }
    }

    public final void addExtraParam(@NotNull String key, @Nullable String value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067875305")) {
            iSurgeon.surgeon$dispatch("2067875305", new Object[]{this, key, value});
        } else {
            kotlin.jvm.internal.i.f(key, "key");
            this.cacheDatasource.Q(key, value);
        }
    }

    public final void addTppParam(@NotNull String key, @Nullable String value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909030771")) {
            iSurgeon.surgeon$dispatch("-1909030771", new Object[]{this, key, value});
        } else {
            kotlin.jvm.internal.i.f(key, "key");
            this.cacheDatasource.R(key, value);
        }
    }

    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096681606")) {
            iSurgeon.surgeon$dispatch("2096681606", new Object[]{this});
        } else {
            this.needRefresh = true;
            this.cacheSet.clear();
        }
    }

    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477720519")) {
            iSurgeon.surgeon$dispatch("-1477720519", new Object[]{this});
        } else {
            this.cacheDatasource.b();
        }
    }

    @NotNull
    public final String getBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1944017664") ? (String) iSurgeon.surgeon$dispatch("-1944017664", new Object[]{this}) : this.bizType;
    }

    @NotNull
    public final Collection<w9.a> getCacheCells() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916461209")) {
            return (Collection) iSurgeon.surgeon$dispatch("916461209", new Object[]{this});
        }
        Set<w9.a> set = this.cacheSet;
        kotlin.jvm.internal.i.e(set, "cacheSet");
        return set;
    }

    @NotNull
    public final l8.a getSearchAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1745511545") ? (l8.a) iSurgeon.surgeon$dispatch("-1745511545", new Object[]{this}) : this.searchAdapter;
    }

    public final void mergeCell(@NotNull List<? extends w9.a> cells) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "678427626")) {
            iSurgeon.surgeon$dispatch("678427626", new Object[]{this, cells});
        } else {
            kotlin.jvm.internal.i.f(cells, "cells");
            this.cacheSet.addAll(cells);
        }
    }

    public final void removeCell(@NotNull w9.a cell) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892745097")) {
            iSurgeon.surgeon$dispatch("-892745097", new Object[]{this, cell});
        } else {
            kotlin.jvm.internal.i.f(cell, "cell");
            this.cacheSet.remove(cell);
        }
    }

    public final void requestResult(@Nullable ia.d result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184940863")) {
            iSurgeon.surgeon$dispatch("-1184940863", new Object[]{this, result});
            return;
        }
        this.needRefresh = false;
        if (result != null) {
            try {
                if (result.getCells().size() > 0) {
                    List<w9.a> cells = result.getCells();
                    if (!(cells instanceof List)) {
                        cells = null;
                    }
                    filterRepeatedCell(cells);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void reset(@Nullable List<w9.a> cells) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492734155")) {
            iSurgeon.surgeon$dispatch("-492734155", new Object[]{this, cells});
            return;
        }
        if (cells != null) {
            Iterator<T> it = cells.iterator();
            while (it.hasNext()) {
                w9.a aVarFindRepeatCells = findRepeatCells((w9.a) it.next());
                if (aVarFindRepeatCells != null) {
                    this.cacheSet.remove(aVarFindRepeatCells);
                }
            }
        }
        this.needRefresh = true;
    }

    public final void start(@Nullable Map<String, String> params, int page, @Nullable FixedSizeBlockingDeque<lb0.b> qpClickItemQueue, @Nullable FixedSizeBlockingDeque<ja.a> exposureItemQueue, @Nullable ANCContainerView ancContainerView, @NotNull List<? extends w9.a> cells) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601232281")) {
            iSurgeon.surgeon$dispatch("1601232281", new Object[]{this, params, Integer.valueOf(page), qpClickItemQueue, exposureItemQueue, ancContainerView, cells});
            return;
        }
        kotlin.jvm.internal.i.f(cells, "cells");
        if ("appJustForYouNew".equals(this.bizType)) {
            Companion companion = INSTANCE;
            List<w9.a> listA = companion.a(ancContainerView, cells);
            if (!this.needRefresh || cells.isEmpty()) {
                return;
            }
            this.cacheDatasource.V(params, page, qpClickItemQueue, exposureItemQueue, companion.b(listA));
            this.cacheDatasource.E(new b());
            this.cacheDatasource.e();
        }
    }
}
