package com.aliexpress.component.searchframework.rcmd.detail.combine;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.android.newsearch.search.collectbill.CollectViewCreator;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.cart.biz.components.combine_order.widget.b;
import com.aliexpress.service.utils.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/component/searchframework/rcmd/detail/combine/DetailStoreCombineRcmdActivityV2;", "Lcom/aliexpress/framework/base/AEBasicActivity;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", InitSecurityBridge.BLANK_STRING, "show", "showView", "(Z)V", "Landroid/view/View;", "getCombineView", "()Landroid/view/View;", "finish", "Companion", "a", "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DetailStoreCombineRcmdActivityV2 extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    public static WeakReference<Activity> g;
    public View a;
    public ViewGroup b;
    public ViewGroup c;
    public View d;

    @NotNull
    public final CollectViewCreator e = new CollectViewCreator();

    @Nullable
    public View f;

    /* JADX INFO: renamed from: com.aliexpress.component.searchframework.rcmd.detail.combine.DetailStoreCombineRcmdActivityV2$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public static void n(DetailStoreCombineRcmdActivityV2 detailStoreCombineRcmdActivityV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101445698")) {
            iSurgeon.surgeon$dispatch("-1101445698", new Object[]{detailStoreCombineRcmdActivityV2, view});
        } else {
            detailStoreCombineRcmdActivityV2.finish();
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
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669715281")) {
            iSurgeon.surgeon$dispatch("1669715281", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
            overridePendingTransition(2130772181, 2130772181);
        }
    }

    @Nullable
    public View getCombineView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659586952")) {
            return (View) iSurgeon.surgeon$dispatch("-659586952", new Object[]{this});
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            return viewGroup;
        }
        i.o("mCollectBillContainer");
        throw null;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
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
    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657732594")) {
            iSurgeon.surgeon$dispatch("-1657732594", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        int iA = c.a();
        if (z) {
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.getLayoutParams().height = a.a(this, 170.0f);
                return;
            } else {
                i.o("mContainerView");
                throw null;
            }
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            viewGroup2.getLayoutParams().height = (int) (iA * 0.96f);
        } else {
            i.o("mContainerView");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f8 A[Catch: Exception -> 0x00e5, TRY_ENTER, TryCatch #2 {Exception -> 0x00e5, blocks: (B:26:0x00d6, B:33:0x00f8, B:35:0x0104), top: B:78:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137 A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x013b A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0142 A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x014f A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0153 A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x015d A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0165 A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016c A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0173 A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0177 A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:39:0x0115, B:43:0x0129, B:45:0x0137, B:47:0x013b, B:50:0x0142, B:51:0x0145, B:52:0x0146, B:54:0x014f, B:55:0x0153, B:57:0x015d, B:58:0x0165, B:60:0x016c, B:61:0x0173, B:62:0x0176, B:63:0x0177, B:64:0x017a), top: B:75:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x018b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:81:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v29, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r11v31, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.content.Context, com.aliexpress.component.searchframework.rcmd.detail.combine.DetailStoreCombineRcmdActivityV2] */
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
        ?? r5;
        Exception exc;
        ?? r6;
        String str;
        ViewGroup viewGroup;
        FrameLayout.LayoutParams layoutParams;
        View view;
        ?? r11;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Object obj;
        ?? r7;
        ?? r12;
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902842059")) {
            iSurgeon.surgeon$dispatch("1902842059", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        WeakReference<Activity> weakReference = g;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            activity.finish();
        }
        g = new WeakReference<>(this);
        setContentView(2131558434);
        View viewFindViewById = findViewById(2131363629);
        i.e(viewFindViewById, "findViewById<View>(R.id.fr_close)");
        this.a = viewFindViewById;
        View viewFindViewById2 = findViewById(2131362923);
        i.e(viewFindViewById2, "findViewById(R.id.container_view)");
        this.c = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131363630);
        i.e(viewFindViewById3, "findViewById(R.id.fr_collect_bill)");
        this.b = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131365960);
        i.e(viewFindViewById4, "findViewById(R.id.rl_header)");
        this.d = viewFindViewById4;
        View view2 = this.a;
        if (view2 == null) {
            i.o("mClose");
            throw null;
        }
        view2.setOnClickListener(new b(this, 2));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-288584498")) {
            HashMap map = new HashMap();
            String stringExtra = getIntent().getStringExtra("shopCart");
            Bundle extras = getIntent().getExtras();
            if ((extras != null ? extras.keySet() : null) != null) {
                try {
                    String string = extras.getString("combineOrderParams");
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject = JSON.parseObject(string).getJSONObject("progressInfo");
                        String string2 = "false";
                        if (jSONObject != null) {
                            try {
                                string2 = jSONObject.getString("progressFinish");
                                i.e(string2, "progressInfo.getString(\"progressFinish\")");
                                str = string2;
                                for (String str2 : extras.keySet()) {
                                    obj = extras.get(str2);
                                    if (obj != null) {
                                        i.e(str2, "key");
                                        map.put(str2, obj);
                                    }
                                }
                                r5 = this;
                                try {
                                    this.e.createBillView((Context) r5, map, stringExtra, "detail", false);
                                    r5.f = r5.e.getCollectBillView();
                                    viewGroup = r5.b;
                                    if (viewGroup != null) {
                                        i.o("mCollectBillContainer");
                                        throw null;
                                    }
                                    viewGroup.setVisibility(8);
                                    layoutParams = new FrameLayout.LayoutParams(-1, -2);
                                    view = r5.f;
                                    if (view != null) {
                                        viewGroup3 = r5.b;
                                        if (viewGroup3 != null) {
                                            i.o("mCollectBillContainer");
                                            throw null;
                                        }
                                        viewGroup3.addView(view, layoutParams);
                                    }
                                    if ("true".equals(str)) {
                                        p();
                                        r7 = r5;
                                    } else {
                                        r11 = $surgeonFlag;
                                        if (InstrumentAPI.support(r11, "1298492244")) {
                                            r11.surgeon$dispatch("1298492244", new Object[]{r5});
                                            r7 = r5;
                                        } else {
                                            o(false);
                                            viewGroup2 = r5.b;
                                            if (viewGroup2 != null) {
                                                i.o("mCollectBillContainer");
                                                throw null;
                                            }
                                            viewGroup2.setBackgroundResource(2131231188);
                                            r7 = r5;
                                        }
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    exc = e;
                                    r6 = r5;
                                    exc.printStackTrace();
                                    r7 = r6;
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                r6 = this;
                                exc.printStackTrace();
                                r7 = r6;
                            }
                        } else {
                            str = string2;
                            while (r4.hasNext()) {
                                obj = extras.get(str2);
                                if (obj != null) {
                                    i.e(str2, "key");
                                    map.put(str2, obj);
                                }
                            }
                            r5 = this;
                            this.e.createBillView((Context) r5, map, stringExtra, "detail", false);
                            r5.f = r5.e.getCollectBillView();
                            viewGroup = r5.b;
                            if (viewGroup != null) {
                                i.o("mCollectBillContainer");
                                throw null;
                            }
                            viewGroup.setVisibility(8);
                            layoutParams = new FrameLayout.LayoutParams(-1, -2);
                            view = r5.f;
                            if (view != null) {
                                viewGroup3 = r5.b;
                                if (viewGroup3 != null) {
                                    i.o("mCollectBillContainer");
                                    throw null;
                                }
                                viewGroup3.addView(view, layoutParams);
                            }
                            if ("true".equals(str)) {
                                p();
                                r7 = r5;
                            } else {
                                r11 = $surgeonFlag;
                                if (InstrumentAPI.support(r11, "1298492244")) {
                                    r11.surgeon$dispatch("1298492244", new Object[]{r5});
                                    r7 = r5;
                                } else {
                                    o(false);
                                    viewGroup2 = r5.b;
                                    if (viewGroup2 != null) {
                                        i.o("mCollectBillContainer");
                                        throw null;
                                    }
                                    viewGroup2.setBackgroundResource(2131231188);
                                    r7 = r5;
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    r5 = this;
                }
            }
            r12 = $surgeonFlag;
            if (InstrumentAPI.support(r12, "-45906379")) {
                r12.surgeon$dispatch("-45906379", new Object[]{r7});
            } else {
                overridePendingTransition(2130772097, 2130772098);
            }
        }
        iSurgeon2.surgeon$dispatch("-288584498", new Object[]{this});
        r7 = this;
        r12 = $surgeonFlag;
        if (InstrumentAPI.support(r12, "-45906379")) {
            r12.surgeon$dispatch("-45906379", new Object[]{r7});
        } else {
            overridePendingTransition(2130772097, 2130772098);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1491547851")) {
            iSurgeon.surgeon$dispatch("1491547851", new Object[]{this});
        } else {
            super.onDestroy();
            this.e.destroy();
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212222592")) {
            iSurgeon.surgeon$dispatch("212222592", new Object[]{this});
            return;
        }
        o(true);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            i.o("mCollectBillContainer");
            throw null;
        }
        viewGroup.setVisibility(0);
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            i.o("mCollectBillContainer");
            throw null;
        }
        ConstraintLayout.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
            View view = this.d;
            if (view != null) {
                layoutParams2.i = view.getId();
            } else {
                i.o("mHeader");
                throw null;
            }
        }
    }

    public void showView(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328443026")) {
            iSurgeon.surgeon$dispatch("1328443026", new Object[]{this, Boolean.valueOf(show)});
            return;
        }
        if (show) {
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            } else {
                i.o("mCollectBillContainer");
                throw null;
            }
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        } else {
            i.o("mCollectBillContainer");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
