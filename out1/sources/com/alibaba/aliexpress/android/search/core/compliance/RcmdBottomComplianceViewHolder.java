package com.alibaba.aliexpress.android.search.core.compliance;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.p004work.WorkRequest;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.aliexpress.android.search.core.header.mindbar.ahe.AHEViewCreator;
import com.alibaba.aliexpress.android.search.core.utils.service.ISearchServiceV3;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.viewgroup.FelinFooterView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/compliance/RcmdBottomComplianceViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RcmdBottomComplianceViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final TextView f6943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final FrameLayout f6944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final FrameLayout f6945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final FelinFooterView f6946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ViewGroup f6947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final TextView f6948f;

    /* JADX WARN: Multi-variable type inference failed */
    public RcmdBottomComplianceViewHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = this.itemView.findViewById(2131368134);
        this.f6943a = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        View viewFindViewById2 = this.itemView.findViewById(2131368500);
        this.f6944b = viewFindViewById2 instanceof FrameLayout ? (FrameLayout) viewFindViewById2 : null;
        View viewFindViewById3 = this.itemView.findViewById(2131362901);
        this.f6945c = viewFindViewById3 instanceof FrameLayout ? (FrameLayout) viewFindViewById3 : null;
        View viewFindViewById4 = this.itemView.findViewById(2131364921);
        this.f6946d = viewFindViewById4 instanceof FelinFooterView ? (FelinFooterView) viewFindViewById4 : null;
        View viewFindViewById5 = this.itemView.findViewById(2131365712);
        this.f6947e = viewFindViewById5 instanceof ViewGroup ? (ViewGroup) viewFindViewById5 : null;
        View viewFindViewById6 = this.itemView.findViewById(2131365711);
        this.f6948f = viewFindViewById6 instanceof TextView ? (TextView) viewFindViewById6 : null;
    }

    public static void S(d dVar, final RcmdBottomComplianceViewHolder rcmdBottomComplianceViewHolder, final RcmdBottomComplianceBean rcmdBottomComplianceBean, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832600824")) {
            iSurgeon.surgeon$dispatch("1832600824", new Object[]{dVar, rcmdBottomComplianceViewHolder, rcmdBottomComplianceBean, view});
            return;
        }
        l<rb.d, kotlin.l> format = dVar.getFormat();
        if (format != null) {
            format.invoke(new rb.d(SearchEventType.RCMD_REQUEST_NEXT_PAGE_FOR_KR_TO_NEXT, null, new l<Object, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.core.compliance.RcmdBottomComplianceViewHolder$bind$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m107invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m107invoke(@NotNull Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "976614426")) {
                        iSurgeon2.surgeon$dispatch("976614426", new Object[]{this, obj});
                        return;
                    }
                    i.f(obj, "it");
                    if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                        FelinFooterView felinFooterView = this.this$0.f6946d;
                        if (felinFooterView != null) {
                            felinFooterView.setStatus(3);
                        }
                        FelinFooterView felinFooterView2 = this.this$0.f6946d;
                        if (felinFooterView2 != null) {
                            felinFooterView2.setVisibility(0);
                        }
                        TextView textView = this.this$0.f6943a;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        RcmdBottomComplianceViewHolder rcmdBottomComplianceViewHolder2 = this.this$0;
                        RcmdBottomComplianceBean rcmdBottomComplianceBean2 = rcmdBottomComplianceBean;
                        RcmdBottomComplianceViewHolder.U(rcmdBottomComplianceViewHolder2, rcmdBottomComplianceBean2 != null ? rcmdBottomComplianceBean2.data : null);
                    }
                }
            }, new Object[0], 2));
        }
    }

    public static void T(d dVar, final RcmdBottomComplianceViewHolder rcmdBottomComplianceViewHolder, final RcmdBottomComplianceBean rcmdBottomComplianceBean, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001852409")) {
            iSurgeon.surgeon$dispatch("2001852409", new Object[]{dVar, rcmdBottomComplianceViewHolder, rcmdBottomComplianceBean, view});
            return;
        }
        l<rb.d, kotlin.l> format = dVar.getFormat();
        if (format != null) {
            format.invoke(new rb.d(SearchEventType.RCMD_REQUEST_NEXT_PAGE_FOR_KR_TO_NEXT, null, new l<Object, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.core.compliance.RcmdBottomComplianceViewHolder$bind$2$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m108invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m108invoke(@NotNull Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1033489415")) {
                        iSurgeon2.surgeon$dispatch("-1033489415", new Object[]{this, obj});
                        return;
                    }
                    i.f(obj, "it");
                    FelinFooterView felinFooterView = this.this$0.f6946d;
                    if (felinFooterView != null) {
                        felinFooterView.setStatus(3);
                    }
                    FelinFooterView felinFooterView2 = this.this$0.f6946d;
                    if (felinFooterView2 != null) {
                        felinFooterView2.setVisibility(0);
                    }
                    ViewGroup viewGroup = this.this$0.f6947e;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    RcmdBottomComplianceViewHolder rcmdBottomComplianceViewHolder2 = this.this$0;
                    RcmdBottomComplianceBean rcmdBottomComplianceBean2 = rcmdBottomComplianceBean;
                    RcmdBottomComplianceViewHolder.U(rcmdBottomComplianceViewHolder2, rcmdBottomComplianceBean2 != null ? rcmdBottomComplianceBean2.data : null);
                }
            }, new Object[0], 2));
        }
    }

    public static final void U(RcmdBottomComplianceViewHolder rcmdBottomComplianceViewHolder, JSONObject jSONObject) {
        rcmdBottomComplianceViewHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250453092")) {
            iSurgeon.surgeon$dispatch("-250453092", new Object[]{rcmdBottomComplianceViewHolder, jSONObject});
        } else if (jSONObject != null) {
            jSONObject.put("requestStatus", CodeInputView.EMPTY_TEXT);
        }
    }

    public final void bind(@Nullable dt.a aVar, int i10, @Nullable List<? extends Object> list) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        FrameLayout frameLayout = this.f6945c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897833988")) {
            iSurgeon.surgeon$dispatch("-897833988", new Object[]{this, aVar, Integer.valueOf(i10), list});
            return;
        }
        super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.bind(aVar, i10, list);
        if (aVar instanceof d) {
            d dVar = (d) aVar;
            if (dVar.N0() == null) {
                return;
            }
            final RcmdBottomComplianceBean rcmdBottomComplianceBeanN0 = dVar.N0();
            if ((rcmdBottomComplianceBeanN0 != null ? rcmdBottomComplianceBeanN0.data : null) == null && rcmdBottomComplianceBeanN0 != null) {
                rcmdBottomComplianceBeanN0.data = new JSONObject();
            }
            TextView textView = this.f6943a;
            if (textView != null) {
                textView.setVisibility(0);
            }
            FelinFooterView felinFooterView = this.f6946d;
            if (felinFooterView != null) {
                felinFooterView.setVisibility(8);
            }
            ViewGroup viewGroup = this.f6947e;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            String string = (rcmdBottomComplianceBeanN0 == null || (jSONObject2 = rcmdBottomComplianceBeanN0.data) == null) ? null : jSONObject2.getString("viewMoreTitle");
            if (!TextUtils.isEmpty(string) && textView != null) {
                textView.setText(string);
            }
            String string2 = (rcmdBottomComplianceBeanN0 == null || (jSONObject = rcmdBottomComplianceBeanN0.data) == null) ? null : jSONObject.getString("requestStatus");
            FrameLayout frameLayout2 = this.f6944b;
            if (string2 != null) {
                if (string2.equals("error")) {
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                }
                if (string2.equals("finished")) {
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                } else if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
            } else {
                w9.b searchResult = dVar.getSearchResult();
                if (searchResult == null || !searchResult.hasMore()) {
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                } else if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
            }
            if (textView != null) {
                final d dVar2 = (d) aVar;
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.compliance.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RcmdBottomComplianceViewHolder.S(dVar2, this, rcmdBottomComplianceBeanN0, view);
                    }
                });
            }
            TextView textView2 = this.f6948f;
            if (textView2 != null) {
                final d dVar3 = (d) aVar;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.compliance.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RcmdBottomComplianceViewHolder.T(dVar3, this, rcmdBottomComplianceBeanN0, view);
                    }
                });
            }
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.templateUrl = "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-ae_rcmd_bottom_compliance/1.0.0/ahe.ae_rcmd_bottom_compliance.10000.zip";
            aHETemplateItem.version = WorkRequest.MIN_BACKOFF_MILLIS;
            aHETemplateItem.name = "ahe_ae_rcmd_bottom_compliance";
            JSONObject bottomComplianceParams = ((ISearchServiceV3) com.alibaba.droid.ripper.c.getServiceInstance(ISearchServiceV3.class)).getBottomComplianceParams();
            if (bottomComplianceParams != null) {
                try {
                    String string3 = bottomComplianceParams.getString("templateName");
                    long longValue = bottomComplianceParams.getLongValue("templateVersion");
                    String string4 = bottomComplianceParams.getString("templateUrl");
                    i.e(string3, "templateName");
                    if (t.t(string3, AHEJSConstants.MODULE_AHE, false) && !TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                        aHETemplateItem.templateUrl = string4;
                        aHETemplateItem.version = longValue;
                        aHETemplateItem.name = string3;
                    }
                    AHEViewCreator.h(frameLayout != null ? frameLayout.getContext() : null, frameLayout, aHETemplateItem, new AHEViewCreator(((d) aVar).getAHEEngine()), rcmdBottomComplianceBeanN0 != null ? rcmdBottomComplianceBeanN0.data : null);
                } catch (Exception unused) {
                }
            }
        }
    }
}
