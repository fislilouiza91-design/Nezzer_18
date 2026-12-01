package w9;

import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.net.bean.error.ResultError;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR$\u0010\"\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR$\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b7\u00103\"\u0004\b8\u00105R0\u0010:\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010@\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b@\u0010\r\"\u0004\bB\u0010CR.\u0010F\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020E0D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00130Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R)\u0010b\u001a\u0014\u0012\u0004\u0012\u00020/\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0Y0`8\u0006¢\u0006\f\n\u0004\bb\u0010;\u001a\u0004\bc\u0010=R(\u0010e\u001a\b\u0012\u0004\u0012\u00020a0d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010r\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010\u0012\"\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR(\u0010z\u001a\b\u0012\u0002\b\u0003\u0018\u00010y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR&\u0010\u0080\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010s\u001a\u0005\b\u0081\u0001\u0010\u0012\"\u0005\b\u0082\u0001\u0010vR&\u0010\u0083\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010s\u001a\u0005\b\u0084\u0001\u0010\u0012\"\u0005\b\u0085\u0001\u0010vR(\u0010\u0086\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u00101\u001a\u0005\b\u0087\u0001\u00103\"\u0005\b\u0088\u0001\u00105R(\u0010\u0089\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u00101\u001a\u0005\b\u008a\u0001\u00103\"\u0005\b\u008b\u0001\u00105R*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0093\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u008e\u0001\u001a\u0006\b\u0094\u0001\u0010\u0090\u0001\"\u0006\b\u0095\u0001\u0010\u0092\u0001R+\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R&\u0010\u009c\u0001\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u00101\u001a\u0005\b\u009d\u0001\u00103\"\u0005\b\u009e\u0001\u00105R,\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R(\u0010¦\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u00101\u001a\u0005\b§\u0001\u00103\"\u0005\b¨\u0001\u00105R(\u0010©\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u00101\u001a\u0005\bª\u0001\u00103\"\u0005\b«\u0001\u00105¨\u0006¬\u0001"}, d2 = {"Lw9/b;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "Lcom/alibaba/aliexpress/android/search/core/net/bean/error/ResultError;", "error", "Lkotlin/l;", "setResultError", "(Lcom/alibaba/aliexpress/android/search/core/net/bean/error/ResultError;)V", "getResultError", "()Lcom/alibaba/aliexpress/android/search/core/net/bean/error/ResultError;", CodeInputView.EMPTY_TEXT, "isFailed", "()Z", "hasMore", "isFirstPage", CodeInputView.EMPTY_TEXT, "getCellsCount", "()I", "Lw9/a;", "bean", "viewMoreIndex", "addCell", "(Lw9/a;I)V", "Lcom/alibaba/fastjson/JSONObject;", "originData", "Lcom/alibaba/fastjson/JSONObject;", "getOriginData", "()Lcom/alibaba/fastjson/JSONObject;", "setOriginData", "(Lcom/alibaba/fastjson/JSONObject;)V", "pageInfo", "getPageInfo", "setPageInfo", "modsStyle", "getModsStyle", "setModsStyle", "Lcom/alibaba/fastjson/JSONArray;", "templates", "Lcom/alibaba/fastjson/JSONArray;", "getTemplates", "()Lcom/alibaba/fastjson/JSONArray;", "setTemplates", "(Lcom/alibaba/fastjson/JSONArray;)V", "mods", "getMods", "setMods", CodeInputView.EMPTY_TEXT, "researched", "Ljava/lang/String;", "getResearched", "()Ljava/lang/String;", "setResearched", "(Ljava/lang/String;)V", "finished", "getFinished", "setFinished", CodeInputView.EMPTY_TEXT, "pageTraceArgs", "Ljava/util/Map;", "getPageTraceArgs", "()Ljava/util/Map;", "setPageTraceArgs", "(Ljava/util/Map;)V", "isSuccess", "Z", "setSuccess", "(Z)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "aheTemplateMap", "Ljava/util/concurrent/ConcurrentHashMap;", "getAheTemplateMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "setAheTemplateMap", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "lastResult", "Lw9/b;", "getLastResult", "()Lw9/b;", "setLastResult", "(Lw9/b;)V", CodeInputView.EMPTY_TEXT, "cells", "Ljava/util/List;", "getCells", "()Ljava/util/List;", "setCells", "(Ljava/util/List;)V", CodeInputView.EMPTY_TEXT, "Lcom/aliexpress/anc/core/container/vm/n;", "models", "getModels", "Ljava/util/concurrent/CopyOnWriteArrayList;", "cellsAllData", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getCellsAllData", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setCellsAllData", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;", "listStyle", "Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;", "getListStyle", "()Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;", "setListStyle", "(Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;)V", "column", "I", "getColumn", "setColumn", "(I)V", "mResultError", "Lcom/alibaba/aliexpress/android/search/core/net/bean/error/ResultError;", "Ly9/b;", "dataSource", "Ly9/b;", "getDataSource", "()Ly9/b;", "setDataSource", "(Ly9/b;)V", "page", "getPage", "setPage", "spanCount", "getSpanCount", "setSpanCount", "pageName", "getPageName", "setPageName", AHESnapshotModel.KEY_BIZ_TYPE, "getBizType", "setBizType", CodeInputView.EMPTY_TEXT, "parseStartTime", "J", "getParseStartTime", "()J", "setParseStartTime", "(J)V", "parseEndTime", "getParseEndTime", "setParseEndTime", "showFeedback", "Ljava/lang/Boolean;", "getShowFeedback", "()Ljava/lang/Boolean;", "setShowFeedback", "(Ljava/lang/Boolean;)V", "feedbackStyle", "getFeedbackStyle", "setFeedbackStyle", "Lcom/ahe/android/hybridengine/x0;", "aheEngine", "Lcom/ahe/android/hybridengine/x0;", "getAheEngine", "()Lcom/ahe/android/hybridengine/x0;", "setAheEngine", "(Lcom/ahe/android/hybridengine/x0;)V", "currentId", "getCurrentId", "setCurrentId", "traceId", "getTraceId", "setTraceId", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private x0 aheEngine;

    @Nullable
    private String bizType;

    @Nullable
    private String currentId;

    @Nullable
    private y9.b<?> dataSource;

    @Nullable
    private String finished;
    private boolean isSuccess;

    @Nullable
    private b lastResult;

    @Nullable
    private ResultError mResultError;

    @Nullable
    private JSONObject mods;

    @Nullable
    private JSONObject modsStyle;

    @Nullable
    private JSONObject originData;

    @Nullable
    private JSONObject pageInfo;

    @Nullable
    private String pageName;

    @Nullable
    private Map<String, String> pageTraceArgs;
    private long parseEndTime;
    private long parseStartTime;

    @Nullable
    private RecyclerView recyclerView;

    @Nullable
    private String researched;

    @Nullable
    private Boolean showFeedback;

    @Nullable
    private JSONArray templates;

    @Nullable
    private String traceId;

    @NotNull
    private ConcurrentHashMap<String, AHETemplateItem> aheTemplateMap = new ConcurrentHashMap<>();

    @NotNull
    private List<a> cells = new ArrayList();

    @NotNull
    private final Map<String, List<n>> models = new LinkedHashMap();

    @NotNull
    private CopyOnWriteArrayList<n> cellsAllData = new CopyOnWriteArrayList<>();

    @NotNull
    private ListStyle listStyle = ListStyle.WATERFALL;
    private int column = 2;
    private int page = 1;
    private int spanCount = 2;

    @NotNull
    private String feedbackStyle = CodeInputView.EMPTY_TEXT;

    public final void addCell(@NotNull a bean, int viewMoreIndex) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313975576")) {
            iSurgeon.surgeon$dispatch("-313975576", new Object[]{this, bean, Integer.valueOf(viewMoreIndex)});
            return;
        }
        i.f(bean, "bean");
        if (viewMoreIndex <= 0) {
            viewMoreIndex = 0;
        }
        int size = this.cells.size();
        if (size <= viewMoreIndex) {
            viewMoreIndex = size;
        }
        this.cells.add(viewMoreIndex, bean);
    }

    @Nullable
    public final x0 getAheEngine() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124670411") ? (x0) iSurgeon.surgeon$dispatch("-2124670411", new Object[]{this}) : this.aheEngine;
    }

    @NotNull
    public final ConcurrentHashMap<String, AHETemplateItem> getAheTemplateMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773943336") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("1773943336", new Object[]{this}) : this.aheTemplateMap;
    }

    @Nullable
    public final String getBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2029717893") ? (String) iSurgeon.surgeon$dispatch("2029717893", new Object[]{this}) : this.bizType;
    }

    @NotNull
    public final List<a> getCells() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1449480432") ? (List) iSurgeon.surgeon$dispatch("-1449480432", new Object[]{this}) : this.cells;
    }

    @NotNull
    public final CopyOnWriteArrayList<n> getCellsAllData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "61794005") ? (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("61794005", new Object[]{this}) : this.cellsAllData;
    }

    public int getCellsCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1873727881") ? ((Integer) iSurgeon.surgeon$dispatch("-1873727881", new Object[]{this})).intValue() : this.cells.size();
    }

    public final int getColumn() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1549507295") ? ((Integer) iSurgeon.surgeon$dispatch("1549507295", new Object[]{this})).intValue() : this.column;
    }

    @Nullable
    public final String getCurrentId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "317222476") ? (String) iSurgeon.surgeon$dispatch("317222476", new Object[]{this}) : this.currentId;
    }

    @Nullable
    public final y9.b<?> getDataSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2063695386") ? (y9.b) iSurgeon.surgeon$dispatch("-2063695386", new Object[]{this}) : this.dataSource;
    }

    @NotNull
    public final String getFeedbackStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059687292") ? (String) iSurgeon.surgeon$dispatch("-1059687292", new Object[]{this}) : this.feedbackStyle;
    }

    @Nullable
    public final String getFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1263951248") ? (String) iSurgeon.surgeon$dispatch("1263951248", new Object[]{this}) : this.finished;
    }

    @Nullable
    public final b getLastResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1848712878") ? (b) iSurgeon.surgeon$dispatch("1848712878", new Object[]{this}) : this.lastResult;
    }

    @NotNull
    public final ListStyle getListStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1681514982") ? (ListStyle) iSurgeon.surgeon$dispatch("1681514982", new Object[]{this}) : this.listStyle;
    }

    @NotNull
    public final Map<String, List<n>> getModels() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2067272589") ? (Map) iSurgeon.surgeon$dispatch("2067272589", new Object[]{this}) : this.models;
    }

    @Nullable
    public final JSONObject getMods() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1148143343") ? (JSONObject) iSurgeon.surgeon$dispatch("-1148143343", new Object[]{this}) : this.mods;
    }

    @Nullable
    public final JSONObject getModsStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1614019176") ? (JSONObject) iSurgeon.surgeon$dispatch("1614019176", new Object[]{this}) : this.modsStyle;
    }

    @Nullable
    public final JSONObject getOriginData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1748585294") ? (JSONObject) iSurgeon.surgeon$dispatch("-1748585294", new Object[]{this}) : this.originData;
    }

    public final int getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-156183482") ? ((Integer) iSurgeon.surgeon$dispatch("-156183482", new Object[]{this})).intValue() : this.page;
    }

    @Nullable
    public final JSONObject getPageInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1707648795") ? (JSONObject) iSurgeon.surgeon$dispatch("-1707648795", new Object[]{this}) : this.pageInfo;
    }

    @Nullable
    public final String getPageName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1736992040") ? (String) iSurgeon.surgeon$dispatch("-1736992040", new Object[]{this}) : this.pageName;
    }

    @Nullable
    public final Map<String, String> getPageTraceArgs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-477038870") ? (Map) iSurgeon.surgeon$dispatch("-477038870", new Object[]{this}) : this.pageTraceArgs;
    }

    public final long getParseEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1911741441") ? ((Long) iSurgeon.surgeon$dispatch("1911741441", new Object[]{this})).longValue() : this.parseEndTime;
    }

    public final long getParseStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2083294566") ? ((Long) iSurgeon.surgeon$dispatch("-2083294566", new Object[]{this})).longValue() : this.parseStartTime;
    }

    @Nullable
    public final RecyclerView getRecyclerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1758865691") ? (RecyclerView) iSurgeon.surgeon$dispatch("-1758865691", new Object[]{this}) : this.recyclerView;
    }

    @Nullable
    public final String getResearched() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-264449064") ? (String) iSurgeon.surgeon$dispatch("-264449064", new Object[]{this}) : this.researched;
    }

    @Nullable
    public final ResultError getResultError() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "848442130") ? (ResultError) iSurgeon.surgeon$dispatch("848442130", new Object[]{this}) : this.mResultError;
    }

    @Nullable
    public final Boolean getShowFeedback() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "166328541") ? (Boolean) iSurgeon.surgeon$dispatch("166328541", new Object[]{this}) : this.showFeedback;
    }

    public final int getSpanCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-60937290") ? ((Integer) iSurgeon.surgeon$dispatch("-60937290", new Object[]{this})).intValue() : this.spanCount;
    }

    @Nullable
    public final JSONArray getTemplates() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-680805265") ? (JSONArray) iSurgeon.surgeon$dispatch("-680805265", new Object[]{this}) : this.templates;
    }

    @Nullable
    public final String getTraceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "366583896") ? (String) iSurgeon.surgeon$dispatch("366583896", new Object[]{this}) : this.traceId;
    }

    public final boolean hasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1412200947") ? ((Boolean) iSurgeon.surgeon$dispatch("-1412200947", new Object[]{this})).booleanValue() : true ^ i.a(this.finished, "true");
    }

    public final boolean isFailed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1454679663") ? ((Boolean) iSurgeon.surgeon$dispatch("1454679663", new Object[]{this})).booleanValue() : true ^ this.isSuccess;
    }

    public final boolean isFirstPage() {
        y9.b<?> bVar;
        y9.b<?> bVar2;
        y9.b<?> bVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393151865")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1393151865", new Object[]{this})).booleanValue();
        }
        if (!this.isSuccess || (((bVar2 = this.dataSource) == null || bVar2.j() != 1) && ((bVar3 = this.dataSource) == null || bVar3.j() != 0))) {
            return (this.isSuccess || (bVar = this.dataSource) == null || bVar.j() != 0) ? false : true;
        }
        return true;
    }

    public final boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "847896227") ? ((Boolean) iSurgeon.surgeon$dispatch("847896227", new Object[]{this})).booleanValue() : this.isSuccess;
    }

    public final void setAheEngine(@Nullable x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112559657")) {
            iSurgeon.surgeon$dispatch("112559657", new Object[]{this, x0Var});
        } else {
            this.aheEngine = x0Var;
        }
    }

    public final void setAheTemplateMap(@NotNull ConcurrentHashMap<String, AHETemplateItem> concurrentHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387658818")) {
            iSurgeon.surgeon$dispatch("1387658818", new Object[]{this, concurrentHashMap});
        } else {
            i.f(concurrentHashMap, "<set-?>");
            this.aheTemplateMap = concurrentHashMap;
        }
    }

    public final void setBizType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175458961")) {
            iSurgeon.surgeon$dispatch("1175458961", new Object[]{this, str});
        } else {
            this.bizType = str;
        }
    }

    public final void setCells(@NotNull List<a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339874388")) {
            iSurgeon.surgeon$dispatch("339874388", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.cells = list;
        }
    }

    public final void setCellsAllData(@NotNull CopyOnWriteArrayList<n> copyOnWriteArrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118690657")) {
            iSurgeon.surgeon$dispatch("118690657", new Object[]{this, copyOnWriteArrayList});
        } else {
            i.f(copyOnWriteArrayList, "<set-?>");
            this.cellsAllData = copyOnWriteArrayList;
        }
    }

    public final void setColumn(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564246947")) {
            iSurgeon.surgeon$dispatch("1564246947", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.column = i10;
        }
    }

    public final void setCurrentId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721242710")) {
            iSurgeon.surgeon$dispatch("-721242710", new Object[]{this, str});
        } else {
            this.currentId = str;
        }
    }

    public final void setDataSource(@Nullable y9.b<?> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1426162904")) {
            iSurgeon.surgeon$dispatch("-1426162904", new Object[]{this, bVar});
        } else {
            this.dataSource = bVar;
        }
    }

    public final void setFeedbackStyle(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359231374")) {
            iSurgeon.surgeon$dispatch("-359231374", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.feedbackStyle = str;
        }
    }

    public final void setFinished(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "645455182")) {
            iSurgeon.surgeon$dispatch("645455182", new Object[]{this, str});
        } else {
            this.finished = str;
        }
    }

    public final void setLastResult(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657534540")) {
            iSurgeon.surgeon$dispatch("1657534540", new Object[]{this, bVar});
        } else {
            this.lastResult = bVar;
        }
    }

    public final void setListStyle(@NotNull ListStyle listStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742369184")) {
            iSurgeon.surgeon$dispatch("1742369184", new Object[]{this, listStyle});
        } else {
            i.f(listStyle, "<set-?>");
            this.listStyle = listStyle;
        }
    }

    public final void setMods(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726721493")) {
            iSurgeon.surgeon$dispatch("-726721493", new Object[]{this, jSONObject});
        } else {
            this.mods = jSONObject;
        }
    }

    public final void setModsStyle(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159566564")) {
            iSurgeon.surgeon$dispatch("-1159566564", new Object[]{this, jSONObject});
        } else {
            this.modsStyle = jSONObject;
        }
    }

    public final void setOriginData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164272726")) {
            iSurgeon.surgeon$dispatch("-1164272726", new Object[]{this, jSONObject});
        } else {
            this.originData = jSONObject;
        }
    }

    public final void setPage(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635270628")) {
            iSurgeon.surgeon$dispatch("-635270628", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.page = i10;
        }
    }

    public final void setPageInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1920659241")) {
            iSurgeon.surgeon$dispatch("-1920659241", new Object[]{this, jSONObject});
        } else {
            this.pageInfo = jSONObject;
        }
    }

    public final void setPageName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105493766")) {
            iSurgeon.surgeon$dispatch("2105493766", new Object[]{this, str});
        } else {
            this.pageName = str;
        }
    }

    public final void setPageTraceArgs(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674362596")) {
            iSurgeon.surgeon$dispatch("1674362596", new Object[]{this, map});
        } else {
            this.pageTraceArgs = map;
        }
    }

    public final void setParseEndTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885712739")) {
            iSurgeon.surgeon$dispatch("1885712739", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.parseEndTime = j10;
        }
    }

    public final void setParseStartTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916347670")) {
            iSurgeon.surgeon$dispatch("-1916347670", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.parseStartTime = j10;
        }
    }

    public final void setRecyclerView(@Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196406661")) {
            iSurgeon.surgeon$dispatch("196406661", new Object[]{this, recyclerView});
        } else {
            this.recyclerView = recyclerView;
        }
    }

    public final void setResearched(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717869818")) {
            iSurgeon.surgeon$dispatch("-1717869818", new Object[]{this, str});
        } else {
            this.researched = str;
        }
    }

    public final void setResultError(@NotNull ResultError error) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097730172")) {
            iSurgeon.surgeon$dispatch("2097730172", new Object[]{this, error});
            return;
        }
        i.f(error, "error");
        this.isSuccess = false;
        this.mResultError = error;
    }

    public final void setShowFeedback(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976634375")) {
            iSurgeon.surgeon$dispatch("-976634375", new Object[]{this, bool});
        } else {
            this.showFeedback = bool;
        }
    }

    public final void setSpanCount(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574498324")) {
            iSurgeon.surgeon$dispatch("574498324", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.spanCount = i10;
        }
    }

    public final void setSuccess(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864267075")) {
            iSurgeon.surgeon$dispatch("864267075", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isSuccess = z10;
        }
    }

    public final void setTemplates(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650505693")) {
            iSurgeon.surgeon$dispatch("-1650505693", new Object[]{this, jSONArray});
        } else {
            this.templates = jSONArray;
        }
    }

    public final void setTraceId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157912606")) {
            iSurgeon.surgeon$dispatch("1157912606", new Object[]{this, str});
        } else {
            this.traceId = str;
        }
    }
}
