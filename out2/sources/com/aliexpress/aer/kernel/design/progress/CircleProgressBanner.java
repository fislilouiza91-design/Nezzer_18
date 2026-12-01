package com.aliexpress.aer.kernel.design.progress;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/aer/kernel/design/progress/CircleProgressBanner;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "progress", "Lkotlin/l;", "setProgress", "(I)V", InitSecurityBridge.BLANK_STRING, "title", "setTitle", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", AEDetailRichTextBannerItem.TYPE_ICON, "setIcon", "(Landroid/graphics/drawable/Drawable;)V", DialogData.ActionBtn.ACTION_URL, "loadIcon", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class CircleProgressBanner extends ConstraintLayout {
    public final ColorStateList m;
    public final ColorStateList n;
    public HashMap o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CircleProgressBanner(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        i.f(attributeSet, "attrs");
        LayoutInflater.from(context).inflate(2131558964, (ViewGroup) this, true);
        RemoteImageView remoteImageView_$_findCachedViewById = _$_findCachedViewById(2131363851);
        i.e(remoteImageView_$_findCachedViewById, "iconImage");
        this.m = remoteImageView_$_findCachedViewById.getImageTintList();
        this.n = ContextCompat.c(context, 2131099861);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.o;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new HashMap();
        }
        View view = (View) this.o.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.o.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void loadIcon(@NotNull String url) {
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        _$_findCachedViewById(2131363851).load(url);
    }

    public final void setIcon(@NotNull Drawable icon) {
        i.f(icon, AEDetailRichTextBannerItem.TYPE_ICON);
        _$_findCachedViewById(2131363851).setImageDrawable(icon);
    }

    public final void setProgress(@IntRange(from = 0, to = 100) int progress) {
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(2131365548);
        i.e(progressBar, "progressBar");
        progressBar.setProgress(progress);
        RemoteImageView remoteImageView_$_findCachedViewById = _$_findCachedViewById(2131363851);
        i.e(remoteImageView_$_findCachedViewById, "iconImage");
        remoteImageView_$_findCachedViewById.setImageTintList(progress == 100 ? this.n : this.m);
    }

    public final void setTitle(@NotNull String title) {
        i.f(title, "title");
        TextView textView = (TextView) _$_findCachedViewById(2131366819);
        i.e(textView, "titleText");
        textView.setText(title);
    }
}
