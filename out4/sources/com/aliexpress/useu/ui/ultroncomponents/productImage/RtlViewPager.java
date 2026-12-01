package com.aliexpress.useu.ui.ultroncomponents.productImage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/useu/ui/ultroncomponents/productImage/RtlViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "layoutDirection", "Lkotlin/l;", "onRtlPropertiesChanged", "(I)V", "Landroid/view/View;", "child", "onViewAdded", "(Landroid/view/View;)V", "", "a", "Z", "getRtlVpSwtich", "()Z", "rtlVpSwtich", "module-detail_release"}, k = 1, mv = {1, 4, 1})
public class RtlViewPager extends ViewPager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean rtlVpSwtich;
    public HashMap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public RtlViewPager(@NotNull Context context) {
        boolean z;
        super(context);
        i.f(context, "context");
        String config = OrangeConfig.getInstance().getConfig("detail_title_switch", "rtlVpSwtich", "true");
        if (config != null) {
            z = Boolean.parseBoolean(config);
        }
        this.rtlVpSwtich = z;
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691979458")) {
            iSurgeon.surgeon$dispatch("691979458", new Object[]{this});
            return;
        }
        HashMap map = this.b;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "209460112")) {
            return (View) iSurgeon.surgeon$dispatch("209460112", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.b == null) {
            this.b = new HashMap();
        }
        View view = (View) this.b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.b.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final boolean getRtlVpSwtich() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950085025") ? ((Boolean) iSurgeon.surgeon$dispatch("950085025", new Object[]{this})).booleanValue() : this.rtlVpSwtich;
    }

    public void onRtlPropertiesChanged(int layoutDirection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-283570032")) {
            iSurgeon.surgeon$dispatch("-283570032", new Object[]{this, Integer.valueOf(layoutDirection)});
            return;
        }
        super/*android.view.ViewGroup*/.onRtlPropertiesChanged(layoutDirection);
        if (this.rtlVpSwtich && layoutDirection == 1) {
            setRotationY(180.0f);
        }
    }

    public void onViewAdded(@Nullable View child) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1497688371")) {
            iSurgeon.surgeon$dispatch("-1497688371", new Object[]{this, child});
            return;
        }
        if (this.rtlVpSwtich && getLayoutDirection() == 1 && child != null) {
            child.setRotationY(180.0f);
        }
        super/*android.view.ViewGroup*/.onViewAdded(child);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public RtlViewPager(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet);
        i.f(context, "context");
        String config = OrangeConfig.getInstance().getConfig("detail_title_switch", "rtlVpSwtich", "true");
        if (config != null) {
            z = Boolean.parseBoolean(config);
        }
        this.rtlVpSwtich = z;
    }
}
