package com.aliexpress.module.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.felin.core.viewgroup.FelinFooterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R.\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/module/view/FooterLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ld41/a;", Constants.KEY_MODEL, "Lkotlin/l;", "bindFooterModel", "(Ld41/a;)V", "Lcom/aliexpress/module/view/FooterLayout$b;", "value", "b", "Lcom/aliexpress/module/view/FooterLayout$b;", "getRetryListener", "()Lcom/aliexpress/module/view/FooterLayout$b;", "setRetryListener", "(Lcom/aliexpress/module/view/FooterLayout$b;)V", "retryListener", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class FooterLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f38739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public b retryListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f38741c;

    public static final class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-347550803")) {
                iSurgeon.surgeon$dispatch("-347550803", new Object[]{this, view});
                return;
            }
            b retryListener = FooterLayout.this.getRetryListener();
            if (retryListener != null) {
                retryListener.a();
            }
        }
    }

    public interface b {
        void a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FooterLayout(@NotNull Context context) {
        this(context, null, 0);
        i.f(context, "context");
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2138582174")) {
            iSurgeon.surgeon$dispatch("-2138582174", new Object[]{this});
            return;
        }
        HashMap map = this.f38741c;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257947888")) {
            return (View) iSurgeon.surgeon$dispatch("257947888", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f38741c == null) {
            this.f38741c = new HashMap();
        }
        View view = (View) this.f38741c.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f38741c.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void bindFooterModel(@Nullable d41.a model) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70049416")) {
            iSurgeon.surgeon$dispatch("70049416", new Object[]{this, model});
            return;
        }
        if (model == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        int iB = model.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1027097974")) {
            iSurgeon2.surgeon$dispatch("1027097974", new Object[]{this, Integer.valueOf(iB)});
        } else if (iB == 1) {
            View viewFindViewById = findViewById(2131364558);
            i.e(viewFindViewById, "findViewById<View>(R.id.llError)");
            viewFindViewById.setVisibility(4);
            View viewFindViewById2 = findViewById(2131364560);
            i.e(viewFindViewById2, "findViewById<View>(R.id.llNoMore)");
            viewFindViewById2.setVisibility(8);
            View viewFindViewById3 = findViewById(2131364559);
            i.e(viewFindViewById3, "findViewById<View>(R.id.llLoading)");
            viewFindViewById3.setVisibility(0);
        } else if (iB == 2) {
            View viewFindViewById4 = findViewById(2131364558);
            i.e(viewFindViewById4, "findViewById<View>(R.id.llError)");
            viewFindViewById4.setVisibility(4);
            View viewFindViewById5 = findViewById(2131364560);
            i.e(viewFindViewById5, "findViewById<View>(R.id.llNoMore)");
            viewFindViewById5.setVisibility(0);
            View viewFindViewById6 = findViewById(2131364559);
            i.e(viewFindViewById6, "findViewById<View>(R.id.llLoading)");
            viewFindViewById6.setVisibility(8);
        } else if (iB == 3) {
            View viewFindViewById7 = findViewById(2131364558);
            i.e(viewFindViewById7, "findViewById<View>(R.id.llError)");
            viewFindViewById7.setVisibility(0);
            View viewFindViewById8 = findViewById(2131364560);
            i.e(viewFindViewById8, "findViewById<View>(R.id.llNoMore)");
            viewFindViewById8.setVisibility(8);
            View viewFindViewById9 = findViewById(2131364559);
            i.e(viewFindViewById9, "findViewById<View>(R.id.llLoading)");
            viewFindViewById9.setVisibility(8);
        }
        int iB2 = model.b();
        if (iB2 == 1) {
            setVisibility(0);
            View viewFindViewById10 = findViewById(2131364921);
            i.e(viewFindViewById10, "findViewById<FelinFooterView>(R.id.loading_view)");
            ((FelinFooterView) viewFindViewById10).setStatus(3);
            return;
        }
        if (iB2 == 2 && !TextUtils.isEmpty(model.a())) {
            View viewFindViewById11 = findViewById(2131366973);
            i.e(viewFindViewById11, "findViewById<TextView>(R.id.tvNoMore)");
            ((TextView) viewFindViewById11).setText(model.a());
        }
    }

    @Nullable
    public final b getRetryListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1879732218") ? (b) iSurgeon.surgeon$dispatch("-1879732218", new Object[]{this}) : this.retryListener;
    }

    public final void setRetryListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566201694")) {
            iSurgeon.surgeon$dispatch("-566201694", new Object[]{this, bVar});
        } else {
            this.retryListener = bVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FooterLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        View viewFindViewById;
        super(context, attributeSet, i12);
        i.f(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(2131558875, this);
        this.f38739a = viewInflate;
        if (viewInflate == null || (viewFindViewById = viewInflate.findViewById(2131365711)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new a());
    }
}
