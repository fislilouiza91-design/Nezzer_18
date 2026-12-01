package com.aliexpress.android.aehome.modules.motion;

import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.NewHomeFragment$setupMotionViewModels$2$1;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kv1.p;
import o40.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aehome/modules/motion/HomeMotionViewModel;", "Lcom/aliexpress/android/home/base/vm/HomeMotionViewModel;", "<init>", "()V", "a", "b", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class HomeMotionViewModel extends com.aliexpress.android.home.base.vm.HomeMotionViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a w = new a();

    @Nullable
    public static volatile String x;

    @Nullable
    public static volatile Integer y;

    @Nullable
    public NewHomeFragment$setupMotionViewModels$2$1 p;
    public volatile boolean u;
    public volatile boolean v;

    @NotNull
    public Rect o = new Rect();

    @NotNull
    public String q = "dataNotPrepared";

    @Nullable
    public final String r = "1";
    public final float s = 1.0f;

    @NotNull
    public volatile String t = "pending";

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-409461766") ? (String) iSurgeon.surgeon$dispatch("-409461766", new Object[]{this}) : HomeMotionViewModel.x;
        }

        @Nullable
        public final Integer b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-83206516") ? (Integer) iSurgeon.surgeon$dispatch("-83206516", new Object[]{this}) : HomeMotionViewModel.y;
        }

        public final void c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-750723548")) {
                iSurgeon.surgeon$dispatch("-750723548", new Object[]{this, str});
            } else {
                HomeMotionViewModel.x = str;
            }
        }

        public final void d(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-608438082")) {
                iSurgeon.surgeon$dispatch("-608438082", new Object[]{this, num});
            } else {
                HomeMotionViewModel.y = num;
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-204315689") ? (String) iSurgeon.surgeon$dispatch("-204315689", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "663607304")) {
                return ((Integer) iSurgeon.surgeon$dispatch("663607304", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "737218854") ? (String) iSurgeon.surgeon$dispatch("737218854", new Object[]{this}) : this.a;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1764913603")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1764913603", new Object[]{this})).intValue();
            }
            return 1;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1479690959")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1479690959", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1353757890")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1353757890", new Object[]{this})).intValue();
            }
            return 0;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1365681820")) {
                return (String) iSurgeon.surgeon$dispatch("-1365681820", new Object[]{this});
            }
            return "startIndex=0, endIndex=0, motionKey=, backgroundColor=, targetType=homeGuessYouLike, tabIndex=0, itemPosition=1, expectedMatchKey=" + this.a;
        }
    }

    public static void a1(HomeMotionViewModel homeMotionViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837254601")) {
            iSurgeon.surgeon$dispatch("-1837254601", new Object[]{homeMotionViewModel});
        } else {
            i.f(homeMotionViewModel, "this$0");
            homeMotionViewModel.g1(4);
        }
    }

    public static void b1(HomeMotionViewModel homeMotionViewModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014359985")) {
            iSurgeon.surgeon$dispatch("1014359985", new Object[]{homeMotionViewModel, Integer.valueOf(i)});
        } else {
            i.f(homeMotionViewModel, "this$0");
            homeMotionViewModel.g1(i - 1);
        }
    }

    public static void c1(HomeMotionViewModel homeMotionViewModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1981710639")) {
            iSurgeon.surgeon$dispatch("1981710639", new Object[]{homeMotionViewModel, Integer.valueOf(i)});
        } else {
            i.f(homeMotionViewModel, "this$0");
            homeMotionViewModel.g1(i - 1);
        }
    }

    public static final Rect d1(HomeMotionViewModel homeMotionViewModel, RecyclerView recyclerView, b bVar) {
        homeMotionViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192974152")) {
            return (Rect) iSurgeon.surgeon$dispatch("192974152", new Object[]{homeMotionViewModel, recyclerView, bVar});
        }
        if (!homeMotionViewModel.V0()) {
            return new Rect();
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(bVar.e());
        Float fValueOf = null;
        View view = viewHolderFindViewHolderForAdapterPosition != null ? viewHolderFindViewHolderForAdapterPosition.itemView : null;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(bVar.b());
        View view2 = viewHolderFindViewHolderForAdapterPosition2 != null ? viewHolderFindViewHolderForAdapterPosition2.itemView : null;
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
            sb.append("motionModel = " + bVar);
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add("motionModel = " + bVar);
            }
        }
        if (view != null && view2 != null) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            view2.getGlobalVisibleRect(rect2);
            String str = homeMotionViewModel.r;
            float fFloatValue = 1.0f;
            if (TextUtils.isEmpty(str)) {
                Rect rect3 = new Rect(rect.left, rect.top, rect2.right, (int) (rect2.bottom * 1.0f));
                return homeMotionViewModel.j1(rect3) ? rect3 : new Rect();
            }
            if (str != null) {
                try {
                    fValueOf = Float.valueOf(Float.parseFloat(str));
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            i.c(fValueOf);
            fFloatValue = fValueOf.floatValue();
            Result.constructor-impl(l.a);
            int i = rect.left;
            int i2 = rect.top;
            Rect rect4 = new Rect(i, i2, rect2.right, ((int) (view2.getHeight() * fFloatValue)) + i2);
            return homeMotionViewModel.j1(rect4) ? rect4 : new Rect();
        }
        homeMotionViewModel.q = "viewFindFail";
        if (hVar.c()) {
            StringBuilder sb2 = new StringBuilder("FloorMotion_AESplash: ");
            sb2.append("motionModel = getMotionRect fail, topView = " + view + ", bottomView = " + view2 + ", motionModel = " + bVar);
            System.out.println((Object) sb2.toString());
            if (hVar.d()) {
                hVar.a().add("motionModel = getMotionRect fail, topView = " + view + ", bottomView = " + view2 + ", motionModel = " + bVar);
            }
        }
        return new Rect();
    }

    public static final Rect[] e1(HomeMotionViewModel homeMotionViewModel, RecyclerView recyclerView, b bVar) {
        homeMotionViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362103412")) {
            return (Rect[]) iSurgeon.surgeon$dispatch("-1362103412", new Object[]{homeMotionViewModel, recyclerView, bVar});
        }
        Rect[] rectArr = new Rect[2];
        for (int i = 0; i < 2; i++) {
            rectArr[i] = new Rect();
        }
        if (homeMotionViewModel.V0()) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(bVar.b());
            View view = viewHolderFindViewHolderForAdapterPosition != null ? viewHolderFindViewHolderForAdapterPosition.itemView : null;
            h hVar = h.a;
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
                sb.append("getMotionRectArray. motionModel = " + bVar);
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("getMotionRectArray. motionModel = " + bVar);
                }
            }
            if (view != null) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                int i2 = (int) (rect.bottom * homeMotionViewModel.s);
                rectArr[0] = new Rect(rect.left, 0, rect.right, i2);
                int i3 = rect.top;
                rect.top = (int) (((rect.bottom - i3) * CommonSearchBar.STYLE_ALPHA_TRANSPARENT) + i3);
                rect.bottom = i2;
                int i4 = rect.right;
                int i5 = i4 - ((int) (i4 * CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
                rect.right = i5;
                int i6 = rect.left;
                rect.left = i6 + ((int) ((i5 - i6) * CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
                rectArr[1] = rect;
                return rectArr;
            }
            homeMotionViewModel.q = "viewFindFail";
            if (hVar.c()) {
                StringBuilder sb2 = new StringBuilder("FloorMotion_AESplash: ");
                sb2.append("motionModel = getMotionRect fail, bottomView = " + view + ", motionModel = " + bVar);
                System.out.println((Object) sb2.toString());
                if (hVar.d()) {
                    hVar.a().add("motionModel = getMotionRect fail, bottomView = " + view + ", motionModel = " + bVar);
                }
            }
        }
        return rectArr;
    }

    @Override // com.aliexpress.android.home.base.vm.HomeMotionViewModel
    @Nullable
    public final com.aliexpress.android.home.base.vm.HomeMotionViewModel.b T0(@NotNull String str) {
        Rect[] rectArr;
        com.aliexpress.android.home.base.vm.HomeMotionViewModel.b bVar;
        lz.e.b bVarB;
        com.aliexpress.android.home.base.vm.HomeMotionViewModel.b bVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918952267")) {
            return (com.aliexpress.android.home.base.vm.HomeMotionViewModel.b) iSurgeon.surgeon$dispatch("918952267", new Object[]{this, str});
        }
        if (!str.equals("guessYouLikeAd")) {
            try {
                return (com.aliexpress.android.home.base.vm.HomeMotionViewModel.b) zk.a.a(new p<RecyclerView, b, com.aliexpress.android.home.base.vm.HomeMotionViewModel.b>() { // from class: com.aliexpress.android.aehome.modules.motion.HomeMotionViewModel$getMotionModel$2$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    @Nullable
                    public final com.aliexpress.android.home.base.vm.HomeMotionViewModel.b invoke(@NotNull RecyclerView recyclerView, @NotNull HomeMotionViewModel.b bVar3) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-2049132850")) {
                            return (com.aliexpress.android.home.base.vm.HomeMotionViewModel.b) iSurgeon2.surgeon$dispatch("-2049132850", new Object[]{this, recyclerView, bVar3});
                        }
                        i.f(recyclerView, "rv");
                        i.f(bVar3, "m");
                        HomeMotionViewModel homeMotionViewModel = this.this$0;
                        homeMotionViewModel.o = HomeMotionViewModel.d1(homeMotionViewModel, recyclerView, bVar3);
                        Rect[] rectArrE1 = HomeMotionViewModel.e1(this.this$0, recyclerView, bVar3);
                        h hVar = h.a;
                        HomeMotionViewModel homeMotionViewModel2 = this.this$0;
                        if (hVar.c()) {
                            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
                            StringBuilder sb2 = new StringBuilder("getMotionModel. motionModel = null, rect = ");
                            homeMotionViewModel2.getClass();
                            sb2.append(homeMotionViewModel2.o);
                            sb2.append(", rectArray = ");
                            sb2.append(rectArrE1);
                            sb.append(sb2.toString());
                            System.out.println((Object) sb.toString());
                            if (hVar.d()) {
                                hVar.a().add("getMotionModel. motionModel = null, rect = " + homeMotionViewModel2.o + ", rectArray = " + rectArrE1);
                            }
                        }
                        return new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(this.this$0.o, rectArrE1, bVar3.a(), this.this$0.q);
                    }
                }, U0(), (Object) null);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
            StringBuilder sbA = androidx.appcompat.view.a.a("[GYL 5/5] getMotionModel: targetKey=", str, ", expectedItemId=");
            sbA.append(x);
            sbA.append(", slotPosition=");
            sbA.append(y);
            sbA.append(", chunkMatchState=");
            sbA.append(this.t);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sbA2 = androidx.appcompat.view.a.a("[GYL 5/5] getMotionModel: targetKey=", str, ", expectedItemId=");
                sbA2.append(x);
                sbA2.append(", slotPosition=");
                sbA2.append(y);
                sbA2.append(", chunkMatchState=");
                sbA2.append(this.t);
                arrayListA.add(sbA2.toString());
            }
        }
        String str2 = x;
        b bVar3 = new b();
        bVar3.a = str2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "173875270")) {
            bVar = (com.aliexpress.android.home.base.vm.HomeMotionViewModel.b) iSurgeon2.surgeon$dispatch("173875270", new Object[]{this, bVar3});
        } else {
            Rect[] rectArr2 = new Rect[2];
            for (int i = 0; i < 2; i++) {
                rectArr2[i] = new Rect();
            }
            if (this.v) {
                String str3 = this.t;
                if (i.a(str3, "pending")) {
                    this.q = "waterfallTargetNotReady";
                    h hVar2 = h.a;
                    if (hVar2.c()) {
                        System.out.println((Object) "FloorMotion_AESplash: [GYL 5/5] resolve: blocked, chunk2 not arrived (precondition 1)");
                        if (hVar2.d()) {
                            hVar2.a().add("[GYL 5/5] resolve: blocked, chunk2 not arrived (precondition 1)");
                        }
                    }
                    bVar2 = new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(new Rect(), rectArr2, bVar3.a(), this.q);
                } else if (i.a(str3, "mismatch")) {
                    this.q = "waterfallMatchFail";
                    h hVar3 = h.a;
                    if (hVar3.c()) {
                        System.out.println((Object) "FloorMotion_AESplash: [GYL 5/5] resolve: blocked, itemId mismatch (precondition 2)");
                        if (hVar3.d()) {
                            hVar3.a().add("[GYL 5/5] resolve: blocked, itemId mismatch (precondition 2)");
                        }
                    }
                    bVar2 = new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(new Rect(), rectArr2, bVar3.a(), this.q);
                } else {
                    NewHomeFragment$setupMotionViewModels$2$1 newHomeFragment$setupMotionViewModels$2$1 = this.p;
                    lz.e eVar = newHomeFragment$setupMotionViewModels$2$1 != null ? (lz.e) newHomeFragment$setupMotionViewModels$2$1.invoke() : null;
                    if (eVar == null) {
                        this.q = "waterfallBridgeMissing";
                        h hVar4 = h.a;
                        if (hVar4.c()) {
                            System.out.println((Object) "FloorMotion_AESplash: [GYL 5/5] resolve: bridge missing");
                            if (hVar4.d()) {
                                hVar4.a().add("[GYL 5/5] resolve: bridge missing");
                            }
                        }
                        bVar2 = new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(new Rect(), rectArr2, bVar3.a(), this.q);
                    } else {
                        Integer num = y;
                        int iIntValue = num != null ? num.intValue() : bVar3.d();
                        lz.e.b bVarB2 = eVar.b(bVar3.f(), iIntValue);
                        if (bVarB2 == null) {
                            this.q = "waterfallTargetNotReady";
                            h hVar5 = h.a;
                            if (hVar5.c()) {
                                StringBuilder sb2 = new StringBuilder("FloorMotion_AESplash: ");
                                sb2.append("[GYL 5/5] resolve: target not ready, tabIndex=" + bVar3.f() + ", itemPosition=" + iIntValue);
                                System.out.println((Object) sb2.toString());
                                if (hVar5.d()) {
                                    hVar5.a().add("[GYL 5/5] resolve: target not ready, tabIndex=" + bVar3.f() + ", itemPosition=" + iIntValue);
                                }
                            }
                            bVar2 = new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(new Rect(), rectArr2, bVar3.a(), this.q);
                        } else {
                            String strC = bVar3.c();
                            if (strC == null || strC.length() == 0 || strC.equals(bVarB2.c())) {
                                if (f1(bVarB2.a()) && (bVarB = eVar.b(bVar3.f(), iIntValue)) != null) {
                                    bVarB2 = bVarB;
                                }
                                Rect rectA = bVarB2.a();
                                Rect rectB = bVarB2.b();
                                Rect rect = j1(rectB) ? rectB : new Rect();
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1547711050")) {
                                    rectArr = (Rect[]) iSurgeon3.surgeon$dispatch("1547711050", new Object[]{this, rectA, rectB});
                                } else if (rectA.isEmpty()) {
                                    Rect[] rectArr3 = new Rect[2];
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        rectArr3[i2] = new Rect();
                                    }
                                    rectArr = rectArr3;
                                } else {
                                    int iWidth = rectA.width();
                                    float fHeight = rectA.height();
                                    Rect rect2 = new Rect(rectA.left, 0, rectA.right, rectA.top + ((int) (this.s * fHeight)));
                                    Rect rect3 = !rectB.isEmpty() ? new Rect(rectB) : new Rect(rectA);
                                    int i3 = rect3.left;
                                    int i4 = (int) (iWidth * CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                                    rectArr = new Rect[]{rect2, new Rect(i3 + i4, rect3.top + ((int) (fHeight * CommonSearchBar.STYLE_ALPHA_TRANSPARENT)), rect3.right - i4, rect3.bottom)};
                                }
                                this.o = rect;
                                this.q = "dataValid";
                                h hVar6 = h.a;
                                if (hVar6.c()) {
                                    StringBuilder sb3 = new StringBuilder("FloorMotion_AESplash: ");
                                    sb3.append("[GYL 5/5] resolve: OK cardRect=" + rectA + ", imageRect=" + rectB + ", matchKey=" + bVarB2.c());
                                    System.out.println((Object) sb3.toString());
                                    if (hVar6.d()) {
                                        hVar6.a().add("[GYL 5/5] resolve: OK cardRect=" + rectA + ", imageRect=" + rectB + ", matchKey=" + bVarB2.c());
                                    }
                                }
                                bVar = new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(rect, rectArr, bVar3.a(), this.q);
                            } else {
                                this.q = "waterfallMatchFail";
                                h hVar7 = h.a;
                                if (hVar7.c()) {
                                    StringBuilder sb4 = new StringBuilder("FloorMotion_AESplash: ");
                                    StringBuilder sbA3 = androidx.appcompat.view.a.a("[GYL 5/5] resolve: render matchKey mismatch, expected=", strC, ", actual=");
                                    sbA3.append(bVarB2.c());
                                    sb4.append(sbA3.toString());
                                    System.out.println((Object) sb4.toString());
                                    if (hVar7.d()) {
                                        ArrayList<String> arrayListA2 = hVar7.a();
                                        StringBuilder sbA4 = androidx.appcompat.view.a.a("[GYL 5/5] resolve: render matchKey mismatch, expected=", strC, ", actual=");
                                        sbA4.append(bVarB2.c());
                                        arrayListA2.add(sbA4.toString());
                                    }
                                }
                                bVar2 = new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(new Rect(), rectArr2, bVar3.a(), this.q);
                            }
                        }
                    }
                }
            } else {
                this.q = "waterfallCacheData";
                h hVar8 = h.a;
                if (hVar8.c()) {
                    System.out.println((Object) "FloorMotion_AESplash: [GYL 5/5] resolve: blocked, recommend data from cache/snapshot (not network)");
                    if (hVar8.d()) {
                        hVar8.a().add("[GYL 5/5] resolve: blocked, recommend data from cache/snapshot (not network)");
                    }
                }
                bVar2 = new com.aliexpress.android.home.base.vm.HomeMotionViewModel.b(new Rect(), rectArr2, bVar3.a(), this.q);
            }
            bVar = bVar2;
        }
        this.u = true;
        e.a.e(bVar.b());
        return bVar;
    }

    @Override // com.aliexpress.android.home.base.vm.HomeMotionViewModel
    public final void X0(@NotNull List<? extends lt.d> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017155438")) {
            iSurgeon.surgeon$dispatch("1017155438", new Object[]{this, list});
        } else {
            i.f(list, "floorList");
        }
    }

    public final boolean f1(Rect rect) {
        RecyclerView recyclerViewU0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269016065")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("269016065", new Object[]{this, rect})).booleanValue();
        }
        if (rect.isEmpty() || (recyclerViewU0 = U0()) == null) {
            return false;
        }
        DisplayMetrics displayMetrics = recyclerViewU0.getResources().getDisplayMetrics();
        int i = rect.bottom - (displayMetrics.heightPixels - ((int) (displayMetrics.density * 54.0f)));
        if (i <= 0) {
            return false;
        }
        recyclerViewU0.scrollBy(0, i);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
            sb.append("[GYL 4/5] position: scroll up " + i + "px, card bottom aligned to bottom bar top(54dp)");
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add("[GYL 4/5] position: scroll up " + i + "px, card bottom aligned to bottom bar top(54dp)");
            }
        }
        return true;
    }

    public final void g1(final int i) {
        RecyclerView recyclerViewU0;
        NewHomeFragment$setupMotionViewModels$2$1 newHomeFragment$setupMotionViewModels$2$1;
        lz.e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-734426335")) {
            iSurgeon.surgeon$dispatch("-734426335", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (!this.v || (recyclerViewU0 = U0()) == null || (newHomeFragment$setupMotionViewModels$2$1 = this.p) == null || (eVar = (lz.e) newHomeFragment$setupMotionViewModels$2$1.invoke()) == null) {
            return;
        }
        Integer num = y;
        lz.e.b bVarB = eVar.b(0, num != null ? num.intValue() : 1);
        if (bVarB != null && !bVarB.a().isEmpty()) {
            e.a.d("aligned");
            if (!f1(bVarB.a()) || i <= 0) {
                return;
            }
            recyclerViewU0.post(new Runnable() { // from class: com.aliexpress.android.aehome.modules.motion.d
                @Override // java.lang.Runnable
                public final void run() {
                    HomeMotionViewModel.b1(this.a, i);
                }
            });
            return;
        }
        if (i <= 0) {
            e.a.d("notLaidOut");
            h hVar = h.a;
            if (hVar.c()) {
                System.out.println((Object) "FloorMotion_AESplash: [GYL 4/5] position: target still not laid out after retries, will degrade");
                if (hVar.d()) {
                    hVar.a().add("[GYL 4/5] position: target still not laid out after retries, will degrade");
                    return;
                }
                return;
            }
            return;
        }
        recyclerViewU0.scrollBy(0, recyclerViewU0.getHeight());
        h hVar2 = h.a;
        if (hVar2.c()) {
            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
            StringBuilder sb2 = new StringBuilder("[GYL 4/5] position: target not laid out, scroll one screen, retriesLeft=");
            int i2 = i - 1;
            sb2.append(i2);
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
            if (hVar2.d()) {
                hVar2.a().add("[GYL 4/5] position: target not laid out, scroll one screen, retriesLeft=" + i2);
            }
        }
        recyclerViewU0.post(new Runnable() { // from class: com.aliexpress.android.aehome.modules.motion.c
            @Override // java.lang.Runnable
            public final void run() {
                HomeMotionViewModel.c1(this.a, i);
            }
        });
    }

    public final String h1(JSONArray jSONArray, int i) {
        JSONObject jSONObject;
        JSONArray jSONArray2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281387264")) {
            return (String) iSurgeon.surgeon$dispatch("1281387264", new Object[]{this, jSONArray, Integer.valueOf(i)});
        }
        if (jSONArray != null) {
            int size = jSONArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                JSONObject jSONObject4 = jSONArray.getJSONObject(i2);
                if (jSONObject4 != null) {
                    String string = jSONObject4.getString("compName");
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    if (w.u(string, "more_to_love_product_list", false)) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                        JSONArray jSONArray3 = (jSONObject5 == null || (jSONArray2 = jSONObject5.getJSONArray(AHEWrapperView.DATA)) == null || (jSONObject2 = jSONArray2.getJSONObject(0)) == null || (jSONObject3 = jSONObject2.getJSONObject("mods")) == null) ? null : jSONObject3.getJSONArray("listItems");
                        if (jSONArray3 == null || i < 0 || i >= jSONArray3.size() || (jSONObject = jSONArray3.getJSONObject(i)) == null) {
                            break;
                            break;
                            break;
                            break;
                        }
                        return jSONObject.getString("productId");
                    }
                }
            }
        }
        return null;
    }

    public final boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-576231637")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-576231637", new Object[]{this})).booleanValue();
        }
        return i.a(this.t, "matched") && !this.u;
    }

    public final boolean j1(Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483450862")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-483450862", new Object[]{this, rect})).booleanValue();
        }
        if (rect.isEmpty()) {
            return false;
        }
        return rect.intersect(P0());
    }

    public final void m1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376755232")) {
            iSurgeon.surgeon$dispatch("1376755232", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.v = z;
        if (z) {
            return;
        }
        this.t = "pending";
        e.a.c("cacheSkipped");
    }

    public final void n1(@Nullable JSONArray jSONArray) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880126133")) {
            iSurgeon.surgeon$dispatch("880126133", new Object[]{this, jSONArray});
            return;
        }
        String str = x;
        if (str == null || str.length() == 0) {
            e.a.c("skipNoExpected");
            h hVar = h.a;
            if (hVar.c()) {
                System.out.println((Object) "FloorMotion_AESplash: [GYL 3/5] recommendChunk: skip, no expected itemId from bizParam");
                if (hVar.d()) {
                    hVar.a().add("[GYL 3/5] recommendChunk: skip, no expected itemId from bizParam");
                    return;
                }
                return;
            }
            return;
        }
        Integer num = y;
        int iIntValue = num != null ? num.intValue() : 1;
        h hVar2 = h.a;
        if (hVar2.c()) {
            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
            sb.append("recommendChunk: product at position=" + iIntValue);
            System.out.println((Object) sb.toString());
            if (hVar2.d()) {
                hVar2.a().add("recommendChunk: product at position=" + iIntValue);
            }
        }
        try {
            obj = Result.constructor-impl(h1(jSONArray, iIntValue));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 == null || str2.length() == 0) {
            e.a.c("notFound");
            h hVar3 = h.a;
            if (hVar3.c()) {
                StringBuilder sb2 = new StringBuilder("FloorMotion_AESplash: ");
                sb2.append("[GYL 3/5] recommendChunk: product at position=" + iIntValue + " not found, keep pending");
                System.out.println((Object) sb2.toString());
                if (hVar3.d()) {
                    hVar3.a().add("[GYL 3/5] recommendChunk: product at position=" + iIntValue + " not found, keep pending");
                    return;
                }
                return;
            }
            return;
        }
        if (str.equals(str2)) {
            this.t = "matched";
            this.q = "dataValid";
            e.a.c("matched");
            h hVar4 = h.a;
            if (hVar4.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.c("[GYL 3/5] recommendChunk: matched itemId=", str2, ", animation allowed", new StringBuilder("FloorMotion_AESplash: ")));
                if (hVar4.d()) {
                    hVar4.a().add("[GYL 3/5] recommendChunk: matched itemId=" + str2 + ", animation allowed");
                }
            }
            RecyclerView recyclerViewU0 = U0();
            if (recyclerViewU0 != null) {
                recyclerViewU0.post(new com.aliexpress.android.aehome.modules.motion.b(this, 0));
                return;
            }
            return;
        }
        this.t = "mismatch";
        this.q = "waterfallMatchFail";
        e.a.c("mismatch");
        h hVar5 = h.a;
        if (hVar5.c()) {
            StringBuilder sb3 = new StringBuilder("FloorMotion_AESplash: ");
            sb3.append("[GYL 3/5] recommendChunk: mismatch, expected=" + str + ", actual=" + str2);
            System.out.println((Object) sb3.toString());
            if (hVar5.d()) {
                hVar5.a().add("[GYL 3/5] recommendChunk: mismatch, expected=" + str + ", actual=" + str2);
            }
        }
    }

    public final void o1(@Nullable NewHomeFragment$setupMotionViewModels$2$1 newHomeFragment$setupMotionViewModels$2$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339734852")) {
            iSurgeon.surgeon$dispatch("-1339734852", new Object[]{this, newHomeFragment$setupMotionViewModels$2$1});
        } else {
            this.p = newHomeFragment$setupMotionViewModels$2$1;
        }
    }
}
