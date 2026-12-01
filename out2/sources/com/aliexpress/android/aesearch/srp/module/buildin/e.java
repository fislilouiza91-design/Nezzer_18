package com.aliexpress.android.aesearch.srp.module.buildin;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.types.BuildInFilterType;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final ViewGroup b;

    @Nullable
    public final x0 c;

    @NotNull
    public final BuildInFilterModule$onCreate$view$1 d;

    @NotNull
    public final BuildInFilterModule$onCreate$view$2 e;

    @Nullable
    public final j f;

    @Nullable
    public View g;

    @Nullable
    public iy.a h;

    @Nullable
    public a i;

    @Nullable
    public h j;

    public e(@NotNull Context context, @NotNull ViewGroup viewGroup, @Nullable x0 x0Var, @NotNull BuildInFilterModule$onCreate$view$1 buildInFilterModule$onCreate$view$1, @NotNull BuildInFilterModule$onCreate$view$2 buildInFilterModule$onCreate$view$2, @Nullable j jVar) {
        this.a = context;
        this.b = viewGroup;
        this.c = x0Var;
        this.d = buildInFilterModule$onCreate$view$1;
        this.e = buildInFilterModule$onCreate$view$2;
        this.f = jVar;
    }

    public static void a(e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714816263")) {
            iSurgeon.surgeon$dispatch("-714816263", new Object[]{eVar, view});
        } else {
            kotlin.jvm.internal.i.f(eVar, "this$0");
            eVar.j();
        }
    }

    public static void b(e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238385370")) {
            iSurgeon.surgeon$dispatch("238385370", new Object[]{eVar, view});
        } else {
            kotlin.jvm.internal.i.f(eVar, "this$0");
            eVar.j();
        }
    }

    public static boolean c(e eVar, View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982916332")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-982916332", new Object[]{eVar, view, motionEvent})).booleanValue();
        }
        kotlin.jvm.internal.i.f(eVar, "this$0");
        if (motionEvent.getAction() != 1) {
            return false;
        }
        eVar.j();
        return true;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521718687")) {
            iSurgeon.surgeon$dispatch("-521718687", new Object[]{this});
            return;
        }
        a aVar = this.i;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.j;
        if (hVar != null) {
            hVar.a();
        }
    }

    public final int e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669390234")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1669390234", new Object[]{this, str})).intValue();
        }
        Context context = this.a;
        int identifier = context.getResources().getIdentifier(str, "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "616001048")) {
            iSurgeon.surgeon$dispatch("616001048", new Object[]{this});
        } else if (((Boolean) invoke()).booleanValue()) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(8);
            }
            d();
        }
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1762346304") ? ((Boolean) iSurgeon.surgeon$dispatch("-1762346304", new Object[]{this})).booleanValue() : ((Boolean) invoke()).booleanValue();
    }

    public final void h(@NotNull AHETemplateItem aHETemplateItem, @NotNull JSONObject jSONObject) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915842657")) {
            iSurgeon.surgeon$dispatch("915842657", new Object[]{this, aHETemplateItem, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "initData");
        if (((Boolean) invoke()).booleanValue() && (aVar = this.i) != null) {
            aVar.b(aHETemplateItem, jSONObject);
        }
    }

    public final void i(int i, int i2, @NotNull String str) {
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696819516")) {
            iSurgeon.surgeon$dispatch("1696819516", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (((Boolean) invoke()).booleanValue() && (hVar = this.j) != null) {
            hVar.b(i, i2, str);
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856911607")) {
            iSurgeon.surgeon$dispatch("856911607", new Object[]{this});
            return;
        }
        if (((Boolean) invoke()).booleanValue()) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(8);
            }
            d();
            invoke();
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43306065")) {
            iSurgeon.surgeon$dispatch("43306065", new Object[]{this});
            return;
        }
        if (((Boolean) invoke()).booleanValue()) {
            iy.a aVar = this.h;
            ViewGroup viewGroup = aVar != null ? (ViewGroup) aVar.b(2131364734) : null;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
        }
    }

    public final void l() {
        ImageView imageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197977782")) {
            iSurgeon.surgeon$dispatch("1197977782", new Object[]{this});
            return;
        }
        if (((Boolean) invoke()).booleanValue()) {
            iy.a aVar = this.h;
            if (aVar != null && (imageView = (ImageView) aVar.b(2131364283)) != null) {
                te.g.n().q(imageView, RequestParams.p().O0("android.resource://" + this.a.getPackageName() + "/2131233917"));
            }
            iy.a aVar2 = this.h;
            ViewGroup viewGroup = aVar2 != null ? (ViewGroup) aVar2.b(2131364734) : null;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(0);
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170453737")) {
            iSurgeon.surgeon$dispatch("-170453737", new Object[]{this});
        } else if (((Boolean) invoke()).booleanValue()) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(8);
            }
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0122  */
    /* JADX WARN: Code duplicated, block: B:37:0x0137  */
    /* JADX WARN: Code duplicated, block: B:44:0x014a  */
    /* JADX WARN: Code duplicated, block: B:45:0x014d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169  */
    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:61:0x0183  */
    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0208  */
    /* JADX WARN: Code duplicated, block: B:91:0x0225 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0226  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterPanelView$ensurePanelInflated$2] */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterPanelView$ensurePanelInflated$3] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterPanelView$ensurePanelInflated$1] */
    public final void n(int i, int i2, boolean z) {
        int i3;
        int i4;
        char c;
        int i5;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        View viewB;
        int i6;
        ISurgeon iSurgeon;
        iy.a aVar;
        View viewB2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        BuildInFilterType buildInFilterType;
        ISurgeon iSurgeon2;
        iy.a aVar2;
        FrameLayout frameLayout3;
        int i7;
        ISurgeon iSurgeon3;
        iy.a aVar3;
        FrameLayout frameLayout4;
        ViewGroup.LayoutParams layoutParams2;
        View view;
        ISurgeon iSurgeon4;
        iy.a aVar4;
        FrameLayout frameLayout5;
        ViewGroup.LayoutParams layoutParams3;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1282653100")) {
            iSurgeon5.surgeon$dispatch("1282653100", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
            return;
        }
        BuildInFilterModule$onCreate$view$1 buildInFilterModule$onCreate$view$1 = this.d;
        if (((Boolean) buildInFilterModule$onCreate$view$1.invoke()).booleanValue()) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon6, "-292486899");
            Context context = this.a;
            if (!zSupport) {
                if (this.g == null) {
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                    ViewGroup viewGroup = this.b;
                    View viewInflate = layoutInflaterFrom.inflate(2131560896, viewGroup, false);
                    this.g = viewInflate;
                    kotlin.jvm.internal.i.e(viewInflate, "inflated");
                    iy.a aVar5 = new iy.a(viewInflate);
                    this.h = aVar5;
                    View viewB3 = aVar5.b(2131363503);
                    kotlin.jvm.internal.i.c(viewB3);
                    FrameLayout frameLayout6 = (FrameLayout) viewB3;
                    i3 = 2131363501;
                    i4 = -1;
                    c = 0;
                    i5 = 2131368228;
                    this.i = new a(context, frameLayout6, this.c, this.f, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterPanelView$ensurePanelInflated$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m523invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m523invoke() {
                            ISurgeon iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "2004342262")) {
                                iSurgeon7.surgeon$dispatch("2004342262", new Object[]{this});
                            } else {
                                this.this$0.m();
                            }
                        }
                    }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterPanelView$ensurePanelInflated$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m524invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m524invoke() {
                            ISurgeon iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "2133424981")) {
                                iSurgeon7.surgeon$dispatch("2133424981", new Object[]{this});
                            } else {
                                this.this$0.k();
                            }
                        }
                    });
                    this.j = new h(context, frameLayout6, buildInFilterModule$onCreate$view$1, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterPanelView$ensurePanelInflated$3
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m525invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m525invoke() {
                            ISurgeon iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "-2032459596")) {
                                iSurgeon7.surgeon$dispatch("-2032459596", new Object[]{this});
                            } else {
                                this.this$0.m();
                            }
                        }
                    });
                    viewGroup.addView(viewInflate, -1, -1);
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "621169596")) {
                        iSurgeon7.surgeon$dispatch("621169596", new Object[]{this});
                    } else {
                        iy.a aVar6 = this.h;
                        if (aVar6 != null && (viewB = aVar6.b(2131368228)) != null) {
                            viewB.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.d
                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                    return e.c(this.a, view2, motionEvent);
                                }
                            });
                        }
                        iy.a aVar7 = this.h;
                        if (aVar7 != null && (frameLayout2 = (FrameLayout) aVar7.b(2131363502)) != null) {
                            frameLayout2.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.e(this, 1));
                        }
                        iy.a aVar8 = this.h;
                        if (aVar8 != null && (frameLayout = (FrameLayout) aVar8.b(2131363501)) != null) {
                            frameLayout.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.f(this, 2));
                        }
                    }
                }
                i6 = i - i2;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-695059070")) {
                    Integer numValueOf = Integer.valueOf(i6);
                    Integer numValueOf2 = Integer.valueOf(i2);
                    Object[] objArr = new Object[3];
                    objArr[c] = this;
                    objArr[1] = numValueOf;
                    objArr[2] = numValueOf2;
                    iSurgeon.surgeon$dispatch("-695059070", objArr);
                } else {
                    aVar = this.h;
                    if (aVar != null && (viewB2 = aVar.b(i5)) != null) {
                        layoutParams = viewB2.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.height = i6;
                            marginLayoutParams.bottomMargin = i2;
                            viewB2.setLayoutParams(marginLayoutParams);
                        }
                    }
                }
                if (z) {
                    buildInFilterType = BuildInFilterType.MAIN_FILTER;
                } else {
                    buildInFilterType = BuildInFilterType.DROPDOWN;
                }
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2054653373")) {
                    Object[] objArr2 = new Object[2];
                    objArr2[c] = this;
                    objArr2[1] = buildInFilterType;
                    iSurgeon2.surgeon$dispatch("-2054653373", objArr2);
                } else {
                    aVar2 = this.h;
                    if (aVar2 != null && (frameLayout3 = (FrameLayout) aVar2.b(i3)) != null) {
                        if (buildInFilterType == BuildInFilterType.MAIN_FILTER) {
                            i7 = 2131231243;
                        } else {
                            i7 = 0;
                        }
                        frameLayout3.setBackgroundResource(i7);
                    }
                }
                if (z) {
                    iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "753820923")) {
                        Integer numValueOf3 = Integer.valueOf(i6);
                        Integer numValueOf4 = Integer.valueOf(i2);
                        Object[] objArr3 = new Object[3];
                        objArr3[c] = this;
                        objArr3[1] = numValueOf3;
                        objArr3[2] = numValueOf4;
                        iSurgeon4.surgeon$dispatch("753820923", objArr3);
                    } else {
                        aVar4 = this.h;
                        if (aVar4 != null && (frameLayout5 = (FrameLayout) aVar4.b(i3)) != null && (layoutParams3 = frameLayout5.getLayoutParams()) != null) {
                            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                            layoutParams3.height = Math.min((int) (447 * displayMetrics.density), Math.max(0, (((displayMetrics.heightPixels - i6) - i2) - e("status_bar_height")) - e("navigation_bar_height")));
                            frameLayout5.setLayoutParams(layoutParams3);
                        }
                    }
                } else {
                    iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-620496192")) {
                        iSurgeon3.surgeon$dispatch("-620496192", new Object[]{this});
                    } else {
                        aVar3 = this.h;
                        if (aVar3 != null && (frameLayout4 = (FrameLayout) aVar3.b(i3)) != null && (layoutParams2 = frameLayout4.getLayoutParams()) != null) {
                            layoutParams2.height = i4;
                            frameLayout4.setLayoutParams(layoutParams2);
                        }
                    }
                }
                view = this.g;
                if (view == null) {
                    return;
                }
                view.setVisibility(0);
            }
            iSurgeon6.surgeon$dispatch("-292486899", new Object[]{this});
            i3 = 2131363501;
            i4 = -1;
            i5 = 2131368228;
            c = 0;
            i6 = i - i2;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-695059070")) {
                Integer numValueOf5 = Integer.valueOf(i6);
                Integer numValueOf6 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[3];
                objArr4[c] = this;
                objArr4[1] = numValueOf5;
                objArr4[2] = numValueOf6;
                iSurgeon.surgeon$dispatch("-695059070", objArr4);
            } else {
                aVar = this.h;
                if (aVar != null) {
                    layoutParams = viewB2.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (marginLayoutParams != null) {
                        marginLayoutParams.height = i6;
                        marginLayoutParams.bottomMargin = i2;
                        viewB2.setLayoutParams(marginLayoutParams);
                    }
                }
            }
            if (z) {
                buildInFilterType = BuildInFilterType.MAIN_FILTER;
            } else {
                buildInFilterType = BuildInFilterType.DROPDOWN;
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2054653373")) {
                Object[] objArr5 = new Object[2];
                objArr5[c] = this;
                objArr5[1] = buildInFilterType;
                iSurgeon2.surgeon$dispatch("-2054653373", objArr5);
            } else {
                aVar2 = this.h;
                if (aVar2 != null) {
                    if (buildInFilterType == BuildInFilterType.MAIN_FILTER) {
                        i7 = 2131231243;
                    } else {
                        i7 = 0;
                    }
                    frameLayout3.setBackgroundResource(i7);
                }
            }
            if (z) {
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "753820923")) {
                    Integer numValueOf7 = Integer.valueOf(i6);
                    Integer numValueOf8 = Integer.valueOf(i2);
                    Object[] objArr6 = new Object[3];
                    objArr6[c] = this;
                    objArr6[1] = numValueOf7;
                    objArr6[2] = numValueOf8;
                    iSurgeon4.surgeon$dispatch("753820923", objArr6);
                } else {
                    aVar4 = this.h;
                    if (aVar4 != null) {
                        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                        layoutParams3.height = Math.min((int) (447 * displayMetrics2.density), Math.max(0, (((displayMetrics2.heightPixels - i6) - i2) - e("status_bar_height")) - e("navigation_bar_height")));
                        frameLayout5.setLayoutParams(layoutParams3);
                    }
                }
            } else {
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-620496192")) {
                    iSurgeon3.surgeon$dispatch("-620496192", new Object[]{this});
                } else {
                    aVar3 = this.h;
                    if (aVar3 != null) {
                        layoutParams2.height = i4;
                        frameLayout4.setLayoutParams(layoutParams2);
                    }
                }
            }
            view = this.g;
            if (view == null) {
                return;
            }
            view.setVisibility(0);
        }
    }
}
