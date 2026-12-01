package o10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.felin.core.viewgroup.FelinFooterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ut.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final com.aliexpress.android.aesearch.srp.module.waterfall.a b;

    @NotNull
    public LoadMoreState c = LoadMoreState.STATE_COMPLETE;

    @Nullable
    public View d;

    @Nullable
    public FelinFooterView e;

    @Nullable
    public TextView f;

    /* JADX INFO: renamed from: o10.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0173a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadMoreState.values().length];
            iArr[LoadMoreState.STATE_LOADING.ordinal()] = 1;
            iArr[LoadMoreState.STATE_NO_MORE.ordinal()] = 2;
            iArr[LoadMoreState.STATE_FAILURE.ordinal()] = 3;
            iArr[LoadMoreState.STATE_DISABLE.ordinal()] = 4;
            a = iArr;
        }
    }

    public a(@NotNull Context context, @Nullable com.aliexpress.android.aesearch.srp.module.waterfall.a aVar) {
        this.a = context;
        this.b = aVar;
    }

    public static void e(a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566812884")) {
            iSurgeon.surgeon$dispatch("-566812884", new Object[]{aVar, view});
            return;
        }
        i.f(aVar, "this$0");
        com.aliexpress.android.aesearch.srp.module.waterfall.a aVar2 = aVar.b;
        if (aVar2 != null) {
            aVar2.onClick(view);
        }
    }

    @Override // ut.b
    @NotNull
    public final View a(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173956410")) {
            return (View) iSurgeon.surgeon$dispatch("1173956410", new Object[]{this, viewGroup});
        }
        View viewInflate = LayoutInflater.from(this.a).inflate(2131560920, viewGroup, false);
        FelinFooterView felinFooterViewFindViewById = viewInflate.findViewById(2131363416);
        this.e = felinFooterViewFindViewById instanceof FelinFooterView ? felinFooterViewFindViewById : null;
        View viewFindViewById = viewInflate.findViewById(2131367554);
        this.f = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        this.d = viewInflate;
        LoadMoreState loadMoreState = this.c;
        if (loadMoreState != LoadMoreState.STATE_COMPLETE) {
            b(loadMoreState, null);
        }
        return viewInflate;
    }

    @Override // ut.b
    public final void b(@NotNull LoadMoreState loadMoreState, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037507365")) {
            iSurgeon.surgeon$dispatch("-1037507365", new Object[]{this, loadMoreState, str});
            return;
        }
        i.f(loadMoreState, "state");
        this.c = loadMoreState;
        int i = C0173a.a[loadMoreState.ordinal()];
        if (i == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1729447955")) {
                iSurgeon2.surgeon$dispatch("-1729447955", new Object[]{this});
                return;
            }
            FelinFooterView felinFooterView = this.e;
            if (felinFooterView != null) {
                felinFooterView.setVisibility(8);
            }
            TextView textView = this.f;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(textView.getContext().getString(2131891164));
                f(textView, 8, 16);
                return;
            }
            return;
        }
        if (i == 2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-177220277")) {
                iSurgeon3.surgeon$dispatch("-177220277", new Object[]{this});
                return;
            }
            FelinFooterView felinFooterView2 = this.e;
            if (felinFooterView2 != null) {
                felinFooterView2.setVisibility(0);
                felinFooterView2.setStatus(0);
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText(textView2.getContext().getString(2131891165));
                f(textView2, 24, 40);
                return;
            }
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "538445505")) {
                iSurgeon4.surgeon$dispatch("538445505", new Object[]{this});
                return;
            }
            FelinFooterView felinFooterView3 = this.e;
            if (felinFooterView3 != null) {
                felinFooterView3.setVisibility(8);
            }
            TextView textView3 = this.f;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(4);
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1100948257")) {
            iSurgeon5.surgeon$dispatch("-1100948257", new Object[]{this});
            return;
        }
        FelinFooterView felinFooterView4 = this.e;
        if (felinFooterView4 != null) {
            ViewGroup.LayoutParams layoutParams = felinFooterView4.getLayoutParams();
            if (layoutParams != null && layoutParams.height != -2) {
                layoutParams.height = -2;
                felinFooterView4.setLayoutParams(layoutParams);
            }
            felinFooterView4.setVisibility(0);
            felinFooterView4.setStatus(4);
            felinFooterView4.setRefreshClickListener(new com.aliexpress.android.placeorder.ui.floors.semitotal.b(this, 5));
        }
        TextView textView4 = this.f;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(8);
    }

    @Override // ut.b
    @NotNull
    public final LoadMoreState c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1298969403") ? (LoadMoreState) iSurgeon.surgeon$dispatch("-1298969403", new Object[]{this}) : this.c;
    }

    @Override // ut.b
    public final void d(@NotNull com.aliexpress.anc.recyclerview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369732232")) {
            iSurgeon.surgeon$dispatch("-1369732232", new Object[]{this, aVar});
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
    public final void f(TextView textView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87934676")) {
            iSurgeon.surgeon$dispatch("-87934676", new Object[]{this, textView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        float f = textView.getContext().getResources().getDisplayMetrics().density;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = (int) (i * f);
        marginLayoutParams.bottomMargin = (int) (i2 * f);
        textView.setLayoutParams(marginLayoutParams);
    }
}
