package com.aliexpress.component.ahe.view.video;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import com.aliexpress.ugc.components.modules.player.video.VideoPlayerLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tt1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJA\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001aJ%\u0010!\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J%\u0010&\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b+\u0010\u0013¨\u0006,"}, d2 = {"Lcom/aliexpress/component/ahe/view/video/AHEAstudioVideo;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, "lowPlayUrl", "coverUrl", InitSecurityBridge.BLANK_STRING, "coverWidth", "coverHeight", "viewScaleType", "playerType", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IIII)V", "Lkotlin/l;", "setAttr", "(Ljava/lang/String;Ljava/lang/String;IIII)V", InitSecurityBridge.BLANK_STRING, "playable", "()Z", InitSecurityBridge.BLANK_STRING, "postId", "Ltt1/j;", "videoNotepad", "activeItem", "(JLtt1/j;)V", "()V", "pause", "disableItem", "onPlayRender", "os", "ns", "extra", "onPlayStatusChanged", "(III)V", "position", "duration", "bufferingPercent", "onProgressUpdate", "(III)Z", "start", "onBuffering", "(Z)V", "isPlaying", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEAstudioVideo extends LinearLayout {

    @Nullable
    public String a;

    @Nullable
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public final int i;
    public final int j;

    @NotNull
    public final VideoPlayerLayout k;

    public AHEAstudioVideo(@Nullable Context context, @Nullable String str, @Nullable String str2, int i, int i2, int i3, int i4) {
        super(context);
        this.d = 1;
        this.e = 1;
        this.h = -1;
        this.i = 4;
        this.j = 5;
        setTag("dx_video_view_v2");
        LayoutInflater.from(getContext()).inflate(2131558656, this);
        VideoPlayerLayout videoPlayerLayoutFindViewById = findViewById(2131365434);
        i.e(videoPlayerLayoutFindViewById, "findViewById<VideoPlayerLayout>(R.id.pl_video)");
        VideoPlayerLayout videoPlayerLayout = videoPlayerLayoutFindViewById;
        this.k = videoPlayerLayout;
        videoPlayerLayout.setBizCode("AE-ASTUDIO-VIDEO");
        setAttr(str, str2, i, i2, i3, i4);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void a() {
        int i = this.c;
        VideoPlayerLayout videoPlayerLayout = this.k;
        if (i != 0 && i == 1) {
            videoPlayerLayout.setVideoType(true, InitSecurityBridge.BLANK_STRING);
            videoPlayerLayout.setNeedCache(false);
        }
        if (this.g == 1) {
            videoPlayerLayout.setRadio(this.d, this.e, 1);
        } else {
            videoPlayerLayout.setRadio(this.d, this.e, 2);
        }
        VideoPlayerLayout.loadCover$default(videoPlayerLayout, this.a, false, 2, (Object) null);
        videoPlayerLayout.setMute(true);
    }

    public final void activeItem(long postId, @Nullable j videoNotepad) {
        l.a(AHEAEVideoPlayerViewWidgetNode.TAG, "activeItem: ", new Object[0]);
        Long lValueOf = Long.valueOf(postId);
        VideoPlayerLayout videoPlayerLayout = this.k;
        videoPlayerLayout.bindPlayTrack(lValueOf, videoNotepad);
        videoPlayerLayout.start(this.b, this.f);
    }

    public final void disableItem() {
        this.k.stop();
    }

    public final boolean isPlaying() {
        return this.k.isPlaying();
    }

    public final void onBuffering(boolean start) {
    }

    public final void onPlayRender() {
    }

    public final void onPlayStatusChanged(int os, int ns2, int extra) {
        if (ns2 == 0 || ns2 == this.i || ns2 == this.h || ns2 == this.j) {
            this.k.showCover();
        }
    }

    public final boolean onProgressUpdate(int position, int duration, int bufferingPercent) {
        this.f = position;
        return true;
    }

    public final void pause() {
        l.a(AHEAEVideoPlayerViewWidgetNode.TAG, "pause: ", new Object[0]);
        this.k.pause();
    }

    public final boolean playable() {
        l.a(AHEAEVideoPlayerViewWidgetNode.TAG, "playable: ", new Object[0]);
        return this.b != null;
    }

    public final void setAttr(@Nullable String lowPlayUrl, @Nullable String coverUrl, int coverWidth, int coverHeight, int viewScaleType, int playerType) {
        this.a = coverUrl;
        this.b = lowPlayUrl;
        this.d = coverWidth;
        this.e = coverHeight;
        this.g = viewScaleType;
        this.c = playerType;
        a();
    }

    public final void activeItem() {
        l.a(AHEAEVideoPlayerViewWidgetNode.TAG, "activeItem: ", new Object[0]);
        this.k.start(this.b, this.f);
    }
}
