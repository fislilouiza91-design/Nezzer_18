package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001a2\u00020\u0001:\u0003\u001b\u001c\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/VideoPageView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "La60/c$j;", "item", "Lkotlin/Function0;", "Lkotlin/l;", "onPlayClick", "bindData", "(La60/c$j;Lkv1/a;)V", "Lcom/aliexpress/android/moduleaidetail/ui/headerimage/VideoPageView$State;", "state", InitSecurityBridge.BLANK_STRING, "progress", "applyState", "(Lcom/aliexpress/android/moduleaidetail/ui/headerimage/VideoPageView$State;I)V", "Landroid/view/View;", "playerView", "attachPlayer", "(Landroid/view/View;)V", "detachPlayer", "()V", "release", "Companion", "a", "SlotAction", "State", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VideoPageView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public final RemoteImageView a;

    @NotNull
    public final ImageView b;

    @NotNull
    public final ProgressBar c;

    @NotNull
    public final FrameLayout d;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/VideoPageView$SlotAction;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "ATTACH", "DETACH", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SlotAction {
        ATTACH,
        DETACH
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/VideoPageView$State;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "COVER", "LOADING", "PLAYING", "PAUSED", "ENDED", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum State {
        COVER,
        LOADING,
        PLAYING,
        PAUSED,
        ENDED
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.VideoPageView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.VideoPageView$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0064a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[State.values().length];
                iArr[State.COVER.ordinal()] = 1;
                iArr[State.LOADING.ordinal()] = 2;
                iArr[State.PLAYING.ordinal()] = 3;
                iArr[State.PAUSED.ordinal()] = 4;
                iArr[State.ENDED.ordinal()] = 5;
                a = iArr;
            }
        }

        @JvmStatic
        public final void a(@NotNull ViewGroup viewGroup, @NotNull SlotAction slotAction, @Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "772229499")) {
                iSurgeon.surgeon$dispatch("772229499", new Object[]{this, viewGroup, slotAction, view});
                return;
            }
            kotlin.jvm.internal.i.f(viewGroup, "slot");
            kotlin.jvm.internal.i.f(slotAction, "action");
            viewGroup.removeAllViews();
            if (slotAction != SlotAction.ATTACH || view == null) {
                return;
            }
            viewGroup.addView(view);
        }

        @JvmStatic
        public final void b(@NotNull View view, @NotNull View view2, @NotNull ProgressBar progressBar, @NotNull View view3, @NotNull State state, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1695188086")) {
                iSurgeon.surgeon$dispatch("-1695188086", new Object[]{this, view, view2, progressBar, view3, state, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(view, "cover");
            kotlin.jvm.internal.i.f(view2, "playIcon");
            kotlin.jvm.internal.i.f(progressBar, "progressBar");
            kotlin.jvm.internal.i.f(view3, "playerContainer");
            kotlin.jvm.internal.i.f(state, "state");
            int i2 = C0064a.a[state.ordinal()];
            if (i2 == 1) {
                view.setVisibility(0);
                view2.setVisibility(0);
                progressBar.setVisibility(8);
                view3.setVisibility(8);
                progressBar.setProgress(i);
                return;
            }
            if (i2 == 2) {
                view.setVisibility(0);
                view2.setVisibility(8);
                progressBar.setVisibility(8);
                view3.setVisibility(0);
                progressBar.setProgress(i);
                return;
            }
            if (i2 == 3) {
                view.setVisibility(8);
                view2.setVisibility(8);
                progressBar.setVisibility(0);
                view3.setVisibility(0);
                progressBar.setProgress(i);
                return;
            }
            if (i2 == 4) {
                view.setVisibility(0);
                view2.setVisibility(0);
                progressBar.setVisibility(0);
                view3.setVisibility(0);
                progressBar.setProgress(i);
                return;
            }
            if (i2 != 5) {
                return;
            }
            view.setVisibility(0);
            view2.setVisibility(0);
            progressBar.setVisibility(8);
            view3.setVisibility(8);
            progressBar.setProgress(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPageView(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(context).inflate(2131560916, (ViewGroup) this, true);
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364456);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_video_cover)");
        this.a = remoteImageViewFindViewById;
        View viewFindViewById = findViewById(2131364329);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.iv_play_icon)");
        this.b = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365374);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.pb_video_progress)");
        this.c = (ProgressBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131363526);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.fl_player_container)");
        this.d = (FrameLayout) viewFindViewById3;
    }

    public static void a(View view, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190767236")) {
            iSurgeon.surgeon$dispatch("-1190767236", new Object[]{aVar, view});
        } else {
            aVar.invoke();
        }
    }

    @JvmStatic
    public static final void applyPlayerSlot$module_aidetail_release(@NotNull ViewGroup viewGroup, @NotNull SlotAction slotAction, @Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879955405")) {
            iSurgeon.surgeon$dispatch("-1879955405", new Object[]{viewGroup, slotAction, view});
        } else {
            INSTANCE.a(viewGroup, slotAction, view);
        }
    }

    public static /* synthetic */ void applyState$default(VideoPageView videoPageView, State state, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        videoPageView.applyState(state, i);
    }

    @JvmStatic
    public static final void applyState$module_aidetail_release(@NotNull View view, @NotNull View view2, @NotNull ProgressBar progressBar, @NotNull View view3, @NotNull State state, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422794194")) {
            iSurgeon.surgeon$dispatch("422794194", new Object[]{view, view2, progressBar, view3, state, Integer.valueOf(i)});
        } else {
            INSTANCE.b(view, view2, progressBar, view3, state, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bindData$default(VideoPageView videoPageView, a60.c.j jVar, kv1.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.VideoPageView.bindData.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m741invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1728022020")) {
                        iSurgeon.surgeon$dispatch("1728022020", new Object[]{this});
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m741invoke();
                    return kotlin.l.a;
                }
            };
        }
        videoPageView.bindData(jVar, aVar);
    }

    public final void applyState(@NotNull State state, int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234754626")) {
            iSurgeon.surgeon$dispatch("-234754626", new Object[]{this, state, Integer.valueOf(progress)});
        } else {
            kotlin.jvm.internal.i.f(state, "state");
            INSTANCE.b(this.a, this.b, this.c, this.d, state, progress);
        }
    }

    public final void attachPlayer(@NotNull View playerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668347708")) {
            iSurgeon.surgeon$dispatch("-1668347708", new Object[]{this, playerView});
        } else {
            kotlin.jvm.internal.i.f(playerView, "playerView");
            INSTANCE.a(this.d, SlotAction.ATTACH, playerView);
        }
    }

    public final void bindData(@NotNull a60.c.j item, @NotNull kv1.a<kotlin.l> onPlayClick) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272336482")) {
            iSurgeon.surgeon$dispatch("1272336482", new Object[]{this, item, onPlayClick});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        kotlin.jvm.internal.i.f(onPlayClick, "onPlayClick");
        if (item.a().length() > 0) {
            this.a.load(item.a());
        }
        this.b.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.a0(onPlayClick, 2));
        applyState(State.COVER, 0);
    }

    public final void detachPlayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280520256")) {
            iSurgeon.surgeon$dispatch("-1280520256", new Object[]{this});
        } else {
            INSTANCE.a(this.d, SlotAction.DETACH, null);
        }
    }

    public final void release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151436913")) {
            iSurgeon.surgeon$dispatch("-151436913", new Object[]{this});
        } else {
            detachPlayer();
            applyState(State.COVER, 0);
        }
    }
}
