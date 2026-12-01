package q0;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class i {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f15365v = SplashScreen.track.spmD;
    public b stat = new b(this);
    public boolean isErrorBlacklist = true;
    public List<a> errorRule = new ArrayList();
    public double perfCheckSampleRate = 0.0d;
    public String perfCheckURL = CodeInputView.EMPTY_TEXT;

    public class a {
        public String url = CodeInputView.EMPTY_TEXT;
        public Pattern urlPattern = null;
        public String msg = CodeInputView.EMPTY_TEXT;
        public Pattern msgPattern = null;
        public String code = CodeInputView.EMPTY_TEXT;

        public a(i iVar) {
        }
    }

    public class b {
        public int resSample;
        public long onLoad = 0;
        public long onDomLoad = 0;
        public long resTime = 0;
        public boolean netstat = false;

        public b(i iVar) {
        }
    }

    public a newErrorRuleInstance(String str, String str2, String str3) {
        a aVar = new a(this);
        aVar.url = str;
        aVar.msg = str2;
        aVar.code = str3;
        return aVar;
    }
}
