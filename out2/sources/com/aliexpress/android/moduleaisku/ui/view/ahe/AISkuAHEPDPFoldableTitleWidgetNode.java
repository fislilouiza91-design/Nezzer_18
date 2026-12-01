package com.aliexpress.android.moduleaisku.ui.view.ahe;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.moduleaisku.ui.component.k;
import com.aliexpress.android.moduleaisku.ui.view.AISkuFoldableTextView;
import com.aliexpress.android.moduleaisku.util.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import kotlin.text.s;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0002-.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/ahe/AISkuAHEPDPFoldableTitleWidgetNode;", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "widgetNode", InitSecurityBridge.BLANK_STRING, "deepClone", "Lkotlin/l;", "onClone", "(Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;Z)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "onCreateView", "(Landroid/content/Context;)Landroid/view/View;", "weakView", "onRenderView", "(Landroid/content/Context;Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "eventId", "onBindEvent", "(Landroid/content/Context;Landroid/view/View;J)V", InitSecurityBridge.BLANK_STRING, "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "key", "value", "onSetObjAttribute", "(JLjava/lang/Object;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Lcom/alibaba/fastjson/JSONObject;", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$State;", "mState", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$State;", "Lkotlin/Function0;", "onExpanded", "Lkv1/a;", "Companion", "Builder", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAHEPDPFoldableTitleWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEPDPFOLDABLETITLE_DATA = 33556442494L;
    public static final long AHE_WIDGET_PDPFOLDABLETITLE = 4209940861967631L;

    @Nullable
    private JSONObject data;

    @NotNull
    private AISkuFoldableTextView.State mState = AISkuFoldableTextView.State.COLLAPSED;

    @Nullable
    private a<l> onExpanded;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/ahe/AISkuAHEPDPFoldableTitleWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "Lkotlin/Function0;", "Lkotlin/l;", "onExpanded", "<init>", "(Lkv1/a;)V", InitSecurityBridge.BLANK_STRING, "object", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "Lkv1/a;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final a<l> onExpanded;

        /* JADX WARN: Illegal instructions before constructor call */
        public Builder() {
            a aVar = null;
            this(aVar, 1, aVar);
        }

        @NotNull
        public AHEWidgetNode build(@Nullable Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-142882189")) {
                return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-142882189", new Object[]{this, object});
            }
            AISkuAHEPDPFoldableTitleWidgetNode aISkuAHEPDPFoldableTitleWidgetNode = new AISkuAHEPDPFoldableTitleWidgetNode();
            aISkuAHEPDPFoldableTitleWidgetNode.onExpanded = this.onExpanded;
            return aISkuAHEPDPFoldableTitleWidgetNode;
        }

        public Builder(@Nullable a<l> aVar) {
            this.onExpanded = aVar;
        }

        public /* synthetic */ Builder(a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : aVar);
        }
    }

    public static final class b implements AISkuFoldableTextView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.aliexpress.android.moduleaisku.ui.view.AISkuFoldableTextView.b
        public final void a(@NotNull AISkuFoldableTextView.State state) {
            a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "337216759")) {
                iSurgeon.surgeon$dispatch("337216759", new Object[]{this, state});
                return;
            }
            AISkuAHEPDPFoldableTitleWidgetNode aISkuAHEPDPFoldableTitleWidgetNode = AISkuAHEPDPFoldableTitleWidgetNode.this;
            if (aISkuAHEPDPFoldableTitleWidgetNode.mState != state) {
                aISkuAHEPDPFoldableTitleWidgetNode.mState = state;
                JSONObject jSONObject = aISkuAHEPDPFoldableTitleWidgetNode.data;
                if (jSONObject != null) {
                    jSONObject.put("state", state == AISkuFoldableTextView.State.COLLAPSED ? "collapsed" : AHEHarnessHomeExpandCouponEventHandler.FIELD_EXPANDED);
                }
                if (state == AISkuFoldableTextView.State.EXPANDED && (aVar = aISkuAHEPDPFoldableTitleWidgetNode.onExpanded) != null) {
                    aVar.invoke();
                }
                aISkuAHEPDPFoldableTitleWidgetNode.requestLayout();
            }
        }
    }

    public static final class c extends d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context b;
        public final /* synthetic */ SpannableStringBuilder c;
        public final /* synthetic */ Ref.IntRef d;
        public final /* synthetic */ int e;
        public final /* synthetic */ JSONArray f;
        public final /* synthetic */ View g;
        public final /* synthetic */ int h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, SpannableStringBuilder spannableStringBuilder, Ref.IntRef intRef, int i, JSONArray jSONArray, View view, int i2) {
            super(context);
            this.b = context;
            this.c = spannableStringBuilder;
            this.d = intRef;
            this.e = i;
            this.f = jSONArray;
            this.g = view;
            this.h = i2;
        }

        public final void c(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-400242904")) {
                iSurgeon.surgeon$dispatch("-400242904", new Object[]{this, bitmap});
                return;
            }
            k kVar = new k(this.b, i.a(bitmap, this.h), 1);
            Ref.IntRef intRef = this.d;
            int i = intRef.element;
            SpannableStringBuilder spannableStringBuilder = this.c;
            spannableStringBuilder.setSpan(kVar, i, 2 + i, 33);
            intRef.element += 3;
            if (this.e == this.f.size() - 1) {
                ((AISkuFoldableTextView) this.g).setText(spannableStringBuilder);
            }
        }
    }

    @NotNull
    public AHEWidgetNode build(@Nullable Object object) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275145764")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1275145764", new Object[]{this, object});
        }
        AISkuAHEPDPFoldableTitleWidgetNode aISkuAHEPDPFoldableTitleWidgetNode = new AISkuAHEPDPFoldableTitleWidgetNode();
        aISkuAHEPDPFoldableTitleWidgetNode.onExpanded = this.onExpanded;
        return aISkuAHEPDPFoldableTitleWidgetNode;
    }

    public void onBindEvent(@NotNull Context context, @NotNull View weakView, long eventId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713680656")) {
            iSurgeon.surgeon$dispatch("1713680656", new Object[]{this, context, weakView, Long.valueOf(eventId)});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(weakView, "weakView");
        super.onBindEvent(context, weakView, eventId);
    }

    public void onClone(@Nullable AHEWidgetNode widgetNode, boolean deepClone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121423256")) {
            iSurgeon.surgeon$dispatch("-1121423256", new Object[]{this, widgetNode, Boolean.valueOf(deepClone)});
            return;
        }
        if (widgetNode == null || !(widgetNode instanceof AISkuAHEPDPFoldableTitleWidgetNode)) {
            return;
        }
        super.onClone(widgetNode, deepClone);
        AISkuAHEPDPFoldableTitleWidgetNode aISkuAHEPDPFoldableTitleWidgetNode = (AISkuAHEPDPFoldableTitleWidgetNode) widgetNode;
        this.data = aISkuAHEPDPFoldableTitleWidgetNode.data;
        this.onExpanded = aISkuAHEPDPFoldableTitleWidgetNode.onExpanded;
    }

    @NotNull
    public View onCreateView(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607685720")) {
            return (View) iSurgeon.surgeon$dispatch("-1607685720", new Object[]{this, context});
        }
        kotlin.jvm.internal.i.f(context, "context");
        AISkuFoldableTextView aISkuFoldableTextView = new AISkuFoldableTextView(context, null, 0, 6, null);
        aISkuFoldableTextView.setTextSize(com.aliexpress.service.utils.a.a(context, 14.0f));
        aISkuFoldableTextView.setTextColor(Color.parseColor("#191919"));
        aISkuFoldableTextView.setStateChangeListener(new b());
        return aISkuFoldableTextView;
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Object obj;
        String string;
        Integer numH;
        int iIntValue = 2;
        Object obj2 = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461712681")) {
            iSurgeon.surgeon$dispatch("461712681", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(getAHERuntimeContext().q());
        appCompatTextView.setTextSize(1, 14.0f);
        try {
            JSONObject jSONObject = this.data;
            String string2 = jSONObject != null ? jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            obj = Result.constructor-impl(string2);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        String str = (String) obj2;
        JSONObject jSONObject2 = this.data;
        if (jSONObject2 != null && (string = jSONObject2.getString("maxLine")) != null && (numH = s.h(string)) != null) {
            iIntValue = numH.intValue();
        }
        if (this.mState == AISkuFoldableTextView.State.EXPANDED) {
            appCompatTextView.setMaxLines(Integer.MAX_VALUE);
        } else {
            appCompatTextView.setMaxLines(iIntValue);
        }
        appCompatTextView.setText(str);
        appCompatTextView.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(widthMeasureSpec), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        setMeasuredDimension(appCompatTextView.getMeasuredWidth(), appCompatTextView.getMeasuredHeight());
    }

    public void onRenderView(@NotNull Context context, @NotNull View weakView) {
        JSONObject jSONObject;
        Object obj;
        Object obj2;
        String string;
        Integer numH;
        View view = weakView;
        int iIntValue = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610922158")) {
            iSurgeon.surgeon$dispatch("-610922158", new Object[]{this, context, view});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(view, "weakView");
        try {
            if ((view instanceof AISkuFoldableTextView) && (jSONObject = this.data) != null) {
                Object obj3 = InitSecurityBridge.BLANK_STRING;
                try {
                    String string2 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    obj = Result.constructor-impl(string2);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                if (!Result.isFailure-impl(obj)) {
                    obj3 = obj;
                }
                String str = (String) obj3;
                JSONObject jSONObject2 = this.data;
                if (jSONObject2 != null && (string = jSONObject2.getString("maxLine")) != null && (numH = s.h(string)) != null) {
                    iIntValue = numH.intValue();
                }
                JSONObject jSONObject3 = this.data;
                String string3 = jSONObject3 != null ? jSONObject3.getString("prefixTitleText") : null;
                try {
                    JSONObject jSONObject4 = this.data;
                    String string4 = jSONObject4 != null ? jSONObject4.getString("prefixTitleTextColor") : null;
                    if (string4 == null) {
                        string4 = "#000000";
                    }
                    obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(string4)));
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(g.a(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Integer num = (Integer) obj2;
                JSONObject jSONObject5 = this.data;
                JSONArray jSONArray = jSONObject5 != null ? jSONObject5.getJSONArray("titleTagList") : null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int iIntValue2 = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
                if (string3 != null && string3.length() > 0) {
                    spannableStringBuilder.append(string3, new ForegroundColorSpan(num != null ? num.intValue() : AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR), 33);
                }
                spannableStringBuilder.append((CharSequence) str);
                ((AISkuFoldableTextView) view).setText(spannableStringBuilder);
                ((AISkuFoldableTextView) view).setCollapsedLines(iIntValue);
                if (jSONArray != null && jSONArray.size() > 0) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    int size = jSONArray.size();
                    for (int i = 0; i < size; i++) {
                        spannableStringBuilder2.append((CharSequence) CartChoiceBarView.spaceAfterAmount);
                    }
                    spannableStringBuilder2.append((CharSequence) CartChoiceBarView.spaceAfterAmount);
                    if (string3 != null && string3.length() > 0) {
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        }
                        spannableStringBuilder2.append(string3, new ForegroundColorSpan(iIntValue2), 33);
                        spannableStringBuilder2.append((CharSequence) " ");
                    }
                    spannableStringBuilder2.append((CharSequence) str);
                    Integer lineHeight = ((AISkuFoldableTextView) view).getLineHeight();
                    int iIntValue3 = lineHeight != null ? lineHeight.intValue() : com.aliexpress.service.utils.a.a(context, 16.0f);
                    Ref.IntRef intRef = new Ref.IntRef();
                    int i2 = 0;
                    for (Object obj4 : jSONArray) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            r.l();
                            throw null;
                        }
                        if ((obj4 instanceof JSONObject) && !TextUtils.isEmpty(((JSONObject) obj4).getString(AEDetailRichTextBannerItem.TYPE_ICON))) {
                            te.g.n().q(new c(context, spannableStringBuilder2, intRef, i2, jSONArray, view, iIntValue3), RequestParams.p().O0(((JSONObject) obj4).getString(AEDetailRichTextBannerItem.TYPE_ICON)).e(true));
                        }
                        view = weakView;
                        i2 = i3;
                    }
                }
                ((AISkuFoldableTextView) weakView).clipTextPadding();
                v7.a.c.getClass();
                Typeface typefaceB = v7.a.a.b(1, context);
                if (typefaceB != null) {
                    ((AISkuFoldableTextView) weakView).setTextTypeface(typefaceB);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(g.a(th3));
        }
    }

    public void onSetObjAttribute(long key, @NotNull Object value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128942912")) {
            iSurgeon.surgeon$dispatch("-128942912", new Object[]{this, Long.valueOf(key), value});
            return;
        }
        kotlin.jvm.internal.i.f(value, "value");
        if (key == 33556442494L && (value instanceof JSONObject)) {
            JSONObject jSONObject = (JSONObject) value;
            this.data = jSONObject;
            this.mState = kotlin.jvm.internal.i.a(jSONObject.getString("state"), AHEHarnessHomeExpandCouponEventHandler.FIELD_EXPANDED) ? AISkuFoldableTextView.State.EXPANDED : AISkuFoldableTextView.State.COLLAPSED;
        }
    }
}
