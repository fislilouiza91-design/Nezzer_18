package com.alibaba.aliexpress.res.widget.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJA\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/DowngradeAstudioLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "", "lowPlayUrl", "coverUrl", "", "coverWidth", "coverHeight", "viewScaleType", "playerType", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IIII)V", "Lkotlin/l;", "setAttr", "(Ljava/lang/String;Ljava/lang/String;IIII)V", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class DowngradeAstudioLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DowngradeUgcImageCoverLayout f10205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f10206c;

    public DowngradeAstudioLayout(@Nullable Context context, @Nullable String str, @Nullable String str2, int i12, int i13, int i14, int i15) {
        super(context);
        setTag("DowngradeAstudioLayout");
        LayoutInflater.from(getContext()).inflate(2131560594, this);
        View viewFindViewById = findViewById(2131365788);
        i.e(viewFindViewById, "findViewById<DowngradeUg…ugc_astudio_cover_layout)");
        this.f10205b = (DowngradeUgcImageCoverLayout) viewFindViewById;
        setAttr(str, str2, i12, i13, i14, i15);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f10206c;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        if (this.f10206c == null) {
            this.f10206c = new HashMap();
        }
        View view = (View) this.f10206c.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f10206c.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void setAttr(@Nullable String lowPlayUrl, @Nullable String coverUrl, int coverWidth, int coverHeight, int viewScaleType, int playerType) {
        this.f10204a = coverUrl;
        DowngradeUgcImageCoverLayout downgradeUgcImageCoverLayout = this.f10205b;
        if (viewScaleType == 1) {
            downgradeUgcImageCoverLayout.setRadio(coverWidth, coverHeight, 1);
        } else {
            downgradeUgcImageCoverLayout.setRadio(coverWidth, coverHeight, 2);
        }
        DowngradeUgcImageCoverLayout.loadCover$default(downgradeUgcImageCoverLayout, this.f10204a, false, 2, null);
    }
}
