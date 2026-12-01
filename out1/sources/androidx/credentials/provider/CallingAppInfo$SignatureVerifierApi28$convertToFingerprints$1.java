package androidx.credentials.provider;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0005\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "it", CodeInputView.EMPTY_TEXT, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class CallingAppInfo$SignatureVerifierApi28$convertToFingerprints$1 extends Lambda implements kv1.l<Byte, CharSequence> {
    public static final CallingAppInfo$SignatureVerifierApi28$convertToFingerprints$1 INSTANCE = new CallingAppInfo$SignatureVerifierApi28$convertToFingerprints$1();

    public CallingAppInfo$SignatureVerifierApi28$convertToFingerprints$1() {
        super(1);
    }

    @NotNull
    public final CharSequence invoke(byte b10) {
        return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).byteValue());
    }
}
