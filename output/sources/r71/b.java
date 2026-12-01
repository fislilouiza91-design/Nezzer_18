package r71;

import com.aliexpress.turtle.base.pojo.WindowCallbackFixStrategy;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static WindowCallbackFixStrategy a() {
        WindowCallbackFixStrategy windowCallbackFixStrategy = new WindowCallbackFixStrategy();
        try {
            windowCallbackFixStrategy.setEnabled(true);
            WindowCallbackFixStrategy.FixStrategy fixStrategy = new WindowCallbackFixStrategy.FixStrategy();
            windowCallbackFixStrategy.fixStrategy = fixStrategy;
            fixStrategy.setEnabled(true);
            windowCallbackFixStrategy.fixStrategy.setFixAll(false);
            windowCallbackFixStrategy.fixStrategy.addMethod(new WindowCallbackFixStrategy.FixMethod().setName("dispatchTouchEvent").setReturnType("boolean").setReturnValue(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
            windowCallbackFixStrategy.fixStrategy.addMethod(new WindowCallbackFixStrategy.FixMethod().setName("dispatchKeyEvent").setReturnType("boolean").setReturnValue(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
        } catch (Throwable unused) {
        }
        return windowCallbackFixStrategy;
    }
}
