package qu0;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.new_leave_feedback.NewLeaveFeedbackActivity;
import com.aliexpress.module.new_leave_feedback.utils.HtmlUtils;
import com.aliexpress.module.new_leave_feedback.widget.dialog.TransactionCommonDialog;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public List<C0880a> f66761a = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final View f66762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public NewLeaveFeedbackActivity.e f66763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TransactionCommonDialog f66764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final NewLeaveFeedbackActivity f66765e;

    /* JADX INFO: renamed from: qu0.a$a, reason: collision with other inner class name */
    public static final class C0880a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f66766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f66767b;

        public C0880a(@Nullable String str, int i12) {
            this.f66766a = str;
            this.f66767b = i12;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-357979676") ? (String) iSurgeon.surgeon$dispatch("-357979676", new Object[]{this}) : this.f66766a;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-893594686")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-893594686", new Object[]{this})).booleanValue();
            }
            return this.f66767b == 1;
        }
    }

    public interface b {
        void a(int i12, @NotNull C0880a c0880a);
    }

    public a(@NotNull NewLeaveFeedbackActivity newLeaveFeedbackActivity) {
        this.f66765e = newLeaveFeedbackActivity;
        View viewInflate = View.inflate(newLeaveFeedbackActivity, 2131560287, null);
        i.e(viewInflate, "View.inflate(context, R.…f_dialog_container, null)");
        this.f66762b = viewInflate;
        TransactionCommonDialog transactionCommonDialog = new TransactionCommonDialog(newLeaveFeedbackActivity, viewInflate);
        this.f66764d = transactionCommonDialog;
        transactionCommonDialog.b();
    }

    public static a c(a aVar, String str) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708454351")) {
            return (a) iSurgeon.surgeon$dispatch("-1708454351", new Object[]{aVar, str, null, 17});
        }
        TextView tv_content = (TextView) aVar.f66762b.findViewById(2131367211);
        if (w.E(str)) {
            i.e(tv_content, "tv_content");
            tv_content.setVisibility(8);
            return aVar;
        }
        i.e(tv_content, "tv_content");
        tv_content.setVisibility(0);
        tv_content.setText(str);
        tv_content.setGravity(17);
        HtmlUtils.a(tv_content);
        return aVar;
    }

    public static a e(a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372545972")) {
            return (a) iSurgeon.surgeon$dispatch("-372545972", new Object[]{aVar, str, 8388611});
        }
        View view = aVar.f66762b;
        TextView textView = (TextView) view.findViewById(2131368062);
        i.e(textView, "mRootView.tv_title");
        textView.setText(str);
        TextView textView2 = (TextView) view.findViewById(2131368062);
        i.e(textView2, "mRootView.tv_title");
        textView2.setGravity(8388611);
        return aVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352449827")) {
            iSurgeon.surgeon$dispatch("352449827", new Object[]{this});
            return;
        }
        try {
            this.f66764d.a();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }

    @Nullable
    public final b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "897736220") ? (b) iSurgeon.surgeon$dispatch("897736220", new Object[]{this}) : this.f66763c;
    }

    @NotNull
    public final a d(@NotNull List items, @Nullable NewLeaveFeedbackActivity.e eVar) {
        int iIntValue;
        int iIntValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "401672532")) {
            return (a) iSurgeon.surgeon$dispatch("401672532", new Object[]{this, items, eVar});
        }
        i.f(items, "items");
        this.f66761a = items;
        this.f66763c = eVar;
        NewLeaveFeedbackActivity newLeaveFeedbackActivity = this.f66765e;
        LinearLayout linearLayout = new LinearLayout(newLeaveFeedbackActivity);
        linearLayout.setOrientation(1);
        int i12 = 0;
        for (Object obj : this.f66761a) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                r.l();
                throw null;
            }
            C0880a c0880a = (C0880a) obj;
            Resources resources = newLeaveFeedbackActivity.getResources();
            i.e(resources, "context.resources");
            int iApplyDimension = (int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics());
            Resources resources2 = newLeaveFeedbackActivity.getResources();
            i.e(resources2, "context.resources");
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 36.0f, resources2.getDisplayMetrics());
            Resources resources3 = newLeaveFeedbackActivity.getResources();
            i.e(resources3, "context.resources");
            int iApplyDimension3 = (int) TypedValue.applyDimension(1, 10.0f, resources3.getDisplayMetrics());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2);
            layoutParams.topMargin = iApplyDimension3;
            TextView textView = new TextView(newLeaveFeedbackActivity);
            textView.setText(c0880a.a());
            textView.setGravity(17);
            if (c0880a.b()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                iIntValue = InstrumentAPI.support(iSurgeon2, "-442289047") ? ((Integer) iSurgeon2.surgeon$dispatch("-442289047", new Object[]{this})).intValue() : 2131233491;
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                iIntValue = InstrumentAPI.support(iSurgeon3, "-735376475") ? ((Integer) iSurgeon3.surgeon$dispatch("-735376475", new Object[]{this})).intValue() : 2131233489;
            }
            textView.setBackgroundResource(iIntValue);
            if (c0880a.b()) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                iIntValue2 = InstrumentAPI.support(iSurgeon4, "1803186171") ? ((Integer) iSurgeon4.surgeon$dispatch("1803186171", new Object[]{this})).intValue() : 2131953171;
            } else {
                ISurgeon iSurgeon5 = $surgeonFlag;
                iIntValue2 = InstrumentAPI.support(iSurgeon5, "-680957897") ? ((Integer) iSurgeon5.surgeon$dispatch("-680957897", new Object[]{this})).intValue() : 2131953170;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                textView.setTextAppearance(iIntValue2);
            } else {
                textView.setTextAppearance(textView.getContext(), iIntValue2);
            }
            textView.setOnClickListener(new qu0.b(c0880a, i12, this));
            l lVar = l.f58020a;
            linearLayout.addView(textView, layoutParams);
            i12 = i13;
        }
        ((FrameLayout) this.f66762b.findViewById(2131364063)).addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        return this;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574795808")) {
            iSurgeon.surgeon$dispatch("-1574795808", new Object[]{this});
            return;
        }
        try {
            this.f66764d.c();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }
}
