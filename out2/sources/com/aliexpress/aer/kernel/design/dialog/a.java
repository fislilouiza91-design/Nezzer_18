package com.aliexpress.aer.kernel.design.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a extends AerBottomSheetFragment {

    /* JADX INFO: renamed from: com.aliexpress.aer.kernel.design.dialog.a$a, reason: collision with other inner class name */
    public static final class ViewOnClickListenerC0025a implements View.OnClickListener {
        public ViewOnClickListenerC0025a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = a.this;
            aVar.getClass();
            aVar.dismiss();
        }
    }

    @Override // com.aliexpress.aer.kernel.design.dialog.AerBottomSheetFragment
    public abstract void _$_clearFindViewByIdCache();

    @Override // com.aliexpress.aer.kernel.design.dialog.AerBottomSheetFragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        i.f(layoutInflater, "inflater");
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewOnCreateView == null) {
            return null;
        }
        View viewInflate = layoutInflater.inflate(2131558648, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(2131362226);
        i.e(viewFindViewById, "anchorView");
        viewFindViewById.setVisibility(8);
        ((ViewGroup) viewInflate.findViewById(2131362902)).addView(viewOnCreateView);
        return viewInflate;
    }

    @Override // com.aliexpress.aer.kernel.design.dialog.AerBottomSheetFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) view.findViewById(2131362570);
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC0025a());
        }
    }
}
