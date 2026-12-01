package com.aliexpress.component.countrypickerv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/HeaderNodeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/aliexpress/component/countrypickerv2/HeaderNodeView$LineType;", "lineType", "Lcom/aliexpress/component/countrypickerv2/HeaderTreeView$a;", "headerNode", InitSecurityBridge.BLANK_STRING, "enabled", "Lkotlin/l;", "setData", "(Lcom/aliexpress/component/countrypickerv2/HeaderNodeView$LineType;Lcom/aliexpress/component/countrypickerv2/HeaderTreeView$a;Z)V", "LineType", "library_release"}, k = 1, mv = {1, 4, 0})
public final class HeaderNodeView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public HashMap a;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/HeaderNodeView$LineType;", InitSecurityBridge.BLANK_STRING, "showTopLine", InitSecurityBridge.BLANK_STRING, "showBottom", "(Ljava/lang/String;IZZ)V", "getShowBottom", "()Z", "getShowTopLine", "SINGLE", "TOP", "MIDDLE", "BOTTOM", "library_release"}, k = 1, mv = {1, 1, 15})
    public enum LineType {
        SINGLE(false, false),
        TOP(false, true),
        MIDDLE(true, true),
        BOTTOM(true, false);

        private final boolean showBottom;
        private final boolean showTopLine;

        LineType(boolean z, boolean z2) {
            this.showTopLine = z;
            this.showBottom = z2;
        }

        public final boolean getShowBottom() {
            return this.showBottom;
        }

        public final boolean getShowTopLine() {
            return this.showTopLine;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderNodeView(@NotNull Context context) {
        super(context);
        i.g(context, "context");
        LayoutInflater.from(context).inflate(2131558983, (ViewGroup) this, true);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894233577")) {
            iSurgeon.surgeon$dispatch("894233577", new Object[]{this});
            return;
        }
        HashMap map = this.a;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951312777")) {
            return (View) iSurgeon.surgeon$dispatch("951312777", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.a == null) {
            this.a = new HashMap();
        }
        View view = (View) this.a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.a.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void setData(@NotNull LineType lineType, @NotNull HeaderTreeView.a headerNode, boolean enabled) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487721979")) {
            iSurgeon.surgeon$dispatch("487721979", new Object[]{this, lineType, headerNode, Boolean.valueOf(enabled)});
            return;
        }
        i.g(lineType, "lineType");
        i.g(headerNode, "headerNode");
        View view_$_findCachedViewById = _$_findCachedViewById(2131364443);
        i.b(view_$_findCachedViewById, "iv_top_line");
        view_$_findCachedViewById.setVisibility(lineType.getShowTopLine() ? 0 : 8);
        View view_$_findCachedViewById2 = _$_findCachedViewById(2131364127);
        i.b(view_$_findCachedViewById2, "iv_bottom_line");
        view_$_findCachedViewById2.setVisibility(lineType.getShowBottom() ? 0 : 8);
        if (headerNode.a() == null) {
            ((TextView) _$_findCachedViewById(2131367211)).setText(headerNode.b().getEmptyTipRes());
        } else {
            ((TextView) _$_findCachedViewById(2131367211)).setText(headerNode.a().getDisplayName());
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(2131364297);
        i.b(imageView, "iv_middle");
        imageView.setSelected(headerNode.d());
        TextView textView = (TextView) _$_findCachedViewById(2131367211);
        i.b(textView, "tv_content");
        textView.setEnabled(enabled);
        TextView textView2 = (TextView) _$_findCachedViewById(2131367211);
        i.b(textView2, "tv_content");
        textView2.setSelected(headerNode.d());
    }
}
