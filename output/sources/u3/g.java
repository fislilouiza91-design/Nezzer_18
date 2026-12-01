package u3;

import android.util.SparseArray;
import com.uc.webview.base.cyclone.BSError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray<String> f70281a;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        f70281a = sparseArray;
        sparseArray.put(200, "请求成功");
        sparseArray.put(-100, "未知错误");
        sparseArray.put(-101, "发生异常");
        sparseArray.put(BSError.BSDIFF_INVALID_PARAMS, "非法参数");
        sparseArray.put(BSError.BSDIFF_INPUT_PATH_ATTR_NOT_SAME, "远程调用失败");
        sparseArray.put(-105, "ACCS自定义帧回调为空");
        sparseArray.put(-108, "获取Process失败");
        sparseArray.put(-200, "无网络");
        sparseArray.put(-203, "无策略");
        sparseArray.put(-202, "请求超时");
        sparseArray.put(-204, "请求被取消");
        sparseArray.put(-205, "请求后台被禁止");
        sparseArray.put(-206, "请求收到的数据长度与Content-Length不匹配");
        sparseArray.put(-300, "Tnet层抛出异常");
        sparseArray.put(-301, "Session不可用");
        sparseArray.put(-302, "鉴权异常");
        sparseArray.put(-303, "自定义帧数据过大");
        sparseArray.put(-304, "Tnet请求失败");
        sparseArray.put(-305, "Tnet长连失败");
        sparseArray.put(-400, "连接超时");
        sparseArray.put(-401, "Socket超时");
        sparseArray.put(-402, "SSL失败");
        sparseArray.put(-403, "域名未认证");
        sparseArray.put(-404, "IO异常");
        sparseArray.put(-405, "域名不能解析");
        sparseArray.put(-406, "连接异常");
        sparseArray.put(-500, "okhttp调用异常");
        sparseArray.put(-501, "okhttp响应处理异常");
        sparseArray.put(-510, "okhttpsdk调用异常");
        sparseArray.put(-511, "okhttpsdk响应处理异常");
    }

    public static String a(int i12) {
        String str = f70281a.get(i12);
        return str == null ? "" : str;
    }
}
