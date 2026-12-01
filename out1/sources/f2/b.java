package f2;

import android.text.Editable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.emoji2.text.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f13261a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("INSTANCE_LOCK")
    public static volatile b f13262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static Class<?> f13263c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f13263c;
        return cls != null ? new o(cls, charSequence) : super.newEditable(charSequence);
    }
}
