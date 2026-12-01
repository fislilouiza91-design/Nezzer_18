package com.alibaba.aliexpress.android.search.core.ahe.srp;

import android.text.TextUtils;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.BaseSearchListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u0000 x2\u00020\u0001:\u0001yB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\u0014R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\u0014R$\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u0010\u0014R\"\u00102\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b2\u0010\u001f\"\u0004\b4\u00105R\"\u00106\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00103\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u00105R\"\u00109\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u00105R\"\u0010<\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00103\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u00105R\"\u0010?\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010'\u001a\u0004\b@\u0010)\"\u0004\bA\u0010+R\"\u0010B\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010'\u001a\u0004\bC\u0010)\"\u0004\bD\u0010+R$\u0010E\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010'\u001a\u0004\bF\u0010)\"\u0004\bG\u0010+R\"\u0010H\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR7\u0010Q\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010O0Nj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010O`P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR%\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010Z\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bZ\u0010'\u001a\u0004\b[\u0010)R$\u0010]\u001a\u0004\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010IR\u0016\u0010d\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010IR\u0018\u0010e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010$R\u0018\u0010f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010$R$\u0010g\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010$\u001a\u0004\bh\u0010\u0006\"\u0004\bi\u0010\u0014R$\u0010j\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010'\u001a\u0004\bk\u0010)\"\u0004\bl\u0010+R$\u0010m\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010s\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bs\u0010u\"\u0004\bv\u0010w¨\u0006z"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/srp/AHEListBean;", "Lcom/alibaba/aliexpress/android/search/core/ahe/BaseSearchListBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "getdItemType", "degradeType", "Lkotlin/l;", "setdItemType", "(Ljava/lang/String;)V", "Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;", "style", CodeInputView.EMPTY_TEXT, "getCachedHeight", "(Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;)I", "height", "updateCachedHeight", "(Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;I)V", CodeInputView.EMPTY_TEXT, "needFullSpan", "()Z", "searchResult", "getCommonListViewModel", "(Lw9/b;Lcom/alibaba/fastjson/JSONObject;)Lw9/a;", "templateName", "Ljava/lang/String;", "getTemplateName", "setTemplateName", "Lcom/alibaba/fastjson/JSONObject;", "getOriginData", "()Lcom/alibaba/fastjson/JSONObject;", "setOriginData", "(Lcom/alibaba/fastjson/JSONObject;)V", AHEListBean.ORIGIN_ITEM_TYPE, "getOriginItemType", "setOriginItemType", "itemType", "getItemType", "setItemType", "isExpose", "Z", "setExpose", "(Z)V", "needExpose", "getNeedExpose", "setNeedExpose", "renderSuccess", "getRenderSuccess", "setRenderSuccess", "preciseAppearState", "getPreciseAppearState", "setPreciseAppearState", "model", "getModel", "setModel", AHEScrollableLayout.MSG_PROPERTY_status, "getStatus", "setStatus", "pageInfoExtraStatus", "getPageInfoExtraStatus", "setPageInfoExtraStatus", "imageSearchRealPos", "I", "getImageSearchRealPos", "()I", "setImageSearchRealPos", "(I)V", "Ljava/util/HashMap;", CodeInputView.EMPTY_TEXT, "Lkotlin/collections/HashMap;", "mExtraObj", "Ljava/util/HashMap;", "getMExtraObj", "()Ljava/util/HashMap;", CodeInputView.EMPTY_TEXT, "mCardModalParams", "Ljava/util/Map;", "getMCardModalParams", "()Ljava/util/Map;", "mStorage", "getMStorage", "Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "templateItem", "Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "getTemplateItem", "()Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "setTemplateItem", "(Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;)V", "mCachedWfHeight", "mCachedListHeight", "mDegradeType", "pageName", "productId", "getProductId", "setProductId", "p4pObj", "getP4pObj", "setP4pObj", "displayStyle", "Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;", "getDisplayStyle", "()Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;", "setDisplayStyle", "(Lcom/alibaba/aliexpress/android/search/core/net/datasource/ListStyle;)V", "isWater", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setWater", "(Ljava/lang/Boolean;)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEListBean extends BaseSearchListBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ORIGIN_ITEM_TYPE = "originItemType";

    @NotNull
    public static final String TYPE_NAME = "nt_js_cell";

    @Nullable
    private ListStyle displayStyle;
    private boolean isExpose;

    @Nullable
    private String itemType;

    @Nullable
    private String mDegradeType;

    @Nullable
    private JSONObject originData;

    @Nullable
    private String originItemType;

    @Nullable
    private JSONObject p4pObj;

    @Nullable
    private JSONObject pageInfoExtraStatus;

    @Nullable
    private String pageName;
    private boolean preciseAppearState;

    @Nullable
    private String productId;
    private boolean renderSuccess;

    @Nullable
    private AHETemplateItem templateItem;

    @Nullable
    private String templateName;
    private boolean needExpose = true;

    @NotNull
    private JSONObject model = new JSONObject();

    @NotNull
    private JSONObject status = new JSONObject();
    private int imageSearchRealPos = -1;

    @NotNull
    private final HashMap<String, Object> mExtraObj = new HashMap<>();

    @NotNull
    private final Map<String, String> mCardModalParams = new HashMap();

    @NotNull
    private final JSONObject mStorage = new JSONObject();
    private int mCachedWfHeight = -1;
    private int mCachedListHeight = -1;

    @Nullable
    private Boolean isWater = Boolean.FALSE;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r2.equals("appJustForYouNew") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r2.equals("appMyAeRecommend") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        r2 = r5.originItemType;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r2 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (kotlin.text.t.t(r2, "ahe_ae_home_rcmd", false) != true) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        r0 = new q8.b();
        r0.P0(r5);
        r0.setOriginData(r7);
        r0.setSearchResult(r6);
        r0.S0(r5.originItemType);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        r0 = new r8.c();
        r0.P0(r5);
        r0.setOriginData(r7);
        r0.setSearchResult(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r2.equals("productList") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        if (r2.equals("imageSearch") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0099, code lost:
    
        r0 = new t8.b();
        r0.P0(r5);
        r0.setOriginData(r7);
        r0.setSearchResult(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
    
        return r0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final w9.a getCommonListViewModel(w9.b r6, com.alibaba.fastjson.JSONObject r7) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean.getCommonListViewModel(w9.b, com.alibaba.fastjson.JSONObject):w9.a");
    }

    public final int getCachedHeight(@NotNull ListStyle style) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602189645")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-602189645", new Object[]{this, style})).intValue();
        }
        i.f(style, "style");
        return style == ListStyle.LIST ? this.mCachedListHeight : this.mCachedWfHeight;
    }

    @Nullable
    public final ListStyle getDisplayStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1475204116") ? (ListStyle) iSurgeon.surgeon$dispatch("-1475204116", new Object[]{this}) : this.displayStyle;
    }

    public final int getImageSearchRealPos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "636011146") ? ((Integer) iSurgeon.surgeon$dispatch("636011146", new Object[]{this})).intValue() : this.imageSearchRealPos;
    }

    @Nullable
    public final String getItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-282030813") ? (String) iSurgeon.surgeon$dispatch("-282030813", new Object[]{this}) : this.itemType;
    }

    @NotNull
    public final Map<String, String> getMCardModalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1372113303") ? (Map) iSurgeon.surgeon$dispatch("-1372113303", new Object[]{this}) : this.mCardModalParams;
    }

    @NotNull
    public final HashMap<String, Object> getMExtraObj() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1478224913") ? (HashMap) iSurgeon.surgeon$dispatch("-1478224913", new Object[]{this}) : this.mExtraObj;
    }

    @NotNull
    public final JSONObject getMStorage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "989446204") ? (JSONObject) iSurgeon.surgeon$dispatch("989446204", new Object[]{this}) : this.mStorage;
    }

    @NotNull
    public final JSONObject getModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-737096393") ? (JSONObject) iSurgeon.surgeon$dispatch("-737096393", new Object[]{this}) : this.model;
    }

    public final boolean getNeedExpose() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1978896820") ? ((Boolean) iSurgeon.surgeon$dispatch("1978896820", new Object[]{this})).booleanValue() : this.needExpose;
    }

    @Nullable
    public final JSONObject getOriginData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2027063014") ? (JSONObject) iSurgeon.surgeon$dispatch("-2027063014", new Object[]{this}) : this.originData;
    }

    @Nullable
    public final String getOriginItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1842831575") ? (String) iSurgeon.surgeon$dispatch("-1842831575", new Object[]{this}) : this.originItemType;
    }

    @Nullable
    public final JSONObject getP4pObj() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1939464321") ? (JSONObject) iSurgeon.surgeon$dispatch("-1939464321", new Object[]{this}) : this.p4pObj;
    }

    @Nullable
    public final JSONObject getPageInfoExtraStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2135756901") ? (JSONObject) iSurgeon.surgeon$dispatch("-2135756901", new Object[]{this}) : this.pageInfoExtraStatus;
    }

    public final boolean getPreciseAppearState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "403246253") ? ((Boolean) iSurgeon.surgeon$dispatch("403246253", new Object[]{this})).booleanValue() : this.preciseAppearState;
    }

    @Nullable
    public final String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1867614806") ? (String) iSurgeon.surgeon$dispatch("-1867614806", new Object[]{this}) : this.productId;
    }

    public final boolean getRenderSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1693749815") ? ((Boolean) iSurgeon.surgeon$dispatch("1693749815", new Object[]{this})).booleanValue() : this.renderSuccess;
    }

    @NotNull
    public final JSONObject getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816665512") ? (JSONObject) iSurgeon.surgeon$dispatch("-816665512", new Object[]{this}) : this.status;
    }

    @Nullable
    public final AHETemplateItem getTemplateItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1560871871") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1560871871", new Object[]{this}) : this.templateItem;
    }

    @Nullable
    public final String getTemplateName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1568045861") ? (String) iSurgeon.surgeon$dispatch("-1568045861", new Object[]{this}) : this.templateName;
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.BaseSearchListBean, com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-380340965") ? (String) iSurgeon.surgeon$dispatch("-380340965", new Object[]{this}) : TYPE_NAME;
    }

    @Nullable
    public final String getdItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1916232529") ? (String) iSurgeon.surgeon$dispatch("1916232529", new Object[]{this}) : this.mDegradeType;
    }

    public final boolean isExpose() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-161112032") ? ((Boolean) iSurgeon.surgeon$dispatch("-161112032", new Object[]{this})).booleanValue() : this.isExpose;
    }

    @Nullable
    public final Boolean isWater() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1639853424") ? (Boolean) iSurgeon.surgeon$dispatch("1639853424", new Object[]{this}) : this.isWater;
    }

    public final boolean needFullSpan() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468078175")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("468078175", new Object[]{this})).booleanValue();
        }
        if (i.a(this.templateName, "ahe_search_store_direct_upgrade")) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(CodeInputView.EMPTY_TEXT);
        sb2.append(this.model.get("fullSpan"));
        return x.a(sb2.toString(), "true");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.aliexpress.android.search.core.ahe.BaseSearchListBean, com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536423271")) {
            return (a) iSurgeon.surgeon$dispatch("-536423271", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        setType(data.getString("tItemType"));
        this.itemType = data.getString("itemType");
        if (TextUtils.isEmpty(getType())) {
            setType(data.getString("type"));
        }
        JSONObject jSONObject = originData.getJSONObject("pageInfo");
        setRn(jSONObject != null ? jSONObject.getString("RN") : null);
        setAbtest(jSONObject != null ? jSONObject.getString("abtest") : null);
        setPageType(jSONObject != null ? jSONObject.getString("pageType") : null);
        setCardType(data.getString("cardType"));
        setItemId(data.getString("item_id"));
        this.model = data;
        this.templateName = data.getString("templateName");
        this.pageInfoExtraStatus = data.getJSONObject("pageInfo");
        this.pageName = data.getString("pageName");
        this.productId = data.getString("productId");
        this.p4pObj = data.getJSONObject("p4p");
        this.displayStyle = ListStyle.stringToStyleOrNull(data.getString("displayStyle"));
        this.originItemType = data.getString(ORIGIN_ITEM_TYPE);
        if (data.containsKey("imageSearchRealPos")) {
            Integer integer = data.getInteger("imageSearchRealPos");
            i.e(integer, "data.getInteger(\"imageSearchRealPos\")");
            this.imageSearchRealPos = integer.intValue();
        }
        data.remove("pageInfo");
        String str = this.templateName;
        if (str != null && w.u(str, "app_us_local_card", false)) {
            this.isWater = Boolean.TRUE;
        }
        setPagePos(data.getIntValue("item_position"));
        String str2 = this.originItemType;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 101959819:
                    if (str2.equals("ahe_main_search_tips_pocket")) {
                        s8.b bVar = new s8.b();
                        bVar.P0(this);
                        bVar.setOriginData(originData);
                        bVar.setSearchResult(result);
                        return bVar;
                    }
                    break;
                case 1270691220:
                    if (str2.equals("ahe_fullspan_content")) {
                        o8.b bVar2 = new o8.b();
                        bVar2.P0(this);
                        bVar2.setOriginData(originData);
                        bVar2.setSearchResult(result);
                        return bVar2;
                    }
                    break;
                case 1556409638:
                    if (str2.equals("ahe_app_us_local_card")) {
                        return getCommonListViewModel(result, originData);
                    }
                    break;
                case 1955392898:
                    if (str2.equals("ahe_search_zero_rcmd_module")) {
                        u8.b bVar3 = new u8.b();
                        bVar3.P0(this);
                        bVar3.setOriginData(originData);
                        bVar3.setSearchResult(result);
                        return bVar3;
                    }
                    break;
            }
        }
        return getCommonListViewModel(result, originData);
    }

    public final void setDisplayStyle(@Nullable ListStyle listStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835518706")) {
            iSurgeon.surgeon$dispatch("1835518706", new Object[]{this, listStyle});
        } else {
            this.displayStyle = listStyle;
        }
    }

    public final void setExpose(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705998470")) {
            iSurgeon.surgeon$dispatch("-705998470", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isExpose = z10;
        }
    }

    public final void setImageSearchRealPos(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915169448")) {
            iSurgeon.surgeon$dispatch("-915169448", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.imageSearchRealPos = i10;
        }
    }

    public final void setItemType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35348453")) {
            iSurgeon.surgeon$dispatch("-35348453", new Object[]{this, str});
        } else {
            this.itemType = str;
        }
    }

    public final void setModel(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "808799277")) {
            iSurgeon.surgeon$dispatch("808799277", new Object[]{this, jSONObject});
        } else {
            i.f(jSONObject, "<set-?>");
            this.model = jSONObject;
        }
    }

    public final void setNeedExpose(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "276152112")) {
            iSurgeon.surgeon$dispatch("276152112", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.needExpose = z10;
        }
    }

    public final void setOriginData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207147454")) {
            iSurgeon.surgeon$dispatch("-1207147454", new Object[]{this, jSONObject});
        } else {
            this.originData = jSONObject;
        }
    }

    public final void setOriginItemType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410310699")) {
            iSurgeon.surgeon$dispatch("-410310699", new Object[]{this, str});
        } else {
            this.originItemType = str;
        }
    }

    public final void setP4pObj(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627492227")) {
            iSurgeon.surgeon$dispatch("-1627492227", new Object[]{this, jSONObject});
        } else {
            this.p4pObj = jSONObject;
        }
    }

    public final void setPageInfoExtraStatus(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881171127")) {
            iSurgeon.surgeon$dispatch("-1881171127", new Object[]{this, jSONObject});
        } else {
            this.pageInfoExtraStatus = jSONObject;
        }
    }

    public final void setPreciseAppearState(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459069271")) {
            iSurgeon.surgeon$dispatch("459069271", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.preciseAppearState = z10;
        }
    }

    public final void setProductId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "268278284")) {
            iSurgeon.surgeon$dispatch("268278284", new Object[]{this, str});
        } else {
            this.productId = str;
        }
    }

    public final void setRenderSuccess(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355758965")) {
            iSurgeon.surgeon$dispatch("355758965", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.renderSuccess = z10;
        }
    }

    public final void setStatus(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180467516")) {
            iSurgeon.surgeon$dispatch("-1180467516", new Object[]{this, jSONObject});
        } else {
            i.f(jSONObject, "<set-?>");
            this.status = jSONObject;
        }
    }

    public final void setTemplateItem(@Nullable AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "667685369")) {
            iSurgeon.surgeon$dispatch("667685369", new Object[]{this, aHETemplateItem});
        } else {
            this.templateItem = aHETemplateItem;
        }
    }

    public final void setTemplateName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-966900381")) {
            iSurgeon.surgeon$dispatch("-966900381", new Object[]{this, str});
        } else {
            this.templateName = str;
        }
    }

    public final void setWater(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966842552")) {
            iSurgeon.surgeon$dispatch("1966842552", new Object[]{this, bool});
        } else {
            this.isWater = bool;
        }
    }

    public final void setdItemType(@Nullable String degradeType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603428677")) {
            iSurgeon.surgeon$dispatch("1603428677", new Object[]{this, degradeType});
        } else {
            this.mDegradeType = degradeType;
        }
    }

    public final void updateCachedHeight(@NotNull ListStyle style, int height) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919748218")) {
            iSurgeon.surgeon$dispatch("1919748218", new Object[]{this, style, Integer.valueOf(height)});
            return;
        }
        i.f(style, "style");
        if (style == ListStyle.LIST) {
            this.mCachedListHeight = height;
        } else {
            this.mCachedWfHeight = height;
        }
    }
}
