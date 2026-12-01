package com.aliexpress.android.home.base.vm;

import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import o40.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/home/base/vm/HomeMotionViewModel;", "Landroidx/lifecycle/v0;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "b", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class HomeMotionViewModel extends v0 implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String e;

    @Nullable
    public RecyclerView f;

    @Nullable
    public a g;
    public float k;
    public float l;
    public float m;

    @NotNull
    public final Rect n;

    @NotNull
    public Rect a = new Rect();

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<Boolean>> b = new e0<>();

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<Boolean>> c = new e0<>();
    public boolean d = true;

    @NotNull
    public String h = "dataNotPrepared";

    @Nullable
    public String i = "1";
    public float j = 1.0f;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;
        public int b;

        @NotNull
        public String c;

        @Nullable
        public String d;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1397220482") ? (String) iSurgeon.surgeon$dispatch("-1397220482", new Object[]{this}) : this.d;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1420121263") ? ((Integer) iSurgeon.surgeon$dispatch("1420121263", new Object[]{this})).intValue() : this.b;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1654834762") ? ((Integer) iSurgeon.surgeon$dispatch("-1654834762", new Object[]{this})).intValue() : this.a;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1928714805")) {
                return (String) iSurgeon.surgeon$dispatch("-1928714805", new Object[]{this});
            }
            return "startIndex = " + this.a + ", endIndex = " + this.b + ", motionKey = " + this.c + ", backgroundColor = " + ((Object) this.d);
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect a;

        @NotNull
        public final Rect[] b;

        @Nullable
        public final String c;

        @NotNull
        public final String d;

        public b(@NotNull Rect rect, @NotNull Rect[] rectArr, @Nullable String str, @NotNull String str2) {
            i.f(rect, "rect");
            i.f(rectArr, "motionRectArray");
            i.f(str2, "curStatusMsg");
            this.a = rect;
            this.b = rectArr;
            this.c = str;
            this.d = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1506115017") ? (String) iSurgeon.surgeon$dispatch("-1506115017", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1768854883") ? (String) iSurgeon.surgeon$dispatch("1768854883", new Object[]{this}) : this.d;
        }

        @NotNull
        public final Rect[] c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1935905851") ? (Rect[]) iSurgeon.surgeon$dispatch("1935905851", new Object[]{this}) : this.b;
        }

        @NotNull
        public final Rect d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-245016335") ? (Rect) iSurgeon.surgeon$dispatch("-245016335", new Object[]{this}) : this.a;
        }
    }

    public HomeMotionViewModel() {
        EventCenter eventCenterB = EventCenter.b();
        EventType eventType = new EventType();
        eventType.name = "home_splash_motion_event_start";
        eventType.id = 1001;
        l lVar = l.a;
        eventCenterB.e(this, new EventType[]{eventType});
        EventCenter eventCenterB2 = EventCenter.b();
        EventType eventType2 = new EventType();
        eventType2.name = "home_splash_motion_event_prepared";
        eventType2.id = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        eventCenterB2.e(this, new EventType[]{eventType2});
        EventCenter eventCenterB3 = EventCenter.b();
        EventType eventType3 = new EventType();
        eventType3.name = "home_splash_motion_end_event";
        eventType3.id = SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH;
        eventCenterB3.e(this, new EventType[]{eventType3});
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float f = displayMetrics.density;
        ISurgeon iSurgeon = $surgeonFlag;
        this.n = new Rect(0, (int) (f * (InstrumentAPI.support(iSurgeon, "610419165") ? ((Integer) iSurgeon.surgeon$dispatch("610419165", new Object[]{this})).intValue() : 64)), displayMetrics.widthPixels, displayMetrics.heightPixels - com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 50.0f));
    }

    public static final Rect N0(HomeMotionViewModel homeMotionViewModel, RecyclerView recyclerView, a aVar) {
        homeMotionViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721060578")) {
            return (Rect) iSurgeon.surgeon$dispatch("721060578", new Object[]{homeMotionViewModel, recyclerView, aVar});
        }
        if (!homeMotionViewModel.d) {
            return new Rect();
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(aVar.c());
        Float fValueOf = null;
        View view = viewHolderFindViewHolderForAdapterPosition == null ? null : viewHolderFindViewHolderForAdapterPosition.itemView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(aVar.b());
        View view2 = viewHolderFindViewHolderForAdapterPosition2 == null ? null : viewHolderFindViewHolderForAdapterPosition2.itemView;
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) ("FloorMotion_AESplash: " + i.l(aVar, "motionModel = ")));
            if (hVar.d()) {
                hVar.a().add(i.l(aVar, "motionModel = "));
            }
        }
        if (view != null && view2 != null) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            view2.getGlobalVisibleRect(rect2);
            float fFloatValue = 1.0f;
            if (TextUtils.isEmpty(homeMotionViewModel.i)) {
                Rect rect3 = new Rect(rect.left, rect.top, rect2.right, (int) (rect2.bottom * 1.0f));
                return homeMotionViewModel.W0(rect3) ? rect3 : new Rect();
            }
            try {
                String str = homeMotionViewModel.i;
                if (str != null) {
                    fValueOf = Float.valueOf(Float.parseFloat(str));
                }
                i.c(fValueOf);
                fFloatValue = fValueOf.floatValue();
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            int i = rect.left;
            int i2 = rect.top;
            Rect rect4 = new Rect(i, i2, rect2.right, ((int) (view2.getHeight() * fFloatValue)) + i2);
            return homeMotionViewModel.W0(rect4) ? rect4 : new Rect();
        }
        homeMotionViewModel.h = "viewFindFail";
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
            sb.append("motionModel = getMotionRect fail, topView = " + view + ", bottomView = " + view2 + ", motionModel = " + aVar);
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add("motionModel = getMotionRect fail, topView = " + view + ", bottomView = " + view2 + ", motionModel = " + aVar);
            }
        }
        return new Rect();
    }

    public static final Rect[] O0(HomeMotionViewModel homeMotionViewModel, RecyclerView recyclerView, a aVar) {
        homeMotionViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728451038")) {
            return (Rect[]) iSurgeon.surgeon$dispatch("728451038", new Object[]{homeMotionViewModel, recyclerView, aVar});
        }
        Rect[] rectArr = new Rect[2];
        for (int i = 0; i < 2; i++) {
            rectArr[i] = new Rect();
        }
        if (homeMotionViewModel.d) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(aVar.b());
            View view = viewHolderFindViewHolderForAdapterPosition == null ? null : viewHolderFindViewHolderForAdapterPosition.itemView;
            h hVar = h.a;
            if (hVar.c()) {
                System.out.println((Object) ("FloorMotion_AESplash: " + i.l(aVar, "getMotionRectArray. motionModel = ")));
                if (hVar.d()) {
                    hVar.a().add(i.l(aVar, "getMotionRectArray. motionModel = "));
                }
            }
            if (view != null) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                int i2 = (int) (rect.bottom * homeMotionViewModel.j);
                rectArr[0] = new Rect(rect.left, 0, rect.right, i2);
                int i3 = rect.top;
                rect.top = (int) (((rect.bottom - i3) * homeMotionViewModel.k) + i3);
                rect.bottom = i2;
                int i4 = rect.right;
                int i5 = i4 - ((int) (i4 * homeMotionViewModel.m));
                rect.right = i5;
                int i6 = rect.left;
                rect.left = i6 + ((int) ((i5 - i6) * homeMotionViewModel.l));
                rectArr[1] = rect;
                return rectArr;
            }
            homeMotionViewModel.h = "viewFindFail";
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
                sb.append("motionModel = getMotionRect fail, bottomView = " + view + ", motionModel = " + aVar);
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("motionModel = getMotionRect fail, bottomView = " + view + ", motionModel = " + aVar);
                }
            }
        }
        return rectArr;
    }

    @NotNull
    public final Rect P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-661230563") ? (Rect) iSurgeon.surgeon$dispatch("-661230563", new Object[]{this}) : this.n;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<Boolean>> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1904889019") ? (LiveData) iSurgeon.surgeon$dispatch("1904889019", new Object[]{this}) : this.c;
    }

    @Nullable
    public b T0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893739954")) {
            return (b) iSurgeon.surgeon$dispatch("1893739954", new Object[]{this, str});
        }
        if (!TextUtils.isEmpty(this.e) && i.a(this.e, str)) {
            try {
                return (b) zk.a.a(new p<RecyclerView, a, b>() { // from class: com.aliexpress.android.home.base.vm.HomeMotionViewModel$getMotionModel$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    @Nullable
                    public final HomeMotionViewModel.b invoke(@NotNull RecyclerView recyclerView, @NotNull HomeMotionViewModel.a aVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1368376179")) {
                            return (HomeMotionViewModel.b) iSurgeon2.surgeon$dispatch("1368376179", new Object[]{this, recyclerView, aVar});
                        }
                        i.f(recyclerView, "rv");
                        i.f(aVar, "model");
                        HomeMotionViewModel homeMotionViewModel = this.this$0;
                        homeMotionViewModel.a = HomeMotionViewModel.N0(homeMotionViewModel, recyclerView, aVar);
                        Rect[] rectArrO0 = HomeMotionViewModel.O0(this.this$0, recyclerView, aVar);
                        h hVar = h.a;
                        HomeMotionViewModel homeMotionViewModel2 = this.this$0;
                        if (hVar.c()) {
                            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
                            sb.append("getMotionModel. motionModel = " + homeMotionViewModel2.g + ", rect = " + homeMotionViewModel2.a + ", rectArray = " + rectArrO0);
                            System.out.println((Object) sb.toString());
                            if (hVar.d()) {
                                hVar.a().add("getMotionModel. motionModel = " + homeMotionViewModel2.g + ", rect = " + homeMotionViewModel2.a + ", rectArray = " + rectArrO0);
                            }
                        }
                        return new HomeMotionViewModel.b(this.this$0.a, rectArrO0, aVar.a(), this.this$0.h);
                    }
                }, U0(), this.g);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return null;
    }

    @Nullable
    public final RecyclerView U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1279435979") ? (RecyclerView) iSurgeon.surgeon$dispatch("-1279435979", new Object[]{this}) : this.f;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-853766454") ? ((Boolean) iSurgeon.surgeon$dispatch("-853766454", new Object[]{this})).booleanValue() : this.d;
    }

    public final boolean W0(Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444265095")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1444265095", new Object[]{this, rect})).booleanValue();
        }
        if (rect.isEmpty()) {
            return false;
        }
        return rect.intersect(this.n);
    }

    public void X0(@NotNull List<? extends lt.d> list) {
        String string;
        String string2;
        String string3;
        String string4;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "56341205")) {
            iSurgeon.surgeon$dispatch("56341205", new Object[]{this, list});
            return;
        }
        i.f(list, "floorList");
        String str = null;
        String string5 = null;
        int i2 = -1;
        int i3 = -1;
        for (Object obj : list) {
            int i4 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            lt.d dVar = (lt.d) obj;
            Object obj2 = dVar.getData().getFields().get("splashMotionKey");
            String string6 = obj2 == null ? null : obj2.toString();
            if (!TextUtils.isEmpty(string6) && TextUtils.isEmpty(str)) {
                Object obj3 = dVar.getData().getFields().get("backgroundColor");
                string5 = obj3 == null ? null : obj3.toString();
                Object obj4 = dVar.getData().getFields().get("imageRatio");
                this.i = obj4 == null ? null : obj4.toString();
                try {
                    Object obj5 = dVar.getData().getFields().get("heightRatio");
                    String str2 = "1";
                    if (obj5 != null && (string4 = obj5.toString()) != null) {
                        str2 = string4;
                    }
                    this.j = Float.parseFloat(str2);
                    Object obj6 = dVar.getData().getFields().get("topHeightRatio");
                    String str3 = "0";
                    if (obj6 == null || (string = obj6.toString()) == null) {
                        string = "0";
                    }
                    this.k = Float.parseFloat(string);
                    Object obj7 = dVar.getData().getFields().get("leftWidthRatio");
                    if (obj7 == null || (string2 = obj7.toString()) == null) {
                        string2 = "0";
                    }
                    this.l = Float.parseFloat(string2);
                    Object obj8 = dVar.getData().getFields().get("rightWidthRatio");
                    if (obj8 != null && (string3 = obj8.toString()) != null) {
                        str3 = string3;
                    }
                    this.m = Float.parseFloat(str3);
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
                i2 = i;
                i3 = i2;
                str = string6;
            } else if (!TextUtils.isEmpty(string6) && !TextUtils.isEmpty(str) && i - 1 == i3) {
                i3 = i;
            }
            i = i4;
        }
        if (i2 == -1 || i3 == -1 || TextUtils.isEmpty(str)) {
            this.h = "dataInvalid";
        } else {
            this.e = str;
            i.c(str);
            a aVar = new a();
            aVar.a = i2;
            aVar.b = i3;
            aVar.c = str;
            aVar.d = string5;
            this.g = aVar;
            this.h = "dataValid";
        }
        UTAnalytics.getInstance().getDefaultTracker().removeGlobalProperty("splashMotionKey");
        h hVar = h.a;
        if (hVar.c()) {
            System.out.println((Object) ("FloorMotion_AESplash: " + i.l(this.g, "motionModel = prepareMotionModel = ")));
            if (hVar.d()) {
                hVar.a().add(i.l(this.g, "motionModel = prepareMotionModel = "));
            }
        }
    }

    public final void Y0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035570340")) {
            iSurgeon.surgeon$dispatch("-2035570340", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public final void Z0(@Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205256093")) {
            iSurgeon.surgeon$dispatch("205256093", new Object[]{this, recyclerView});
        } else {
            this.f = recyclerView;
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798178221")) {
            iSurgeon.surgeon$dispatch("1798178221", new Object[]{this});
        } else {
            super.onCleared();
            EventCenter.b().f(this);
        }
    }

    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763899921")) {
            iSurgeon.surgeon$dispatch("-1763899921", new Object[]{this, event});
            return;
        }
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
            StringBuilder sb2 = new StringBuilder("motionModel = onEventHandler---- ");
            sb2.append((Object) (event == null ? null : event.getEventName()));
            sb2.append(" id ");
            sb2.append(this);
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sb3 = new StringBuilder("motionModel = onEventHandler---- ");
                sb3.append((Object) (event == null ? null : event.getEventName()));
                sb3.append(" id ");
                sb3.append(this);
                arrayListA.add(sb3.toString());
            }
        }
        if (TextUtils.isEmpty(this.e)) {
            return;
        }
        if (i.a(event == null ? null : event.getEventName(), "home_splash_motion_event_prepared") && event.getEventId() == 1000) {
            e0<com.alibaba.arch.lifecycle.b<Boolean>> e0Var = this.b;
            com.alibaba.arch.lifecycle.b bVar = (com.alibaba.arch.lifecycle.b) e0Var.d();
            if (bVar == null || !((Boolean) bVar.b).booleanValue()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-746317170")) {
                    iSurgeon2.surgeon$dispatch("-746317170", new Object[]{this});
                } else {
                    e0Var.m(new com.alibaba.arch.lifecycle.b(Boolean.TRUE));
                    if (hVar.c()) {
                        StringBuilder sb4 = new StringBuilder("FloorMotion_AESplash: ");
                        com.alibaba.arch.lifecycle.b bVar2 = (com.alibaba.arch.lifecycle.b) e0Var.d();
                        sb4.append(i.l(bVar2 == null ? null : (Boolean) bVar2.b, "_motionStartLiveData.value?.peekContent() after = "));
                        System.out.println((Object) sb4.toString());
                        if (hVar.d()) {
                            ArrayList<String> arrayListA2 = hVar.a();
                            com.alibaba.arch.lifecycle.b bVar3 = (com.alibaba.arch.lifecycle.b) e0Var.d();
                            arrayListA2.add(i.l(bVar3 == null ? null : (Boolean) bVar3.b, "_motionStartLiveData.value?.peekContent() after = "));
                        }
                    }
                }
                Object obj = event.object;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-148188051")) {
                    iSurgeon3.surgeon$dispatch("-148188051", new Object[]{this, obj});
                } else if (obj != null) {
                    EventCenter.b().d(EventBean.build(EventType.build("home_splash_motion_start_inner_event", AkInvokeException.CODE_IO_EXCEPTION), obj));
                }
            }
        }
        if (i.a(event == null ? null : event.getEventName(), "home_splash_motion_end_event") && event.getEventId() == 1002) {
            e0<com.alibaba.arch.lifecycle.b<Boolean>> e0Var2 = this.c;
            com.alibaba.arch.lifecycle.b bVar4 = (com.alibaba.arch.lifecycle.b) e0Var2.d();
            if (bVar4 != null && ((Boolean) bVar4.b).booleanValue()) {
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1893120207")) {
                iSurgeon4.surgeon$dispatch("1893120207", new Object[]{this});
            } else {
                b.b.b("home_splash_motion_end_inner_event", SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_DATA_FILE, EventCenter.b());
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1747077685")) {
                iSurgeon5.surgeon$dispatch("1747077685", new Object[]{this});
            } else {
                e0Var2.m(new com.alibaba.arch.lifecycle.b(Boolean.TRUE));
                if (hVar.c()) {
                    StringBuilder sb5 = new StringBuilder("FloorMotion_AESplash: ");
                    com.alibaba.arch.lifecycle.b bVar5 = (com.alibaba.arch.lifecycle.b) e0Var2.d();
                    sb5.append(i.l(bVar5 == null ? null : (Boolean) bVar5.b, "_motionEndLiveData.value?.peekContent() after = "));
                    System.out.println((Object) sb5.toString());
                    if (hVar.d()) {
                        ArrayList<String> arrayListA3 = hVar.a();
                        com.alibaba.arch.lifecycle.b bVar6 = (com.alibaba.arch.lifecycle.b) e0Var2.d();
                        arrayListA3.add(i.l(bVar6 != null ? (Boolean) bVar6.b : null, "_motionEndLiveData.value?.peekContent() after = "));
                    }
                }
            }
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            ISurgeon iSurgeon6 = $surgeonFlag;
            defaultTracker.setGlobalProperty("splashMotionKey", InstrumentAPI.support(iSurgeon6, "-214421659") ? (String) iSurgeon6.surgeon$dispatch("-214421659", new Object[]{this}) : this.e);
        }
    }
}
