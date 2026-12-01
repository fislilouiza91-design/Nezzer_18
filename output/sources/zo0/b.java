package zo0;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.global.payment.one_click.floor.summary_checkout.data.CssStyle;
import com.aliexpress.module.global.payment.one_click.floor.summary_checkout.data.SummaryItem;
import hk.a;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import mh0.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zo0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends PaymentBaseComponent<uo0.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f75589a;

    public static void s(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225676128")) {
            iSurgeon.surgeon$dispatch("1225676128", new Object[]{view});
        }
    }

    @Override // st.a
    public final ANCHolder create(final ViewGroup parent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980220877")) {
            return (PaymentBaseComponent.GBPaymentFloorViewHolder2) iSurgeon.surgeon$dispatch("980220877", new Object[]{this, parent});
        }
        i.f(parent, "parent");
        Context context = parent.getContext();
        i.e(context, "parent.context");
        this.f75589a = context;
        final LinearLayout linearLayout = new LinearLayout(parent.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new PaymentBaseComponent.GBPaymentFloorViewHolder2<uo0.a>(linearLayout, parent, this) { // from class: com.aliexpress.module.global.payment.one_click.floor2.summary_checkout.Summary$create$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ LinearLayout f30889c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ ViewGroup f30890d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f30891e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(linearLayout, 0);
                this.f30889c = linearLayout;
                this.f30890d = parent;
                this.f30891e = this;
            }

            @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
            public final void T(a aVar) {
                b bVar;
                Object objM197constructorimpl;
                uo0.a viewModel = (uo0.a) aVar;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1585517194")) {
                    iSurgeon2.surgeon$dispatch("-1585517194", new Object[]{this, viewModel});
                    return;
                }
                i.f(viewModel, "viewModel");
                LinearLayout linearLayout2 = this.f30889c;
                linearLayout2.removeAllViews();
                List<SummaryItem> listX0 = viewModel.X0();
                if (listX0 != null) {
                    listX0.size();
                }
                List<SummaryItem> listX1 = viewModel.X0();
                if (listX1 != null) {
                    int i12 = 0;
                    for (Object obj : listX1) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            r.l();
                            throw null;
                        }
                        SummaryItem summaryItem = (SummaryItem) obj;
                        ViewGroup viewGroup = this.f30890d;
                        View viewA = ag0.i.a(viewGroup, 2131558596, viewGroup, false);
                        SummaryItem.Title title = summaryItem.title;
                        b bVar2 = this.f30891e;
                        if (title != null) {
                            TextView textView = (TextView) viewA.findViewById(2131368062);
                            textView.setText(title.title);
                            RemoteImageView remoteImageView = title.titlePrevious ? (RemoteImageView) viewA.findViewById(2131365872) : (RemoteImageView) viewA.findViewById(2131365855);
                            if (TextUtils.isEmpty(title.icon)) {
                                remoteImageView.setVisibility(8);
                            } else {
                                remoteImageView.load(title.icon);
                                remoteImageView.setVisibility(0);
                            }
                            bVar2.t(textView, title.style);
                            String str = title.schema;
                            String str2 = title.data;
                            RemoteImageView icon = remoteImageView;
                            bVar = bVar2;
                            bVar.u(textView, i12, str, str2, null, viewModel);
                            i.e(icon, "icon");
                            bVar.u(icon, i12, title.schema, title.data, null, viewModel);
                        } else {
                            bVar = bVar2;
                        }
                        SummaryItem.Title title2 = summaryItem.subTitle;
                        if (title2 != null) {
                            TextView textView2 = (TextView) viewA.findViewById(2131368026);
                            textView2.setVisibility(0);
                            textView2.setText(title2.title);
                            bVar.t(textView2, title2.style);
                            bVar.u(textView2, i12, title2.schema, title2.data, null, viewModel);
                        }
                        SummaryItem.Content content = summaryItem.content;
                        if (content != null) {
                            TextView tv_content = (TextView) viewA.findViewById(2131367211);
                            JSONObject jSONObject = content.selectedPromotionInfo;
                            if (jSONObject == null) {
                                jSONObject = (JSONObject) JSON.toJSON(summaryItem);
                            }
                            i.e(tv_content, "tv_content");
                            bVar.u(tv_content, i12, content.schema, content.data, jSONObject, viewModel);
                            tv_content.setText(content.content);
                            String str3 = content.content;
                            if (str3 == null || w.E(str3)) {
                                tv_content.setVisibility(8);
                            } else {
                                tv_content.setVisibility(0);
                                bVar.t(tv_content, content.style);
                            }
                            TextView tvContentPrefix = (TextView) viewA.findViewById(2131367734);
                            String str4 = content.preContentDesc;
                            if (str4 != null && (!w.E(str4))) {
                                try {
                                    String str5 = content.preContentDesc;
                                    i.e(tvContentPrefix, "tvContentPrefix");
                                    try {
                                        objM197constructorimpl = Result.m197constructorimpl(Html.fromHtml(str5, new g(tvContentPrefix, null, null, null, null), null));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        tvContentPrefix = tvContentPrefix;
                                        objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th));
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                Object obj2 = objM197constructorimpl;
                                if (Result.m203isFailureimpl(obj2)) {
                                    obj2 = null;
                                }
                                tvContentPrefix.setText((CharSequence) obj2);
                            }
                            TextView ifv_right_arrow_icon = (TextView) viewA.findViewById(2131363896);
                            i.e(ifv_right_arrow_icon, "ifv_right_arrow_icon");
                            bVar.v(ifv_right_arrow_icon);
                            if (TextUtils.isEmpty(content.schema)) {
                                ifv_right_arrow_icon.setVisibility(8);
                            } else {
                                bVar.t(ifv_right_arrow_icon, content.style);
                                ifv_right_arrow_icon.setVisibility(0);
                            }
                        }
                        if (i12 == 0) {
                            int paddingLeft = viewA.getPaddingLeft();
                            int paddingTop = viewA.getPaddingTop();
                            int paddingRight = viewA.getPaddingRight();
                            Context context2 = bVar.f75589a;
                            if (context2 == null) {
                                i.o("mContext");
                                throw null;
                            }
                            viewA.setPadding(paddingLeft, paddingTop, paddingRight, com.aliexpress.service.utils.a.a(context2, 0.0f));
                        }
                        linearLayout2.addView(viewA);
                        i12 = i13;
                    }
                }
            }
        };
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t(@NotNull TextView textView, @Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80480851")) {
            iSurgeon.surgeon$dispatch("80480851", new Object[]{this, textView, cssStyle, 12});
            return;
        }
        if (cssStyle == null) {
            textView.setTextColor(textView.getContext().getResources().getColor(2131099912));
            return;
        }
        try {
            String color = cssStyle.getColor();
            if (color == null) {
                color = com.aliexpress.android.placeorder.types.ordertotal.CssStyle.DEFAULT_TEXT_COLOR;
            }
            textView.setTextColor(Color.parseColor(color));
            textView.setTypeface(textView.getTypeface(), i.a(cssStyle.getBold(), Boolean.TRUE) ? 1 : 0);
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Integer fontSize = cssStyle.getFontSize();
        textView.setTextSize(1, fontSize != null ? fontSize.intValue() : 12);
        Boolean strikeThru = cssStyle.getStrikeThru();
        Boolean bool = Boolean.TRUE;
        if (i.a(strikeThru, bool) || i.a(cssStyle.getStrikethrough(), bool)) {
            textView.getPaint().setFlags(textView.getPaint().getFlags() | 16);
        }
    }

    public final void u(@NotNull View view, int i12, @Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @NotNull uo0.a viewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560387727")) {
            iSurgeon.surgeon$dispatch("560387727", new Object[]{this, view, Integer.valueOf(i12), str, str2, jSONObject, viewModel});
            return;
        }
        i.f(viewModel, "viewModel");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        view.setOnClickListener(new a());
    }

    public final void v(@NotNull TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151135926")) {
            iSurgeon.surgeon$dispatch("-151135926", new Object[]{this, textView});
        } else if (com.aliexpress.service.utils.a.p(textView.getContext())) {
            textView.setText(textView.getContext().getString(2131888415));
        } else {
            textView.setText(textView.getContext().getString(2131888419));
        }
    }
}
