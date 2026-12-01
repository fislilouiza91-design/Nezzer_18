package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HeaderImagePagerAdapter extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Companion u = new Companion();

    @NotNull
    public final kv1.p<Boolean, Boolean, Boolean> a;

    @NotNull
    public final kv1.l<Context, AEBaseVideoControllerView> b;

    @NotNull
    public final kv1.p<Context, String, AEVideoPlayerView> c;

    @NotNull
    public final kv1.a<Integer> d;

    @Nullable
    public final HeaderImageProvider$HeaderImageHolder$pagerAdapter$2 e;

    @Nullable
    public final HeaderImageProvider$HeaderImageHolder$pagerAdapter$3 f;

    @NotNull
    public final kv1.a<c70.a> g;

    @NotNull
    public final kv1.a<String> h;

    @Nullable
    public final HeaderImageProvider$HeaderImageHolder$pagerAdapter$6 i;

    @Nullable
    public final HeaderImageProvider$HeaderImageHolder$pagerAdapter$7 j;

    @Nullable
    public final HeaderImageProvider$HeaderImageHolder$pagerAdapter$8 k;

    @Nullable
    public final HeaderImageProvider$HeaderImageHolder$pagerAdapter$9 l;

    @NotNull
    public final kv1.l<Boolean, kotlin.l> m;

    @NotNull
    public List<? extends a60.c> n;
    public boolean o;
    public boolean p;

    @NotNull
    public final x q;

    @Nullable
    public AEBaseVideoControllerView r;

    @Nullable
    public Object s;

    @NotNull
    public final e t;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(ZZ)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass1 extends Lambda implements kv1.p<Boolean, Boolean, Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @NotNull
        public final Boolean invoke(boolean z, boolean z2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-135160255") ? (Boolean) iSurgeon.surgeon$dispatch("-135160255", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)}) : Boolean.FALSE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements kv1.p<Context, String, AEVideoPlayerView> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass3(Object obj) {
            super(2, obj, Companion.class, "defaultPlayerFactory", "defaultPlayerFactory(Landroid/content/Context;Ljava/lang/String;)Lcom/aliexpress/component/media/video/AEVideoPlayerView;", 0);
        }

        @NotNull
        public final AEVideoPlayerView invoke(@NotNull Context context, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1749209192")) {
                return (AEVideoPlayerView) iSurgeon.surgeon$dispatch("-1749209192", new Object[]{this, context, str});
            }
            kotlin.jvm.internal.i.f(context, "p0");
            kotlin.jvm.internal.i.f(str, "p1");
            return Companion.a((Companion) ((CallableReference) this).receiver, context, str);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass5 extends Lambda implements kv1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(0);
        }

        @Nullable
        public final Void invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1013848259")) {
                return (Void) iSurgeon.surgeon$dispatch("-1013848259", new Object[]{this});
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass6 extends Lambda implements kv1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(0);
        }

        @Nullable
        public final Void invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-52234242")) {
                return (Void) iSurgeon.surgeon$dispatch("-52234242", new Object[]{this});
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "invoke", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public final class AnonymousClass7 extends Lambda implements kv1.l<Boolean, kotlin.l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        public AnonymousClass7() {
            super(1);
        }

        public final void invoke(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "757974550")) {
                iSurgeon.surgeon$dispatch("757974550", new Object[]{this, Boolean.valueOf(z)});
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return kotlin.l.a;
        }
    }

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/HeaderImagePagerAdapter$Companion$VideoStrategy;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "DOWNGRADE_TO_COVER", "LAZY_COVER", "ATTACH_NOW", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum VideoStrategy {
            DOWNGRADE_TO_COVER,
            LAZY_COVER,
            ATTACH_NOW
        }

        public static final AEVideoPlayerView a(Companion companion, Context context, String str) {
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-240820273")) {
                return (AEVideoPlayerView) iSurgeon.surgeon$dispatch("-240820273", new Object[]{companion, context, str});
            }
            View viewInflate = LayoutInflater.from(context).inflate(2131560892, (ViewGroup) null);
            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type com.aliexpress.component.media.video.AEVideoPlayerView");
            AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) viewInflate;
            aEVideoPlayerView.setUp(str, null);
            return aEVideoPlayerView;
        }

        @JvmStatic
        @NotNull
        public final String b(@NotNull String str, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "904218737")) {
                return (String) iSurgeon.surgeon$dispatch("904218737", new Object[]{this, str, Boolean.valueOf(z)});
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            if (!z || str.length() == 0) {
                return str;
            }
            return com.aliexpress.framework.base.a.a(str, kotlin.text.w.v(str, '?') ? "&" : "?", "definition=h265&from=android");
        }

        @JvmStatic
        @Nullable
        public final VideoPageView.State c(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1670864381")) {
                return (VideoPageView.State) iSurgeon.surgeon$dispatch("1670864381", new Object[]{this, Integer.valueOf(i)});
            }
            if (i == -1) {
                return VideoPageView.State.COVER;
            }
            if (i == 1) {
                return VideoPageView.State.LOADING;
            }
            if (i == 7) {
                return VideoPageView.State.ENDED;
            }
            if (i == 3) {
                return VideoPageView.State.PLAYING;
            }
            if (i != 4) {
                return null;
            }
            return VideoPageView.State.PAUSED;
        }

        @JvmStatic
        @NotNull
        public final VideoStrategy d(boolean z, boolean z2, boolean z3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "420424517")) {
                return (VideoStrategy) iSurgeon.surgeon$dispatch("420424517", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
            }
            if (z) {
                return VideoStrategy.DOWNGRADE_TO_COVER;
            }
            return (!z2 || z3) ? VideoStrategy.ATTACH_NOW : VideoStrategy.LAZY_COVER;
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Companion.VideoStrategy.values().length];
            iArr[Companion.VideoStrategy.DOWNGRADE_TO_COVER.ordinal()] = 1;
            iArr[Companion.VideoStrategy.LAZY_COVER.ordinal()] = 2;
            iArr[Companion.VideoStrategy.ATTACH_NOW.ordinal()] = 3;
            a = iArr;
        }
    }

    public static final class b implements ReviewSummaryPageView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.headerimage.ReviewSummaryPageView.b
        public final void a(@NotNull JSONObject jSONObject, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1709441614")) {
                iSurgeon.surgeon$dispatch("1709441614", new Object[]{this, jSONObject, Boolean.valueOf(z)});
                return;
            }
            HeaderImageProvider$HeaderImageHolder$pagerAdapter$6 headerImageProvider$HeaderImageHolder$pagerAdapter$6 = HeaderImagePagerAdapter.this.i;
            if (headerImageProvider$HeaderImageHolder$pagerAdapter$6 != null) {
                headerImageProvider$HeaderImageHolder$pagerAdapter$6.invoke(jSONObject, Boolean.valueOf(z));
            }
        }
    }

    public static final class c implements ReviewSummaryPageView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.headerimage.ReviewSummaryPageView.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-765431209")) {
                iSurgeon.surgeon$dispatch("-765431209", new Object[]{this});
                return;
            }
            HeaderImageProvider$HeaderImageHolder$pagerAdapter$7 headerImageProvider$HeaderImageHolder$pagerAdapter$7 = HeaderImagePagerAdapter.this.j;
            if (headerImageProvider$HeaderImageHolder$pagerAdapter$7 != null) {
                headerImageProvider$HeaderImageHolder$pagerAdapter$7.invoke();
            }
        }
    }

    public HeaderImagePagerAdapter(HeaderImageProvider$HeaderImageHolder$pagerAdapter$1 headerImageProvider$HeaderImageHolder$pagerAdapter$1, HeaderImageProvider$HeaderImageHolder$pagerAdapter$2 headerImageProvider$HeaderImageHolder$pagerAdapter$2, HeaderImageProvider$HeaderImageHolder$pagerAdapter$3 headerImageProvider$HeaderImageHolder$pagerAdapter$3, HeaderImageProvider$HeaderImageHolder$pagerAdapter$4 headerImageProvider$HeaderImageHolder$pagerAdapter$4, HeaderImageProvider$HeaderImageHolder$pagerAdapter$5 headerImageProvider$HeaderImageHolder$pagerAdapter$5, HeaderImageProvider$HeaderImageHolder$pagerAdapter$6 headerImageProvider$HeaderImageHolder$pagerAdapter$6, HeaderImageProvider$HeaderImageHolder$pagerAdapter$7 headerImageProvider$HeaderImageHolder$pagerAdapter$7, HeaderImageProvider$HeaderImageHolder$pagerAdapter$8 headerImageProvider$HeaderImageHolder$pagerAdapter$8, HeaderImageProvider$HeaderImageHolder$pagerAdapter$9 headerImageProvider$HeaderImageHolder$pagerAdapter$9, HeaderImageProvider$HeaderImageHolder$pagerAdapter$10 headerImageProvider$HeaderImageHolder$pagerAdapter$10) {
        AnonymousClass2 anonymousClass2 = new kv1.l<Context, AEDetailVideoControllerView>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final AEDetailVideoControllerView invoke(@NotNull Context context) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "820977346")) {
                    return (AEDetailVideoControllerView) iSurgeon.surgeon$dispatch("820977346", new Object[]{this, context});
                }
                kotlin.jvm.internal.i.f(context, "ctx");
                AEDetailVideoControllerView aEDetailVideoControllerView = new AEDetailVideoControllerView(context);
                v.a.d(aEDetailVideoControllerView);
                return aEDetailVideoControllerView;
            }
        };
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(u);
        AnonymousClass4 anonymousClass4 = new kv1.a<Integer>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m720invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1188246856") ? (Integer) iSurgeon.surgeon$dispatch("1188246856", new Object[]{this}) : Integer.valueOf(Build.VERSION.SDK_INT);
            }
        };
        kotlin.jvm.internal.i.f(anonymousClass2, "controllerFactory");
        kotlin.jvm.internal.i.f(anonymousClass4, "sdkIntProvider");
        this.a = headerImageProvider$HeaderImageHolder$pagerAdapter$1;
        this.b = anonymousClass2;
        this.c = anonymousClass3;
        this.d = anonymousClass4;
        this.e = headerImageProvider$HeaderImageHolder$pagerAdapter$2;
        this.f = headerImageProvider$HeaderImageHolder$pagerAdapter$3;
        this.g = headerImageProvider$HeaderImageHolder$pagerAdapter$4;
        this.h = headerImageProvider$HeaderImageHolder$pagerAdapter$5;
        this.i = headerImageProvider$HeaderImageHolder$pagerAdapter$6;
        this.j = headerImageProvider$HeaderImageHolder$pagerAdapter$7;
        this.k = headerImageProvider$HeaderImageHolder$pagerAdapter$8;
        this.l = headerImageProvider$HeaderImageHolder$pagerAdapter$9;
        this.m = headerImageProvider$HeaderImageHolder$pagerAdapter$10;
        this.n = EmptyList.INSTANCE;
        this.q = new x(headerImageProvider$HeaderImageHolder$pagerAdapter$1);
        this.t = new e(this);
    }

    public static final void e(HeaderImagePagerAdapter headerImagePagerAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1051785966")) {
            iSurgeon.surgeon$dispatch("1051785966", new Object[]{headerImagePagerAdapter});
            return;
        }
        if (headerImagePagerAdapter.p) {
            return;
        }
        headerImagePagerAdapter.p = true;
        HeaderImageProvider$HeaderImageHolder$pagerAdapter$9 headerImageProvider$HeaderImageHolder$pagerAdapter$9 = headerImagePagerAdapter.l;
        if (headerImageProvider$HeaderImageHolder$pagerAdapter$9 != null) {
            headerImageProvider$HeaderImageHolder$pagerAdapter$9.invoke();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$onUserPlayClick$1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$onUserPlayClick$2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void f(final HeaderImagePagerAdapter headerImagePagerAdapter, final Context context, final int i, final VideoPageView videoPageView, final a60.c.j jVar) throws TypeCastException {
        headerImagePagerAdapter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-693523499")) {
            iSurgeon.surgeon$dispatch("-693523499", new Object[]{headerImagePagerAdapter, context, Integer.valueOf(i), videoPageView, jVar});
        } else {
            headerImagePagerAdapter.q.g(i, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$onUserPlayClick$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m725invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m725invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1939262750")) {
                        iSurgeon2.surgeon$dispatch("1939262750", new Object[]{this});
                        return;
                    }
                    HeaderImagePagerAdapter headerImagePagerAdapter2 = this.this$0;
                    Context context2 = context;
                    int i2 = i;
                    VideoPageView videoPageView2 = videoPageView;
                    a60.c.j jVar2 = jVar;
                    HeaderImagePagerAdapter.Companion companion = HeaderImagePagerAdapter.u;
                    headerImagePagerAdapter2.g(context2, i2, videoPageView2, jVar2);
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$onUserPlayClick$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m726invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m726invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2068345469")) {
                        iSurgeon2.surgeon$dispatch("2068345469", new Object[]{this});
                        return;
                    }
                    HeaderImagePagerAdapter headerImagePagerAdapter2 = this.this$0;
                    AEVideoPlayerView aEVideoPlayerViewC = headerImagePagerAdapter2.q.c(i);
                    headerImagePagerAdapter2.h(aEVideoPlayerViewC != null ? aEVideoPlayerViewC.getMController() : null);
                    videoPageView.applyState(VideoPageView.State.LOADING, 0);
                }
            });
        }
    }

    public final void destroyItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443769716")) {
            iSurgeon.surgeon$dispatch("-1443769716", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        kotlin.jvm.internal.i.f(obj, "obj");
        x xVar = this.q;
        AEVideoPlayerView aEVideoPlayerViewC = xVar.c(i);
        AEBaseVideoControllerView mController = aEVideoPlayerViewC != null ? aEVideoPlayerViewC.getMController() : null;
        if (mController != null) {
            mController.setPlayStateChangedListener(null);
        }
        if (mController == this.r) {
            h(null);
        }
        if (this.s == obj) {
            this.s = null;
        }
        VideoPageView videoPageView = obj instanceof VideoPageView ? (VideoPageView) obj : null;
        if (videoPageView != null) {
            videoPageView.detachPlayer();
        }
        xVar.b(i);
        viewGroup.removeView((View) obj);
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
    public final void g(Context context, int i, VideoPageView videoPageView, a60.c.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1344578942")) {
            iSurgeon.surgeon$dispatch("-1344578942", new Object[]{this, context, Integer.valueOf(i), videoPageView, jVar});
            return;
        }
        x xVar = this.q;
        AEVideoPlayerView aEVideoPlayerViewC = xVar.c(i);
        if (aEVideoPlayerViewC != null) {
            AEBaseVideoControllerView mController = aEVideoPlayerViewC.getMController();
            if (mController != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "383677385")) {
                    iSurgeon2.surgeon$dispatch("383677385", new Object[]{this, mController, videoPageView});
                } else {
                    mController.setPlayStateChangedListener(new com.aliexpress.android.moduleaidetail.ui.headerimage.c(videoPageView));
                }
            }
            videoPageView.attachPlayer(aEVideoPlayerViewC);
            return;
        }
        AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) this.c.invoke(context, u.b(jVar.b(), com.aliexpress.android.moduleaisku.util.z.a.v()));
        AEBaseVideoControllerView aEBaseVideoControllerView = (AEBaseVideoControllerView) this.b.invoke(context);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "383677385")) {
            iSurgeon3.surgeon$dispatch("383677385", new Object[]{this, aEBaseVideoControllerView, videoPageView});
        } else {
            aEBaseVideoControllerView.setPlayStateChangedListener(new com.aliexpress.android.moduleaidetail.ui.headerimage.c(videoPageView));
        }
        aEVideoPlayerView.setMController(aEBaseVideoControllerView);
        xVar.a(aEVideoPlayerView, i);
        videoPageView.attachPlayer(aEVideoPlayerView);
    }

    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-958742365") ? ((Integer) iSurgeon.surgeon$dispatch("-958742365", new Object[]{this})).intValue() : this.n.size();
    }

    public final int getItemPosition(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693818178")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1693818178", new Object[]{this, obj})).intValue();
        }
        kotlin.jvm.internal.i.f(obj, "obj");
        return -2;
    }

    public final void h(AEBaseVideoControllerView aEBaseVideoControllerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030821402")) {
            iSurgeon.surgeon$dispatch("-1030821402", new Object[]{this, aEBaseVideoControllerView});
            return;
        }
        AEBaseVideoControllerView aEBaseVideoControllerView2 = this.r;
        if (aEBaseVideoControllerView2 == aEBaseVideoControllerView) {
            return;
        }
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.setMControllToggleListener(null);
        }
        this.r = aEBaseVideoControllerView;
        if (aEBaseVideoControllerView == null) {
            this.m.invoke(Boolean.FALSE);
        } else {
            aEBaseVideoControllerView.setMControllToggleListener(this.t);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694201752")) {
            iSurgeon.surgeon$dispatch("-694201752", new Object[]{this});
            return;
        }
        x xVar = this.q;
        if (xVar.d()) {
            return;
        }
        xVar.e();
        this.s = null;
        notifyDataSetChanged();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v22, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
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
    @NotNull
    public final Object instantiateItem(@NotNull ViewGroup viewGroup, final int i) throws Throwable {
        ?? r0;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1589464174")) {
            return iSurgeon.surgeon$dispatch("-1589464174", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        a60.c cVar = this.n.get(i);
        boolean z = cVar instanceof a60.c.C0001c;
        HeaderImageProvider$HeaderImageHolder$pagerAdapter$2 headerImageProvider$HeaderImageHolder$pagerAdapter$2 = this.e;
        if (z) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context, "container.context");
            ImagePageView imagePageView = new ImagePageView(context, headerImageProvider$HeaderImageHolder$pagerAdapter$2);
            if (i != 0 || this.p || this.l == null) {
                imagePageView.bindData((a60.c.C0001c) cVar, i);
                r0 = imagePageView;
            } else {
                a60.c.C0001c c0001c = (a60.c.C0001c) cVar;
                ISurgeon iSurgeon2 = $surgeonFlag;
                imagePageView.bindDataWithLoadListener(c0001c, i, InstrumentAPI.support(iSurgeon2, "-467878314") ? (we.h) iSurgeon2.surgeon$dispatch("-467878314", new Object[]{this}) : new d(this));
                r0 = imagePageView;
            }
        } else if (cVar instanceof a60.c.j) {
            final Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context2, "container.context");
            final a60.c.j jVar = (a60.c.j) cVar;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1054049653")) {
                r0 = (View) iSurgeon3.surgeon$dispatch("-1054049653", new Object[]{this, context2, Integer.valueOf(i), jVar});
            } else {
                com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
                int i2 = a.a[u.d(zVar.h0(((Number) this.d.invoke()).intValue(), jVar.b()), zVar.i(), this.q.d()).ordinal()];
                if (i2 == 1) {
                    ImagePageView imagePageView2 = new ImagePageView(context2, null, 2, null);
                    imagePageView2.bindData(new a60.c.C0001c(jVar.a()), i);
                    obj = imagePageView2;
                } else if (i2 == 2) {
                    final VideoPageView videoPageView = new VideoPageView(context2);
                    videoPageView.bindData(jVar, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$createVideoSlot$2$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                        public /* bridge */ /* synthetic */ Object invoke() throws TypeCastException {
                            m723invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m723invoke() throws TypeCastException {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "590643005")) {
                                iSurgeon4.surgeon$dispatch("590643005", new Object[]{this});
                            } else {
                                HeaderImagePagerAdapter.f(this.this$0, context2, i, videoPageView, jVar);
                            }
                        }
                    });
                    obj = videoPageView;
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final VideoPageView videoPageView2 = new VideoPageView(context2);
                    videoPageView2.bindData(jVar, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$createVideoSlot$3$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                        public /* bridge */ /* synthetic */ Object invoke() throws TypeCastException {
                            m724invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m724invoke() throws TypeCastException {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "85084380")) {
                                iSurgeon4.surgeon$dispatch("85084380", new Object[]{this});
                            } else {
                                HeaderImagePagerAdapter.f(this.this$0, context2, i, videoPageView2, jVar);
                            }
                        }
                    });
                    g(context2, i, videoPageView2, jVar);
                    obj = videoPageView2;
                }
                r0 = obj;
            }
        } else if (cVar instanceof a60.c.h) {
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context3, "container.context");
            SizeChartPageView sizeChartPageView = new SizeChartPageView(context3);
            sizeChartPageView.bindData((a60.c.h) cVar);
            r0 = sizeChartPageView;
        } else if (cVar instanceof a60.c.i) {
            Context context4 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context4, "container.context");
            ImagePageView imagePageView3 = new ImagePageView(context4, headerImageProvider$HeaderImageHolder$pagerAdapter$2);
            imagePageView3.bindData((a60.c.i) cVar, i);
            r0 = imagePageView3;
        } else if (cVar instanceof a60.c.d) {
            Context context5 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context5, "container.context");
            ImagePageView imagePageView4 = new ImagePageView(context5, null, 2, null);
            imagePageView4.bindData((a60.c.d) cVar);
            r0 = imagePageView4;
        } else if (cVar instanceof a60.c.f) {
            Context context6 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context6, "container.context");
            ReviewPageView reviewPageView = new ReviewPageView(context6);
            reviewPageView.bindData((a60.c.f) cVar);
            r0 = reviewPageView;
        } else if (cVar instanceof a60.c.b) {
            Context context7 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context7, "container.context");
            DescSummaryPageView descSummaryPageView = new DescSummaryPageView(context7, this.f);
            descSummaryPageView.bindData((a60.c.b) cVar);
            r0 = descSummaryPageView;
        } else if (cVar instanceof a60.c.g) {
            Context context8 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context8, "container.context");
            ReviewSummaryPageView reviewSummaryPageView = new ReviewSummaryPageView(context8);
            String str = (String) this.h.invoke();
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            reviewSummaryPageView.setProductId(str);
            reviewSummaryPageView.setOnReviewClickListener(new b());
            reviewSummaryPageView.setOnBuyerShowClickListener(new c());
            reviewSummaryPageView.bindData((a60.c.g) cVar);
            r0 = reviewSummaryPageView;
        } else if (cVar instanceof a60.c.e) {
            Context context9 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context9, "container.context");
            RecommendationPageView recommendationPageView = new RecommendationPageView(context9, this.g);
            recommendationPageView.bindData((a60.c.e) cVar, this.o);
            r0 = recommendationPageView;
        } else {
            if (!(cVar instanceof a60.c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            Context context10 = viewGroup.getContext();
            kotlin.jvm.internal.i.e(context10, "container.context");
            AIGuideSummaryPageView aIGuideSummaryPageView = new AIGuideSummaryPageView(context10);
            aIGuideSummaryPageView.bindData((a60.c.a) cVar, this.k);
            r0 = aIGuideSummaryPageView;
        }
        viewGroup.addView((View) r0, new ViewGroup.LayoutParams(-1, -1));
        return r0;
    }

    public final boolean isViewFromObject(@NotNull View view, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383068929")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("383068929", new Object[]{this, view, obj})).booleanValue();
        }
        kotlin.jvm.internal.i.f(view, "view");
        kotlin.jvm.internal.i.f(obj, "obj");
        return view == obj;
    }

    public final void j(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155369258")) {
            iSurgeon.surgeon$dispatch("-155369258", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.q.h(z);
        }
    }

    public final void k(@NotNull List<? extends a60.c> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376244110")) {
            iSurgeon.surgeon$dispatch("1376244110", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(list, "newItems");
        if (this.n == list && this.o == z) {
            return;
        }
        h(null);
        this.s = null;
        this.n = list;
        this.o = z;
        this.p = false;
        notifyDataSetChanged();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$setPrimaryItem$startedPlayback$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setPrimaryItem(@NotNull ViewGroup viewGroup, int i, @NotNull final Object obj) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671509866")) {
            iSurgeon.surgeon$dispatch("1671509866", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        kotlin.jvm.internal.i.f(obj, "obj");
        super.setPrimaryItem(viewGroup, i, obj);
        if (this.s == obj) {
            return;
        }
        this.s = obj;
        ?? r5 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.HeaderImagePagerAdapter$setPrimaryItem$startedPlayback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m727invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m727invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1841582517")) {
                    iSurgeon2.surgeon$dispatch("-1841582517", new Object[]{this});
                    return;
                }
                Object obj2 = obj;
                VideoPageView videoPageView = obj2 instanceof VideoPageView ? (VideoPageView) obj2 : null;
                if (videoPageView != null) {
                    videoPageView.applyState(VideoPageView.State.LOADING, 0);
                }
            }
        };
        x xVar = this.q;
        boolean zF = xVar.f(i, r5);
        AEVideoPlayerView aEVideoPlayerViewC = xVar.c(i);
        h(aEVideoPlayerViewC != null ? aEVideoPlayerViewC.getMController() : null);
        if (zF || !(obj instanceof VideoPageView)) {
            return;
        }
        ((VideoPageView) obj).applyState(VideoPageView.State.COVER, 0);
    }
}
