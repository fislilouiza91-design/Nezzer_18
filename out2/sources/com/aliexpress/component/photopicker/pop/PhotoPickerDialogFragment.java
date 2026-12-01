package com.aliexpress.component.photopicker.pop;

import aa0.e0;
import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.s;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhotoPickerDialogFragment extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public b g;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a = 0;
        public boolean b = false;
        public boolean c = false;
        public ArrayList<String> d = new ArrayList<>();
        public String e = null;
        public String f = null;
        public String g = null;
        public b h;

        public final PhotoPickerDialogFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "943444447")) {
                return (PhotoPickerDialogFragment) iSurgeon.surgeon$dispatch("943444447", new Object[]{this});
            }
            Bundle bundle = new Bundle();
            bundle.putInt(PhotoPickerActivity.PHOTO_PICKER_ID, this.a);
            bundle.putBoolean(PhotoPickerActivity.IS_CHOOSE_ONE, this.b);
            bundle.putBoolean("isNeedCrop", false);
            bundle.putBoolean(PhotoPickerActivity.IS_OPEN_TAKE_PHOTO_PREVIEW, this.c);
            bundle.putBoolean("isOnlyTakePhoto", false);
            bundle.putBoolean("isOnlySelectPhoto", false);
            bundle.putStringArrayList("selectedPhotos", this.d);
            bundle.putInt("fixedSize", 0);
            bundle.putString("tipText", this.e);
            bundle.putString("titleText", this.f);
            bundle.putString("titleIconUrl", this.g);
            PhotoPickerDialogFragment photoPickerDialogFragment = new PhotoPickerDialogFragment();
            photoPickerDialogFragment.setArguments(bundle);
            photoPickerDialogFragment.g = this.h;
            return photoPickerDialogFragment;
        }

        public final a b(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1818497237")) {
                return (a) iSurgeon.surgeon$dispatch("1818497237", new Object[]{this, Boolean.valueOf(z)});
            }
            this.b = z;
            return this;
        }

        public final a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2007322687")) {
                return (a) iSurgeon.surgeon$dispatch("2007322687", new Object[]{this, Boolean.TRUE});
            }
            this.c = true;
            return this;
        }

        public final a d(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1156136758")) {
                return (a) iSurgeon.surgeon$dispatch("1156136758", new Object[]{this, bVar});
            }
            this.h = bVar;
            return this;
        }

        public final a e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1903371080")) {
                return (a) iSurgeon.surgeon$dispatch("-1903371080", new Object[]{this, Integer.valueOf(i)});
            }
            this.a = i;
            return this;
        }

        public final a f(List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-974436817")) {
                return (a) iSurgeon.surgeon$dispatch("-974436817", new Object[]{this, list});
            }
            if (list != null) {
                this.d = new ArrayList<>(list);
            }
            return this;
        }

        public final a g(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1031361560")) {
                return (a) iSurgeon.surgeon$dispatch("1031361560", new Object[]{this, str});
            }
            this.e = str;
            return this;
        }

        public final a h(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1279965112")) {
                return (a) iSurgeon.surgeon$dispatch("1279965112", new Object[]{this, str});
            }
            this.g = str;
            return this;
        }

        public final a i(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-314200939")) {
                return (a) iSurgeon.surgeon$dispatch("-314200939", new Object[]{this, str});
            }
            this.f = str;
            return this;
        }
    }

    public interface b {
        void a(int i, ArrayList<String> arrayList);
    }

    public static a F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1347589176") ? (a) iSurgeon.surgeon$dispatch("-1347589176", new Object[0]) : new a();
    }

    public final void E2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271730542")) {
            iSurgeon.surgeon$dispatch("1271730542", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (getContext() == null) {
            return;
        }
        Bundle bundleRequireArguments = requireArguments();
        startActivityForResult(new PhotoPickerActivity.a().a(getContext(), bundleRequireArguments.getInt(PhotoPickerActivity.PHOTO_PICKER_ID, 0), bundleRequireArguments.getStringArrayList("selectedPhotos"), bundleRequireArguments.getBoolean(PhotoPickerActivity.IS_CHOOSE_ONE, false), z, bundleRequireArguments.getBoolean("isNeedCrop", false), bundleRequireArguments.getBoolean(PhotoPickerActivity.IS_OPEN_TAKE_PHOTO_PREVIEW, false), bundleRequireArguments.getBoolean("isOnlyTakePhoto", false), bundleRequireArguments.getBoolean("isOnlySelectPhoto", false)), 2005);
    }

    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562056279")) {
            iSurgeon.surgeon$dispatch("-562056279", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        if (i == 2005 && i2 == 2001 && intent != null && this.g != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(PhotoPickerActivity.PHOTO_PICKER_LIST);
            int i3 = requireArguments().getInt(PhotoPickerActivity.PHOTO_PICKER_ID, 0);
            b bVar = this.g;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            bVar.a(i3, stringArrayListExtra);
        }
        dismissAllowingStateLoss();
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714168504")) {
            iSurgeon.surgeon$dispatch("714168504", new Object[]{this, bundle});
        } else {
            super/*tf0.a*/.onCreate(bundle);
            setStyle(0, 2131952263);
        }
    }

    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1285059532") ? (View) iSurgeon.surgeon$dispatch("1285059532", new Object[]{this, layoutInflater, viewGroup, bundle}) : layoutInflater.inflate(2131559006, viewGroup, false);
    }

    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069709360")) {
            iSurgeon.surgeon$dispatch("-2069709360", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.n*/.onStart();
        Window window = getDialog() == null ? null : getDialog().getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129164335")) {
            iSurgeon.surgeon$dispatch("-129164335", new Object[]{this, view, bundle});
            return;
        }
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Bundle bundleRequireArguments = requireArguments();
        LinearLayout linearLayout = (LinearLayout) view.findViewById(2131364885);
        String string = bundleRequireArguments.getString("tipText");
        if (TextUtils.isEmpty(string)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            ((TextView) view.findViewById(2131368056)).setText(string);
        }
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(2131364888);
        String string2 = bundleRequireArguments.getString("titleText");
        if (TextUtils.isEmpty(string2)) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
            ((TextView) view.findViewById(2131366812)).setText(string2);
        }
        view.findViewById(2131362814).setOnClickListener(new s(this, 3));
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131366833);
        String string3 = bundleRequireArguments.getString("titleIconUrl");
        if (TextUtils.isEmpty(string3)) {
            remoteImageViewFindViewById.setVisibility(8);
        } else {
            remoteImageViewFindViewById.setVisibility(0);
            remoteImageViewFindViewById.load(string3);
        }
        view.findViewById(2131368347).setOnClickListener(new e0(this, 4));
        view.findViewById(2131368041).setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.a(this, 5));
        view.findViewById(2131367878).setOnClickListener(new cm0.a(this, 4));
    }
}
