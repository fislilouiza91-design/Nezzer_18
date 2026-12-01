package com.aliexpress.android.order.ui;

import android.R;
import android.content.BroadcastReceiver;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0004¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderListActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lke/f;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "needTrack", "()Z", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", "getSPM_B", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onDestroy", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderListActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String PAGE_NAME = "OrderList";

    @NotNull
    public static final String SPM_B = "orderlist";

    @Nullable
    public BroadcastReceiver a;

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1742167056") ? (String) iSurgeon.surgeon$dispatch("-1742167056", new Object[]{this}) : PAGE_NAME;
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "979470696") ? (String) iSurgeon.surgeon$dispatch("979470696", new Object[]{this}) : SPM_B;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982003356")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-982003356", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.aliexpress.android.order.ui.OrderListActivity$onCreate$params$1] */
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Map mapE;
        Set<String> queryParameterNames;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093060838")) {
            iSurgeon.surgeon$dispatch("-2093060838", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558624);
        Toolbar toolbar = (Toolbar) findViewById(2131362024);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowHomeEnabled(false);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        kotlin.jvm.internal.i.e(toolbar, "toolbarActionbar");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1656142971")) {
            iSurgeon2.surgeon$dispatch("1656142971", new Object[]{this, toolbar});
        } else {
            if (dh0.f.d()) {
                oi.d.f(this);
            } else {
                oi.d.g(this);
            }
            com.aliexpress.android.order.ui.toolbar.b.a.a(this, toolbar);
            com.aliexpress.android.order.ui.widget.e eVar = com.aliexpress.android.order.ui.widget.e.a;
            if (eVar.g()) {
                eVar.e(findViewById(R.id.content), toolbar.getPaddingTop(), toolbar);
            } else {
                toolbar.setPadding(toolbar.getPaddingLeft(), toolbar.getPaddingTop() + oi.d.b(this), toolbar.getPaddingRight(), toolbar.getPaddingBottom());
            }
        }
        this.a = com.aliexpress.android.order.ui.toolbar.b.a.c(this, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListActivity.onCreate.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m843invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m843invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2088898610")) {
                    iSurgeon3.surgeon$dispatch("-2088898610", new Object[]{this});
                    return;
                }
                Toolbar toolbarFindViewById = OrderListActivity.this.findViewById(2131362024);
                if (toolbarFindViewById != null) {
                    com.aliexpress.android.order.ui.toolbar.b.a.a(OrderListActivity.this, toolbarFindViewById);
                }
            }
        });
        if (savedInstanceState == null) {
            final Uri data = getIntent().getData();
            Set setA = kotlin.collections.o.A(new String[]{"orderStatus", "currentOrderStatus", "searchKeywords", "filterTime", "searchWord", "inputReminder", "timeOption", "orderSearchClientParams", "osf", "q", "__alias"});
            if (data == null || (queryParameterNames = data.getQueryParameterNames()) == null) {
                mapE = kotlin.collections.i0.e();
            } else {
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj : queryParameterNames) {
                    if (!setA.contains((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : arrayList) {
                    String queryParameter = data.getQueryParameter(str);
                    Pair pair = queryParameter != null ? new Pair(str, queryParameter) : null;
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                }
                mapE = kotlin.collections.i0.p(arrayList2);
            }
            Map map = mapE;
            x70.g gVarB = x.a.b(new kv1.l<String, String>() { // from class: com.aliexpress.android.order.ui.OrderListActivity$onCreate$params$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Nullable
                public final String invoke(@NotNull String str2) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "361257809")) {
                        return (String) iSurgeon3.surgeon$dispatch("361257809", new Object[]{this, str2});
                    }
                    kotlin.jvm.internal.i.f(str2, "key");
                    String stringExtra = this.this$0.getIntent().getStringExtra(str2);
                    if (stringExtra != null) {
                        return stringExtra;
                    }
                    Uri uri = data;
                    if (uri != null) {
                        return uri.getQueryParameter(str2);
                    }
                    return null;
                }
            });
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(supportFragmentManager, supportFragmentManager);
            bVarA.j(2131362021, OrderListFragment.j.a(gVarB.c(), gVarB.b(), gVarB.d(), map, gVarB.a()), (String) null);
            bVarA.o(false);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002658010")) {
            iSurgeon.surgeon$dispatch("1002658010", new Object[]{this});
            return;
        }
        BroadcastReceiver broadcastReceiver = this.a;
        if (broadcastReceiver != null) {
            com.aliexpress.android.order.ui.toolbar.b.a.d(this, broadcastReceiver);
        }
        this.a = null;
        super.onDestroy();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846793151")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-846793151", new Object[]{this, item})).booleanValue();
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        finish();
        return true;
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
