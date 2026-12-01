package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterItemDTO;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidPullItemView;", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidParentView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "initView", "()V", "position", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;", "item", "bind", "(ILcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;)V", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getArrowImage", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RapidPullItemView extends RapidParentView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public RemoteImageView f7007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public TextView f7008h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidPullItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(RapidPullItemView rapidPullItemView, FilterDTO filterDTO, boolean z10, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565060226")) {
            iSurgeon.surgeon$dispatch("-565060226", new Object[]{rapidPullItemView, filterDTO, Boolean.valueOf(z10), view});
            return;
        }
        List<FilterItemDTO> content = filterDTO.getContent();
        Object obj = null;
        if (content != null) {
            for (Object obj2 : content) {
                if (((FilterItemDTO) obj2).isSelect()) {
                    obj = obj2;
                    break;
                }
            }
            obj = (FilterItemDTO) obj;
        }
        rapidPullItemView.trackClick(filterDTO, obj, "true", z10, filterDTO.getIndex());
        filterDTO.setExpand(!filterDTO.isExpand());
        if (!filterDTO.canExpand()) {
            a rapidItemClickListener = rapidPullItemView.getRapidItemClickListener();
            if (rapidItemClickListener != null) {
                filterDTO.getIndex();
                rapidItemClickListener.a();
                return;
            }
            return;
        }
        rapidPullItemView.e(filterDTO, z10, rapidPullItemView.f7007g);
        a rapidItemClickListener2 = rapidPullItemView.getRapidItemClickListener();
        if (rapidItemClickListener2 != null) {
            i.e(view, "it");
            filterDTO.getIndex();
            rapidItemClickListener2.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.aliexpress.android.search.core.header.rapid_v3.RapidParentView
    public void bind(int position, @Nullable final FilterDTO item) {
        String text;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311719399")) {
            iSurgeon.surgeon$dispatch("311719399", new Object[]{this, Integer.valueOf(position), item});
            return;
        }
        if (item != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-713669955")) {
                iSurgeon2.surgeon$dispatch("-713669955", new Object[]{this, item});
                return;
            }
            TextView textView = this.f7008h;
            if (textView != null) {
                textView.setText(item.getTitle());
            }
            final boolean z10 = item.getExistSelectedValue() != null && i.a(item.getExistSelectedValue(), "true");
            Object obj = null;
            if (i.a(item.getType(), "sort")) {
                TextView textView2 = this.f7008h;
                if (textView2 != null) {
                    textView2.setText(item.getTitle());
                }
            } else if (z10) {
                List<FilterItemDTO> content = item.getContent();
                if (content != null) {
                    Iterator<T> it = content.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((FilterItemDTO) next).isSelect());
                    FilterItemDTO filterItemDTO = (FilterItemDTO) next;
                    if (filterItemDTO != null) {
                        text = filterItemDTO.getText();
                    } else {
                        text = null;
                    }
                } else {
                    text = null;
                }
                if (text == null || text.length() == 0) {
                    TextView textView3 = this.f7008h;
                    if (textView3 != null) {
                        textView3.setText(item.getTitle());
                    }
                } else {
                    TextView textView4 = this.f7008h;
                    if (textView4 != null) {
                        textView4.setText(text);
                    }
                }
            } else {
                TextView textView5 = this.f7008h;
                if (textView5 != null) {
                    textView5.setText(item.getTitle());
                }
            }
            int textColor = getTextColor(true);
            int textColor2 = getTextColor(false);
            e(item, z10, this.f7007g);
            List<FilterItemDTO> content2 = item.getContent();
            if (content2 != null) {
                for (Object obj2 : content2) {
                    if (((FilterItemDTO) obj2).isSelect()) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (FilterItemDTO) obj;
            }
            trackExposure(item, obj, "true", z10, item.getIndex());
            if (z10) {
                TextView textView6 = this.f7008h;
                if (textView6 != null) {
                    textView6.setTextColor(textColor);
                }
                changeBg(this, true);
            } else {
                TextView textView7 = this.f7008h;
                if (textView7 != null) {
                    textView7.setTextColor(textColor2);
                }
                changeBg(this, false);
            }
            setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.header.rapid_v3.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RapidPullItemView.d(this.f7031a, item, z10, view);
                }
            });
        }
    }

    public final void e(FilterDTO filterDTO, boolean z10, RemoteImageView remoteImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334921101")) {
            iSurgeon.surgeon$dispatch("1334921101", new Object[]{this, filterDTO, Boolean.valueOf(z10), remoteImageView});
            return;
        }
        if (remoteImageView == null) {
            return;
        }
        if (z10) {
            if (filterDTO.isExpand()) {
                remoteImageView.setImageResource(2131233916);
                return;
            } else {
                remoteImageView.setImageResource(2131233915);
                return;
            }
        }
        if (filterDTO.isExpand()) {
            remoteImageView.setImageResource(2131233912);
        } else {
            remoteImageView.setImageResource(2131233911);
        }
    }

    @Nullable
    public final RemoteImageView getArrowImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1291837145") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-1291837145", new Object[]{this}) : this.f7007g;
    }

    @Override // com.alibaba.aliexpress.android.search.core.header.rapid_v3.RapidParentView
    public void initView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55919320")) {
            iSurgeon.surgeon$dispatch("-55919320", new Object[]{this});
            return;
        }
        Context context = getContext();
        i.e(context, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "489107031")) {
            iSurgeon2.surgeon$dispatch("489107031", new Object[]{this, context});
            return;
        }
        setOrientation(0);
        setGravity(16);
        TextView textView = new TextView(context);
        textView.setTextColor(androidx.core.content.res.a.b(context.getResources(), 2131099903, null));
        textView.setTextSize(12.0f);
        textView.setMaxLines(1);
        textView.setMaxWidth(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 175.0f));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.f7008h = textView;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 12.0f);
        setPadding(iA, 0, iA, 0);
        addView(this.f7008h, layoutParams);
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.f7007g = remoteImageView;
        remoteImageView.setId(2131362252);
        RemoteImageView remoteImageView2 = this.f7007g;
        if (remoteImageView2 != null) {
            remoteImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 12.0f), com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 12.0f));
        layoutParams2.setMarginStart(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 4.0f));
        addView(this.f7007g, layoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, com.aliexpress.service.utils.a.a(context, 28.0f));
        setMargin(marginLayoutParams);
        setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidPullItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidPullItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
    }

    public /* synthetic */ RapidPullItemView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
