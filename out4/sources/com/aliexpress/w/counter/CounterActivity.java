package com.aliexpress.w.counter;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.common.util.j;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.addon.anc.biz.components.search.SearchExploreItems;
import com.aliexpress.module.cart.manage.d;
import com.aliexpress.module.cart.manage.data.ReachLimitProduct;
import com.aliexpress.module.global.payment.util.PaymentEngineInitHelper;
import com.aliexpress.w.counter.CounterActivity;
import com.aliexpress.w.counter.signup.PayCounterFragment2;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;
import com.aliexpress.w.counter.signup.model.StateEvent;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import eg0.e;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import nk.a;
import nk.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 G2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001HB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u00132\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00132\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u001b\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00132\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00132\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001eH\u0016¢\u0006\u0004\b#\u0010!J#\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b)\u0010*R$\u00102\u001a\u0004\u0018\u00010+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010:\u001a\u0004\u0018\u0001038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010B\u001a\u0004\u0018\u00010;8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010F\u001a\u0004\u0018\u00010;8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010A¨\u0006I"}, d2 = {"Lcom/aliexpress/w/counter/CounterActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Leg0/e;", "Lnk/c;", "Lnk/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "node", "setDispatchHandler", "(Leg0/e;)V", "getDispatchHandler", "()Leg0/e;", "Leg0/a;", "event", "", "dispatch", "(Leg0/a;)Z", "handleEvent", "", "title", "Lcom/alibaba/global/payment/sdk/pojo/NavToolbarData;", "barData", "setBarTitle", "(Ljava/lang/String;Lcom/alibaba/global/payment/sdk/pojo/NavToolbarData;)V", "back", "Lkotlin/Function0;", "l", "setBackIcon", "(ZLkv1/a;)V", DataflowMonitorModel.METHOD_NAME_CLOSE, "setCloseIcon", "url", "setImgTitle", "isBackIconEnable", "()Z", "isCloseIconEnable", "setBackground", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "getMBarTitle", "()Landroid/widget/TextView;", "setMBarTitle", "(Landroid/widget/TextView;)V", "mBarTitle", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "e", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getMImgBarTitle", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "setMImgBarTitle", "(Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;)V", "mImgBarTitle", "Landroid/view/View;", "f", "Landroid/view/View;", "getMBarBack", "()Landroid/view/View;", "setMBarBack", "(Landroid/view/View;)V", "mBarBack", "g", "getMBarClose", "setMBarClose", "mBarClose", "Companion", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCounterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CounterActivity.kt\ncom/aliexpress/w/counter/CounterActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
public final class CounterActivity extends AEBasicActivity implements e, c, a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String KEY_PURCHASE_MODE = "purchaseMode";

    @NotNull
    public static final String MODE_PAY = "pay_immediately";

    @NotNull
    public static final String MODE_SIGN = "signup_auto_debit";

    @NotNull
    public String a = MODE_PAY;

    @Nullable
    public WSignUpCounterFragment2 b;

    @Nullable
    public PayCounterFragment2 c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public TextView mBarTitle;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public RemoteImageView mImgBarTitle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public View mBarBack;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public View mBarClose;

    @Nullable
    public RemoteImageView h;

    public static void n(View view, CounterActivity counterActivity, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2111134688")) {
            iSurgeon.surgeon$dispatch("2111134688", new Object[]{counterActivity, aVar, view});
            return;
        }
        i.f(counterActivity, "this$0");
        q.c((JSONObject) null, "close_click", i0.k(new Pair[]{new Pair(KEY_PURCHASE_MODE, counterActivity.a)}));
        if (aVar == null || true != ((Boolean) aVar.invoke()).booleanValue()) {
            counterActivity.onBackPressed();
        }
    }

    public static void o(View view, CounterActivity counterActivity, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998185300")) {
            iSurgeon.surgeon$dispatch("1998185300", new Object[]{aVar, counterActivity, view});
            return;
        }
        i.f(counterActivity, "this$0");
        if (aVar == null || true != ((Boolean) aVar.invoke()).booleanValue()) {
            counterActivity.onBackPressed();
        }
    }

    public boolean dispatch(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471530921")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1471530921", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        return handleEvent(event);
    }

    @Nullable
    public e getDispatchHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711302926")) {
            return (e) iSurgeon.surgeon$dispatch("711302926", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final View getMBarBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "720126840") ? (View) iSurgeon.surgeon$dispatch("720126840", new Object[]{this}) : this.mBarBack;
    }

    @Nullable
    public final View getMBarClose() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503585033") ? (View) iSurgeon.surgeon$dispatch("-1503585033", new Object[]{this}) : this.mBarClose;
    }

    @Nullable
    public final TextView getMBarTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1855319799") ? (TextView) iSurgeon.surgeon$dispatch("-1855319799", new Object[]{this}) : this.mBarTitle;
    }

    @Nullable
    public final RemoteImageView getMImgBarTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1940564746") ? (RemoteImageView) iSurgeon.surgeon$dispatch("1940564746", new Object[]{this}) : this.mImgBarTitle;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public boolean handleEvent(@NotNull eg0.a<?> event) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099322361")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2099322361", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        if ((event instanceof StateEvent) && StateEvent.SWITCH.equals(event.name) && (str = event.strArg0) != null && !str.equals(this.a)) {
            String str2 = event.strArg0;
            i.e(str2, "event.strArg0");
            this.a = str2;
            p();
        }
        WSignUpCounterFragment2 wSignUpCounterFragment2 = this.b;
        if (!(wSignUpCounterFragment2 != null)) {
            wSignUpCounterFragment2 = null;
        }
        if (wSignUpCounterFragment2 != null) {
            wSignUpCounterFragment2.handleEvent(event);
        }
        PayCounterFragment2 payCounterFragment2 = this.c;
        PayCounterFragment2 payCounterFragment3 = payCounterFragment2 != null ? payCounterFragment2 : null;
        if (payCounterFragment3 != null) {
            payCounterFragment3.handleEvent(event);
        }
        return true;
    }

    public boolean isBackIconEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230848872")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1230848872", new Object[]{this})).booleanValue();
        }
        View view = this.mBarBack;
        return view != null && view.getVisibility() == 0;
    }

    public boolean isCloseIconEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792809133")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1792809133", new Object[]{this})).booleanValue();
        }
        View view = this.mBarClose;
        return view != null && view.getVisibility() == 0;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123510462")) {
            iSurgeon.surgeon$dispatch("1123510462", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558491);
        this.mBarTitle = (TextView) findViewById(2131363586);
        this.mImgBarTitle = (RemoteImageView) findViewById(2131363585);
        this.mBarBack = findViewById(2131363583);
        this.mBarClose = findViewById(2131363584);
        this.h = (RemoteImageView) findViewById(2131362294);
        setCloseIcon(true, null);
        PaymentEngineInitHelper.a.b();
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra(KEY_PURCHASE_MODE)) != null) {
            this.a = stringExtra;
        }
        p();
    }

    public final void p() {
        Bundle extras;
        Uri data;
        Bundle extras2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-466191948")) {
            iSurgeon.surgeon$dispatch("-466191948", new Object[]{this});
            return;
        }
        if (i.a(this.a, MODE_SIGN)) {
            WSignUpCounterFragment2 wSignUpCounterFragment2 = new WSignUpCounterFragment2();
            this.b = wSignUpCounterFragment2;
            wSignUpCounterFragment2.setDispatchHandler(this);
            Bundle bundle = new Bundle();
            Intent intent = getIntent();
            if (intent != null && (extras2 = intent.getExtras()) != null) {
                bundle.putAll(extras2);
            }
            WSignUpCounterFragment2 wSignUpCounterFragment3 = this.b;
            i.c(wSignUpCounterFragment3);
            wSignUpCounterFragment3.setArguments(bundle);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            b bVar = new b(supportFragmentManager);
            WSignUpCounterFragment2 wSignUpCounterFragment4 = this.b;
            i.c(wSignUpCounterFragment4);
            bVar.j(2131362901, wSignUpCounterFragment4, (String) null);
            bVar.p();
            return;
        }
        PayCounterFragment2 payCounterFragment2 = new PayCounterFragment2();
        this.c = payCounterFragment2;
        payCounterFragment2.setDispatchHandler(this);
        Intent intent2 = getIntent();
        HashMap mapE = j.e((intent2 == null || (data = intent2.getData()) == null) ? null : data.toString());
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("payConfirmationParams", mapE);
        Intent intent3 = getIntent();
        if (intent3 != null && (extras = intent3.getExtras()) != null) {
            bundle2.putAll(extras);
        }
        PayCounterFragment2 payCounterFragment3 = this.c;
        i.c(payCounterFragment3);
        payCounterFragment3.setArguments(bundle2);
        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
        supportFragmentManager2.getClass();
        b bVar2 = new b(supportFragmentManager2);
        PayCounterFragment2 payCounterFragment4 = this.c;
        i.c(payCounterFragment4);
        bVar2.j(2131362901, payCounterFragment4, (String) null);
        bVar2.p();
    }

    public void setBackIcon(boolean back, @Nullable final kv1.a<Boolean> l) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325238628")) {
            iSurgeon.surgeon$dispatch("325238628", new Object[]{this, Boolean.valueOf(back), l});
            return;
        }
        View view = this.mBarBack;
        if (view != null) {
            view.setVisibility(back ? 0 : 8);
        }
        View view2 = this.mBarBack;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: ad1.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    switch (i) {
                        case 0:
                            CounterActivity.o(view3, (CounterActivity) this, (kv1.a) l);
                            break;
                        default:
                            d.a.a.a.S((d.a.a) l, (ReachLimitProduct) this, view3);
                            break;
                    }
                }
            });
        }
    }

    public void setBackground(@Nullable String title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823871277")) {
            iSurgeon.surgeon$dispatch("-1823871277", new Object[]{this, title});
            return;
        }
        if (title != null && title.length() != 0) {
            findViewById(2131361908).setBackground(null);
            RemoteImageView remoteImageView = this.h;
            if (remoteImageView != null) {
                remoteImageView.load(title);
            }
            RemoteImageView remoteImageView2 = this.h;
            if (remoteImageView2 == null) {
                return;
            }
            remoteImageView2.setVisibility(0);
            return;
        }
        View viewFindViewById = findViewById(2131361908);
        Resources resources = getResources();
        Resources.Theme theme = getTheme();
        ThreadLocal threadLocal = androidx.core.content.res.a.a;
        viewFindViewById.setBackground(androidx.core.content.res.a.a.a(resources, 2131232081, theme));
        RemoteImageView remoteImageView3 = this.h;
        if (remoteImageView3 == null) {
            return;
        }
        remoteImageView3.setVisibility(8);
    }

    public void setBarTitle(@Nullable String title, @Nullable NavToolbarData barData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738099527")) {
            iSurgeon.surgeon$dispatch("738099527", new Object[]{this, title, barData});
            return;
        }
        if (title == null || title.length() == 0) {
            return;
        }
        TextView textView = this.mBarTitle;
        if (textView != null) {
            textView.setText(title);
        }
        TextView textView2 = this.mBarTitle;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        RemoteImageView remoteImageView = this.mImgBarTitle;
        if (remoteImageView == null) {
            return;
        }
        remoteImageView.setVisibility(8);
    }

    public void setCloseIcon(boolean close, @Nullable final kv1.a<Boolean> l) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788877113")) {
            iSurgeon.surgeon$dispatch("788877113", new Object[]{this, Boolean.valueOf(close), l});
            return;
        }
        View view = this.mBarClose;
        if (view != null) {
            view.setVisibility(close ? 0 : 8);
        }
        View view2 = this.mBarClose;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: ad1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    switch (i) {
                        case 0:
                            CounterActivity.n(view3, (CounterActivity) this, (kv1.a) l);
                            break;
                        case 1:
                            AISkuNPANCBottomBarVHV2.T(view3, (AISkuNPANCBottomBarVHV2) l, (i70.c.a) this);
                            break;
                        default:
                            oi0.b.a.S((oi0.b) this, (SearchExploreItems) l, view3);
                            break;
                    }
                }
            });
        }
    }

    public void setDispatchHandler(@NotNull e node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654131580")) {
            iSurgeon.surgeon$dispatch("-654131580", new Object[]{this, node});
        } else {
            i.f(node, "node");
        }
    }

    public void setImgTitle(@Nullable String url, @Nullable NavToolbarData barData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744234743")) {
            iSurgeon.surgeon$dispatch("1744234743", new Object[]{this, url, barData});
            return;
        }
        if (TextUtils.isEmpty(url)) {
            return;
        }
        RemoteImageView remoteImageView = this.mImgBarTitle;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        TextView textView = this.mBarTitle;
        if (textView != null) {
            textView.setVisibility(8);
        }
        RemoteImageView remoteImageView2 = this.mImgBarTitle;
        if (remoteImageView2 != null) {
            remoteImageView2.load(url);
        }
    }

    public final void setMBarBack(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692187544")) {
            iSurgeon.surgeon$dispatch("-1692187544", new Object[]{this, view});
        } else {
            this.mBarBack = view;
        }
    }

    public final void setMBarClose(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052457423")) {
            iSurgeon.surgeon$dispatch("-2052457423", new Object[]{this, view});
        } else {
            this.mBarClose = view;
        }
    }

    public final void setMBarTitle(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458657987")) {
            iSurgeon.surgeon$dispatch("1458657987", new Object[]{this, textView});
        } else {
            this.mBarTitle = textView;
        }
    }

    public final void setMImgBarTitle(@Nullable RemoteImageView remoteImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153114838")) {
            iSurgeon.surgeon$dispatch("153114838", new Object[]{this, remoteImageView});
        } else {
            this.mImgBarTitle = remoteImageView;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
