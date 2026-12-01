package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterItemDTO;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidNormalItemView;", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidParentView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "initView", "()V", "position", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;", "item", "bind", "(ILcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;)V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RapidNormalItemView extends RapidParentView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public RemoteImageView f6999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public TextView f7000h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidNormalItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void d(int i10, int i11, View view, FilterDTO filterDTO, FilterItemDTO filterItemDTO, RapidNormalItemView rapidNormalItemView, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891637082")) {
            iSurgeon.surgeon$dispatch("-891637082", new Object[]{rapidNormalItemView, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), filterDTO, filterItemDTO, view});
            return;
        }
        rapidNormalItemView.changeBg(rapidNormalItemView, !z10);
        if (z10) {
            TextView textView = rapidNormalItemView.f7000h;
            if (textView != null) {
                textView.setTextColor(i10);
            }
        } else {
            TextView textView2 = rapidNormalItemView.f7000h;
            if (textView2 != null) {
                textView2.setTextColor(i11);
            }
        }
        a rapidItemClickListener = rapidNormalItemView.getRapidItemClickListener();
        if (rapidItemClickListener != null) {
            rapidItemClickListener.b();
        }
        rapidNormalItemView.trackClick(filterDTO, filterItemDTO, "false", z10, filterDTO.getIndex());
    }

    public static void e(int i10, int i11, View view, FilterDTO filterDTO, FilterItemDTO filterItemDTO, RapidNormalItemView rapidNormalItemView, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799267389")) {
            iSurgeon.surgeon$dispatch("799267389", new Object[]{rapidNormalItemView, Boolean.valueOf(z10), filterItemDTO, Integer.valueOf(i10), Integer.valueOf(i11), filterDTO, view});
            return;
        }
        boolean z11 = !z10;
        rapidNormalItemView.changeBg(rapidNormalItemView, z11);
        rapidNormalItemView.g(filterItemDTO, z11, rapidNormalItemView.f6999g);
        if (z10) {
            TextView textView = rapidNormalItemView.f7000h;
            if (textView != null) {
                textView.setTextColor(i10);
            }
            TextView textView2 = rapidNormalItemView.f7000h;
            if (textView2 != null) {
                textView2.setText(filterItemDTO.getText());
            }
        } else {
            TextView textView3 = rapidNormalItemView.f7000h;
            if (textView3 != null) {
                textView3.setText(filterItemDTO.getText());
            }
            TextView textView4 = rapidNormalItemView.f7000h;
            if (textView4 != null) {
                textView4.setTextColor(i11);
            }
        }
        a rapidItemClickListener = rapidNormalItemView.getRapidItemClickListener();
        if (rapidItemClickListener != null) {
            rapidItemClickListener.b();
        }
        rapidNormalItemView.trackClick(filterDTO, filterItemDTO, "false", z10, filterDTO.getIndex());
    }

    public static void f(RapidNormalItemView rapidNormalItemView, FilterDTO filterDTO, FilterItemDTO filterItemDTO, boolean z10, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545009183")) {
            iSurgeon.surgeon$dispatch("545009183", new Object[]{rapidNormalItemView, filterDTO, filterItemDTO, Boolean.valueOf(z10), view});
            return;
        }
        rapidNormalItemView.trackClick(filterDTO, filterItemDTO, "false", z10, filterDTO.getIndex());
        boolean z11 = !z10;
        rapidNormalItemView.changeBg(rapidNormalItemView, z11);
        rapidNormalItemView.g(filterItemDTO, z11, rapidNormalItemView.f6999g);
        a rapidItemClickListener = rapidNormalItemView.getRapidItemClickListener();
        if (rapidItemClickListener != null) {
            rapidItemClickListener.b();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.header.rapid_v3.RapidParentView
    public void bind(int position, @Nullable final FilterDTO item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860685061")) {
            iSurgeon.surgeon$dispatch("860685061", new Object[]{this, Integer.valueOf(position), item});
            return;
        }
        if (item == null || item.getPosition() == -1) {
            setVisibility(8);
            return;
        }
        List<FilterItemDTO> content = item.getContent();
        if ((content != null ? content.size() : 0) < item.getPosition()) {
            setVisibility(8);
            return;
        }
        List<FilterItemDTO> content2 = item.getContent();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        final FilterItemDTO filterItemDTO = content2 != null ? content2.get(item.getPosition()) : null;
        String displayType = filterItemDTO != null ? filterItemDTO.getDisplayType() : null;
        if (i.a(displayType, "text")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "532286055")) {
                iSurgeon2.surgeon$dispatch("532286055", new Object[]{this, item, filterItemDTO});
                return;
            }
            TextView textView = this.f7000h;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RemoteImageView remoteImageView = this.f6999g;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            TextView textView2 = this.f7000h;
            if (textView2 != null) {
                textView2.setText(filterItemDTO.getText());
                boolean z10 = filterItemDTO.getSelected() != null && i.a(filterItemDTO.getSelected(), "true");
                final int textColor = getTextColor(false);
                final int textColor2 = getTextColor(true);
                changeBg(this, z10);
                RapidNormalItemView rapidNormalItemView = this;
                rapidNormalItemView.trackExposure(item, filterItemDTO, "false", z10, item.getIndex());
                if (z10) {
                    TextView textView3 = rapidNormalItemView.f7000h;
                    if (textView3 != null) {
                        textView3.setTextColor(textColor2);
                    }
                } else {
                    TextView textView4 = rapidNormalItemView.f7000h;
                    if (textView4 != null) {
                        textView4.setTextColor(textColor);
                    }
                }
                TextView textView5 = rapidNormalItemView.f7000h;
                if (textView5 != null) {
                    final boolean z11 = z10;
                    final FilterItemDTO filterItemDTO2 = filterItemDTO;
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.header.rapid_v3.d
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RapidNormalItemView.d(textColor, textColor2, view, item, filterItemDTO2, this, z11);
                        }
                    };
                    filterItemDTO = filterItemDTO2;
                    rapidNormalItemView = this;
                    z10 = z11;
                    textView5.setOnClickListener(onClickListener);
                }
                initTalBack(rapidNormalItemView.f7000h, z10, filterItemDTO.getText());
                return;
            }
            return;
        }
        if (i.a(displayType, ProductTag.TAG_IMAGE)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1579196443")) {
                iSurgeon3.surgeon$dispatch("1579196443", new Object[]{this, item, filterItemDTO});
                return;
            }
            TextView textView6 = this.f7000h;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            RemoteImageView remoteImageView2 = this.f6999g;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(0);
            }
            String imageHeight = filterItemDTO.getImageHeight();
            int i10 = imageHeight != null ? Integer.parseInt(imageHeight) : 0;
            String imageWidth = filterItemDTO.getImageWidth();
            int i11 = imageWidth != null ? Integer.parseInt(imageWidth) : 0;
            if (i10 == 0 || i11 == 0) {
                return;
            }
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 16.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((i11 * iA) / i10, iA);
            RemoteImageView remoteImageView3 = this.f6999g;
            if (remoteImageView3 != null) {
                remoteImageView3.setLayoutParams(layoutParams);
            }
            final boolean z12 = filterItemDTO.getSelected() != null && i.a(filterItemDTO.getSelected(), "true");
            g(filterItemDTO, z12, this.f6999g);
            trackExposure(item, filterItemDTO, "false", z12, item.getIndex());
            changeBg(this, z12);
            RemoteImageView remoteImageView4 = this.f6999g;
            if (remoteImageView4 != null) {
                remoteImageView4.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.header.rapid_v3.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RapidNormalItemView.f(this.f7015a, item, filterItemDTO, z12, view);
                    }
                });
            }
            initTalBack(this, z12, null);
            return;
        }
        if (filterItemDTO != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1517053538")) {
                iSurgeon4.surgeon$dispatch("-1517053538", new Object[]{this, item, filterItemDTO});
                return;
            }
            TextView textView7 = this.f7000h;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            RemoteImageView remoteImageView5 = this.f6999g;
            if (remoteImageView5 != null) {
                remoteImageView5.setVisibility(0);
            }
            boolean z13 = filterItemDTO.getSelected() != null && i.a(filterItemDTO.getSelected(), "true");
            final int textColor3 = getTextColor(true);
            final int textColor4 = getTextColor(false);
            TextView textView8 = this.f7000h;
            if (textView8 != null) {
                textView8.setText(filterItemDTO.getText());
                TextView textView9 = this.f7000h;
                if (textView9 != null) {
                    textView9.setTextSize(12.0f);
                }
                TextView textView10 = this.f7000h;
                if (textView10 != null) {
                    ViewGroup.LayoutParams layoutParams2 = textView10.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginStart(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 4.0f));
                        marginLayoutParams = marginLayoutParams2;
                    }
                    textView10.setLayoutParams(marginLayoutParams);
                }
                if (z13) {
                    TextView textView11 = this.f7000h;
                    if (textView11 != null) {
                        textView11.setTextColor(textColor3);
                    }
                } else {
                    TextView textView12 = this.f7000h;
                    if (textView12 != null) {
                        textView12.setTextColor(textColor4);
                    }
                }
            }
            String imageHeight2 = filterItemDTO.getImageHeight();
            int i12 = imageHeight2 != null ? Integer.parseInt(imageHeight2) : 0;
            String imageWidth2 = filterItemDTO.getImageWidth();
            int i13 = imageWidth2 != null ? Integer.parseInt(imageWidth2) : 0;
            if (i12 == 0 || i13 == 0) {
                return;
            }
            int iA2 = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 16.0f);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((i13 * iA2) / i12, iA2);
            RemoteImageView remoteImageView6 = this.f6999g;
            if (remoteImageView6 != null) {
                remoteImageView6.setLayoutParams(layoutParams3);
            }
            g(filterItemDTO, z13, this.f6999g);
            trackExposure(item, filterItemDTO, "false", z13, item.getIndex());
            changeBg(this, z13);
            final boolean z14 = z13;
            final FilterItemDTO filterItemDTO3 = filterItemDTO;
            setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.header.rapid_v3.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FilterDTO filterDTO = item;
                    RapidNormalItemView rapidNormalItemView2 = this;
                    FilterItemDTO filterItemDTO4 = filterItemDTO3;
                    RapidNormalItemView.e(textColor4, textColor3, view, filterDTO, filterItemDTO4, rapidNormalItemView2, z14);
                }
            });
            initTalBack(this, z14, filterItemDTO3.getText());
        }
    }

    public final void g(FilterItemDTO filterItemDTO, boolean z10, RemoteImageView remoteImageView) {
        String imageUrlSelected;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572030697")) {
            iSurgeon.surgeon$dispatch("-1572030697", new Object[]{this, filterItemDTO, Boolean.valueOf(z10), remoteImageView});
            return;
        }
        if (!z10 || (imageUrlSelected = filterItemDTO.getImageUrlSelected()) == null || imageUrlSelected.length() == 0) {
            String imageUrl = filterItemDTO.getImageUrl();
            if (imageUrl == null || remoteImageView == null) {
                return;
            }
            remoteImageView.load(imageUrl);
            return;
        }
        String imageUrlSelected2 = filterItemDTO.getImageUrlSelected();
        if (imageUrlSelected2 == null || remoteImageView == null) {
            return;
        }
        remoteImageView.load(imageUrlSelected2);
    }

    @Override // com.alibaba.aliexpress.android.search.core.header.rapid_v3.RapidParentView
    public void initView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "56310342")) {
            iSurgeon.surgeon$dispatch("56310342", new Object[]{this});
            return;
        }
        Context context = getContext();
        i.e(context, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1089982180")) {
            iSurgeon2.surgeon$dispatch("-1089982180", new Object[]{this, context});
            return;
        }
        int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 12.0f);
        setPaddingRelative(iA, 0, iA, 0);
        setOrientation(0);
        setGravity(16);
        this.f6999g = new RemoteImageView(context);
        TextView textView = new TextView(context);
        this.f7000h = textView;
        textView.setTextSize(0, context.getResources().getDimension(2131166659));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        addView(this.f6999g, layoutParams);
        addView(this.f7000h, layoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, com.aliexpress.service.utils.a.a(context, 28.0f));
        setMargin(marginLayoutParams);
        setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidNormalItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidNormalItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
    }

    public /* synthetic */ RapidNormalItemView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
