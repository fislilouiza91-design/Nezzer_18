package com.aliexpress.component.media.viewpager;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import bd0.a;
import com.alibaba.aliexpress.painter.util.g;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.felin.core.adapter.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/component/media/viewpager/VideoImagePagerAdapter;", "Lcom/alibaba/felin/core/adapter/b;", "Lbd0/a;", "Landroidx/lifecycle/w;", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView$b;", "Landroidx/lifecycle/x;", "owner", "Lkotlin/l;", "onDestroy", "(Landroidx/lifecycle/x;)V", "component-media_release"}, k = 1, mv = {1, 4, 0})
public final class VideoImagePagerAdapter extends b<a> implements w, AEBaseVideoControllerView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public View c;

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView.b
    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885556280")) {
            iSurgeon.surgeon$dispatch("885556280", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ArrayList arrayList = ((b) this).a;
        if (arrayList != null) {
            arrayList.size();
        }
    }

    public final void destroyItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372528673")) {
            iSurgeon.surgeon$dispatch("1372528673", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            return;
        }
        i.g(viewGroup, "container");
        i.g(obj, "obj");
        viewGroup.removeView((View) obj);
    }

    public final View f(a aVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826573420")) {
            return (View) iSurgeon.surgeon$dispatch("-1826573420", new Object[]{this, aVar, Integer.valueOf(i)});
        }
        View viewInflate = ((b) this).b.inflate(2131559554, (ViewGroup) null);
        i.b(viewInflate, "view");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-136180284")) {
            iSurgeon2.surgeon$dispatch("-136180284", new Object[]{this, viewInflate, Integer.valueOf(i), aVar});
            return viewInflate;
        }
        RemoteImageViewExt remoteImageViewExtFindViewById = viewInflate.findViewById(2131363002);
        i.b(remoteImageViewExtFindViewById, "imageView");
        remoteImageViewExtFindViewById.setArea((g.a) null);
        remoteImageViewExtFindViewById.setFadeIn(false);
        remoteImageViewExtFindViewById.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (i != 0 || TextUtils.isEmpty(null)) {
            if (!TextUtils.equals("null", aVar.a())) {
                remoteImageViewExtFindViewById.load(aVar.a());
            }
            return viewInflate;
        }
        remoteImageViewExtFindViewById.overideThumbnail(0, 0);
        remoteImageViewExtFindViewById.load((String) null, aVar.a());
        return viewInflate;
    }

    public final void finishUpdate(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177404415")) {
            iSurgeon.surgeon$dispatch("-177404415", new Object[]{this, viewGroup});
        } else {
            i.g(viewGroup, "container");
            super/*androidx.viewpager.widget.a*/.finishUpdate(viewGroup);
        }
    }

    @NotNull
    public final Object instantiateItem(@NotNull ViewGroup viewGroup, int i) {
        View viewF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864682461")) {
            return iSurgeon.surgeon$dispatch("864682461", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.g(viewGroup, "container");
        l.e("VideoImagePagerAdapter", "instantiateItem position: " + i, new Object[0]);
        a aVar = (a) ((b) this).a.get(i);
        int iB = aVar.b();
        if (iB != 0) {
            viewF = iB != 1 ? f(aVar, i) : f(aVar, i);
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "332178548")) {
                throw null;
            }
            viewF = (View) iSurgeon2.surgeon$dispatch("332178548", new Object[]{this, aVar, Integer.valueOf(i)});
        }
        if (viewGroup.getLayoutParams() != null || viewGroup.getLayoutParams() != null) {
            throw null;
        }
        viewGroup.requestLayout();
        viewGroup.addView(viewF, 0);
        return viewF;
    }

    public final boolean isViewFromObject(@NotNull View view, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "335369932")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("335369932", new Object[]{this, view, obj})).booleanValue();
        }
        i.g(view, "view");
        i.g(obj, "o");
        return view == obj;
    }

    public final void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214731143")) {
            iSurgeon.surgeon$dispatch("-214731143", new Object[]{this});
        } else {
            super/*androidx.viewpager.widget.a*/.notifyDataSetChanged();
            throw null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(@NotNull x owner) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204941596")) {
            iSurgeon.surgeon$dispatch("204941596", new Object[]{this, owner});
        } else {
            i.g(owner, "owner");
            owner.getLifecycle().c(this);
        }
    }

    public final void setPrimaryItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169310795")) {
            iSurgeon.surgeon$dispatch("-169310795", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            return;
        }
        i.g(viewGroup, "container");
        i.g(obj, "obj");
        super/*androidx.viewpager.widget.a*/.setPrimaryItem(viewGroup, i, obj);
        if (i.a(this.c, obj)) {
            return;
        }
        View view = this.c;
        if (view instanceof AEVideoPlayerView) {
            if (!(view instanceof AEVideoPlayerView)) {
                view = null;
            }
            if (((AEVideoPlayerView) view) != null) {
                throw null;
            }
        }
        View view2 = (View) obj;
        this.c = view2;
        if (!(view2 instanceof AEVideoPlayerView)) {
            a(false);
            return;
        }
        if (!(view2 instanceof AEVideoPlayerView)) {
            view2 = null;
        }
        if (((AEVideoPlayerView) view2) != null) {
            throw null;
        }
    }

    public final void startUpdate(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1644464864")) {
            iSurgeon.surgeon$dispatch("1644464864", new Object[]{this, viewGroup});
        } else {
            i.g(viewGroup, "container");
            super/*androidx.viewpager.widget.a*/.startUpdate(viewGroup);
        }
    }
}
