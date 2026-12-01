package com.aliexpress.android.aesearch.srp.module.aipanel;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aeaicart.ui.dialog.n;
import com.aliexpress.android.aeaicart.ui.dialog.r;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u00011B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007JK\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u0017J%\u0010$\u001a\u00020\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010#\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b$\u0010%J'\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/aipanel/AiGuidePanelView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/aliexpress/android/aesearch/srp/module/aipanel/AiGuidePanelViewModel;", "viewModel", "Lkotlin/Function0;", "Lkotlin/l;", "onToggle", "Lkotlin/Function1;", InitSecurityBridge.BLANK_STRING, "onKeywordClick", "onKeywordExpose", "bind", "(Lcom/aliexpress/android/aesearch/srp/module/aipanel/AiGuidePanelViewModel;Lkv1/a;Lkv1/l;Lkv1/l;)V", "iconUrl", "loadAiLogo", "(Ljava/lang/String;)V", "showBackground", "()V", InitSecurityBridge.BLANK_STRING, "targetHeightPx", "onStart", "onEnd", "playExpandAnimation", "(ILkv1/a;Lkv1/a;)V", "playCollapseAnimation", "cancelAnimations", InitSecurityBridge.BLANK_STRING, "Lqz/a;", "blocks", "selectedKeyword", "loadContentBlocks", "(Ljava/util/List;Ljava/lang/String;)V", AEDetailRichTextBannerItem.TYPE_TEXT, "Landroid/widget/TextView;", "hostTv", "Landroid/text/SpannableStringBuilder;", "parseRichText", "(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)Landroid/text/SpannableStringBuilder;", "newSelectedKeyword", "previousKeyword", "updateKeywordSelection", "(Ljava/lang/String;Ljava/lang/String;)V", "Companion", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AiGuidePanelView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final View a;

    @Nullable
    public final ImageView b;

    @Nullable
    public final TextView c;

    @Nullable
    public final ImageView d;

    @Nullable
    public final AiGuidePanelScrollView e;

    @Nullable
    public final LinearLayout f;

    @Nullable
    public final FrameLayout g;

    @NotNull
    public final LinkedHashMap h;

    @Nullable
    public ValueAnimator i;

    @Nullable
    public ValueAnimator j;

    @Nullable
    public l<? super String, kotlin.l> k;

    @Nullable
    public l<? super String, kotlin.l> l;

    public static final class b extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-807901526")) {
                iSurgeon.surgeon$dispatch("-807901526", new Object[]{this, view});
                return;
            }
            i.f(view, "widget");
            l lVar = AiGuidePanelView.this.k;
            if (lVar != null) {
                lVar.invoke(this.b);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "306276173")) {
                iSurgeon.surgeon$dispatch("306276173", new Object[]{this, textPaint});
            } else {
                i.f(textPaint, "ds");
                textPaint.setUnderlineText(false);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public AiGuidePanelView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(View view, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308104781")) {
            iSurgeon.surgeon$dispatch("-1308104781", new Object[]{aVar, view});
        } else {
            aVar.invoke();
        }
    }

    public static void b(View view, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600077105")) {
            iSurgeon.surgeon$dispatch("1600077105", new Object[]{aVar, view});
        } else {
            aVar.invoke();
        }
    }

    public static void d(AiGuidePanelScrollView aiGuidePanelScrollView, View view) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425783842")) {
            iSurgeon.surgeon$dispatch("1425783842", new Object[]{aiGuidePanelScrollView, view});
        } else {
            i.f(aiGuidePanelScrollView, "$sv");
            aiGuidePanelScrollView.post(new com.aliexpress.android.aehome.modules.searchBar.a(aiGuidePanelScrollView, i));
        }
    }

    public static void e(int i, AiGuidePanelView aiGuidePanelView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976064542")) {
            iSurgeon.surgeon$dispatch("976064542", new Object[]{Integer.valueOf(i), aiGuidePanelView, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        aiGuidePanelView.j(iIntValue);
        aiGuidePanelView.setAlpha(iIntValue / i);
    }

    public static void f(View view, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001497486")) {
            iSurgeon.surgeon$dispatch("-2001497486", new Object[]{aVar, view});
        } else {
            aVar.invoke();
        }
    }

    public static void g(int i, AiGuidePanelView aiGuidePanelView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39908814")) {
            iSurgeon.surgeon$dispatch("-39908814", new Object[]{Integer.valueOf(i), aiGuidePanelView, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        float f = i > 0 ? iIntValue / i : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        aiGuidePanelView.j(iIntValue);
        aiGuidePanelView.setAlpha(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupScrollArrow$lambda-22$lambda-21, reason: not valid java name */
    public static final void m483setupScrollArrow$lambda22$lambda21(AiGuidePanelScrollView aiGuidePanelScrollView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863198417")) {
            iSurgeon.surgeon$dispatch("1863198417", new Object[]{aiGuidePanelScrollView});
        } else {
            i.f(aiGuidePanelScrollView, "$sv");
            aiGuidePanelScrollView.fullScroll(SecExceptionCode.SEC_ERROR_INIT_STRONG_DEPEND_ERROR);
        }
    }

    public final void bind(@NotNull AiGuidePanelViewModel viewModel, @NotNull kv1.a<kotlin.l> onToggle, @NotNull l<? super String, kotlin.l> onKeywordClick, @NotNull l<? super String, kotlin.l> onKeywordExpose) {
        String strC;
        FrameLayout frameLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769141985")) {
            iSurgeon.surgeon$dispatch("769141985", new Object[]{this, viewModel, onToggle, onKeywordClick, onKeywordExpose});
            return;
        }
        i.f(viewModel, "viewModel");
        i.f(onToggle, "onToggle");
        i.f(onKeywordClick, "onKeywordClick");
        i.f(onKeywordExpose, "onKeywordExpose");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1389931592")) {
            iSurgeon2.surgeon$dispatch("1389931592", new Object[]{this, viewModel, onToggle});
        } else {
            TextView textView = this.c;
            if (textView != null) {
                qz.c cVarX0 = viewModel.X0();
                if (cVarX0 == null || (strC = cVarX0.c()) == null) {
                    strC = InitSecurityBridge.BLANK_STRING;
                }
                textView.setText(strC);
            }
            if (textView != null) {
                textView.setTextDirection(5);
            }
            if (textView != null) {
                textView.setOnClickListener(new n(onToggle, 1));
            }
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setOnClickListener(new a(onToggle, 0));
            }
            ImageView imageView2 = this.d;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new c11.a(onToggle, 1));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-871879763")) {
            iSurgeon3.surgeon$dispatch("-871879763", new Object[]{this});
        } else {
            AiGuidePanelScrollView aiGuidePanelScrollView = this.e;
            if (aiGuidePanelScrollView != null && (frameLayout = this.g) != null) {
                frameLayout.setOnClickListener(new r(aiGuidePanelScrollView, 1));
                aiGuidePanelScrollView.setOnScrollChangedCallback(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelView$setupScrollArrow$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m486invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m486invoke() {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1414513395")) {
                            iSurgeon4.surgeon$dispatch("1414513395", new Object[]{this});
                        } else {
                            this.this$0.k();
                        }
                    }
                });
            }
        }
        this.k = onKeywordClick;
        this.l = onKeywordExpose;
    }

    public final void cancelAnimations() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836927587")) {
            iSurgeon.surgeon$dispatch("1836927587", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.i = null;
        ValueAnimator valueAnimator2 = this.j;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.j = null;
    }

    public final int h(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "732368227") ? ((Integer) iSurgeon.surgeon$dispatch("732368227", new Object[]{this, Float.valueOf(f)})).intValue() : com.aliexpress.service.utils.a.a(getContext(), f);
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
    public final void i(qz.a aVar, String str) {
        char c;
        View view;
        List<String> list;
        int i;
        int iC;
        View view2;
        TextView textView;
        int i2 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938819794")) {
            iSurgeon.surgeon$dispatch("-938819794", new Object[]{this, aVar, str});
            return;
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            return;
        }
        String strB = aVar.b();
        int i3 = -2;
        int i4 = -1;
        if (i.a(strB, "Pure_Text")) {
            Iterator<T> it = aVar.a().iterator();
            while (it.hasNext()) {
                String strA = ((qz.b) it.next()).a();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-870854239")) {
                    textView = (TextView) iSurgeon2.surgeon$dispatch("-870854239", new Object[]{this, strA});
                } else {
                    TextView textView2 = new TextView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = h(4.0f);
                    textView2.setLayoutParams(layoutParams);
                    textView2.setText(strA);
                    textView2.setTextSize(14.0f);
                    textView2.setTextColor(Color.parseColor("#191919"));
                    textView2.setTextDirection(5);
                    textView = textView2;
                }
                linearLayout.addView(textView);
            }
            return;
        }
        if (i.a(strB, "Search_Fields")) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "53607470")) {
                iSurgeon3.surgeon$dispatch("53607470", new Object[]{this, aVar, linearLayout, str});
                return;
            }
            View viewInflate = LayoutInflater.from(getContext()).inflate(2131559575, (ViewGroup) linearLayout, false);
            i.e(viewInflate, "blockView");
            iy.a aVar2 = new iy.a(viewInflate);
            LinearLayout linearLayout2 = (LinearLayout) aVar2.b(2131364667);
            String strC = aVar.c();
            if (strC == null || strC.length() == 0) {
                c = 2;
            } else {
                c = 2;
                ImageView imageView = (ImageView) aVar2.b(2131364124);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (imageView != null) {
                    te.g.n().q(imageView, RequestParams.p().O0(strC).S0(48).P(48));
                }
            }
            TextView textView3 = (TextView) aVar2.b(2131367100);
            if (textView3 != null) {
                textView3.setText(aVar.d());
            }
            if (textView3 != null) {
                textView3.setTextDirection(5);
            }
            for (qz.b bVar : aVar.a()) {
                String strA2 = bVar.a();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "59269945")) {
                    Object[] objArr = new Object[i2];
                    objArr[0] = this;
                    objArr[1] = strA2;
                    objArr[c] = str;
                    view2 = (View) iSurgeon4.surgeon$dispatch("59269945", objArr);
                } else {
                    LinearLayout linearLayout3 = new LinearLayout(getContext());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i4, i3);
                    layoutParams2.topMargin = h(8.0f);
                    linearLayout3.setLayoutParams(layoutParams2);
                    linearLayout3.setOrientation(0);
                    linearLayout3.setLayoutDirection(i2);
                    ImageView imageView2 = new ImageView(getContext());
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(h(3.5f), h(18.0f));
                    layoutParams3.setMarginEnd(h(6.0f));
                    imageView2.setLayoutParams(layoutParams3);
                    imageView2.setImageResource(2131233882);
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    linearLayout3.addView(imageView2);
                    TextView textView4 = new TextView(getContext());
                    textView4.setLayoutParams(new LinearLayout.LayoutParams(0, i3, 1.0f));
                    textView4.setTextSize(14.0f);
                    textView4.setTextColor(Color.parseColor("#191919"));
                    textView4.setTextDirection(5);
                    textView4.setIncludeFontPadding(false);
                    textView4.setLineSpacing(com.aliexpress.service.utils.a.a(textView4.getContext(), 8.0f), 1.0f);
                    textView4.setPadding(0, 0, 0, com.aliexpress.service.utils.a.a(textView4.getContext(), 4.0f));
                    textView4.setMovementMethod(LinkMovementMethod.getInstance());
                    textView4.setText(parseRichText(strA2, str, textView4));
                    linearLayout3.addView(textView4);
                    view = linearLayout3;
                }
                if (linearLayout2 != null) {
                    view = view2;
                    linearLayout2.addView(view);
                }
                view = view2;
                String strA3 = bVar.a();
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "2049180490")) {
                    list = (List) iSurgeon5.surgeon$dispatch("2049180490", new Object[]{this, strA3});
                } else {
                    ArrayList arrayList = new ArrayList();
                    int i5 = 0;
                    while (i5 < strA3.length()) {
                        if (!t.s(strA3, i5, "##", false) || (iC = w.C(strA3, "##", (i = i5 + 2), false, 4)) <= i) {
                            i5++;
                        } else {
                            String strSubstring = strA3.substring(i, iC);
                            i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            arrayList.add(strSubstring);
                            i5 = iC + 2;
                        }
                    }
                    list = arrayList;
                }
                c = 2;
                for (String str2 : list) {
                    l<? super String, kotlin.l> lVar = this.l;
                    if (lVar != null) {
                        lVar.invoke(str2);
                    }
                }
                i2 = 3;
                i3 = -2;
                i4 = -1;
            }
            linearLayout.addView(viewInflate);
        }
    }

    public final void j(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966256583")) {
            iSurgeon.surgeon$dispatch("1966256583", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i;
        setLayoutParams(layoutParams);
    }

    public final void k() {
        FrameLayout frameLayout;
        View childAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915045447")) {
            iSurgeon.surgeon$dispatch("-1915045447", new Object[]{this});
            return;
        }
        AiGuidePanelScrollView aiGuidePanelScrollView = this.e;
        if (aiGuidePanelScrollView == null || (frameLayout = this.g) == null || (childAt = aiGuidePanelScrollView.getChildAt(0)) == null) {
            return;
        }
        frameLayout.setVisibility((childAt.getHeight() - aiGuidePanelScrollView.getHeight()) - aiGuidePanelScrollView.getScrollY() <= 100 ? 8 : 0);
    }

    public final void loadAiLogo(@NotNull String iconUrl) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-423119427")) {
            iSurgeon.surgeon$dispatch("-423119427", new Object[]{this, iconUrl});
            return;
        }
        i.f(iconUrl, "iconUrl");
        ImageView imageView = this.b;
        if (imageView != null && iconUrl.length() > 0) {
            te.g.n().q(imageView, RequestParams.p().O0(iconUrl).S0(72).P(72));
        }
    }

    public final void loadContentBlocks(@NotNull List<qz.a> blocks, @Nullable String selectedKeyword) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-216178752")) {
            iSurgeon.surgeon$dispatch("-216178752", new Object[]{this, blocks, selectedKeyword});
            return;
        }
        i.f(blocks, "blocks");
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        this.h.clear();
        for (qz.a aVar : blocks) {
            try {
                i(aVar, selectedKeyword);
            } catch (Exception unused) {
                aVar.b();
            }
        }
        k();
    }

    @NotNull
    public final SpannableStringBuilder parseRichText(@NotNull String text, @Nullable String selectedKeyword, @NotNull TextView hostTv) {
        int i;
        int iC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511960529")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("1511960529", new Object[]{this, text, selectedKeyword, hostTv});
        }
        i.f(text, AEDetailRichTextBannerItem.TYPE_TEXT);
        i.f(hostTv, "hostTv");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (i2 < text.length()) {
            if (t.s(text, i2, "##", false)) {
                int i3 = i2 + 2;
                int iC2 = w.C(text, "##", i3, false, 4);
                if (iC2 > i3) {
                    String strSubstring = text.substring(i3, iC2);
                    i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) strSubstring);
                    int length2 = spannableStringBuilder.length();
                    boolean zEquals = strSubstring.equals(selectedKeyword);
                    Context context = getContext();
                    i.e(context, "context");
                    e eVar = new e(zEquals, context);
                    spannableStringBuilder.setSpan(eVar, length, length2, 33);
                    spannableStringBuilder.setSpan(new b(strSubstring), length, length2, 33);
                    LinkedHashMap linkedHashMap = this.h;
                    Object arrayList = linkedHashMap.get(strSubstring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(strSubstring, arrayList);
                    }
                    ((List) arrayList).add(new Pair(eVar, hostTv));
                    i2 = iC2 + 2;
                } else {
                    spannableStringBuilder.append(text.charAt(i2));
                    i2++;
                }
            } else if (!t.s(text, i2, "**", false) || (iC = w.C(text, "**", (i = i2 + 2), false, 4)) <= i) {
                int i4 = 1;
                spannableStringBuilder.append(text.charAt(i2));
                i2 += i4;
            } else {
                String strSubstring2 = text.substring(i, iC);
                i.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int length3 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) strSubstring2);
                spannableStringBuilder.setSpan(new StyleSpan(1), length3, spannableStringBuilder.length(), 33);
                i2 = iC + 2;
            }
        }
        return spannableStringBuilder;
    }

    public final void playCollapseAnimation(final int targetHeightPx, @NotNull kv1.a<kotlin.l> onStart, @NotNull final kv1.a<kotlin.l> onEnd) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210795306")) {
            iSurgeon.surgeon$dispatch("-1210795306", new Object[]{this, Integer.valueOf(targetHeightPx), onStart, onEnd});
            return;
        }
        i.f(onStart, "onStart");
        i.f(onEnd, "onEnd");
        cancelAnimations();
        onStart.invoke();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(targetHeightPx, 0);
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.c
            public final /* synthetic */ AiGuidePanelView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AiGuidePanelView.g(targetHeightPx, this.b, valueAnimator);
            }
        });
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelView.playCollapseAnimation.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m484invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m484invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1484476153")) {
                    iSurgeon2.surgeon$dispatch("-1484476153", new Object[]{this});
                    return;
                }
                AiGuidePanelView.this.j(0);
                AiGuidePanelView.this.setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                AiGuidePanelView.this.setVisibility(8);
                onEnd.invoke();
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1886469902")) {
            iSurgeon2.surgeon$dispatch("1886469902", new Object[]{this, valueAnimatorOfInt, aVar});
        } else {
            valueAnimatorOfInt.addListener(new d(aVar));
        }
        valueAnimatorOfInt.start();
        this.j = valueAnimatorOfInt;
    }

    public final void playExpandAnimation(final int targetHeightPx, @NotNull kv1.a<kotlin.l> onStart, @NotNull final kv1.a<kotlin.l> onEnd) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313322441")) {
            iSurgeon.surgeon$dispatch("1313322441", new Object[]{this, Integer.valueOf(targetHeightPx), onStart, onEnd});
            return;
        }
        i.f(onStart, "onStart");
        i.f(onEnd, "onEnd");
        cancelAnimations();
        setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        setVisibility(0);
        onStart.invoke();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, targetHeightPx);
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.b
            public final /* synthetic */ AiGuidePanelView b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AiGuidePanelView.e(targetHeightPx, this.b, valueAnimator);
            }
        });
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelView.playExpandAnimation.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m485invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m485invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-890321868")) {
                    iSurgeon2.surgeon$dispatch("-890321868", new Object[]{this});
                    return;
                }
                AiGuidePanelView.this.j(targetHeightPx);
                AiGuidePanelView.this.setAlpha(1.0f);
                onEnd.invoke();
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1886469902")) {
            iSurgeon2.surgeon$dispatch("1886469902", new Object[]{this, valueAnimatorOfInt, aVar});
        } else {
            valueAnimatorOfInt.addListener(new d(aVar));
        }
        valueAnimatorOfInt.start();
        this.i = valueAnimatorOfInt;
    }

    public final void showBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212323937")) {
            iSurgeon.surgeon$dispatch("1212323937", new Object[]{this});
            return;
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public final void updateKeywordSelection(@Nullable String newSelectedKeyword, @Nullable String previousKeyword) {
        List<Pair> list;
        List<Pair> list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994495404")) {
            iSurgeon.surgeon$dispatch("-1994495404", new Object[]{this, newSelectedKeyword, previousKeyword});
            return;
        }
        LinkedHashMap linkedHashMap = this.h;
        if (previousKeyword != null && (list2 = (List) linkedHashMap.get(previousKeyword)) != null) {
            for (Pair pair : list2) {
                e eVar = (e) pair.component1();
                TextView textView = (TextView) pair.component2();
                eVar.a(false);
                textView.invalidate();
            }
        }
        if (newSelectedKeyword == null || (list = (List) linkedHashMap.get(newSelectedKeyword)) == null) {
            return;
        }
        for (Pair pair2 : list) {
            e eVar2 = (e) pair2.component1();
            TextView textView2 = (TextView) pair2.component2();
            eVar2.a(true);
            textView2.invalidate();
        }
    }

    public /* synthetic */ AiGuidePanelView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiGuidePanelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.h = new LinkedHashMap();
        setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
        setClipChildren(true);
        setClipToPadding(true);
        LayoutInflater.from(context).inflate(2131560026, (ViewGroup) this, true);
        iy.a aVar = new iy.a(this);
        this.a = aVar.b(2131368242);
        this.b = (ImageView) aVar.b(2131364314);
        this.c = (TextView) aVar.b(2131367681);
        this.d = (ImageView) aVar.b(2131364315);
        this.e = (AiGuidePanelScrollView) aVar.b(2131366603);
        this.f = (LinearLayout) aVar.b(2131364638);
        this.g = (FrameLayout) aVar.b(2131363469);
        dh0.f.j(this);
        setLayoutDirection(3);
    }
}
