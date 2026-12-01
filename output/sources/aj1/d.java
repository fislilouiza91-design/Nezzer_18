package aj1;

import android.util.Property;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends Property<ViewGroup, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f610a = new d(Float.class, "childrenAlpha");

    @Override // android.util.Property
    @NonNull
    public final Float get(@NonNull ViewGroup viewGroup) {
        Float f12 = (Float) viewGroup.getTag(2131365121);
        return f12 != null ? f12 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    public final void set(@NonNull ViewGroup viewGroup, @NonNull Float f12) {
        ViewGroup viewGroup2 = viewGroup;
        Float f13 = f12;
        float fFloatValue = f13.floatValue();
        viewGroup2.setTag(2131365121, f13);
        int childCount = viewGroup2.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            viewGroup2.getChildAt(i12).setAlpha(fFloatValue);
        }
    }
}
