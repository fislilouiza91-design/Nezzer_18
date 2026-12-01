package com.aliexpress.module.addon.anc.biz.components.recommend.tab;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.addon.anc.data.MultiOptionBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/module/addon/anc/biz/components/recommend/tab/CategoryTabLayout;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/aliexpress/module/addon/anc/data/MultiOptionBean;", "tabs", "Lkotlin/l;", "bindData", "(Ljava/util/List;)V", "Lcom/aliexpress/module/addon/anc/biz/components/recommend/tab/CategoryTabLayout$a;", "b", "Lcom/aliexpress/module/addon/anc/biz/components/recommend/tab/CategoryTabLayout$a;", "getTabSelectedListener", "()Lcom/aliexpress/module/addon/anc/biz/components/recommend/tab/CategoryTabLayout$a;", "setTabSelectedListener", "(Lcom/aliexpress/module/addon/anc/biz/components/recommend/tab/CategoryTabLayout$a;)V", "tabSelectedListener", "a", "module-addon_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CategoryTabLayout extends HorizontalScrollView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public a tabSelectedListener;

    public interface a {
        void a(@NotNull MultiOptionBean multiOptionBean);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CategoryTabLayout(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        i.f(context, "context");
    }

    public static void a(int i12, List list, CategoryTabLayout categoryTabLayout, View view, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762685239")) {
            iSurgeon.surgeon$dispatch("-762685239", new Object[]{Integer.valueOf(i12), list, categoryTabLayout, view, view2});
            return;
        }
        if (i12 >= list.size()) {
            return;
        }
        MultiOptionBean multiOptionBean = (MultiOptionBean) list.get(i12);
        if (multiOptionBean.checked) {
            return;
        }
        categoryTabLayout.b(view, i12, true);
        a aVar = categoryTabLayout.tabSelectedListener;
        if (aVar != null) {
            aVar.a(multiOptionBean);
        }
    }

    public final void b(View view, int i12, boolean z12) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42408491")) {
            iSurgeon.surgeon$dispatch("42408491", new Object[]{this, view, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1579720555")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1579720555", new Object[]{this, this, view})).booleanValue();
        } else {
            Rect rect = new Rect();
            getDrawingRect(rect);
            zBooleanValue = ((float) rect.left) < view.getX() && ((float) rect.right) > view.getX() + ((float) view.getWidth());
        }
        if (!zBooleanValue || i12 == 1) {
            int i13 = i12 < 3 ? -30 : 0;
            if (z12) {
                smoothScrollTo(((int) view.getX()) + i13, 0);
            } else {
                scrollTo(((int) view.getX()) + i13, 0);
            }
        }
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
    public final void bindData(@NotNull final List<? extends MultiOptionBean> tabs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218193980")) {
            iSurgeon.surgeon$dispatch("218193980", new Object[]{this, tabs});
            return;
        }
        i.f(tabs, "tabs");
        removeAllViews();
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int size = tabs.size();
        for (final int i12 = 0; i12 < size; i12++) {
            Context context = linearLayout.getContext();
            final View viewInflate = LayoutInflater.from(context).inflate(2131558809, (ViewGroup) linearLayout, false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                if (i12 == 0) {
                    marginLayoutParams.setMarginStart(com.alibaba.aliexpress.painter.util.c.a(context, 0.0f));
                }
                marginLayoutParams.setMarginEnd(this.f28134a);
            }
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.addon.anc.biz.components.recommend.tab.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CategoryTabLayout categoryTabLayout = this;
                    View view2 = viewInflate;
                    CategoryTabLayout.a(i12, tabs, categoryTabLayout, view2, view);
                }
            });
            if (tabs.get(i12).checked) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "544148275")) {
                    iSurgeon2.surgeon$dispatch("544148275", new Object[]{this, viewInflate});
                } else {
                    View viewFindViewById = viewInflate.findViewById(2131368383);
                    TextView textView = (TextView) viewInflate.findViewById(2131368062);
                    textView.setTextColor(getContext().getResources().getColor(2131099757));
                    viewFindViewById.setVisibility(0);
                    v7.a.C1013a c1013a = v7.a.f71345c;
                    Context context2 = textView.getContext();
                    i.e(context2, "tvTitle.context");
                    c1013a.getClass();
                    Typeface typefaceD = v7.a.C1013a.d(context2, 1, AEFontType.FONT_FAMILY_REGULAR);
                    if (typefaceD == null) {
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                    } else {
                        textView.setTypeface(typefaceD);
                    }
                }
                b(viewInflate, i12, false);
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2124897945")) {
                    iSurgeon3.surgeon$dispatch("-2124897945", new Object[]{this, viewInflate});
                } else {
                    View viewFindViewById2 = viewInflate.findViewById(2131368383);
                    TextView textView2 = (TextView) viewInflate.findViewById(2131368062);
                    textView2.setTextColor(getContext().getResources().getColor(2131099756));
                    viewFindViewById2.setVisibility(8);
                    v7.a.C1013a c1013a2 = v7.a.f71345c;
                    Context context3 = textView2.getContext();
                    i.e(context3, "tvTitle.context");
                    c1013a2.getClass();
                    v7.a.C1013a.d(context3, 0, AEFontType.FONT_FAMILY_REGULAR);
                }
            }
            ((TextView) viewInflate.findViewById(2131368062)).setText(tabs.get(i12).text);
            linearLayout.addView(viewInflate);
        }
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
    }

    @Nullable
    public final a getTabSelectedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1450888627") ? (a) iSurgeon.surgeon$dispatch("-1450888627", new Object[]{this}) : this.tabSelectedListener;
    }

    public final void setTabSelectedListener(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009130037")) {
            iSurgeon.surgeon$dispatch("-2009130037", new Object[]{this, aVar});
        } else {
            this.tabSelectedListener = aVar;
        }
    }

    public /* synthetic */ CategoryTabLayout(Context context, AttributeSet attributeSet, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f28134a = com.alibaba.aliexpress.painter.util.c.a(context, 12.0f);
        setHorizontalScrollBarEnabled(false);
    }
}
