package com.aliexpress.component.searchframework.rcmd.database;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.p;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.v0;
import androidx.lifecycle.w;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/aliexpress/component/searchframework/rcmd/database/DetailIPVVIewModel;", "Landroidx/lifecycle/v0;", "Landroidx/lifecycle/w;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Lkotlin/l;", "onPause", "a", "module-search-entrance_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DetailIPVVIewModel extends v0 implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();
    public static long h;
    public static long i;
    public long b;
    public long d;
    public long e;
    public volatile boolean f;

    @NotNull
    public final com.aliexpress.component.searchframework.rcmd.database.a a = new com.aliexpress.component.searchframework.rcmd.database.a();
    public final long c = -1;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(FragmentActivity fragmentActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1836456296")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1836456296", new Object[]{this, fragmentActivity})).booleanValue();
            }
            Intent intent = fragmentActivity.getIntent();
            if (intent != null) {
                return intent.getBooleanExtra("allowIPV", false);
            }
            return false;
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
        public final void b(@NotNull AIProductDetailActivity aIProductDetailActivity) {
            String stringExtra;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "544724981")) {
                iSurgeon.surgeon$dispatch("544724981", new Object[]{this, aIProductDetailActivity});
                return;
            }
            Intent intent = aIProductDetailActivity.getIntent();
            List listM = (intent == null || (stringExtra = intent.getStringExtra("spm")) == null) ? null : kotlin.text.w.M(stringExtra, new String[]{"."}, 0, 6);
            String stringExtra2 = intent != null ? intent.getStringExtra("productId") : null;
            if (stringExtra2 == null || listM == null || listM.size() < 4 || !i.a(listM.get(2), "10009201")) {
                return;
            }
            intent.putExtra("allowIPV", true);
            DetailIPVVIewModel detailIPVVIewModel = (DetailIPVVIewModel) new z0(aIProductDetailActivity).a(DetailIPVVIewModel.class);
            detailIPVVIewModel.P0().M("Page_Home");
            detailIPVVIewModel.P0().O(stringExtra2);
            detailIPVVIewModel.S0(System.currentTimeMillis());
            try {
                detailIPVVIewModel.P0().N(Integer.parseInt((String) listM.get(3)));
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            detailIPVVIewModel.N0(aIProductDetailActivity);
        }

        public final void c(@Nullable Context context, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1902019880")) {
                iSurgeon.surgeon$dispatch("1902019880", new Object[]{this, context, str, null});
                return;
            }
            if (context == null || !(context instanceof FragmentActivity)) {
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (a(fragmentActivity)) {
                DetailIPVVIewModel detailIPVVIewModel = (DetailIPVVIewModel) p.a(fragmentActivity, DetailIPVVIewModel.class);
                if (str == null) {
                    return;
                }
                if (kotlin.text.w.u(str, "BDG_SKU_Click", false)) {
                    detailIPVVIewModel.P0().I(true);
                    return;
                }
                if (kotlin.text.w.u(str, "detail_review", false)) {
                    detailIPVVIewModel.P0().B(true);
                    return;
                }
                if (kotlin.text.w.u(str, "detail_qa", false)) {
                    detailIPVVIewModel.P0().G(true);
                    return;
                }
                if (kotlin.text.w.u(str, "BDG_BottomBar_BuyNow_Click", false)) {
                    detailIPVVIewModel.P0().z(true);
                    return;
                }
                if (kotlin.text.w.u(str, "BDG_BottomBar_Store_Click", false) || kotlin.text.w.u(str, "BDG_StoreCard_Click", false)) {
                    detailIPVVIewModel.P0().K(true);
                    return;
                }
                if (kotlin.text.w.u(str, "BDG_BottomBar_Message_Click", false) || kotlin.text.w.u(str, "BDG_Message_Btn_Click", false)) {
                    detailIPVVIewModel.P0().D(true);
                    return;
                }
                if (kotlin.text.w.u(str, "BDG_Share_Btn_Click", false)) {
                    detailIPVVIewModel.P0().J(true);
                    return;
                }
                if (kotlin.text.w.u(str, "BDG_BottomBar_AddToCart_Click", false)) {
                    detailIPVVIewModel.P0().A(true);
                    return;
                }
                if (kotlin.text.w.u(str, "BDG_Discounts_Click", false)) {
                    detailIPVVIewModel.P0().C(true);
                } else if (kotlin.text.w.u(str, "BDG_MainPicture_Click", false)) {
                    detailIPVVIewModel.P0().y(true);
                } else if (kotlin.text.w.u(str, "BDG_Like_Btn_Click", false)) {
                    detailIPVVIewModel.P0().E(true);
                }
            }
        }

        public final void d(@Nullable Context context, @NotNull LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "247394492")) {
                iSurgeon.surgeon$dispatch("247394492", new Object[]{this, context, linkedHashMap});
                return;
            }
            if (context == null || !(context instanceof FragmentActivity)) {
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (a(fragmentActivity)) {
                DetailIPVVIewModel detailIPVVIewModel = (DetailIPVVIewModel) p.a(fragmentActivity, DetailIPVVIewModel.class);
                String str = (String) linkedHashMap.get("sellerId");
                detailIPVVIewModel.P0().w((String) linkedHashMap.get("categoryId"));
                detailIPVVIewModel.P0().P(str);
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
        public final void e(@Nullable AISkuPanelActivity aISkuPanelActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-110444490")) {
                iSurgeon.surgeon$dispatch("-110444490", new Object[]{this, aISkuPanelActivity});
                return;
            }
            Intent intent = aISkuPanelActivity.getIntent();
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("detailArgs") : null;
            if (bundleExtra == null) {
                return;
            }
            long j = bundleExtra.getLong("track_sku_stay_duration", 0L);
            if (j == 0 || j != DetailIPVVIewModel.h) {
                return;
            }
            DetailIPVVIewModel.i = System.currentTimeMillis() - j;
        }

        public final void f(@Nullable FragmentActivity fragmentActivity, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1283494849")) {
                iSurgeon.surgeon$dispatch("-1283494849", new Object[]{this, fragmentActivity, bundle});
                return;
            }
            if (a(fragmentActivity)) {
                DetailIPVVIewModel.h = System.currentTimeMillis();
                ((DetailIPVVIewModel) p.a(fragmentActivity, DetailIPVVIewModel.class)).T0(DetailIPVVIewModel.h);
                if (bundle != null) {
                    bundle.putLong("track_sku_stay_duration", DetailIPVVIewModel.h);
                }
            }
        }
    }

    public final void N0(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405414801")) {
            iSurgeon.surgeon$dispatch("-405414801", new Object[]{this, fragmentActivity});
        } else {
            fragmentActivity.getLifecycle().a(this);
        }
    }

    public final void O0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "39427060")) {
            iSurgeon.surgeon$dispatch("39427060", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }

    @NotNull
    public final com.aliexpress.component.searchframework.rcmd.database.a P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1235535261") ? (com.aliexpress.component.searchframework.rcmd.database.a) iSurgeon.surgeon$dispatch("-1235535261", new Object[]{this}) : this.a;
    }

    public final void S0(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828692322")) {
            iSurgeon.surgeon$dispatch("-828692322", new Object[]{this, Long.valueOf(j)});
        } else {
            this.b = j;
        }
    }

    public final void T0(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000426118")) {
            iSurgeon.surgeon$dispatch("-2000426118", new Object[]{this, Long.valueOf(j)});
        } else {
            this.d = j;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848532730")) {
            iSurgeon.surgeon$dispatch("848532730", new Object[]{this});
            return;
        }
        if (this.a.s() == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.b;
        this.a.R(j);
        long j2 = this.c;
        if (j2 != -1) {
            long jMax = Math.max(jCurrentTimeMillis - j2, 0L);
            this.a.H(jMax);
            long j3 = j - jMax;
            if (j3 > 0) {
                this.a.F(j3);
            }
        } else {
            this.a.F(j);
        }
        if (this.d == h) {
            long j4 = i;
            if (j4 != 0) {
                long j5 = this.e + j4;
                this.e = j5;
                this.a.L(j5);
                i = 0L;
            }
        }
        b.b.a().b(com.aliexpress.component.searchframework.rcmd.database.a.w.a(this.a), this.f, this);
    }
}
