package com.alibaba.aliexpress.android.search.activate.nav.view.search;

import a9.a;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.ClipboardManager;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.animation.m0;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.aliexpress.android.search.activate.event.SearchBarEvent;
import com.alibaba.aliexpress.android.search.activate.nav.activate.SearchActivatePresenter;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.CommonTraceInfo;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.aliexpresshd.home.ui.k0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.dialog.b;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.common.util.j;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.ut.mini.UTAnalytics;
import d8.c;
import g8.e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import ke.g;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J#\u0010(\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001eH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u0010\u001dJ\u0017\u00107\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0011\u00109\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b;\u00108J\u0017\u0010<\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b<\u00108J\u0017\u0010?\u001a\u00020\f2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ!\u0010G\u001a\u00020\"2\u0006\u0010E\u001a\u00020\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bI\u0010\u001dJ\u0019\u0010K\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\"H\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\f2\b\u0010O\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bP\u0010LJ\u000f\u0010Q\u001a\u00020\fH\u0016¢\u0006\u0004\bQ\u0010\u001dJ\u0011\u0010R\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\f2\u0006\u0010T\u001a\u00020\"H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\fH\u0016¢\u0006\u0004\bW\u0010\u001dJ\u000f\u0010X\u001a\u00020\fH\u0016¢\u0006\u0004\bX\u0010\u001dJ\u0019\u0010[\u001a\u00020\f2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0002¢\u0006\u0004\b[\u0010\\R\"\u0010d\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010l\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010q\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010N\"\u0004\bp\u0010V¨\u0006r"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/nav/view/search/AESearchView;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnAttachStateChangeListener;", "Lg8/e;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/accessibility/AccessibilityEvent;", "event", "Lkotlin/l;", "onInitializeAccessibilityEvent", "(Landroid/view/accessibility/AccessibilityEvent;)V", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/view/View;", "v", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "clearFocus", "()V", CodeInputView.EMPTY_TEXT, "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", CodeInputView.EMPTY_TEXT, "requestFocus", "(ILandroid/graphics/Rect;)Z", CodeInputView.EMPTY_TEXT, "sellerId", "bizScene", "setShopSearchContext", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "appSearchData", "setAppSearchData", "(Landroid/os/Bundle;)V", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$d;", "listener", "setSearchViewGobackListener", "(Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$d;)V", "getSearchBarHeight", "()I", "updateAutoSuggestChanged", CodeInputView.EMPTY_TEXT, "query", "setQuery", "(Ljava/lang/CharSequence;)V", "getQuery", "()Ljava/lang/CharSequence;", "setSessionQuery", "showSuggest", "Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/AeSearchBarActionPointDTO;", "shadding", "setQueryHint", "(Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/AeSearchBarActionPointDTO;)V", "Landroid/app/SearchableInfo;", "searchable", "setSearchableInfo", "(Landroid/app/SearchableInfo;)V", "keyCode", "Landroid/view/KeyEvent;", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onActionViewExpanded", "isLightMode", "changeMode", "(Ljava/lang/String;)V", "isChoice", "()Z", "priceBreak", "setPriceBreak", "dismissRecentPhoto", "getOsf", "()Ljava/lang/String;", "enabled", "setSubmitButtonEnabled", "(Z)V", "onBecomeVisible", "onDestroy", "Lcom/alibaba/aliexpress/android/search/activate/bean/NativeSuggestCellTypeBean;", "content", "setEditTextContent", "(Lcom/alibaba/aliexpress/android/search/activate/bean/NativeSuggestCellTypeBean;)V", "La9/a;", "l", "La9/a;", "getEventCenter", "()La9/a;", "setEventCenter", "(La9/a;)V", "eventCenter", "Lf8/a;", "n", "Lf8/a;", "getSearchDoorSubmitTipPopupWindow", "()Lf8/a;", "setSearchDoorSubmitTipPopupWindow", "(Lf8/a;)V", "searchDoorSubmitTipPopupWindow", SearchPageParams.KEY_QUERY, "Z", "getBecomeVisible", "setBecomeVisible", "becomeVisible", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"NewApi"})
public final class AESearchView extends LinearLayout implements View.OnAttachStateChangeListener, e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Editable f6792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public SearchableInfo f6793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Bundle f6794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final View f6795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SearchActivatePresenter f6796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final c f6797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ActivateSearchBarLayoutV2 f6798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final EditText f6799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f6800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public a eventCenter;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public String f6802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public f8.a searchDoorSubmitTipPopupWindow;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public String f6804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public String f6805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public boolean becomeVisible;

    public /* synthetic */ AESearchView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    public static void a(AESearchView aESearchView, Class cls, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534375108")) {
            iSurgeon.surgeon$dispatch("534375108", new Object[]{aESearchView, cls, view});
            return;
        }
        Intent intent = new Intent();
        intent.setClass(aESearchView.getContext(), cls);
        aESearchView.getContext().startActivity(intent);
    }

    public static final void access$onTextChanged(AESearchView aESearchView, CharSequence charSequence) {
        aESearchView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950240372")) {
            iSurgeon.surgeon$dispatch("-1950240372", new Object[]{aESearchView, charSequence});
            return;
        }
        Editable text = aESearchView.f6799j.getText();
        i.e(text, "queryTextView.text");
        aESearchView.f6792c = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean z10 = !zIsEmpty;
        aESearchView.f6796g.c(zIsEmpty);
        aESearchView.f6798i.updateCloseButton();
        if (!aESearchView.isChoice()) {
            aESearchView.eventCenter.c(new d(SearchEventType.ACT_SEARCHBAR_TEXT_CHANGED, SearchBarEvent.a.a(charSequence.toString()), null, new Object[0], 4));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-151409557")) {
            iSurgeon2.surgeon$dispatch("-151409557", new Object[]{aESearchView, Boolean.valueOf(zIsEmpty)});
        } else {
            aESearchView.f6798i.showShaddingDrawable(zIsEmpty);
        }
        aESearchView.d(z10);
    }

    public static final void access$submitQuery(AESearchView aESearchView) {
        aESearchView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957413504")) {
            iSurgeon.surgeon$dispatch("957413504", new Object[]{aESearchView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "1401979675") ? ((Boolean) iSurgeon2.surgeon$dispatch("1401979675", new Object[]{aESearchView})).booleanValue() : x.f(aESearchView.f6800k);
        EditText editText = aESearchView.f6799j;
        if (zBooleanValue) {
            Editable text = editText.getText();
            if (aESearchView.getContext() instanceof Activity) {
                Intent intent = new Intent();
                if (text != null) {
                    intent.putExtra("searchNewQuery", text.toString());
                }
                Context context = aESearchView.getContext();
                i.d(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).setResult(2, intent);
                Context context2 = aESearchView.getContext();
                i.d(context2, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context2).finish();
                return;
            }
            return;
        }
        CharSequence text2 = editText.getText();
        if (text2 == null) {
            text2 = CodeInputView.EMPTY_TEXT;
        }
        if (text2.length() > 0 && "//disabledns2015".equals(text2.toString())) {
            y51.c.b().a().f();
        }
        if (text2.length() > 0 && "//did//".equals(text2.toString())) {
            String strC = ne.a.c(aESearchView.getContext());
            b bVar = new b(aESearchView.getContext());
            bVar.f10536a.f10509j = strC;
            bVar.i();
            Object systemService = aESearchView.getContext().getSystemService("clipboard");
            i.d(systemService, "null cannot be cast to non-null type android.text.ClipboardManager");
            ((ClipboardManager) systemService).setText(strC);
            ToastUtil.b(aESearchView.getContext(), 0, "已复制到剪贴板");
            return;
        }
        String strC2 = i8.a.f13993a.c(aESearchView.getContext(), null);
        if (TextUtils.getTrimmedLength(text2) <= 0 && i8.e.f14003a.b(aESearchView.getOsf())) {
            ToastUtil.b(aESearchView.getContext(), 0, aESearchView.getContext().getString(2131887055));
            return;
        }
        if (TextUtils.getTrimmedLength(text2) > 0) {
            aESearchView.h(text2.toString(), "direct", false);
            aESearchView.f6798i.setImeVisibility(false);
            return;
        }
        if (strC2 != null) {
            aESearchView.f();
            aESearchView.h(strC2, "shading", true);
            return;
        }
        if (oa.c.a().c() == null) {
            if (TextUtils.isEmpty(ib0.a.c().m())) {
                return;
            }
            aESearchView.h(text2.toString(), "direct", false);
            return;
        }
        AeSearchBarActionPointDTO aeSearchBarActionPointDTOC = oa.c.a().c();
        aESearchView.f();
        if (!TextUtils.isEmpty(aeSearchBarActionPointDTOC.query)) {
            aeSearchBarActionPointDTOC.placeholder = aeSearchBarActionPointDTOC.query;
        }
        boolean zIsEmpty = TextUtils.isEmpty(aeSearchBarActionPointDTOC.searchAction);
        i8.c cVar = i8.c.f14000a;
        if (zIsEmpty) {
            if (!TextUtils.isEmpty(aeSearchBarActionPointDTOC.commandAction)) {
                aESearchView.i(aeSearchBarActionPointDTOC);
                Nav.d(aESearchView.getContext()).z(aeSearchBarActionPointDTOC.commandAction);
                cVar.a(aeSearchBarActionPointDTOC.placeholder, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, aeSearchBarActionPointDTOC.commandAction, CodeInputView.EMPTY_TEXT, aESearchView.f6804o, aESearchView.getOsf());
                return;
            } else {
                if (TextUtils.isEmpty(aeSearchBarActionPointDTOC.placeholder)) {
                    return;
                }
                aESearchView.i(aeSearchBarActionPointDTOC);
                String str = aeSearchBarActionPointDTOC.placeholder;
                i.e(str, "shadingDto.placeholder");
                aESearchView.h(str, "shading", true);
                return;
            }
        }
        aESearchView.i(aeSearchBarActionPointDTOC);
        i8.b bVar2 = i8.b.f13995a;
        String strB = i8.b.b(aESearchView.getContext(), aeSearchBarActionPointDTOC.searchAction);
        if (strB == null) {
            strB = aeSearchBarActionPointDTOC.searchAction;
        }
        Nav.d(aESearchView.getContext()).z(strB);
        String str2 = aeSearchBarActionPointDTOC.searchQuery;
        if (str2 != null) {
            cVar.a(str2, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, aeSearchBarActionPointDTOC.searchAction, CodeInputView.EMPTY_TEXT, aESearchView.f6804o, aESearchView.getOsf());
        } else {
            cVar.a(aeSearchBarActionPointDTOC.placeholder, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, aeSearchBarActionPointDTOC.searchAction, CodeInputView.EMPTY_TEXT, aESearchView.f6804o, aESearchView.getOsf());
        }
    }

    public static final void access$trackImageSearchBtnClick(AESearchView aESearchView) {
        aESearchView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163850486")) {
            iSurgeon.surgeon$dispatch("163850486", new Object[]{aESearchView});
            return;
        }
        try {
            new LinkedHashMap().put("spm-cnt", "a1z65.search.searchguidequery");
            ke.i.D("Search", "PhotoSearchClk");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void b(AESearchView aESearchView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526212147")) {
            iSurgeon.surgeon$dispatch("-526212147", new Object[]{aESearchView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1344430583")) {
            iSurgeon2.surgeon$dispatch("-1344430583", new Object[]{aESearchView});
            return;
        }
        EditText editText = aESearchView.f6799j;
        if (editText.hasFocus()) {
            editText.setFocusable(false);
        }
    }

    public static void c(AESearchView aESearchView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337816746")) {
            iSurgeon.surgeon$dispatch("337816746", new Object[]{aESearchView});
            return;
        }
        i.f(aESearchView, "this$0");
        if (aESearchView.isAttachedToWindow()) {
            aESearchView.f6799j.requestFocus();
            aESearchView.f6798i.setImeVisibility(true);
            aESearchView.dismissRecentPhoto();
        }
    }

    private final void setEditTextContent(NativeSuggestCellTypeBean content) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210332540")) {
            iSurgeon.surgeon$dispatch("1210332540", new Object[]{this, content});
            return;
        }
        String displayKeyWord = content != null ? content.getDisplayKeyWord() : null;
        if (displayKeyWord == null || displayKeyWord.length() == 0) {
            return;
        }
        String displayKeyWord2 = content != null ? content.getDisplayKeyWord() : null;
        EditText editText = this.f6799j;
        editText.setText(displayKeyWord2);
        editText.setSelection(editText.getText().length());
        this.f6802m = content != null ? content.getActionUrl() : null;
    }

    @Override // g8.e
    public void changeMode(@Nullable String isLightMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85137103")) {
            iSurgeon.surgeon$dispatch("-85137103", new Object[]{this, isLightMode});
        } else {
            this.f6798i.changeMode(isLightMode);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293825807")) {
            iSurgeon.surgeon$dispatch("1293825807", new Object[]{this});
            return;
        }
        this.f6790a = true;
        this.f6798i.setImeVisibility(false);
        super.clearFocus();
        this.f6799j.clearFocus();
        this.f6790a = false;
    }

    public final void d(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2126025671")) {
            iSurgeon.surgeon$dispatch("-2126025671", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("action", "autoSuggestStatus");
        jSONObjectA.put("state", (Object) Boolean.valueOf(z10));
        this.f6791b = z10;
        com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class).postGlobalEvent("SearchSapEvent", jSONObjectA);
    }

    @Override // g8.e
    public void dismissRecentPhoto() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1105352275")) {
            iSurgeon.surgeon$dispatch("-1105352275", new Object[]{this});
        }
    }

    public final Intent e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404699083")) {
            return (Intent) iSurgeon.surgeon$dispatch("-404699083", new Object[]{this, "android.intent.action.SEARCH", null, null, str, 0, null});
        }
        Intent intent = new Intent("android.intent.action.SEARCH");
        intent.addFlags(268435456);
        Bundle bundle = this.f6794e;
        if (bundle != null) {
            bundle.remove("spm");
            intent.putExtra("app_data", this.f6794e);
            Bundle bundle2 = this.f6794e;
            i.c(bundle2);
            intent.putExtras(bundle2);
        }
        intent.putExtra("user_query", this.f6792c);
        if (str != null) {
            intent.putExtra("query", str);
        }
        SearchableInfo searchableInfo = this.f6793d;
        if (searchableInfo != null) {
            intent.setComponent(searchableInfo.getSearchActivity());
        } else {
            intent.setComponent(new ComponentName(getContext(), "com.alibaba.aliexpress.android.search.ProductListActivity"));
        }
        intent.putExtra("spm", "search.0.0");
        return intent;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014662108")) {
            iSurgeon.surgeon$dispatch("1014662108", new Object[]{this});
            return;
        }
        try {
            if (getContext() instanceof f) {
                Object context = getContext();
                i.d(context, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
                g.h((f) context, "searchbox", SplashScreen.track.spmD);
            }
        } catch (Exception e10) {
            l.d("SearchFragmentV2", e10, new Object[0]);
        }
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504866964") ? ((Boolean) iSurgeon.surgeon$dispatch("-504866964", new Object[]{this})).booleanValue() : this.f6798i.isIconified();
    }

    public final boolean getBecomeVisible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-301678423") ? ((Boolean) iSurgeon.surgeon$dispatch("-301678423", new Object[]{this})).booleanValue() : this.becomeVisible;
    }

    @NotNull
    public final a getEventCenter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "923341051") ? (a) iSurgeon.surgeon$dispatch("923341051", new Object[]{this}) : this.eventCenter;
    }

    @Nullable
    public String getOsf() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268253106")) {
            return (String) iSurgeon.surgeon$dispatch("1268253106", new Object[]{this});
        }
        i8.b bVar = i8.b.f13995a;
        return (String) i8.b.f13995a.f(getContext(), null).get("osf");
    }

    @Nullable
    public CharSequence getQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-564410286") ? (CharSequence) iSurgeon.surgeon$dispatch("-564410286", new Object[]{this}) : this.f6799j.getText();
    }

    @Override // g8.e
    public int getSearchBarHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "515144401") ? ((Integer) iSurgeon.surgeon$dispatch("515144401", new Object[]{this})).intValue() : this.f6798i.getSearchBarHeight();
    }

    @Nullable
    public final f8.a getSearchDoorSubmitTipPopupWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-675373920") ? (f8.a) iSurgeon.surgeon$dispatch("-675373920", new Object[]{this}) : this.searchDoorSubmitTipPopupWindow;
    }

    public final void h(String str, String str2, boolean z10) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30498672")) {
            iSurgeon.surgeon$dispatch("30498672", new Object[]{this, 0, null, str, null, Boolean.valueOf(z10), str2});
            return;
        }
        try {
            String osf = getOsf();
            i8.e eVar = i8.e.f14003a;
            if (i8.e.d(getContext(), osf, str, this.f6804o, str2, null, 32)) {
                return;
            }
            Intent intentE = e(str);
            if (!TextUtils.isEmpty(null)) {
                intentE.putExtra("KEYWORD_SHADING", (String) null);
            }
            if (z10) {
                intentE.putExtra("spm", CodeInputView.EMPTY_TEXT);
            }
            i8.b bVar = i8.b.f13995a;
            i8.b.e(getContext(), intentE);
            if (x.f(str2)) {
                intentE.putExtra("guideModule", str2);
            }
            if (za.a.f17434a.o() && (str3 = this.f6802m) != null && str3.length() != 0) {
                try {
                    Uri uri = Uri.parse(this.f6802m);
                    Bundle bundleH = j.h(this.f6802m);
                    intentE.setData(uri);
                    for (String str4 : bundleH.keySet()) {
                        if (SearchPageParams.KEY_QUERY.equals(str4)) {
                            intentE.putExtra(str4, this.f6792c);
                        } else {
                            intentE.putExtra(str4, bundleH.getString(str4));
                        }
                    }
                } catch (Exception e10) {
                    l.c("AESearchViewV3", CodeInputView.EMPTY_TEXT + e10, new Object[0]);
                }
            }
            xa.f.d();
            y9.d.a(intentE.getExtras());
            intentE.putExtra("unify_override_pending_transition", true);
            getContext().startActivity(intentE);
            if (com.aliexpress.service.nav.c.b()) {
                Context context = getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.overridePendingTransition(2130771993, 2130771994);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void i(AeSearchBarActionPointDTO aeSearchBarActionPointDTO) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999549834")) {
            iSurgeon.surgeon$dispatch("-1999549834", new Object[]{this, aeSearchBarActionPointDTO});
            return;
        }
        try {
            CommonTraceInfo commonTraceInfo = aeSearchBarActionPointDTO.traceInfo;
            if (commonTraceInfo == null || (map = commonTraceInfo.click) == null) {
                map = new HashMap();
            }
            String str = aeSearchBarActionPointDTO.placeholder;
            if (str != null) {
                map.put("clickKw", str);
            }
            map.put("spm-cnt", "a1z65.search.searchbar");
            CommonTraceInfo commonTraceInfo2 = aeSearchBarActionPointDTO.traceInfo;
            if (commonTraceInfo2 != null && commonTraceInfo2.utLogMap != null) {
                map.put("utLogMap", CodeInputView.EMPTY_TEXT + aeSearchBarActionPointDTO.traceInfo.utLogMap);
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(JSON.toJSONString(aeSearchBarActionPointDTO.traceInfo.utLogMap));
            }
            ke.i.F("Search", "Shading_Button_Click", map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public boolean isChoice() {
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1961955187")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1961955187", new Object[]{this})).booleanValue();
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent == null || (stringExtra = intent.getStringExtra("hideSuggestView")) == null) {
            return false;
        }
        return stringExtra.equals("true");
    }

    public final void j() {
        boolean zBooleanValue;
        String str;
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230341438")) {
            iSurgeon.surgeon$dispatch("-230341438", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "76896822")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("76896822", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = (!i.a(this.f6805p, "shopSearch") || (str = this.f6804o) == null || str.length() == 0) ? false : true;
        }
        if (!zBooleanValue && !i8.e.f14003a.b(getOsf())) {
            z10 = true;
        }
        this.f6798i.setImageSearchEntryEnabled(z10);
    }

    public final void k(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333075685")) {
            iSurgeon.surgeon$dispatch("-1333075685", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f6798i.updateViewsVisibility(z10);
        }
    }

    @Override // g8.e
    public void onActionViewExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459832391")) {
            iSurgeon.surgeon$dispatch("1459832391", new Object[]{this});
        } else {
            this.f6798i.onActionViewExpanded();
        }
    }

    @Override // g8.e
    public void onBecomeVisible() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123689988")) {
            iSurgeon.surgeon$dispatch("123689988", new Object[]{this});
            return;
        }
        this.becomeVisible = true;
        k(false);
        postDelayed(new k0(this, 6), 200L);
    }

    @Override // android.view.View
    public void onConfigurationChanged(@Nullable Configuration newConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611392851")) {
            iSurgeon.surgeon$dispatch("611392851", new Object[]{this, newConfig});
        } else {
            super.onConfigurationChanged(newConfig);
            dismissRecentPhoto();
        }
    }

    @Override // g8.e
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508701739")) {
            iSurgeon.surgeon$dispatch("-1508701739", new Object[]{this});
            return;
        }
        f8.a aVar = this.searchDoorSubmitTipPopupWindow;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@Nullable AccessibilityEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133878219")) {
            iSurgeon.surgeon$dispatch("1133878219", new Object[]{this, event});
            return;
        }
        super.onInitializeAccessibilityEvent(event);
        if (event == null) {
            return;
        }
        event.setClassName("com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@Nullable AccessibilityNodeInfo info) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214396733")) {
            iSurgeon.surgeon$dispatch("214396733", new Object[]{this, info});
            return;
        }
        super.onInitializeAccessibilityNodeInfo(info);
        if (info == null) {
            return;
        }
        info.setClassName("com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1217644843")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1217644843", new Object[]{this, Integer.valueOf(keyCode), event})).booleanValue();
        }
        if (this.f6793d == null) {
            return false;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View v10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659805269")) {
            iSurgeon.surgeon$dispatch("-1659805269", new Object[]{this, v10});
        } else {
            i.f(v10, "v");
            vm.e.a().a(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516492952")) {
            iSurgeon.surgeon$dispatch("-1516492952", new Object[]{this, v10});
            return;
        }
        i.f(v10, "v");
        vm.e.a().f(this);
        dismissRecentPhoto();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, @Nullable Rect previouslyFocusedRect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122342731")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("122342731", new Object[]{this, Integer.valueOf(direction), previouslyFocusedRect})).booleanValue();
        }
        if (this.f6790a || !isFocusable()) {
            return false;
        }
        if (g()) {
            return super.requestFocus(direction, previouslyFocusedRect);
        }
        boolean zRequestFocus = this.f6799j.requestFocus(direction, previouslyFocusedRect);
        if (zRequestFocus) {
            k(false);
        }
        return zRequestFocus;
    }

    @Override // g8.e
    public void setAppSearchData(@Nullable Bundle appSearchData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304722101")) {
            iSurgeon.surgeon$dispatch("-304722101", new Object[]{this, appSearchData});
        } else {
            this.f6794e = appSearchData;
        }
    }

    public final void setBecomeVisible(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372974269")) {
            iSurgeon.surgeon$dispatch("-1372974269", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.becomeVisible = z10;
        }
    }

    public final void setEventCenter(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295872483")) {
            iSurgeon.surgeon$dispatch("-295872483", new Object[]{this, aVar});
        } else {
            i.f(aVar, "<set-?>");
            this.eventCenter = aVar;
        }
    }

    @Override // g8.e
    public void setPriceBreak(@Nullable String priceBreak) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776955106")) {
            iSurgeon.surgeon$dispatch("776955106", new Object[]{this, priceBreak});
            return;
        }
        this.f6800k = priceBreak;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1401979675") ? ((Boolean) iSurgeon2.surgeon$dispatch("1401979675", new Object[]{this})).booleanValue() : x.f(this.f6800k)) {
            this.f6795f.setVisibility(8);
        }
    }

    public void setQuery(@NotNull CharSequence query) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585258008")) {
            iSurgeon.surgeon$dispatch("585258008", new Object[]{this, query});
        } else {
            i.f(query, "query");
            this.f6798i.setQuery(query);
        }
    }

    @Override // g8.e
    public void setQueryHint(@NotNull AeSearchBarActionPointDTO shadding) {
        ActivateSearchBarLayoutV2 activateSearchBarLayoutV2 = this.f6798i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018532758")) {
            iSurgeon.surgeon$dispatch("1018532758", new Object[]{this, shadding});
            return;
        }
        i.f(shadding, "shadding");
        String str = shadding.placeholder;
        if (str == null) {
            str = shadding.query;
        }
        activateSearchBarLayoutV2.setImageBean(shadding.image);
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        activateSearchBarLayoutV2.setQueryHint(str);
    }

    public final void setSearchDoorSubmitTipPopupWindow(@Nullable f8.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561489612")) {
            iSurgeon.surgeon$dispatch("-561489612", new Object[]{this, aVar});
        } else {
            this.searchDoorSubmitTipPopupWindow = aVar;
        }
    }

    @Override // g8.e
    public void setSearchViewGobackListener(@Nullable ActivateSearchBarLayoutV2.d listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261029490")) {
            iSurgeon.surgeon$dispatch("-1261029490", new Object[]{this, listener});
        } else {
            this.f6798i.setGoBackListener(listener);
        }
    }

    @Override // g8.e
    public void setSearchableInfo(@Nullable SearchableInfo searchable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965755665")) {
            iSurgeon.surgeon$dispatch("-965755665", new Object[]{this, searchable});
            return;
        }
        this.f6793d = searchable;
        if (searchable != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1151708065")) {
                iSurgeon2.surgeon$dispatch("1151708065", new Object[]{this});
            } else {
                SearchableInfo searchableInfo = this.f6793d;
                if (searchableInfo != null) {
                    int inputType = searchableInfo.getInputType();
                    if ((inputType & 15) == 1) {
                        inputType &= -65537;
                        SearchableInfo searchableInfo2 = this.f6793d;
                        i.c(searchableInfo2);
                        if (searchableInfo2.getSuggestAuthority() != null) {
                            inputType |= 589824;
                        }
                    }
                    this.f6799j.setInputType(inputType);
                }
            }
            SearchableInfo searchableInfo3 = this.f6793d;
            i.c(searchableInfo3);
            int hintId = searchableInfo3.getHintId();
            if (hintId != 0) {
                try {
                    getContext().getString(hintId);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        k(g());
    }

    @Override // g8.e
    public void setSessionQuery(@NotNull CharSequence query) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690170208")) {
            iSurgeon.surgeon$dispatch("1690170208", new Object[]{this, query});
            return;
        }
        i.f(query, "query");
        setQuery(query);
        if (query.length() > 0) {
            dismissRecentPhoto();
        }
    }

    @Override // g8.e
    public void setShopSearchContext(@Nullable String sellerId, @Nullable String bizScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821677343")) {
            iSurgeon.surgeon$dispatch("821677343", new Object[]{this, sellerId, bizScene});
            return;
        }
        this.f6804o = sellerId;
        this.f6805p = bizScene;
        c cVar = this.f6797h;
        if (cVar != null) {
            cVar.k(sellerId);
        }
        j();
    }

    @Override // g8.e
    public void setSubmitButtonEnabled(boolean enabled) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187716017")) {
            iSurgeon.surgeon$dispatch("-1187716017", new Object[]{this, Boolean.valueOf(enabled)});
        } else {
            k(g());
        }
    }

    @Override // g8.e
    public void showSuggest(@NotNull CharSequence query) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406772595")) {
            iSurgeon.surgeon$dispatch("-406772595", new Object[]{this, query});
            return;
        }
        i.f(query, "query");
        if (query.length() > 0) {
            this.f6796g.c(false);
        }
    }

    public void updateAutoSuggestChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363610866")) {
            iSurgeon.surgeon$dispatch("1363610866", new Object[]{this});
        } else {
            d(this.f6791b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13, types: [g8.a] */
    public AESearchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intent intent;
        super(context, attributeSet);
        i.f(context, "context");
        this.eventCenter = new a();
        addOnAttachStateChangeListener(this);
        Object systemService = context.getSystemService("layout_inflater");
        i.d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(2131560619, (ViewGroup) this, true);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433427880")) {
            iSurgeon.surgeon$dispatch("-433427880", new Object[]{this});
        } else {
            View viewFindViewById = findViewById(2131361940);
            i.d(viewFindViewById, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2");
            ActivateSearchBarLayoutV2 activateSearchBarLayoutV2 = (ActivateSearchBarLayoutV2) viewFindViewById;
            this.f6798i = activateSearchBarLayoutV2;
            activateSearchBarLayoutV2.setOnTextChangeListener(new g8.b(this));
            this.f6798i.setSubmitQueryListener(new g8.c(this));
            this.f6798i.setImageSearchClickListener(new g8.d(this));
        }
        View viewFindViewById2 = viewInflate.findViewById(2131364819);
        i.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        ANCContainerView aNCContainerViewFindViewById = viewInflate.findViewById(2131362225);
        i.d(aNCContainerViewFindViewById, "null cannot be cast to non-null type com.aliexpress.anc.core.container.ANCContainerView");
        ANCContainerView aNCContainerView = aNCContainerViewFindViewById;
        View viewFindViewById3 = viewInflate.findViewById(2131366240);
        i.d(viewFindViewById3, "null cannot be cast to non-null type android.view.View");
        this.f6795f = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131361940);
        i.d(viewFindViewById4, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2");
        ActivateSearchBarLayoutV2 activateSearchBarLayoutV3 = (ActivateSearchBarLayoutV2) viewFindViewById4;
        this.f6798i = activateSearchBarLayoutV3;
        this.f6799j = activateSearchBarLayoutV3.getQueryText();
        j();
        Intent intent2 = new Intent("android.speech.action.WEB_SEARCH");
        intent2.addFlags(268435456);
        intent2.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        new Intent("android.speech.action.RECOGNIZE_SPEECH").addFlags(268435456);
        Context context2 = getContext();
        i.d(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c cVar = new c((FragmentActivity) context2, (LinearLayout) viewFindViewById2, this.eventCenter);
        this.f6797h = cVar;
        cVar.i(new c.a() { // from class: g8.a
            @Override // d8.c.a
            public final void a() {
                AESearchView.b(this.f13586a);
            }
        });
        cVar.j(new m0());
        if (!isChoice()) {
            cVar.f();
        }
        Context context3 = getContext();
        i.d(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        SearchActivatePresenter searchActivatePresenter = new SearchActivatePresenter((FragmentActivity) context3, aNCContainerView, this.eventCenter);
        this.f6796g = searchActivatePresenter;
        Context context4 = getContext();
        String stringExtra = null;
        Activity activity = context4 instanceof Activity ? (Activity) context4 : null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("priceBreak");
        }
        if (x.c(stringExtra)) {
            searchActivatePresenter.d();
        }
        if (av0.b.a()) {
            try {
                Class<?> cls = Class.forName("com.ali.obo.debugsearch.MainActivity");
                View viewFindViewById5 = findViewById(2131366238);
                i.d(viewFindViewById5, "null cannot be cast to non-null type android.view.View");
                viewFindViewById5.setVisibility(0);
                viewFindViewById5.setOnClickListener(new be1.a(this, cls, 2));
            } catch (Exception e10) {
                l.c("AEANCSearchView", a8.a.a(CodeInputView.EMPTY_TEXT, e10), new Object[0]);
            }
        }
    }
}
