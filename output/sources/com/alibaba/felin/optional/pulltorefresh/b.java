package com.alibaba.felin.optional.pulltorefresh;

import android.graphics.drawable.Drawable;
import com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet<LoadingLayout> f13032a = new HashSet<>();

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setLastUpdatedLabel(CharSequence charSequence) {
        Iterator<LoadingLayout> it = this.f13032a.iterator();
        while (it.hasNext()) {
            it.next().setLastUpdatedLabel(charSequence);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setLoadingDrawable(Drawable drawable) {
        Iterator<LoadingLayout> it = this.f13032a.iterator();
        while (it.hasNext()) {
            it.next().setLoadingDrawable(drawable);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setLoadingDrawableRight(Drawable drawable) {
        Iterator<LoadingLayout> it = this.f13032a.iterator();
        while (it.hasNext()) {
            it.next().setLoadingDrawableRight(drawable);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setPullLabel(CharSequence charSequence) {
        Iterator<LoadingLayout> it = this.f13032a.iterator();
        while (it.hasNext()) {
            it.next().setPullLabel(charSequence);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setRefreshingLabel(CharSequence charSequence) {
        Iterator<LoadingLayout> it = this.f13032a.iterator();
        while (it.hasNext()) {
            it.next().setRefreshingLabel(charSequence);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.a
    public final void setReleaseLabel(CharSequence charSequence) {
        Iterator<LoadingLayout> it = this.f13032a.iterator();
        while (it.hasNext()) {
            it.next().setReleaseLabel(charSequence);
        }
    }
}
