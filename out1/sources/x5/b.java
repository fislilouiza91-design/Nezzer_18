package x5;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b<Data> {
    void a(Data data);

    Data b(@NonNull Data data);

    void c();

    boolean contains(@NonNull Data data);

    Integer d(z5.a aVar);

    List<Data> e();

    void f(int i10);

    void g(int i10, @NonNull List<Data> list);

    Data get(int i10);

    List<Data> h();

    int indexOf(@NonNull Data data);

    boolean isEmpty();

    List<Data> peek();

    void reset();

    int size();
}
