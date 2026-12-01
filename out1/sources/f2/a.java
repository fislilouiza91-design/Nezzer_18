package f2;

import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0114a f13258a;

    /* JADX INFO: renamed from: f2.a$a, reason: collision with other inner class name */
    @RequiresApi(19)
    public static class C0114a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EditText f13259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f13260b;

        public C0114a(@NonNull EditText editText) {
            this.f13259a = editText;
            g gVar = new g(editText);
            this.f13260b = gVar;
            editText.addTextChangedListener(gVar);
            if (f2.b.f13262b == null) {
                synchronized (f2.b.f13261a) {
                    try {
                        if (f2.b.f13262b == null) {
                            f2.b bVar = new f2.b();
                            try {
                                f2.b.f13263c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, f2.b.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            f2.b.f13262b = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            editText.setEditableFactory(f2.b.f13262b);
        }
    }

    public static class b {
    }

    public a(@NonNull EditText editText) {
        androidx.core.util.g.d(editText, "editText cannot be null");
        this.f13258a = new C0114a(editText);
    }
}
